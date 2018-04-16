jcc:
	-rm src/SimpleCharStream.java
	-rm src/ParseException.java
	-rm src/Token.java
	-rm src/TokenMgrError.java
	javacc src/yal2jvm.jj
	mv *.java src
	javac src/*.java -d bin -cp junit5-r5.1.1
