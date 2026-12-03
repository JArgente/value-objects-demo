#!/usr/bin/env bash
# Act 3, part 2: JMH benchmark. Takes several minutes: run it BEFORE the talk and keep the output.
# Usage: scripts/run-benchmark.sh          # full run, saved to results/benchmark-<date>.txt
#        scripts/run-benchmark.sh --quick  # short run, only to show it works live
set -euo pipefail
cd "$(dirname "$0")/.."

JAR=target/benchmarks.jar
[ -f "$JAR" ] || { echo "Build first: mvn -q package"; exit 1; }

if [ "${1:-}" = "--quick" ]; then
  java --enable-preview -jar "$JAR" PortfolioBenchmark -f 1 -wi 1 -i 2 -w 1s -r 1s
else
  mkdir -p results
  out="results/benchmark-$(date +%Y%m%d-%H%M).txt"
  java --enable-preview -jar "$JAR" PortfolioBenchmark | tee "$out"
  echo "Saved to $out"
fi
