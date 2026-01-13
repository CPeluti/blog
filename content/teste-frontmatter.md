---
title: "My Awesome Blog Post"
date: 2026-01-15T10:30:00Z # ISO 8601 format for date/time
draft: false # Boolean: true to hide, false to show
author: "Jane Doe"
tags:
  - programming
  - markdown
  - examples
categories:
  - Tutorials
description: "A detailed guide on using frontmatter in your static site."
thumbnail: "/images/post-thumbnail.jpg"
layout: "blog-post" # Specifies the template to use
# Custom fields can go under a 'params' key (e.g., in Hugo)
params:
  show_toc: true
  related_posts: 5
---

# My Awesome Blog Post

This is the main content of the post. The text below the frontmatter block will be rendered as regular Markdown.

## What is Frontmatter?

Frontmatter is metadata placed at the very beginning of a Markdown file, enclosed by `---` (YAML) or `+++` (TOML) [3, 10].

### Key Benefits

*   **SEO**: Control meta descriptions and titles [4, 7].
*   **Organization**: Categorize and tag content [2, 7].
*   **Dynamic Content**: Control layout and features per page [1, 4].

### Common Fields

*   `title`: The page's title.
*   `date`: Publication date.
*   `tags`/`categories`: For filtering and organization [2].
*   `draft`: To stage unpublished content [10].
*   `author`: The writer's name [2].
*   `layout`: To select a specific page template [1, 13].

<br>
*This example uses YAML syntax for frontmatter.*

