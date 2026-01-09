#!/usr/bin/env bb
(require '[babashka.deps :as deps])
(deps/add-deps '{:deps {markdown-clj/markdown-clj {:mvn/version "1.12.4"}
                        selmer/selmer {:mvn/version "1.12.70"}}})
(require '[markdown.core :as md]
         '[selmer.parser :as parser]
         '[clojure.java.io :as io]
         )
(defn get-paths [start-path] (let [f (io/file start-path)]
                               (if (-> f .isDirectory)
                                 (mapcat get-paths (.listFiles f))
                                 [f])))
(def markdown-folder "./content")

(parser/set-resource-path! "/home/caio/projetos/blog/layouts")

(def md-files (get-paths markdown-folder))

(println (map #(-> % slurp md/md-to-html-string) md-files))
