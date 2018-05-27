.class public arrayfill1
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

iconst_3
newarray int
astore_0


iconst_1
istore_2
iconst_0
istore_3
while_4_begin:
iload_3
aload_0
arraylength
if_icmpge while_4_out
aload_0
iload_3
iload_2
iastore
iload_3
iconst_1
iadd
istore_3
goto while_4_begin
while_4_out:


aload_0
bipush 1
iaload
istore_1

iload_1
invokestatic io/println(I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
