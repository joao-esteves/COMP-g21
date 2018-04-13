jcc:
	-rm SimpleCharStream.java
	-rm ParseException.java
	-rm Token.java
	-rm TokenMgrError.java
	javacc yal2jvm.jj
	javac *.java

clean:
	-rm SimpleCharStream.java
	-rm ParseException.java
	-rm Token.java
	-rm TokenMgrError.java

