.class public anabela
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

iconst_5
istore_0


bipush 13
istore_1


iload_0
iload_1
ixor
istore_2

iload_2
invokestatic io/println(I)V
return
.end method
