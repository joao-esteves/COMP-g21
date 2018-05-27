.class public aval1
.super java/lang/Object

.method public static f(II)I
.limit stack 1024
.limit locals 1024

iload_0
iload_1
imul
istore_2

iload_2
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

iconst_2
iconst_3
invokestatic aval1/f(II)I
istore_0

iload_0
invokestatic io/println(I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
