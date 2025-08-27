# XMem Syntax Highlighter 

XMem is a formating language that allows to format binary file in a more readable and user-friendly way
> .xmem file extension

---

### Intellij Plugin

This plugin adds Intellij syntax highlighting support for the XMem language.

---

### Installation

You can install this plugin directly from `Intellij`, or using this repository as explained below:

1. build the plugin
```shell
./gradlew buildPlugin
```

2. in `Intellij`: import the plugin from disk
    - > 💡 the plugin zip should be located in `./build/distributions/`

---

### Roadmap

- add a parser to detect contextual errors and give insightful messages
