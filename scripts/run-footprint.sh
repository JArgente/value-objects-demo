#!/usr/bin/env bash
# Act 3, part 1: heap used per holding for each variant, one JVM per variant.
# Requires the early-access JDK (source scripts/use-jdk.sh ea) and a prior `mvn -q package`.
set -euo pipefail
cd "$(dirname "$0")/.."

HOLDINGS="${1:-10000000}"
JAR=target/benchmarks.jar
[ -f "$JAR" ] || { echo "Build first: mvn -q package"; exit 1; }

for variant in identity-score value-score identity-percentage value-percentage; do
  java --enable-preview -Xms4g -Xmx4g -cp "$JAR" demo.valhalla.Footprint "$variant" "$HOLDINGS"
done
