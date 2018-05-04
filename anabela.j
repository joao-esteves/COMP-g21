.class public anabela
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

iconst_0
istore_0


iconst_0
istore_1

iload_0
iload_1
if_icmpge if_0_else

iconst_1
istore_2

goto if_0_out
if_0_else:


iconst_2
istore_2

if_0_out:
iload_2
invokestatic io/println(I)V
return
.end method
