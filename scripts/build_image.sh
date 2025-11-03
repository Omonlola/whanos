#!/bin/bash
lang=$(bash scripts/detect_language.sh)
if [ "$lang" = "unknown" ]; then
  echo "❌ Unsupported project type"
  exit 1
fi
docker build -t "whanos-$lang" -f "images/$lang/Dockerfile.standalone" .
