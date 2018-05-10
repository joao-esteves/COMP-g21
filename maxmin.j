.class public maxmin
.super java/lang/Object

.method public static maxmin()I
.limit stack 10
.limit locals 10

invokestatic io/read()V
astore_0

aload_0
iconst_0
if_icmpge if_0_else
while_4_begin:
aload_0
iconst_0
if_icmpge while_4_out

iload_0
iconst_1
iadd
astore_0

goto while_4_begin
while_4_out:
goto if_0_out
if_0_else:

while_5_begin:
aload_0
iconst_0
if_icmple while_5_out

iload_0
iconst_1
isub
astore_0

goto while_5_begin
while_5_out:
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
astore_0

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
