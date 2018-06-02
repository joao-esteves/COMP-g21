.class public aval4
.super java/lang/Object

.method public static f(II)I
.limit stack 1024
.limit locals 1024
while_15_begin:
iload_0
iload_1
if_icmpge while_15_out

invokestatic io/read()V
istore_2


invokestatic io/read()V
istore_0


iload_0
iload_2
iadd
istore_0

goto while_15_begin
while_15_out:
iload_2
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

iconst_5
bipush 6
invokestatic aval4/f(II)I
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
