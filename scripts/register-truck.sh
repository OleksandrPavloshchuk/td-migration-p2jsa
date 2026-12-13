#!/usr/bin/env bash

set -x

JSON=$(printf '{"name":"%s","capacity":%f}' "$1" "$2")

curl -v \
  -X POST \
  -H "Content-Type: application/json" \
  -d $JSON \
  http://localhost:8080/td/register/truck