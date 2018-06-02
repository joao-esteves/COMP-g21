.class public array1
.super java/lang/Object

.method public static print_array(I)[I
.limit stack 1024
.limit locals 1024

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
iastore


iload_3
iconst_1
iadd
istore_3

goto while_0_begin
while_0_out:

iconst_0
istore_3

while_1_begin:
iload_3
iload_0
if_icmpge while_1_out

aload_1
iload_3
iaload
istore_2

ldc "a: "
iload_2
invokestatic io/println(Ljava/lang/String;I)V

iload_3
iconst_1
iadd
istore_3

goto while_1_begin
while_1_out:
aload_1
areturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

iconst_3
newarray int
astore_0


bipush 10
invokestatic array1/print_array(I)[I
astore_0

return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
