.class public program1
.super java/lang/Object

.field static mx I
.field static mn I
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

getstatic program1/mn I
putstatic program1/mx I

ldc "max: "
iload_-1
invokestatic io/println(Ljava/lang/String;I)V
ldc "min: "
iload_-1
invokestatic io/println(Ljava/lang/String;I)V
return
.end method
