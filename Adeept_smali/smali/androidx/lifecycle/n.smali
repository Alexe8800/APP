.class public final Landroidx/lifecycle/n;
.super Landroidx/lifecycle/h;
.source "SourceFile"


# instance fields
.field public final a:Z

.field public b:Lf/a;

.field public c:Landroidx/lifecycle/g;

.field public final d:Ljava/lang/ref/WeakReference;

.field public e:I

.field public f:Z

.field public g:Z

.field public final h:Ljava/util/ArrayList;

.field public final i:LA0/g;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/l;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Landroidx/lifecycle/n;->a:Z

    .line 11
    .line 12
    new-instance v0, Lf/a;

    .line 13
    .line 14
    invoke-direct {v0}, Lf/a;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Landroidx/lifecycle/n;->b:Lf/a;

    .line 18
    .line 19
    sget-object v0, Landroidx/lifecycle/g;->c:Landroidx/lifecycle/g;

    .line 20
    .line 21
    iput-object v0, p0, Landroidx/lifecycle/n;->c:Landroidx/lifecycle/g;

    .line 22
    .line 23
    new-instance v1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Landroidx/lifecycle/n;->h:Ljava/util/ArrayList;

    .line 29
    .line 30
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 31
    .line 32
    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iput-object v1, p0, Landroidx/lifecycle/n;->d:Ljava/lang/ref/WeakReference;

    .line 36
    .line 37
    new-instance p1, LA0/g;

    .line 38
    .line 39
    invoke-direct {p1, v0}, LA0/g;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Landroidx/lifecycle/n;->i:LA0/g;

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/DefaultLifecycleObserver;)V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/n;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    const-string v1, "observer"

    .line 4
    .line 5
    invoke-static {p1, v1}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "addObserver"

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Landroidx/lifecycle/n;->c(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Landroidx/lifecycle/n;->c:Landroidx/lifecycle/g;

    .line 14
    .line 15
    sget-object v2, Landroidx/lifecycle/g;->b:Landroidx/lifecycle/g;

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object v2, Landroidx/lifecycle/g;->c:Landroidx/lifecycle/g;

    .line 21
    .line 22
    :goto_0
    new-instance v1, Landroidx/lifecycle/m;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sget v3, Landroidx/lifecycle/o;->a:I

    .line 28
    .line 29
    instance-of v3, p1, Landroidx/lifecycle/b;

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    new-instance v3, Landroidx/lifecycle/b;

    .line 35
    .line 36
    move-object v5, p1

    .line 37
    check-cast v5, Landroidx/lifecycle/b;

    .line 38
    .line 39
    invoke-direct {v3, p1, v5}, Landroidx/lifecycle/b;-><init>(Landroidx/lifecycle/DefaultLifecycleObserver;Landroidx/lifecycle/b;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance v3, Landroidx/lifecycle/b;

    .line 44
    .line 45
    invoke-direct {v3, p1, v4}, Landroidx/lifecycle/b;-><init>(Landroidx/lifecycle/DefaultLifecycleObserver;Landroidx/lifecycle/b;)V

    .line 46
    .line 47
    .line 48
    :goto_1
    iput-object v3, v1, Landroidx/lifecycle/m;->b:Landroidx/lifecycle/b;

    .line 49
    .line 50
    iput-object v2, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 51
    .line 52
    iget-object v2, p0, Landroidx/lifecycle/n;->b:Lf/a;

    .line 53
    .line 54
    iget-object v3, v2, Lf/a;->f:Ljava/util/HashMap;

    .line 55
    .line 56
    invoke-virtual {v3, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Lf/c;

    .line 61
    .line 62
    const/4 v5, 0x1

    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    iget-object v4, v3, Lf/c;->c:Landroidx/lifecycle/m;

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_2
    iget-object v3, v2, Lf/a;->f:Ljava/util/HashMap;

    .line 69
    .line 70
    new-instance v6, Lf/c;

    .line 71
    .line 72
    invoke-direct {v6, p1, v1}, Lf/c;-><init>(Landroidx/lifecycle/k;Landroidx/lifecycle/m;)V

    .line 73
    .line 74
    .line 75
    iget v7, v2, Lf/a;->e:I

    .line 76
    .line 77
    add-int/2addr v7, v5

    .line 78
    iput v7, v2, Lf/a;->e:I

    .line 79
    .line 80
    iget-object v7, v2, Lf/a;->c:Lf/c;

    .line 81
    .line 82
    if-nez v7, :cond_3

    .line 83
    .line 84
    iput-object v6, v2, Lf/a;->b:Lf/c;

    .line 85
    .line 86
    iput-object v6, v2, Lf/a;->c:Lf/c;

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_3
    iput-object v6, v7, Lf/c;->d:Lf/c;

    .line 90
    .line 91
    iput-object v7, v6, Lf/c;->e:Lf/c;

    .line 92
    .line 93
    iput-object v6, v2, Lf/a;->c:Lf/c;

    .line 94
    .line 95
    :goto_2
    invoke-virtual {v3, p1, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    :goto_3
    if-eqz v4, :cond_4

    .line 99
    .line 100
    return-void

    .line 101
    :cond_4
    iget-object v2, p0, Landroidx/lifecycle/n;->d:Ljava/lang/ref/WeakReference;

    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    check-cast v2, Landroidx/lifecycle/l;

    .line 108
    .line 109
    if-nez v2, :cond_5

    .line 110
    .line 111
    return-void

    .line 112
    :cond_5
    iget v3, p0, Landroidx/lifecycle/n;->e:I

    .line 113
    .line 114
    if-nez v3, :cond_7

    .line 115
    .line 116
    iget-boolean v3, p0, Landroidx/lifecycle/n;->f:Z

    .line 117
    .line 118
    if-eqz v3, :cond_6

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_6
    const/4 v3, 0x0

    .line 122
    goto :goto_5

    .line 123
    :cond_7
    :goto_4
    const/4 v3, 0x1

    .line 124
    :goto_5
    invoke-virtual {p0, p1}, Landroidx/lifecycle/n;->b(Landroidx/lifecycle/DefaultLifecycleObserver;)Landroidx/lifecycle/g;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    iget v6, p0, Landroidx/lifecycle/n;->e:I

    .line 129
    .line 130
    add-int/2addr v6, v5

    .line 131
    iput v6, p0, Landroidx/lifecycle/n;->e:I

    .line 132
    .line 133
    :goto_6
    iget-object v6, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 134
    .line 135
    invoke-virtual {v6, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    if-gez v4, :cond_9

    .line 140
    .line 141
    iget-object v4, p0, Landroidx/lifecycle/n;->b:Lf/a;

    .line 142
    .line 143
    iget-object v4, v4, Lf/a;->f:Ljava/util/HashMap;

    .line 144
    .line 145
    invoke-virtual {v4, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    if-eqz v4, :cond_9

    .line 150
    .line 151
    iget-object v4, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 152
    .line 153
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    sget-object v4, Landroidx/lifecycle/f;->Companion:Landroidx/lifecycle/d;

    .line 157
    .line 158
    iget-object v6, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 159
    .line 160
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    .line 162
    .line 163
    invoke-static {v6}, Landroidx/lifecycle/d;->a(Landroidx/lifecycle/g;)Landroidx/lifecycle/f;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    if-eqz v4, :cond_8

    .line 168
    .line 169
    invoke-virtual {v1, v2, v4}, Landroidx/lifecycle/m;->a(Landroidx/lifecycle/l;Landroidx/lifecycle/f;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 173
    .line 174
    .line 175
    move-result v4

    .line 176
    sub-int/2addr v4, v5

    .line 177
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, p1}, Landroidx/lifecycle/n;->b(Landroidx/lifecycle/DefaultLifecycleObserver;)Landroidx/lifecycle/g;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    goto :goto_6

    .line 185
    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 186
    .line 187
    new-instance v0, Ljava/lang/StringBuilder;

    .line 188
    .line 189
    const-string v2, "no event up from "

    .line 190
    .line 191
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    iget-object v1, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 195
    .line 196
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    throw p1

    .line 207
    :cond_9
    if-nez v3, :cond_a

    .line 208
    .line 209
    invoke-virtual {p0}, Landroidx/lifecycle/n;->e()V

    .line 210
    .line 211
    .line 212
    :cond_a
    iget p1, p0, Landroidx/lifecycle/n;->e:I

    .line 213
    .line 214
    add-int/lit8 p1, p1, -0x1

    .line 215
    .line 216
    iput p1, p0, Landroidx/lifecycle/n;->e:I

    .line 217
    .line 218
    return-void
.end method

.method public final b(Landroidx/lifecycle/DefaultLifecycleObserver;)Landroidx/lifecycle/g;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/n;->b:Lf/a;

    .line 2
    .line 3
    iget-object v0, v0, Lf/a;->f:Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lf/c;

    .line 17
    .line 18
    iget-object p1, p1, Lf/c;->e:Lf/c;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p1, v2

    .line 22
    :goto_0
    if-eqz p1, :cond_1

    .line 23
    .line 24
    iget-object p1, p1, Lf/c;->c:Landroidx/lifecycle/m;

    .line 25
    .line 26
    iget-object p1, p1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object p1, v2

    .line 30
    :goto_1
    iget-object v0, p0, Landroidx/lifecycle/n;->h:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_2

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    add-int/lit8 v1, v1, -0x1

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    move-object v2, v0

    .line 49
    check-cast v2, Landroidx/lifecycle/g;

    .line 50
    .line 51
    :cond_2
    iget-object v0, p0, Landroidx/lifecycle/n;->c:Landroidx/lifecycle/g;

    .line 52
    .line 53
    const-string v1, "state1"

    .line 54
    .line 55
    invoke-static {v0, v1}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-gez v1, :cond_3

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_3
    move-object p1, v0

    .line 68
    :goto_2
    if-eqz v2, :cond_4

    .line 69
    .line 70
    invoke-virtual {v2, p1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-gez v0, :cond_4

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_4
    move-object v2, p1

    .line 78
    :goto_3
    return-object v2
.end method

.method public final c(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Landroidx/lifecycle/n;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    sget-object v0, Le/a;->b:Le/a;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Le/a;->b:Le/a;

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const-class v0, Le/a;

    .line 13
    .line 14
    monitor-enter v0

    .line 15
    :try_start_0
    sget-object v1, Le/a;->b:Le/a;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    new-instance v1, Le/a;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-direct {v1, v2}, Le/a;-><init>(I)V

    .line 23
    .line 24
    .line 25
    sput-object v1, Le/a;->b:Le/a;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_2

    .line 30
    :cond_1
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    sget-object v0, Le/a;->b:Le/a;

    .line 32
    .line 33
    :goto_1
    iget-object v0, v0, Le/a;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Le/a;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    if-ne v0, v1, :cond_2

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    const-string v1, "Method "

    .line 58
    .line 59
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p1, " must be called on the main thread"

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw v0

    .line 84
    :goto_2
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    throw p1

    .line 86
    :cond_3
    :goto_3
    return-void
.end method

.method public final d(Landroidx/lifecycle/f;)V
    .locals 3

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "handleLifecycleEvent"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/lifecycle/n;->c(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/lifecycle/f;->a()Landroidx/lifecycle/g;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Landroidx/lifecycle/n;->c:Landroidx/lifecycle/g;

    .line 16
    .line 17
    if-ne v0, p1, :cond_0

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    sget-object v1, Landroidx/lifecycle/g;->c:Landroidx/lifecycle/g;

    .line 21
    .line 22
    sget-object v2, Landroidx/lifecycle/g;->b:Landroidx/lifecycle/g;

    .line 23
    .line 24
    if-ne v0, v1, :cond_2

    .line 25
    .line 26
    if-eq p1, v2, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v0, "no event down from "

    .line 32
    .line 33
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Landroidx/lifecycle/n;->c:Landroidx/lifecycle/g;

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v0, " in component "

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Landroidx/lifecycle/n;->d:Ljava/lang/ref/WeakReference;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw v0

    .line 69
    :cond_2
    :goto_0
    iput-object p1, p0, Landroidx/lifecycle/n;->c:Landroidx/lifecycle/g;

    .line 70
    .line 71
    iget-boolean p1, p0, Landroidx/lifecycle/n;->f:Z

    .line 72
    .line 73
    const/4 v0, 0x1

    .line 74
    if-nez p1, :cond_4

    .line 75
    .line 76
    iget p1, p0, Landroidx/lifecycle/n;->e:I

    .line 77
    .line 78
    if-eqz p1, :cond_3

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    iput-boolean v0, p0, Landroidx/lifecycle/n;->f:Z

    .line 82
    .line 83
    invoke-virtual {p0}, Landroidx/lifecycle/n;->e()V

    .line 84
    .line 85
    .line 86
    const/4 p1, 0x0

    .line 87
    iput-boolean p1, p0, Landroidx/lifecycle/n;->f:Z

    .line 88
    .line 89
    iget-object p1, p0, Landroidx/lifecycle/n;->c:Landroidx/lifecycle/g;

    .line 90
    .line 91
    if-ne p1, v2, :cond_5

    .line 92
    .line 93
    new-instance p1, Lf/a;

    .line 94
    .line 95
    invoke-direct {p1}, Lf/a;-><init>()V

    .line 96
    .line 97
    .line 98
    iput-object p1, p0, Landroidx/lifecycle/n;->b:Lf/a;

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    :goto_1
    iput-boolean v0, p0, Landroidx/lifecycle/n;->g:Z

    .line 102
    .line 103
    :cond_5
    :goto_2
    return-void
.end method

.method public final e()V
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/n;->d:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/lifecycle/l;

    .line 8
    .line 9
    if-eqz v0, :cond_b

    .line 10
    .line 11
    :cond_0
    iget-object v1, p0, Landroidx/lifecycle/n;->b:Lf/a;

    .line 12
    .line 13
    iget v2, v1, Lf/a;->e:I

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iget-object v1, v1, Lf/a;->b:Lf/c;

    .line 20
    .line 21
    invoke-static {v1}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, v1, Lf/c;->c:Landroidx/lifecycle/m;

    .line 25
    .line 26
    iget-object v1, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 27
    .line 28
    iget-object v2, p0, Landroidx/lifecycle/n;->b:Lf/a;

    .line 29
    .line 30
    iget-object v2, v2, Lf/a;->c:Lf/c;

    .line 31
    .line 32
    invoke-static {v2}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object v2, v2, Lf/c;->c:Landroidx/lifecycle/m;

    .line 36
    .line 37
    iget-object v2, v2, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 38
    .line 39
    if-ne v1, v2, :cond_2

    .line 40
    .line 41
    iget-object v1, p0, Landroidx/lifecycle/n;->c:Landroidx/lifecycle/g;

    .line 42
    .line 43
    if-ne v1, v2, :cond_2

    .line 44
    .line 45
    :goto_0
    iput-boolean v3, p0, Landroidx/lifecycle/n;->g:Z

    .line 46
    .line 47
    iget-object v0, p0, Landroidx/lifecycle/n;->c:Landroidx/lifecycle/g;

    .line 48
    .line 49
    iget-object v1, p0, Landroidx/lifecycle/n;->i:LA0/g;

    .line 50
    .line 51
    invoke-virtual {v1, v0}, LA0/g;->d(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    iput-boolean v3, p0, Landroidx/lifecycle/n;->g:Z

    .line 56
    .line 57
    iget-object v1, p0, Landroidx/lifecycle/n;->c:Landroidx/lifecycle/g;

    .line 58
    .line 59
    iget-object v2, p0, Landroidx/lifecycle/n;->b:Lf/a;

    .line 60
    .line 61
    iget-object v2, v2, Lf/a;->b:Lf/c;

    .line 62
    .line 63
    invoke-static {v2}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v2, v2, Lf/c;->c:Landroidx/lifecycle/m;

    .line 67
    .line 68
    iget-object v2, v2, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-gez v1, :cond_8

    .line 75
    .line 76
    iget-object v1, p0, Landroidx/lifecycle/n;->b:Lf/a;

    .line 77
    .line 78
    new-instance v2, Lf/b;

    .line 79
    .line 80
    iget-object v3, v1, Lf/a;->c:Lf/c;

    .line 81
    .line 82
    iget-object v4, v1, Lf/a;->b:Lf/c;

    .line 83
    .line 84
    const/4 v5, 0x1

    .line 85
    invoke-direct {v2, v3, v4, v5}, Lf/b;-><init>(Lf/c;Lf/c;I)V

    .line 86
    .line 87
    .line 88
    iget-object v1, v1, Lf/a;->d:Ljava/util/WeakHashMap;

    .line 89
    .line 90
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 91
    .line 92
    invoke-virtual {v1, v2, v3}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    :cond_3
    invoke-virtual {v2}, Lf/b;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_8

    .line 100
    .line 101
    iget-boolean v1, p0, Landroidx/lifecycle/n;->g:Z

    .line 102
    .line 103
    if-nez v1, :cond_8

    .line 104
    .line 105
    invoke-virtual {v2}, Lf/b;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v1, Ljava/util/Map$Entry;

    .line 110
    .line 111
    const-string v3, "next()"

    .line 112
    .line 113
    invoke-static {v1, v3}, Lp0/h;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    check-cast v3, Landroidx/lifecycle/k;

    .line 121
    .line 122
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    check-cast v1, Landroidx/lifecycle/m;

    .line 127
    .line 128
    :goto_1
    iget-object v4, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 129
    .line 130
    iget-object v5, p0, Landroidx/lifecycle/n;->c:Landroidx/lifecycle/g;

    .line 131
    .line 132
    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    if-lez v4, :cond_3

    .line 137
    .line 138
    iget-boolean v4, p0, Landroidx/lifecycle/n;->g:Z

    .line 139
    .line 140
    if-nez v4, :cond_3

    .line 141
    .line 142
    iget-object v4, p0, Landroidx/lifecycle/n;->b:Lf/a;

    .line 143
    .line 144
    iget-object v4, v4, Lf/a;->f:Ljava/util/HashMap;

    .line 145
    .line 146
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    if-eqz v4, :cond_3

    .line 151
    .line 152
    sget-object v4, Landroidx/lifecycle/f;->Companion:Landroidx/lifecycle/d;

    .line 153
    .line 154
    iget-object v5, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 155
    .line 156
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    const-string v4, "state"

    .line 160
    .line 161
    invoke-static {v5, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    const/4 v5, 0x2

    .line 169
    if-eq v4, v5, :cond_6

    .line 170
    .line 171
    const/4 v5, 0x3

    .line 172
    if-eq v4, v5, :cond_5

    .line 173
    .line 174
    const/4 v5, 0x4

    .line 175
    if-eq v4, v5, :cond_4

    .line 176
    .line 177
    const/4 v4, 0x0

    .line 178
    goto :goto_2

    .line 179
    :cond_4
    sget-object v4, Landroidx/lifecycle/f;->ON_PAUSE:Landroidx/lifecycle/f;

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_5
    sget-object v4, Landroidx/lifecycle/f;->ON_STOP:Landroidx/lifecycle/f;

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_6
    sget-object v4, Landroidx/lifecycle/f;->ON_DESTROY:Landroidx/lifecycle/f;

    .line 186
    .line 187
    :goto_2
    if-eqz v4, :cond_7

    .line 188
    .line 189
    invoke-virtual {v4}, Landroidx/lifecycle/f;->a()Landroidx/lifecycle/g;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    iget-object v6, p0, Landroidx/lifecycle/n;->h:Ljava/util/ArrayList;

    .line 194
    .line 195
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1, v0, v4}, Landroidx/lifecycle/m;->a(Landroidx/lifecycle/l;Landroidx/lifecycle/f;)V

    .line 199
    .line 200
    .line 201
    iget-object v4, p0, Landroidx/lifecycle/n;->h:Ljava/util/ArrayList;

    .line 202
    .line 203
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    add-int/lit8 v5, v5, -0x1

    .line 208
    .line 209
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    goto :goto_1

    .line 213
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 214
    .line 215
    new-instance v2, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    const-string v3, "no event down from "

    .line 218
    .line 219
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    iget-object v1, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 223
    .line 224
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    throw v0

    .line 235
    :cond_8
    iget-object v1, p0, Landroidx/lifecycle/n;->b:Lf/a;

    .line 236
    .line 237
    iget-object v1, v1, Lf/a;->c:Lf/c;

    .line 238
    .line 239
    iget-boolean v2, p0, Landroidx/lifecycle/n;->g:Z

    .line 240
    .line 241
    if-nez v2, :cond_0

    .line 242
    .line 243
    if-eqz v1, :cond_0

    .line 244
    .line 245
    iget-object v2, p0, Landroidx/lifecycle/n;->c:Landroidx/lifecycle/g;

    .line 246
    .line 247
    iget-object v1, v1, Lf/c;->c:Landroidx/lifecycle/m;

    .line 248
    .line 249
    iget-object v1, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 250
    .line 251
    invoke-virtual {v2, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    if-lez v1, :cond_0

    .line 256
    .line 257
    iget-object v1, p0, Landroidx/lifecycle/n;->b:Lf/a;

    .line 258
    .line 259
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    new-instance v2, Lf/d;

    .line 263
    .line 264
    invoke-direct {v2, v1}, Lf/d;-><init>(Lf/a;)V

    .line 265
    .line 266
    .line 267
    iget-object v1, v1, Lf/a;->d:Ljava/util/WeakHashMap;

    .line 268
    .line 269
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 270
    .line 271
    invoke-virtual {v1, v2, v3}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    :cond_9
    invoke-virtual {v2}, Lf/d;->hasNext()Z

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    if-eqz v1, :cond_0

    .line 279
    .line 280
    iget-boolean v1, p0, Landroidx/lifecycle/n;->g:Z

    .line 281
    .line 282
    if-nez v1, :cond_0

    .line 283
    .line 284
    invoke-virtual {v2}, Lf/d;->next()Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    check-cast v1, Ljava/util/Map$Entry;

    .line 289
    .line 290
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    check-cast v3, Landroidx/lifecycle/k;

    .line 295
    .line 296
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    check-cast v1, Landroidx/lifecycle/m;

    .line 301
    .line 302
    :goto_3
    iget-object v4, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 303
    .line 304
    iget-object v5, p0, Landroidx/lifecycle/n;->c:Landroidx/lifecycle/g;

    .line 305
    .line 306
    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 307
    .line 308
    .line 309
    move-result v4

    .line 310
    if-gez v4, :cond_9

    .line 311
    .line 312
    iget-boolean v4, p0, Landroidx/lifecycle/n;->g:Z

    .line 313
    .line 314
    if-nez v4, :cond_9

    .line 315
    .line 316
    iget-object v4, p0, Landroidx/lifecycle/n;->b:Lf/a;

    .line 317
    .line 318
    iget-object v4, v4, Lf/a;->f:Ljava/util/HashMap;

    .line 319
    .line 320
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result v4

    .line 324
    if-eqz v4, :cond_9

    .line 325
    .line 326
    iget-object v4, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 327
    .line 328
    iget-object v5, p0, Landroidx/lifecycle/n;->h:Ljava/util/ArrayList;

    .line 329
    .line 330
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    sget-object v4, Landroidx/lifecycle/f;->Companion:Landroidx/lifecycle/d;

    .line 334
    .line 335
    iget-object v5, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 336
    .line 337
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 338
    .line 339
    .line 340
    invoke-static {v5}, Landroidx/lifecycle/d;->a(Landroidx/lifecycle/g;)Landroidx/lifecycle/f;

    .line 341
    .line 342
    .line 343
    move-result-object v4

    .line 344
    if-eqz v4, :cond_a

    .line 345
    .line 346
    invoke-virtual {v1, v0, v4}, Landroidx/lifecycle/m;->a(Landroidx/lifecycle/l;Landroidx/lifecycle/f;)V

    .line 347
    .line 348
    .line 349
    iget-object v4, p0, Landroidx/lifecycle/n;->h:Ljava/util/ArrayList;

    .line 350
    .line 351
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 352
    .line 353
    .line 354
    move-result v5

    .line 355
    add-int/lit8 v5, v5, -0x1

    .line 356
    .line 357
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    goto :goto_3

    .line 361
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 362
    .line 363
    new-instance v2, Ljava/lang/StringBuilder;

    .line 364
    .line 365
    const-string v3, "no event up from "

    .line 366
    .line 367
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    iget-object v1, v1, Landroidx/lifecycle/m;->a:Landroidx/lifecycle/g;

    .line 371
    .line 372
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    throw v0

    .line 383
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 384
    .line 385
    const-string v1, "LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state."

    .line 386
    .line 387
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    throw v0
.end method
