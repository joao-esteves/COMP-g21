.class public call_sum1
.super java/lang/Object

.method public static arrret()[I
.limit stack 10
.limit locals 20

iconst_5
newarray int
astore_0

aload_0
areturn
.end method
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 20

iconst_2
newarray int
astore_2


invokestatic call_sum1/arrret()[I
iconst_1
iadd
istore_3
iconst_0
istore 4
while_0_begin:
iload 4
aload_0
arraylength
if_icmpge while_0_out
aload_0
iload 4
iload_3
iastore
iload 4
iconst_1
iadd
istore 4
goto while_0_begin
while_0_out:


invokestatic call_sum1/arrret()[I
invokestatic call_sum1/arrret()[I
iadd
istore 5
iconst_0
istore 6
while_1_begin:
iload 6
aload_1
arraylength
if_icmpge while_1_out
aload_1
iload 6
iload 5
iastore
iload 6
iconst_1
iadd
istore 6
goto while_1_begin
while_1_out:

return
.end method
.method public static <clinit>()V
.limit stack 10
.limit locals 10
return
.end method
