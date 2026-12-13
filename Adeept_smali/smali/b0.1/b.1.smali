.class public Lb0/b;
.super LU/o;
.source "SourceFile"


# virtual methods
.method public f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;
    .locals 5

    .line 1
    const-string v0, "buffer"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/16 v0, -0x7f

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne p1, v0, :cond_2

    .line 11
    .line 12
    invoke-virtual {p0, p2}, LU/o;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljava/lang/Long;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 21
    .line 22
    .line 23
    move-result-wide p1

    .line 24
    long-to-int p2, p1

    .line 25
    sget-object p1, Lb0/r;->c:LH/a;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lb0/r;->values()[Lb0/r;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    array-length v0, p1

    .line 35
    :goto_0
    if-ge v1, v0, :cond_1

    .line 36
    .line 37
    aget-object v3, p1, v1

    .line 38
    .line 39
    iget v4, v3, Lb0/r;->b:I

    .line 40
    .line 41
    if-ne v4, p2, :cond_0

    .line 42
    .line 43
    move-object v2, v3

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    :goto_1
    return-object v2

    .line 49
    :cond_2
    const/16 v0, -0x7e

    .line 50
    .line 51
    if-ne p1, v0, :cond_5

    .line 52
    .line 53
    invoke-virtual {p0, p2}, LU/o;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Ljava/lang/Long;

    .line 58
    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 62
    .line 63
    .line 64
    move-result-wide p1

    .line 65
    long-to-int p2, p1

    .line 66
    sget-object p1, Lb0/j;->c:LH/a;

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    invoke-static {}, Lb0/j;->values()[Lb0/j;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    array-length v0, p1

    .line 76
    :goto_2
    if-ge v1, v0, :cond_4

    .line 77
    .line 78
    aget-object v3, p1, v1

    .line 79
    .line 80
    iget v4, v3, Lb0/j;->b:I

    .line 81
    .line 82
    if-ne v4, p2, :cond_3

    .line 83
    .line 84
    move-object v2, v3

    .line 85
    goto :goto_3

    .line 86
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    :goto_3
    return-object v2

    .line 90
    :cond_5
    invoke-super {p0, p1, p2}, LU/o;->f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1
.end method

.method public k(LU/n;Ljava/lang/Object;)V
    .locals 1

    .line 1
    instance-of v0, p2, Lb0/r;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x81

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 8
    .line 9
    .line 10
    check-cast p2, Lb0/r;

    .line 11
    .line 12
    iget p2, p2, Lb0/r;->b:I

    .line 13
    .line 14
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p1, p2}, Lb0/b;->k(LU/n;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    instance-of v0, p2, Lb0/j;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const/16 v0, 0x82

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 29
    .line 30
    .line 31
    check-cast p2, Lb0/j;

    .line 32
    .line 33
    iget p2, p2, Lb0/j;->b:I

    .line 34
    .line 35
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p0, p1, p2}, Lb0/b;->k(LU/n;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-super {p0, p1, p2}, LU/o;->k(LU/n;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void
.end method
