#!/usr/bin/env bb
(ns blog
  (:require [markdown.core :as md]
            [selmer.parser :as parser]
            [clojure.java.io :as io]
            [clojure.string :as str]
            [clj-yaml.core :as yaml]))

(def markdown-folder "./content")
(def output-folder "./output")
(def site-settings-path "./settings.yaml")
(def frontmatter-regex #"(?s)^---\s*\n.*?\n---\s*" )

(parser/set-resource-path! "/home/caio/projetos/blog/layouts")


(defn get-paths [start-path] (let [f (io/file start-path)]
                               (if (-> f .isDirectory)
                                 (mapcat get-paths (.listFiles f))
                                 [f])))

(defn clean-frontmatter [content] (str/replace content frontmatter-regex ""))
(defn find-frontmatter [content] (re-find frontmatter-regex content))
(defn parse-content [markdown-file] (md/md-to-html-string markdown-file))

(defn output-path [markdown-file] (-> markdown-file
                                      .getPath
                                      (str/replace markdown-folder output-folder)
                                      (str/replace ".md" ".html")))
(defn apply-template [content template frontmatter]
  (parser/render-file
   template
   (merge
    {:content content}
    frontmatter)))

;Front-matter
(defn get-frontmatter-lines [s] (->>
                                   (str/split-lines s)
                                   (remove #(= "---" %))
                                   (str/join "\n")))

(defn parse-frontmatter [frontmatter-content] (case frontmatter-content
                                                nil ()
                                                (-> frontmatter-content get-frontmatter-lines yaml/parse-string )))

(defn extract-frontmatter [content]
  {:content (clean-frontmatter content)
   :frontmatter (-> content find-frontmatter parse-frontmatter)})

(defn extract-content [file]
  (extract-frontmatter (slurp file)))

(def all-posts (get-paths markdown-folder))

(defn read-posts [posts]
  (map
   (fn [post]
     (merge
      {:path (output-path post)}
      (extract-content post)))
   posts))

(defn parse-posts [posts]
  (map
   #(update % :content parse-content)
   (read-posts posts)))

(def parsed-posts (parse-posts all-posts))

(defn site-params [posts] {:posts (->> posts (map #(dissoc % :content)) vec)})
(defn get-site-settings [] (let [f (io/file site-settings-path)]
                             (-> f slurp yaml/parse-string)))
(defn choose-template [post] (let [template (get-in post
                                                    [:frontmatter :template])]
                               (case template
                                 nil "default.html"
                                 template)))
(def htmls
  (map
   (fn [post]
     (update
      post
      :content
      #(apply-template
        %
        (choose-template post)
        (merge
         (site-params parsed-posts)
         post))))
   parsed-posts))

(println (get-site-settings))
(doseq [h htmls]
   (let [file-name (:path h)
         value (:content h)]
     (io/make-parents file-name)
     (spit file-name value)))
