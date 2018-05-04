.class public cond2
.super java/lang/Object

.field static a I = 1
.method public static main([Ljava/lang/String;)V
.limit stack 10
.limit locals 10
getstatic cond2/a I
iconst_1
if_icmpne if_0_else

iconst_2
putstatic cond2/a I

getstatic cond2/a I
iconst_2
if_icmpne if_1_else
getstatic cond2/a I
getstatic cond2/a I
if_icmpne if_2_else
ldc "Success reached innermost if"
invokestatic io/println(Ljava/lang/String;)V
goto if_2_out
if_2_else:

if_2_out:
goto if_1_out
if_1_else:

if_1_out:
goto if_0_out
if_0_else:

if_0_out:
ldc "Exited ifs"
invokestatic io/println(Ljava/lang/String;)V
return
.end method
