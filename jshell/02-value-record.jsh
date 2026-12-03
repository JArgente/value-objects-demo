// Act 2: our own value object. Early-access JDK only:
//   jshell --enable-preview jshell/02-value-record.jsh
// Live, type the record and each line one by one.

value record Score(int value) {
    public Score {  // in jshell the compact constructor must be public
        if (value < 0 || value > 100)
            throw new IllegalArgumentException("Score out of range: " + value);
    }
}

System.out.println("new Score(80) == new Score(80)        -> " + (new Score(80) == new Score(80)));
System.out.println("new Score(80).equals(new Score(80))   -> " + new Score(80).equals(new Score(80)));
System.out.println("Objects.hasIdentity(new Score(80))    -> " + java.util.Objects.hasIdentity(new Score(80)));
System.out.println("Objects.hasIdentity(\"a string\")       -> " + java.util.Objects.hasIdentity("a string"));

// Validation still works exactly as in a normal record:
try { new Score(150); } catch (IllegalArgumentException ex) { System.out.println("new Score(150) -> " + ex.getMessage()); }

// Type this one live: it does not compile, because synchronized needs a type with identity.
//   synchronized (new Score(80)) { }

/exit
