.class public aval4
.super java/lang/Object

.method public static f(II)I
.limit stack 10
.limit locals 10
while_28_begin:
iload_0
iload_1
if_icmpge while_28_out

invokestatic io/read()V
istore_2


invokestatic io/read()V
istore_0


iload_0
iload_2
iadd
istore_0

goto while_28_begin
while_28_out:
iload_2
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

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
