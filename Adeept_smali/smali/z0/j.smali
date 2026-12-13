.class public abstract Lz0/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lz0/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lz0/i;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lz0/j;->a:Lz0/i;

    .line 7
    .line 8
    return-void
.end method

.method public static final a(Lz0/q;LB/j;Li0/b;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, Lz0/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lz0/o;

    .line 7
    .line 8
    iget v1, v0, Lz0/o;->g:I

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
    iput v1, v0, Lz0/o;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lz0/o;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Li0/b;-><init>(Lg0/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lz0/o;->f:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lh0/a;->b:Lh0/a;

    .line 28
    .line 29
    iget v2, v0, Lz0/o;->g:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lz0/o;->e:Lo0/a;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p2}, LE0/a;->x(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, LE0/a;->x(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p2, v0, Li0/b;->c:Lg0/i;

    .line 56
    .line 57
    invoke-static {p2}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget-object v2, Lx0/q;->c:Lx0/q;

    .line 61
    .line 62
    invoke-interface {p2, v2}, Lg0/i;->h(Lg0/h;)Lg0/g;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    if-ne p2, p0, :cond_4

    .line 67
    .line 68
    :try_start_1
    iput-object p1, v0, Lz0/o;->e:Lo0/a;

    .line 69
    .line 70
    iput v3, v0, Lz0/o;->g:I

    .line 71
    .line 72
    new-instance p2, Lx0/e;

    .line 73
    .line 74
    invoke-static {v0}, La/a;->m(Lg0/d;)Lg0/d;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-direct {p2, v0, v3}, Lx0/e;-><init>(Lg0/d;I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2}, Lx0/e;->q()V

    .line 82
    .line 83
    .line 84
    new-instance v0, Lb0/L;

    .line 85
    .line 86
    const/4 v2, 0x1

    .line 87
    invoke-direct {v0, v2, p2}, Lb0/L;-><init>(ILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    check-cast p0, Lz0/p;

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Lz0/p;->N(Lb0/L;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2}, Lx0/e;->p()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 99
    if-ne p0, v1, :cond_3

    .line 100
    .line 101
    return-object v1

    .line 102
    :cond_3
    :goto_1
    invoke-interface {p1}, Lo0/a;->a()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    sget-object p0, Le0/g;->a:Le0/g;

    .line 106
    .line 107
    return-object p0

    .line 108
    :goto_2
    invoke-interface {p1}, Lo0/a;->a()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    throw p0

    .line 112
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 113
    .line 114
    const-string p1, "awaitClose() can only be invoked from the producer context"

    .line 115
    .line 116
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw p0
.end method
