.class public max1
.super java/lang/Object

.method public static max()I
.limit stack 1024
.limit locals 1024

invokestatic io/read()V
istore_0


invokestatic io/read()V
istore_1


invokestatic io/read()V
istore_2


invokestatic io/read()V
istore_3


invokestatic io/read()V
istore 5


iload_0
istore 4

iload 4
iload_1
if_icmpge if_6_else

iload_1
istore 4

goto if_6_out
if_6_else:

if_6_out:
iload 4
iload_2
if_icmpge if_7_else

iload_2
istore 4

goto if_7_out
if_7_else:

if_7_out:
iload 4
iload_3
if_icmpge if_8_else

iload_3
istore 4

goto if_8_out
if_8_else:

if_8_out:
iload 4
iload 5
if_icmpge if_9_else

iload 5
istore 4

goto if_9_out
if_9_else:

if_9_out:
ldc "max "
iload 4
invokestatic io/print(Ljava/lang/String;I)V
iload 4
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

invokestatic max1/max()I
istore_0

return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
