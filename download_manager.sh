#!/bin/bash

for file in *; do
  if [ -f "$file" ]; then
    ext="${file##*.}"

    if [ "$file" = "$ext" ]; then
      folder="no_extension"
    else
      folder="$ext"
    fi

    mkdir -p "$folder"
    mv "$file" "$folder/"
  fi
done

echo "Download manager completed."
