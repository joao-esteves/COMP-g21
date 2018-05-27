.class public max_array
.super java/lang/Object

.method public static maxarray([I)I
.limit stack 1024
.limit locals 1024

aload_0
bipush 0
iaload
istore_1


iconst_1
istore_2

while_12_begin:
iload_2
aload_0
arraylength
if_icmpge while_12_out
iload_1
aload_0
iload_2
iaload
if_icmpge if_1_else

aload_0
iload_2
iaload
istore_1

goto if_1_out
if_1_else:

if_1_out:

iload_2
iconst_1
iadd
istore_2

goto while_12_begin
while_12_out:
ldc "max: "
iload_1
invokestatic io/print(Ljava/lang/String;I)V
iload_1
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 1024
.limit locals 1024

bipush 10
newarray int
astore_0


iconst_0
istore_2

while_13_begin:
iload_2
bipush 10
if_icmpge while_13_out

aload_0
iload_2
iload_2
iastore


iload_2
iconst_1
iadd
istore_2

goto while_13_begin
while_13_out:

aload_0
invokestatic max_array/maxarray([I)I
istore_1

return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
