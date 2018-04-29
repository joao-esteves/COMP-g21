.class public anabela
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

bipush 60
ineg
istore_0


iconst_2
istore_1


iload_0
iload_1
ishl
istore_2

ldc "ll"
iload_2
invokestatic io/println(Ljava/lang/String;I)V

iload_0
iload_1
ishr
istore_2

ldc "rr"
iload_2
invokestatic io/println(Ljava/lang/String;I)V

iload_0
iload_1
iushr
istore_2

ldc "rrr"
iload_2
invokestatic io/println(Ljava/lang/String;I)V
return
.end method
