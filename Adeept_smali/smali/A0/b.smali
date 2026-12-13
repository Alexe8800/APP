.class public final LA0/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA0/c;


# instance fields
.field public final b:Lg0/i;

.field public final c:I

.field public final d:I

.field public final e:LB/k;

.field public final f:LB/k;


# direct methods
.method public constructor <init>(LB/k;Lg0/i;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LA0/b;->b:Lg0/i;

    .line 5
    .line 6
    iput p3, p0, LA0/b;->c:I

    .line 7
    .line 8
    iput p4, p0, LA0/b;->d:I

    .line 9
    .line 10
    iput-object p1, p0, LA0/b;->e:LB/k;

    .line 11
    .line 12
    iput-object p1, p0, LA0/b;->f:LB/k;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a(LA0/d;Lg0/d;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, LB0/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p0, v1}, LB0/c;-><init>(LA0/d;LA0/b;Lg0/d;)V

    .line 5
    .line 6
    .line 7
    new-instance p1, LC0/u;

    .line 8
    .line 9
    move-object v2, p2

    .line 10
    check-cast v2, Li0/b;

    .line 11
    .line 12
    iget-object v2, v2, Li0/b;->c:Lg0/i;

    .line 13
    .line 14
    invoke-static {v2}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    check-cast p2, Li0/f;

    .line 18
    .line 19
    invoke-direct {p1, v2, p2}, LC0/u;-><init>(Lg0/i;Li0/f;)V

    .line 20
    .line 21
    .line 22
    const/4 p2, 0x2

    .line 23
    :try_start_0
    invoke-static {p2, v0}, Lp0/n;->a(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p1, p1}, LB0/c;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p2

    .line 32
    new-instance v0, Lx0/k;

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-direct {v0, p2, v2}, Lx0/k;-><init>(Ljava/lang/Throwable;Z)V

    .line 36
    .line 37
    .line 38
    move-object p2, v0

    .line 39
    :goto_0
    sget-object v0, Lh0/a;->b:Lh0/a;

    .line 40
    .line 41
    if-ne p2, v0, :cond_0

    .line 42
    .line 43
    :goto_1
    move-object p1, v0

    .line 44
    goto :goto_2

    .line 45
    :cond_0
    invoke-virtual {p1, p2}, Lx0/T;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    sget-object p2, Lx0/t;->d:LC0/x;

    .line 50
    .line 51
    if-ne p1, p2, :cond_1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    instance-of p2, p1, Lx0/k;

    .line 55
    .line 56
    if-nez p2, :cond_6

    .line 57
    .line 58
    instance-of p2, p1, Lx0/I;

    .line 59
    .line 60
    if-eqz p2, :cond_2

    .line 61
    .line 62
    move-object v1, p1

    .line 63
    check-cast v1, Lx0/I;

    .line 64
    .line 65
    :cond_2
    if-eqz v1, :cond_4

    .line 66
    .line 67
    iget-object p2, v1, Lx0/I;->a:Lx0/H;

    .line 68
    .line 69
    if-nez p2, :cond_3

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_3
    move-object p1, p2

    .line 73
    :cond_4
    :goto_2
    if-ne p1, v0, :cond_5

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_5
    sget-object p1, Le0/g;->a:Le0/g;

    .line 77
    .line 78
    :goto_3
    return-object p1

    .line 79
    :cond_6
    check-cast p1, Lx0/k;

    .line 80
    .line 81
    iget-object p1, p1, Lx0/k;->a:Ljava/lang/Throwable;

    .line 82
    .line 83
    throw p1
.end method

.method public final b(Lz0/q;Lg0/d;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p2, LA0/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LA0/a;

    .line 7
    .line 8
    iget v1, v0, LA0/a;->h:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LA0/a;->h:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LA0/a;

    .line 21
    .line 22
    check-cast p2, Li0/b;

    .line 23
    .line 24
    invoke-direct {v0, p0, p2}, LA0/a;-><init>(LA0/b;Li0/b;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p2, v0, LA0/a;->f:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v1, Lh0/a;->b:Lh0/a;

    .line 30
    .line 31
    iget v2, v0, LA0/a;->h:I

    .line 32
    .line 33
    sget-object v3, Le0/g;->a:Le0/g;

    .line 34
    .line 35
    const/4 v4, 0x1

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, LA0/a;->e:Lz0/q;

    .line 41
    .line 42
    invoke-static {p2}, LE0/a;->x(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1

    .line 54
    :cond_2
    invoke-static {p2}, LE0/a;->x(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iput-object p1, v0, LA0/a;->e:Lz0/q;

    .line 58
    .line 59
    iput v4, v0, LA0/a;->h:I

    .line 60
    .line 61
    iget-object p2, p0, LA0/b;->e:LB/k;

    .line 62
    .line 63
    invoke-virtual {p2, p1, v0}, LB/k;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    if-ne p2, v1, :cond_3

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    move-object p2, v3

    .line 71
    :goto_1
    if-ne p2, v1, :cond_4

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_4
    :goto_2
    check-cast p1, Lz0/p;

    .line 75
    .line 76
    iget-object p1, p1, Lz0/p;->e:Lz0/c;

    .line 77
    .line 78
    invoke-virtual {p1}, Lz0/c;->p()Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_5

    .line 83
    .line 84
    return-object v3

    .line 85
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 86
    .line 87
    const-string p2, "\'awaitClose { yourCallbackOrListener.cancel() }\' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."

    .line 88
    .line 89
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p1
.end method

.method public final c()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sget-object v1, Lg0/j;->b:Lg0/j;

    .line 8
    .line 9
    iget-object v2, p0, LA0/b;->b:Lg0/i;

    .line 10
    .line 11
    if-eq v2, v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v3, "context="

    .line 16
    .line 17
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    const/4 v1, -0x3

    .line 31
    iget v2, p0, LA0/b;->c:I

    .line 32
    .line 33
    if-eq v2, v1, :cond_1

    .line 34
    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v3, "capacity="

    .line 38
    .line 39
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    :cond_1
    const/4 v1, 0x1

    .line 53
    iget v2, p0, LA0/b;->d:I

    .line 54
    .line 55
    if-eq v2, v1, :cond_5

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    if-eq v2, v1, :cond_4

    .line 59
    .line 60
    const/4 v1, 0x2

    .line 61
    if-eq v2, v1, :cond_3

    .line 62
    .line 63
    const/4 v1, 0x3

    .line 64
    if-eq v2, v1, :cond_2

    .line 65
    .line 66
    const-string v1, "null"

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    const-string v1, "DROP_LATEST"

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    const-string v1, "DROP_OLDEST"

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_4
    const-string v1, "SUSPEND"

    .line 76
    .line 77
    :goto_0
    const-string v2, "onBufferOverflow="

    .line 78
    .line 79
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    :cond_5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const/16 v2, 0x5b

    .line 103
    .line 104
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const/16 v2, 0x3e

    .line 108
    .line 109
    const/4 v3, 0x0

    .line 110
    invoke-static {v0, v3, v3, v3, v2}, Lf0/e;->D(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Lf0/a;I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const/16 v0, 0x5d

    .line 118
    .line 119
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "block["

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LA0/b;->e:LB/k;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "] -> "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, LA0/b;->c()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method
