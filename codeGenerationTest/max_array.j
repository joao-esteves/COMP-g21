.class public max_array
.super java/lang/Object

.method public static maxarray([I)I
.limit stack 10
.limit locals 10

aload_0
bipush 0
iaload
istore_1


iconst_1
istore_2

while_24_begin:
iload_2
aload_0
arraylength
if_icmpge while_24_out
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

goto while_24_begin
while_24_out:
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

while_25_begin:
iload_2
bipush 10
if_icmpge while_25_out

aload_0
iload_2
iload_2
istore_3
iconst_0
istore 4
while_26_begin:
iload 4
aload_0
arraylength
if_icmpge while_26_out
aload_0
iload 4
iload_3
iastore
iload 4
iconst_1
iadd
istore 4
goto while_26_begin
while_26_out:


iload_2
iconst_1
iadd
istore_2

goto while_25_begin
while_25_out:

iload_0
invokestatic max_array/maxarray([I)I
istore_1

return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
