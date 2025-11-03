#!/bin/bash
if [ -f Makefile ]; then echo "c"
elif [ -f pom.xml ]; then echo "java"
elif [ -f package.json ]; then echo "javascript"
elif [ -f requirements.txt ]; then echo "python"
elif [ -f app/main.bf ]; then echo "befunge"
else echo "unknown"
fi
