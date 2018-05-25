.class public array1
.super java/lang/Object

.method public static print_array(I)V
.limit stack 10
.limit locals 10

iload_0
newarray int
astore_1


iconst_0
istore_3

while_0_begin:
iload_3
iload_0
if_icmpge while_0_out

aload_1
iload_3
iload_3
istore 4
iconst_0
istore 5
while_1_begin:
iload 5
aload_1
arraylength
if_icmpge while_1_out
aload_1
iload 5
iload 4
iastore
iload 5
iconst_1
iadd
istore 5
goto while_1_begin
while_1_out:


iload_3
iconst_1
iadd
istore_3

goto while_0_begin
while_0_out:

iconst_0
istore_3

while_2_begin:
iload_3
iload_0
if_icmpge while_2_out

aload_1
iload_3
iaload
istore_2

ldc "a: "
iload_2
invokestatic io/print(Ljava/lang/String;I)V

iload_3
iconst_1
iadd
istore_3

goto while_2_begin
while_2_out:
return
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10
bipush 10
invokestatic array1/print_array(I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
