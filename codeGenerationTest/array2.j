.class public array2
.super java/lang/Object

.method public static sum_array([I)I
.limit stack 10
.limit locals 10

iconst_0
istore_1


iconst_0
istore_2

while_3_begin:
iload_1
aload_0
arraylength
if_icmpge while_3_out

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

goto while_3_begin
while_3_out:
iload_2
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

bipush 16
istore_3


iload_3
newarray int
astore_0


iconst_0
istore_1

while_4_begin:
iload_1
iload_3
if_icmpge while_4_out

aload_0
iload_1
iconst_1
istore 4
iconst_0
istore 5
while_5_begin:
iload 5
aload_0
arraylength
if_icmpge while_5_out
aload_0
iload 5
iload 4
iastore
iload 5
iconst_1
iadd
istore 5
goto while_5_begin
while_5_out:


iload_1
iconst_1
iadd
istore_1

goto while_4_begin
while_4_out:

iload_0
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
