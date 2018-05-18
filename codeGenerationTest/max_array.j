.class public max_array
.super java/lang/Object

.method public static maxarray(I)I
.limit stack 10
.limit locals 10

aload_0
bipush 0
iaload
istore_1


iconst_1
istore_2

while_0_begin:
iload_2
if_icmpge while_0_out
iload_1
aload_0
iload_2
iaload
if_icmpge if_0_else

aload_0
iload_2
iaload
istore_1

goto if_0_out
if_0_else:

if_0_out:

iload_2
iconst_1
iadd
istore_2

goto while_0_begin
while_0_out:
ldc "max: "
iload_1
invokestatic io/print(Ljava/lang/String;I)V
iload_1
ireturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

bipush 10
newarray int
astore_0


iconst_0
istore_2

while_1_begin:
iload_2
bipush 10
if_icmpge while_1_out

aload_0
iload_2
iload_2
iastore


iload_2
iconst_1
iadd
istore_2

goto while_1_begin
while_1_out:

iload_0
invokestatic max_array/maxarray(I)I
istore_1

return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
