.class public array2
.super java/lang/Object

.method public static sum_array([I)I
.limit stack 1024
.limit locals 1024

iconst_0
istore_1


iconst_0
istore_2

while_2_begin:
iload_1
aload_0
arraylength
if_icmpge while_2_out

iload_2
aload_0
iload_1
iaload
iadd
istore_2


iload_1
iconst_1
iadd
istore_1

goto while_2_begin
while_2_out:
iload_2
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

bipush 16
istore_3


iload_3
newarray int
astore_0


iconst_0
istore_1

while_3_begin:
iload_1
iload_3
if_icmpge while_3_out

aload_0
iload_1
iconst_1
iastore


iload_1
iconst_1
iadd
istore_1

goto while_3_begin
while_3_out:

aload_0
invokestatic array2/sum_array([I)I
istore_2

ldc "sum of array elements = "
iload_2
invokestatic io/println(Ljava/lang/String;I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
