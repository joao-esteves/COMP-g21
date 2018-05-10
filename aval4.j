.class public aval4
.super java/lang/Object

.method public static f(II)I
.limit stack 10
.limit locals 10
while_12_begin:
iload_0
iload_1
if_icmpge while_12_out

invokestatic io/read()V
astore_2


invokestatic io/read()V
astore_0


iload_0
iload_2
iadd
astore_0

goto while_12_begin
while_12_out:
iload_2
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

iconst_5
bipush 6
invokestatic aval4/f(II)I
astore_0

iload_0
invokestatic io/println(I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
