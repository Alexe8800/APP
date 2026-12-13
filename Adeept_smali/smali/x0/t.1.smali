.class public abstract Lx0/t;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LC0/x;

.field public static final b:LC0/x;

.field public static final c:LC0/x;

.field public static final d:LC0/x;

.field public static final e:LC0/x;

.field public static final f:LC0/x;

.field public static final g:LC0/x;

.field public static final h:Lx0/A;

.field public static final i:Lx0/A;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LC0/x;

    .line 2
    .line 3
    const-string v1, "RESUME_TOKEN"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lx0/t;->a:LC0/x;

    .line 10
    .line 11
    new-instance v0, LC0/x;

    .line 12
    .line 13
    const-string v1, "CLOSED_EMPTY"

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lx0/t;->b:LC0/x;

    .line 20
    .line 21
    new-instance v0, LC0/x;

    .line 22
    .line 23
    const-string v1, "COMPLETING_ALREADY"

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lx0/t;->c:LC0/x;

    .line 30
    .line 31
    new-instance v0, LC0/x;

    .line 32
    .line 33
    const-string v1, "COMPLETING_WAITING_CHILDREN"

    .line 34
    .line 35
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lx0/t;->d:LC0/x;

    .line 39
    .line 40
    new-instance v0, LC0/x;

    .line 41
    .line 42
    const-string v1, "COMPLETING_RETRY"

    .line 43
    .line 44
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lx0/t;->e:LC0/x;

    .line 48
    .line 49
    new-instance v0, LC0/x;

    .line 50
    .line 51
    const-string v1, "TOO_LATE_TO_CANCEL"

    .line 52
    .line 53
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    sput-object v0, Lx0/t;->f:LC0/x;

    .line 57
    .line 58
    new-instance v0, LC0/x;

    .line 59
    .line 60
    const-string v1, "SEALED"

    .line 61
    .line 62
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    sput-object v0, Lx0/t;->g:LC0/x;

    .line 66
    .line 67
    new-instance v0, Lx0/A;

    .line 68
    .line 69
    const/4 v1, 0x0

    .line 70
    invoke-direct {v0, v1}, Lx0/A;-><init>(Z)V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lx0/t;->h:Lx0/A;

    .line 74
    .line 75
    new-instance v0, Lx0/A;

    .line 76
    .line 77
    const/4 v1, 0x1

    .line 78
    invoke-direct {v0, v1}, Lx0/A;-><init>(Z)V

    .line 79
    .line 80
    .line 81
    sput-object v0, Lx0/t;->i:Lx0/A;

    .line 82
    .line 83
    return-void
.end method

.method public static final a(Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static final b(Lg0/d;)Lx0/e;
    .locals 6

    .line 1
    instance-of v0, p0, LC0/h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lx0/e;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, p0, v1}, Lx0/e;-><init>(Lg0/d;I)V

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    move-object v0, p0

    .line 13
    check-cast v0, LC0/h;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    :cond_1
    :goto_0
    sget-object v1, LC0/h;->i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sget-object v3, LC0/a;->d:LC0/x;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    invoke-virtual {v1, v0, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    move-object v2, v4

    .line 33
    goto :goto_1

    .line 34
    :cond_2
    instance-of v5, v2, Lx0/e;

    .line 35
    .line 36
    if-eqz v5, :cond_8

    .line 37
    .line 38
    :cond_3
    invoke-virtual {v1, v0, v2, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_7

    .line 43
    .line 44
    check-cast v2, Lx0/e;

    .line 45
    .line 46
    :goto_1
    if-eqz v2, :cond_6

    .line 47
    .line 48
    sget-object v0, Lx0/e;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 49
    .line 50
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    instance-of v3, v1, Lx0/j;

    .line 55
    .line 56
    if-eqz v3, :cond_4

    .line 57
    .line 58
    check-cast v1, Lx0/j;

    .line 59
    .line 60
    iget-object v1, v1, Lx0/j;->c:Ljava/lang/Object;

    .line 61
    .line 62
    if-eqz v1, :cond_4

    .line 63
    .line 64
    invoke-virtual {v2}, Lx0/e;->n()V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_4
    sget-object v1, Lx0/e;->g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 69
    .line 70
    const v3, 0x1fffffff

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 74
    .line 75
    .line 76
    sget-object v1, Lx0/b;->a:Lx0/b;

    .line 77
    .line 78
    invoke-virtual {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    move-object v4, v2

    .line 82
    :goto_2
    if-nez v4, :cond_5

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_5
    return-object v4

    .line 86
    :cond_6
    :goto_3
    new-instance v0, Lx0/e;

    .line 87
    .line 88
    const/4 v1, 0x2

    .line 89
    invoke-direct {v0, p0, v1}, Lx0/e;-><init>(Lg0/d;I)V

    .line 90
    .line 91
    .line 92
    return-object v0

    .line 93
    :cond_7
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    if-eq v5, v2, :cond_3

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_8
    if-eq v2, v3, :cond_1

    .line 101
    .line 102
    instance-of v1, v2, Ljava/lang/Throwable;

    .line 103
    .line 104
    if-eqz v1, :cond_9

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 108
    .line 109
    new-instance v0, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    const-string v1, "Inconsistent state "

    .line 112
    .line 113
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw p0
.end method

.method public static final c(Lg0/i;Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lx0/q;->b:Lx0/q;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lg0/i;->h(Lg0/h;)Lg0/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ly0/b;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, p0, p1}, Ly0/b;->c(Lg0/i;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {p0, p1}, LC0/a;->d(Lg0/i;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    if-ne p1, v0, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 24
    .line 25
    const-string v2, "Exception while trying to handle coroutine exception"

    .line 26
    .line 27
    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v1, p1}, La/a;->c(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    move-object p1, v1

    .line 34
    :goto_0
    invoke-static {p0, p1}, LC0/a;->d(Lg0/i;Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public static d(Lx0/K;ZLx0/O;I)Lx0/z;
    .locals 7

    .line 1
    and-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    :cond_1
    check-cast p0, Lx0/T;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    if-eqz p1, :cond_3

    .line 19
    .line 20
    instance-of v0, p2, Lx0/M;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    move-object v0, p2

    .line 25
    check-cast v0, Lx0/M;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    move-object v0, p3

    .line 29
    :goto_0
    if-nez v0, :cond_4

    .line 30
    .line 31
    new-instance v0, Lx0/J;

    .line 32
    .line 33
    invoke-direct {v0, p2}, Lx0/J;-><init>(Lo0/l;)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_3
    move-object v0, p2

    .line 38
    :cond_4
    :goto_1
    iput-object p0, v0, Lx0/O;->e:Lx0/T;

    .line 39
    .line 40
    :cond_5
    :goto_2
    invoke-virtual {p0}, Lx0/T;->y()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    instance-of v3, v2, Lx0/A;

    .line 45
    .line 46
    if-eqz v3, :cond_c

    .line 47
    .line 48
    move-object v3, v2

    .line 49
    check-cast v3, Lx0/A;

    .line 50
    .line 51
    iget-boolean v4, v3, Lx0/A;->b:Z

    .line 52
    .line 53
    if-eqz v4, :cond_8

    .line 54
    .line 55
    sget-object v4, Lx0/T;->b:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 56
    .line 57
    :cond_6
    invoke-virtual {v4, p0, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_7

    .line 62
    .line 63
    goto/16 :goto_8

    .line 64
    .line 65
    :cond_7
    invoke-virtual {v4, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    if-eq v3, v2, :cond_6

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_8
    new-instance v2, Lx0/U;

    .line 73
    .line 74
    invoke-direct {v2}, LC0/l;-><init>()V

    .line 75
    .line 76
    .line 77
    iget-boolean v4, v3, Lx0/A;->b:Z

    .line 78
    .line 79
    if-eqz v4, :cond_9

    .line 80
    .line 81
    move-object v4, v2

    .line 82
    goto :goto_3

    .line 83
    :cond_9
    new-instance v4, Lx0/G;

    .line 84
    .line 85
    invoke-direct {v4, v2}, Lx0/G;-><init>(Lx0/U;)V

    .line 86
    .line 87
    .line 88
    :cond_a
    :goto_3
    sget-object v2, Lx0/T;->b:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 89
    .line 90
    invoke-virtual {v2, p0, v3, v4}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    if-eqz v5, :cond_b

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_b
    invoke-virtual {v2, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    if-eq v2, v3, :cond_a

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_c
    instance-of v3, v2, Lx0/H;

    .line 105
    .line 106
    if-eqz v3, :cond_15

    .line 107
    .line 108
    move-object v3, v2

    .line 109
    check-cast v3, Lx0/H;

    .line 110
    .line 111
    invoke-interface {v3}, Lx0/H;->c()Lx0/U;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    if-nez v3, :cond_d

    .line 116
    .line 117
    const-string v3, "null cannot be cast to non-null type kotlinx.coroutines.JobNode"

    .line 118
    .line 119
    invoke-static {v2, v3}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    check-cast v2, Lx0/O;

    .line 123
    .line 124
    invoke-virtual {p0, v2}, Lx0/T;->H(Lx0/O;)V

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_d
    sget-object v4, Lx0/V;->b:Lx0/V;

    .line 129
    .line 130
    if-eqz p1, :cond_12

    .line 131
    .line 132
    instance-of v5, v2, Lx0/Q;

    .line 133
    .line 134
    if-eqz v5, :cond_12

    .line 135
    .line 136
    monitor-enter v2

    .line 137
    :try_start_0
    move-object v5, v2

    .line 138
    check-cast v5, Lx0/Q;

    .line 139
    .line 140
    invoke-virtual {v5}, Lx0/Q;->d()Ljava/lang/Throwable;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    if-eqz v5, :cond_e

    .line 145
    .line 146
    instance-of v6, p2, Lx0/i;

    .line 147
    .line 148
    if-eqz v6, :cond_11

    .line 149
    .line 150
    move-object v6, v2

    .line 151
    check-cast v6, Lx0/Q;

    .line 152
    .line 153
    invoke-virtual {v6}, Lx0/Q;->f()Z

    .line 154
    .line 155
    .line 156
    move-result v6

    .line 157
    if-nez v6, :cond_11

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :catchall_0
    move-exception p0

    .line 161
    goto :goto_5

    .line 162
    :cond_e
    :goto_4
    move-object v4, v2

    .line 163
    check-cast v4, Lx0/H;

    .line 164
    .line 165
    invoke-virtual {p0, v4, v3, v0}, Lx0/T;->l(Lx0/H;Lx0/U;Lx0/O;)Z

    .line 166
    .line 167
    .line 168
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 169
    if-nez v4, :cond_f

    .line 170
    .line 171
    monitor-exit v2

    .line 172
    goto/16 :goto_2

    .line 173
    .line 174
    :cond_f
    if-nez v5, :cond_10

    .line 175
    .line 176
    monitor-exit v2

    .line 177
    goto :goto_8

    .line 178
    :cond_10
    move-object v4, v0

    .line 179
    :cond_11
    monitor-exit v2

    .line 180
    goto :goto_6

    .line 181
    :goto_5
    monitor-exit v2

    .line 182
    throw p0

    .line 183
    :cond_12
    move-object v5, p3

    .line 184
    :goto_6
    if-eqz v5, :cond_14

    .line 185
    .line 186
    if-eqz v1, :cond_13

    .line 187
    .line 188
    invoke-interface {p2, v5}, Lo0/l;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    :cond_13
    move-object v0, v4

    .line 192
    goto :goto_8

    .line 193
    :cond_14
    check-cast v2, Lx0/H;

    .line 194
    .line 195
    invoke-virtual {p0, v2, v3, v0}, Lx0/T;->l(Lx0/H;Lx0/U;Lx0/O;)Z

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    if-eqz v2, :cond_5

    .line 200
    .line 201
    goto :goto_8

    .line 202
    :cond_15
    if-eqz v1, :cond_18

    .line 203
    .line 204
    instance-of p0, v2, Lx0/k;

    .line 205
    .line 206
    if-eqz p0, :cond_16

    .line 207
    .line 208
    check-cast v2, Lx0/k;

    .line 209
    .line 210
    goto :goto_7

    .line 211
    :cond_16
    move-object v2, p3

    .line 212
    :goto_7
    if-eqz v2, :cond_17

    .line 213
    .line 214
    iget-object p3, v2, Lx0/k;->a:Ljava/lang/Throwable;

    .line 215
    .line 216
    :cond_17
    invoke-interface {p2, p3}, Lo0/l;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    :cond_18
    sget-object v0, Lx0/V;->b:Lx0/V;

    .line 220
    .line 221
    :goto_8
    return-object v0
.end method

.method public static final e(I)Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    if-ne p0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :cond_1
    :goto_0
    return v0
.end method

.method public static final f(Lx0/r;Lg0/i;)Lg0/i;
    .locals 5

    .line 1
    invoke-interface {p0}, Lx0/r;->k()Lg0/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    .line 7
    sget-object v1, Lx0/m;->e:Lx0/m;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lg0/i;->e(Ljava/lang/Object;Lo0/p;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-interface {p1, v0, v1}, Lg0/i;->e(Ljava/lang/Object;Lo0/p;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/lang/Boolean;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    invoke-interface {p0, p1}, Lg0/i;->d(Lg0/i;)Lg0/i;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    sget-object v1, Lg0/j;->b:Lg0/j;

    .line 39
    .line 40
    new-instance v2, Lx0/m;

    .line 41
    .line 42
    const/4 v3, 0x2

    .line 43
    const/4 v4, 0x2

    .line 44
    invoke-direct {v2, v3, v4}, Lx0/m;-><init>(II)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p0, v1, v2}, Lg0/i;->e(Ljava/lang/Object;Lo0/p;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lg0/i;

    .line 52
    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    check-cast p1, Lg0/i;

    .line 56
    .line 57
    sget-object v0, Lx0/m;->d:Lx0/m;

    .line 58
    .line 59
    invoke-interface {p1, v1, v0}, Lg0/i;->e(Ljava/lang/Object;Lo0/p;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    :cond_1
    check-cast p1, Lg0/i;

    .line 64
    .line 65
    invoke-interface {p0, p1}, Lg0/i;->d(Lg0/i;)Lg0/i;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    :goto_0
    sget-object p1, Lx0/y;->a:LD0/d;

    .line 70
    .line 71
    if-eq p0, p1, :cond_2

    .line 72
    .line 73
    sget-object v0, Lg0/e;->b:Lg0/e;

    .line 74
    .line 75
    invoke-interface {p0, v0}, Lg0/i;->h(Lg0/h;)Lg0/g;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-nez v0, :cond_2

    .line 80
    .line 81
    invoke-interface {p0, p1}, Lg0/i;->d(Lg0/i;)Lg0/i;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    :cond_2
    return-object p0
.end method

.method public static final g(Lx0/e;Lg0/d;Z)V
    .locals 2

    .line 1
    sget-object v0, Lx0/e;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lx0/e;->e(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-static {v1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0, v0}, Lx0/e;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :goto_0
    if-eqz p2, :cond_2

    .line 23
    .line 24
    const-string p2, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>"

    .line 25
    .line 26
    invoke-static {p1, p2}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    check-cast p1, LC0/h;

    .line 30
    .line 31
    iget-object p2, p1, LC0/h;->f:Li0/b;

    .line 32
    .line 33
    iget-object v0, p2, Li0/b;->c:Lg0/i;

    .line 34
    .line 35
    invoke-static {v0}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p1, LC0/h;->h:Ljava/lang/Object;

    .line 39
    .line 40
    invoke-static {v0, p1}, LC0/a;->l(Lg0/i;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget-object v1, LC0/a;->f:LC0/x;

    .line 45
    .line 46
    if-eq p1, v1, :cond_1

    .line 47
    .line 48
    invoke-static {p2, v0}, Lx0/t;->i(Li0/b;Lg0/i;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    :try_start_0
    invoke-virtual {p2, p0}, Li0/b;->c(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    invoke-static {v0, p1}, LC0/a;->g(Lg0/i;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :catchall_0
    move-exception p0

    .line 59
    invoke-static {v0, p1}, LC0/a;->g(Lg0/i;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_2
    invoke-interface {p1, p0}, Lg0/d;->c(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :goto_1
    return-void
.end method

.method public static final h(Lg0/d;)Ljava/lang/String;
    .locals 3

    .line 1
    instance-of v0, p0, LC0/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    goto :goto_2

    .line 10
    :cond_0
    const/16 v0, 0x40

    .line 11
    .line 12
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Lx0/t;->a(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v1

    .line 36
    invoke-static {v1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    :goto_0
    invoke-static {v1}, Le0/d;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-nez v2, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-static {p0}, Lx0/t;->a(Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    :goto_1
    move-object p0, v1

    .line 78
    check-cast p0, Ljava/lang/String;

    .line 79
    .line 80
    :goto_2
    return-object p0
.end method

.method public static final i(Li0/b;Lg0/i;)V
    .locals 1

    .line 1
    instance-of v0, p0, Li0/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    sget-object v0, Lx0/c0;->b:Lx0/c0;

    .line 7
    .line 8
    invoke-interface {p1, v0}, Lg0/i;->h(Lg0/h;)Lg0/g;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_2

    .line 13
    .line 14
    :cond_1
    invoke-interface {p0}, Li0/c;->g()Li0/c;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-nez p0, :cond_1

    .line 19
    .line 20
    :cond_2
    return-void
.end method
