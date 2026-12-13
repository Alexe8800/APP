.class public final LB0/c;
.super Li0/f;
.source "SourceFile"

# interfaces
.implements Lo0/p;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LA0/d;

.field public final synthetic i:LA0/b;


# direct methods
.method public constructor <init>(LA0/d;LA0/b;Lg0/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB0/c;->h:LA0/d;

    .line 2
    .line 3
    iput-object p2, p0, LB0/c;->i:LA0/b;

    .line 4
    .line 5
    invoke-direct {p0, p3}, Li0/f;-><init>(Lg0/d;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lg0/d;)Lg0/d;
    .locals 3

    .line 1
    new-instance v0, LB0/c;

    .line 2
    .line 3
    iget-object v1, p0, LB0/c;->h:LA0/d;

    .line 4
    .line 5
    iget-object v2, p0, LB0/c;->i:LA0/b;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, LB0/c;-><init>(LA0/d;LA0/b;Lg0/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LB0/c;->g:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lx0/r;

    .line 2
    .line 3
    check-cast p2, Lg0/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LB0/c;->b(Ljava/lang/Object;Lg0/d;)Lg0/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LB0/c;

    .line 10
    .line 11
    sget-object p2, Le0/g;->a:Le0/g;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LB0/c;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final e(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lh0/a;->b:Lh0/a;

    .line 2
    .line 3
    iget v1, p0, LB0/c;->f:I

    .line 4
    .line 5
    sget-object v2, Le0/g;->a:Le0/g;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, LE0/a;->x(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto/16 :goto_3

    .line 16
    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1

    .line 25
    :cond_1
    invoke-static {p1}, LE0/a;->x(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LB0/c;->g:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p1, Lx0/r;

    .line 31
    .line 32
    iget-object v1, p0, LB0/c;->i:LA0/b;

    .line 33
    .line 34
    iget v4, v1, LA0/b;->c:I

    .line 35
    .line 36
    const/4 v5, -0x3

    .line 37
    const/4 v6, -0x2

    .line 38
    if-ne v4, v5, :cond_2

    .line 39
    .line 40
    const/4 v4, -0x2

    .line 41
    :cond_2
    new-instance v5, LB0/d;

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    invoke-direct {v5, v1, v7}, LB0/d;-><init>(LA0/b;Lg0/d;)V

    .line 45
    .line 46
    .line 47
    iget v8, v1, LA0/b;->d:I

    .line 48
    .line 49
    if-eq v4, v6, :cond_9

    .line 50
    .line 51
    const/4 v6, -0x1

    .line 52
    if-eq v4, v6, :cond_7

    .line 53
    .line 54
    if-eqz v4, :cond_5

    .line 55
    .line 56
    const v6, 0x7fffffff

    .line 57
    .line 58
    .line 59
    if-eq v4, v6, :cond_4

    .line 60
    .line 61
    if-ne v8, v3, :cond_3

    .line 62
    .line 63
    new-instance v6, Lz0/c;

    .line 64
    .line 65
    invoke-direct {v6, v4, v7}, Lz0/c;-><init>(ILo0/l;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    new-instance v6, Lz0/n;

    .line 70
    .line 71
    invoke-direct {v6, v4, v8, v7}, Lz0/n;-><init>(IILo0/l;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_4
    new-instance v4, Lz0/c;

    .line 76
    .line 77
    invoke-direct {v4, v6, v7}, Lz0/c;-><init>(ILo0/l;)V

    .line 78
    .line 79
    .line 80
    :goto_0
    move-object v6, v4

    .line 81
    goto :goto_1

    .line 82
    :cond_5
    if-ne v8, v3, :cond_6

    .line 83
    .line 84
    new-instance v4, Lz0/c;

    .line 85
    .line 86
    const/4 v6, 0x0

    .line 87
    invoke-direct {v4, v6, v7}, Lz0/c;-><init>(ILo0/l;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_6
    new-instance v4, Lz0/n;

    .line 92
    .line 93
    invoke-direct {v4, v3, v8, v7}, Lz0/n;-><init>(IILo0/l;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_7
    if-ne v8, v3, :cond_8

    .line 98
    .line 99
    new-instance v6, Lz0/n;

    .line 100
    .line 101
    const/4 v4, 0x2

    .line 102
    invoke-direct {v6, v3, v4, v7}, Lz0/n;-><init>(IILo0/l;)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 107
    .line 108
    const-string v0, "CONFLATED capacity cannot be used with non-default onBufferOverflow"

    .line 109
    .line 110
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw p1

    .line 114
    :cond_9
    if-ne v8, v3, :cond_a

    .line 115
    .line 116
    new-instance v4, Lz0/c;

    .line 117
    .line 118
    sget-object v6, Lz0/g;->a:Lz0/f;

    .line 119
    .line 120
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    sget v6, Lz0/f;->b:I

    .line 124
    .line 125
    invoke-direct {v4, v6, v7}, Lz0/c;-><init>(ILo0/l;)V

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_a
    new-instance v4, Lz0/n;

    .line 130
    .line 131
    invoke-direct {v4, v3, v8, v7}, Lz0/n;-><init>(IILo0/l;)V

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :goto_1
    iget-object v1, v1, LA0/b;->b:Lg0/i;

    .line 136
    .line 137
    invoke-static {p1, v1}, Lx0/t;->f(Lx0/r;Lg0/i;)Lg0/i;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    new-instance v1, Lz0/p;

    .line 142
    .line 143
    invoke-direct {v1, p1, v6}, Lz0/p;-><init>(Lg0/i;Lz0/c;)V

    .line 144
    .line 145
    .line 146
    const/4 p1, 0x3

    .line 147
    invoke-virtual {v1, p1, v1, v5}, Lx0/a;->M(ILx0/a;Lo0/p;)V

    .line 148
    .line 149
    .line 150
    iput v3, p0, LB0/c;->f:I

    .line 151
    .line 152
    iget-object p1, p0, LB0/c;->h:LA0/d;

    .line 153
    .line 154
    invoke-static {p1, v1, v3, p0}, LA0/h;->a(LA0/d;Lz0/p;ZLi0/b;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    if-ne p1, v0, :cond_b

    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_b
    move-object p1, v2

    .line 162
    :goto_2
    if-ne p1, v0, :cond_c

    .line 163
    .line 164
    return-object v0

    .line 165
    :cond_c
    :goto_3
    return-object v2
.end method
