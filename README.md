<div align="center">

# 🔎 Mini Desktop Search Engine

**Indexes local HTML files into a binary search tree of word frequencies and ranks documents for a query (Java Swing).**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) ![Java Swing](https://img.shields.io/badge/Java%20Swing-5382A1?style=for-the-badge) ![Data Structures](https://img.shields.io/badge/Data%20Structures-8250df?style=for-the-badge) ![2024](https://img.shields.io/badge/2024-2ea44f?style=for-the-badge)

</div>

---

## 📖 Overview

A tiny search engine: HTML documents are stripped to text, stop-words removed, and every word is stored in a **binary search tree** with its per-document frequency. Queries return the documents ranked by how often the words appear.

## ✨ Features

- HTML → text processing with an ignore list
- BST index with word-frequency counts
- Swing GUI for searching
- Two versions: NetBeans/Maven and IntelliJ

## 🚀 Getting Started

```bash
cd netbeans-version && mvn compile exec:java -Dexec.mainClass=MiniSearchEngineGUI
```

## 📁 Project Structure

```text
mini-desktop-search-engine/
├── intellij-version/
│   └── src/
└── netbeans-version/
    ├── src/
    └── pom.xml
```

## 🎓 Context

Term project — Data Structures, Fatih Sultan Mehmet Vakıf University, May 2024.

---

<div align="center">

Made by **[Yunus Emre Coşkun](https://github.com/yunusemrecskn)** · Computer Engineering @ Fatih Sultan Mehmet Vakıf University

</div>
