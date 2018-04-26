.class public program1
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

iload_null
istore_0

ldc "max: "
iload_0
invokestatic io/println(Ljava/lang/String;I)V
ldc "min: "
iload_null
invokestatic io/println(Ljava/lang/String;I)V
return
.end method
