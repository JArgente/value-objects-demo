# Switch the current shell between the two JDKs used in the demo.
# Usage (must be sourced, not executed):
#   source scripts/use-jdk.sh 27   # JDK 27 GA: Java today
#   source scripts/use-jdk.sh ea   # Early-access build with value classes (JEP 401)
#
# Set JDK27_HOME and JDK_EA_HOME to the install folders first, e.g. in ~/.zshrc:
#   export JDK27_HOME=/path/to/jdk-27
#   export JDK_EA_HOME=/path/to/jdk-28-ea

case "$1" in
  27) target="$JDK27_HOME" ;;
  ea) target="$JDK_EA_HOME" ;;
  *)  echo "Usage: source scripts/use-jdk.sh 27|ea"; return 1 2>/dev/null || exit 1 ;;
esac

if [ -z "$target" ] || [ ! -x "$target/bin/java" ]; then
  echo "JDK not found for '$1'. Set JDK27_HOME / JDK_EA_HOME to a valid JDK folder."
  return 1 2>/dev/null || exit 1
fi

export JAVA_HOME="$target"
export PATH="$JAVA_HOME/bin:$PATH"
java -version
