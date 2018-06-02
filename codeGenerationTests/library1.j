.class public library1
.super java/lang/Object

.method public static max(II)I
.limit stack 1024
.limit locals 1024
iload_0
iload_1
if_icmple if_17_else

iload_0
istore_2

goto if_17_out
if_17_else:


iload_1
istore_2

if_17_out:
iload_2
ireturn
.end method
.method public static min(II)I
.limit stack 1024
.limit locals 1024
iload_0
iload_1
if_icmple if_18_else

iload_1
istore_2

goto if_18_out
if_18_else:


iload_0
istore_2

if_18_out:
iload_2
ireturn
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
