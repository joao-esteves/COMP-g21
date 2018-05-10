.class public library1
.super java/lang/Object

.method public static max(II)I
.limit stack 10
.limit locals 10
iload_0
iload_1
if_icmple if_10_else

iload_0
istore_2

goto if_10_out
if_10_else:


iload_1
istore_2

if_10_out:
iload_2
ireturn
.end method
.method public static min(II)I
.limit stack 10
.limit locals 10
iload_0
iload_1
if_icmple if_11_else

iload_1
istore_2

goto if_11_out
if_11_else:


iload_0
istore_2

if_11_out:
iload_2
ireturn
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
