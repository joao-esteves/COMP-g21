.class public maxmin
.super java/lang/Object

.method public static maxmin()I
.limit stack 10
.limit locals 10

invokestatic io/read()V
istore_0

iload_0
iconst_0
if_icmpge if_0_else
while_7_begin:
iload_0
iconst_0
if_icmpge while_7_out

iload_0
iconst_1
iadd
istore_0

goto while_7_begin
while_7_out:
goto if_0_out
if_0_else:

while_8_begin:
iload_0
iconst_0
if_icmple while_8_out

iload_0
iconst_1
isub
istore_0

goto while_8_begin
while_8_out:
if_0_out:
ldc "a"
iload_0
invokestatic io/println(Ljava/lang/String;I)V
iload_0
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

invokestatic maxmin/maxmin()I
istore_0

ldc "a="
iload_0
invokestatic io/println(Ljava/lang/String;I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
