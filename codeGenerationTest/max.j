.class public max
.super java/lang/Object

.method public static max(IIIII)I
.limit stack 1024
.limit locals 1024

iload_0
istore 5

iload 5
iload_1
if_icmpge if_2_else

iload_1
istore 5

goto if_2_out
if_2_else:

if_2_out:
iload 5
iload_2
if_icmpge if_3_else

iload_2
istore 5

goto if_3_out
if_3_else:

if_3_out:
iload 5
iload_3
if_icmpge if_4_else

iload_3
istore 5

goto if_4_out
if_4_else:

if_4_out:
iload 5
iload 4
if_icmpge if_5_else

iload 4
istore 5

goto if_5_out
if_5_else:

if_5_out:
iload 5
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

iconst_1
iconst_2
iconst_3
iconst_4
iconst_3
invokestatic max/max(IIIII)I
istore_0

iload_0
invokestatic io/println(I)V

iconst_1
bipush 6
iconst_3
iconst_4
iconst_5
invokestatic max/max(IIIII)I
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
