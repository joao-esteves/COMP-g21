.class public programa3
.super java/lang/Object

.method public static f1([I)[I
.limit stack 10
.limit locals 10

iconst_0
istore_2


iload_0
newarray int
astore_1

while_17_begin:
iload_2
aload_0
arraylength
if_icmpge while_17_out

aload_1
iload_2
aload_0
iload_2
iaload
istore_3
iconst_0
istore 4
while_18_begin:
iload 4
aload_1
arraylength
if_icmpge while_18_out
aload_1
iload 4
iload_3
iastore
iload 4
iconst_1
iadd
istore 4
goto while_18_begin
while_18_out:


iload_2
iconst_1
iadd
istore_2

goto while_17_begin
while_17_out:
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
while_19_begin:
iload_3
aload_1
arraylength
if_icmpge while_19_out
aload_1
iload_3
iload_2
iastore
iload_3
iconst_1
iadd
istore_3
goto while_19_begin
while_19_out:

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
while_20_begin:
iload 5
aload_1
arraylength
if_icmpge while_20_out
aload_1
iload 5
iload 4
iastore
iload 5
iconst_1
iadd
istore 5
goto while_20_begin
while_20_out:


aload_1
bipush 99
iconst_2
istore 6
iconst_0
istore 7
while_21_begin:
iload 7
aload_1
arraylength
if_icmpge while_21_out
aload_1
iload 7
iload 6
iastore
iload 7
iconst_1
iadd
istore 7
goto while_21_begin
while_21_out:


iload_1
invokestatic programa3/f1([I)[I
istore 8
iconst_0
istore 9
while_22_begin:
iload 9
aload_0
arraylength
if_icmpge while_22_out
aload_0
iload 9
iload 8
iastore
iload 9
iconst_1
iadd
istore 9
goto while_22_begin
while_22_out:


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
invokestatic programa3/f2(I)[I
istore 10
iconst_0
istore 11
while_23_begin:
iload 11
aload_0
arraylength
if_icmpge while_23_out
aload_0
iload 11
iload 10
iastore
iload 11
iconst_1
iadd
istore 11
goto while_23_begin
while_23_out:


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
