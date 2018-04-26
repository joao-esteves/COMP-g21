.class public anabela
.super java/lang/Object

.method public static f(II)I
.limit stack 10
.limit locals 10

iload_1
iload_0
imul
istore_2

iload_2
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

iconst_2
istore_0


iload_0
iload_0
invokestatic anabela/f(II)I
istore_1

iload_1
invokestatic io/print(I)V
return
.end method
