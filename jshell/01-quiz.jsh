// Act 1: the quiz. Run it twice and compare:
//   jshell jshell/01-quiz.jsh                    (JDK 27: Java today)
//   jshell --enable-preview jshell/01-quiz.jsh   (early-access JDK: value classes)
// Live, it is more fun to type each comparison and let the room vote first.

Integer a = 0;
Integer b = 0;
System.out.println("01  Integer 0 == Integer 0           -> " + (a == b));

Integer c = 2026;
Integer d = 2026;
System.out.println("02  Integer 2026 == Integer 2026     -> " + (c == d));

String e = new String("0");
String f = new String("0");
System.out.println("03  new String(\"0\") == new String(\"0\") -> " + (e == f));

/exit
