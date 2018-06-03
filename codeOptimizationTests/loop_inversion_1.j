.class public loop_inversion_1
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
.limit stack 2
.limit locals 1

iconst_1
istore_0

while_0_begin:
iload_0
bipush 10
if_icmpge while_0_out

iload_0
iconst_1
iadd
istore_0

goto while_0_begin
while_0_out:
iload_0
invokestatic io/println(I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
