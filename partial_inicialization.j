.class public partial_inicialization
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10
iload_1
iconst_0
if_icmple if_0_else

bipush 10
istore_0

goto if_0_out
if_0_else:

if_0_out:
iload_0
invokestatic io/println(I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
