.class public loop2
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

iconst_1
istore_0

while_0_begin:
iload_0
iconst_3
if_icmpgt while_0_out
ldc "a = "
iload_0
invokestatic io/println(Ljava/lang/String;I)V
iload_0
iconst_2
if_icmpne if_0_else
ldc "a = "
iload_0
invokestatic io/println(Ljava/lang/String;I)V
invokestatic io/println()V
goto if_0_out
if_0_else:

if_0_out:

iload_0
iconst_1
iadd
istore_0

goto while_0_begin
while_0_out:
ldc "Exited loops"
invokestatic io/println(Ljava/lang/String;)V
return
.end method
