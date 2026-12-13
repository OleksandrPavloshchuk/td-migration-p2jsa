#!/usr/bin/env bash

set -x

JSON=$(printf '{"cargo":{"name":"%s","weight":%f}}' "$1" "$2")

curl -v \
  -X POST \
  -H "Content-Type: application/json" \
  -d $JSON \
  http://localhost:8181/td/register/cargo