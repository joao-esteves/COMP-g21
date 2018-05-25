.class public programa2
.super java/lang/Object

.method public static f1([I)[I
.limit stack 10
.limit locals 10

iconst_0
istore_2


aload_0
arraylength
istore_3


iload_3
newarray int
astore_1

while_10_begin:
iload_2
aload_0
arraylength
if_icmpge while_10_out

aload_1
iload_2
aload_0
iload_2
iaload
istore 4
iconst_0
istore 5
while_11_begin:
iload 5
aload_1
arraylength
if_icmpge while_11_out
aload_1
iload 5
iload 4
iastore
iload 5
iconst_1
iadd
istore 5
goto while_11_begin
while_11_out:


iload_2
iconst_1
iadd
istore_2

goto while_10_begin
while_10_out:
aload_1
areturn
.end method
.method public static f2(I)[I
.limit stack 10
.limit locals 10

iload_0
newarray int
astore_1


iconst_1
istore_2
iconst_0
istore_3
while_12_begin:
iload_3
aload_1
arraylength
if_icmpge while_12_out
aload_1
iload_3
iload_2
iastore
iload_3
iconst_1
iadd
istore_3
goto while_12_begin
while_12_out:

aload_1
areturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10

bipush 100
newarray int
astore_1


aload_1
bipush 0
iconst_1
istore 4
iconst_0
istore 5
while_13_begin:
iload 5
aload_1
arraylength
if_icmpge while_13_out
aload_1
iload 5
iload 4
iastore
iload 5
iconst_1
iadd
istore 5
goto while_13_begin
while_13_out:


aload_1
bipush 99
iconst_2
istore 6
iconst_0
istore 7
while_14_begin:
iload 7
aload_1
arraylength
if_icmpge while_14_out
aload_1
iload 7
iload 6
iastore
iload 7
iconst_1
iadd
istore 7
goto while_14_begin
while_14_out:


iload_1
invokestatic programa2/f1([I)[I
istore 8
iconst_0
istore 9
while_15_begin:
iload 9
aload_0
arraylength
if_icmpge while_15_out
aload_0
iload 9
iload 8
iastore
iload 9
iconst_1
iadd
istore 9
goto while_15_begin
while_15_out:


aload_0
bipush 0
iaload
istore_3


aload_0
bipush 99
iaload
istore_2

ldc "first: "
iload_3
invokestatic io/println(Ljava/lang/String;I)V
ldc "last: "
iload_2
invokestatic io/println(Ljava/lang/String;I)V

bipush 100
invokestatic programa2/f2(I)[I
istore 10
iconst_0
istore 11
while_16_begin:
iload 11
aload_0
arraylength
if_icmpge while_16_out
aload_0
iload 11
iload 10
iastore
iload 11
iconst_1
iadd
istore 11
goto while_16_begin
while_16_out:


aload_0
bipush 0
iaload
istore_3


aload_0
bipush 99
iaload
istore_2

ldc "first: "
iload_3
invokestatic io/println(Ljava/lang/String;I)V
ldc "last: "
iload_2
invokestatic io/println(Ljava/lang/String;I)V
return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
