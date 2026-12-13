.class public abstract Lz0/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lz0/k;

.field public static final b:I

.field public static final c:I

.field public static final d:LC0/x;

.field public static final e:LC0/x;

.field public static final f:LC0/x;

.field public static final g:LC0/x;

.field public static final h:LC0/x;

.field public static final i:LC0/x;

.field public static final j:LC0/x;

.field public static final k:LC0/x;

.field public static final l:LC0/x;

.field public static final m:LC0/x;

.field public static final n:LC0/x;

.field public static final o:LC0/x;

.field public static final p:LC0/x;

.field public static final q:LC0/x;

.field public static final r:LC0/x;

.field public static final s:LC0/x;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v6, Lz0/k;

    .line 2
    .line 3
    const-wide/16 v1, -0x1

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    move-object v0, v6

    .line 9
    invoke-direct/range {v0 .. v5}, Lz0/k;-><init>(JLz0/k;Lz0/c;I)V

    .line 10
    .line 11
    .line 12
    sput-object v6, Lz0/e;->a:Lz0/k;

    .line 13
    .line 14
    const-string v0, "kotlinx.coroutines.bufferedChannel.segmentSize"

    .line 15
    .line 16
    const/16 v1, 0x20

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    const/16 v3, 0xc

    .line 20
    .line 21
    invoke-static {v0, v1, v2, v2, v3}, LC0/a;->j(Ljava/lang/String;IIII)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    sput v0, Lz0/e;->b:I

    .line 26
    .line 27
    const-string v0, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations"

    .line 28
    .line 29
    const/16 v1, 0x2710

    .line 30
    .line 31
    invoke-static {v0, v1, v2, v2, v3}, LC0/a;->j(Ljava/lang/String;IIII)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    sput v0, Lz0/e;->c:I

    .line 36
    .line 37
    new-instance v0, LC0/x;

    .line 38
    .line 39
    const-string v1, "BUFFERED"

    .line 40
    .line 41
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    sput-object v0, Lz0/e;->d:LC0/x;

    .line 45
    .line 46
    new-instance v0, LC0/x;

    .line 47
    .line 48
    const-string v1, "SHOULD_BUFFER"

    .line 49
    .line 50
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sput-object v0, Lz0/e;->e:LC0/x;

    .line 54
    .line 55
    new-instance v0, LC0/x;

    .line 56
    .line 57
    const-string v1, "S_RESUMING_BY_RCV"

    .line 58
    .line 59
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    sput-object v0, Lz0/e;->f:LC0/x;

    .line 63
    .line 64
    new-instance v0, LC0/x;

    .line 65
    .line 66
    const-string v1, "RESUMING_BY_EB"

    .line 67
    .line 68
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lz0/e;->g:LC0/x;

    .line 72
    .line 73
    new-instance v0, LC0/x;

    .line 74
    .line 75
    const-string v1, "POISONED"

    .line 76
    .line 77
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    sput-object v0, Lz0/e;->h:LC0/x;

    .line 81
    .line 82
    new-instance v0, LC0/x;

    .line 83
    .line 84
    const-string v1, "DONE_RCV"

    .line 85
    .line 86
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    sput-object v0, Lz0/e;->i:LC0/x;

    .line 90
    .line 91
    new-instance v0, LC0/x;

    .line 92
    .line 93
    const-string v1, "INTERRUPTED_SEND"

    .line 94
    .line 95
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    sput-object v0, Lz0/e;->j:LC0/x;

    .line 99
    .line 100
    new-instance v0, LC0/x;

    .line 101
    .line 102
    const-string v1, "INTERRUPTED_RCV"

    .line 103
    .line 104
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    sput-object v0, Lz0/e;->k:LC0/x;

    .line 108
    .line 109
    new-instance v0, LC0/x;

    .line 110
    .line 111
    const-string v1, "CHANNEL_CLOSED"

    .line 112
    .line 113
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    sput-object v0, Lz0/e;->l:LC0/x;

    .line 117
    .line 118
    new-instance v0, LC0/x;

    .line 119
    .line 120
    const-string v1, "SUSPEND"

    .line 121
    .line 122
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    sput-object v0, Lz0/e;->m:LC0/x;

    .line 126
    .line 127
    new-instance v0, LC0/x;

    .line 128
    .line 129
    const-string v1, "SUSPEND_NO_WAITER"

    .line 130
    .line 131
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    sput-object v0, Lz0/e;->n:LC0/x;

    .line 135
    .line 136
    new-instance v0, LC0/x;

    .line 137
    .line 138
    const-string v1, "FAILED"

    .line 139
    .line 140
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    sput-object v0, Lz0/e;->o:LC0/x;

    .line 144
    .line 145
    new-instance v0, LC0/x;

    .line 146
    .line 147
    const-string v1, "NO_RECEIVE_RESULT"

    .line 148
    .line 149
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    sput-object v0, Lz0/e;->p:LC0/x;

    .line 153
    .line 154
    new-instance v0, LC0/x;

    .line 155
    .line 156
    const-string v1, "CLOSE_HANDLER_CLOSED"

    .line 157
    .line 158
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    sput-object v0, Lz0/e;->q:LC0/x;

    .line 162
    .line 163
    new-instance v0, LC0/x;

    .line 164
    .line 165
    const-string v1, "CLOSE_HANDLER_INVOKED"

    .line 166
    .line 167
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    sput-object v0, Lz0/e;->r:LC0/x;

    .line 171
    .line 172
    new-instance v0, LC0/x;

    .line 173
    .line 174
    const-string v1, "NO_CLOSE_CAUSE"

    .line 175
    .line 176
    invoke-direct {v0, v2, v1}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    sput-object v0, Lz0/e;->s:LC0/x;

    .line 180
    .line 181
    return-void
.end method

.method public static final a(Lx0/d;Ljava/lang/Object;Lo0/l;)Z
    .locals 5

    .line 1
    check-cast p0, Lx0/e;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    :goto_0
    sget-object v0, Lx0/e;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    instance-of v2, v1, Lx0/W;

    .line 13
    .line 14
    sget-object v3, Lx0/t;->a:LC0/x;

    .line 15
    .line 16
    if-eqz v2, :cond_2

    .line 17
    .line 18
    iget v2, p0, Lx0/x;->d:I

    .line 19
    .line 20
    invoke-static {p1, v2, p2}, Lx0/e;->w(Ljava/lang/Object;ILo0/l;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    :cond_0
    invoke-virtual {v0, p0, v1, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lx0/e;->s()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0}, Lx0/e;->n()V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    if-eq v4, v1, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    instance-of p1, v1, Lx0/j;

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    :cond_3
    :goto_1
    if-eqz v3, :cond_4

    .line 51
    .line 52
    iget p1, p0, Lx0/x;->d:I

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Lx0/e;->o(I)V

    .line 55
    .line 56
    .line 57
    const/4 p0, 0x1

    .line 58
    goto :goto_2

    .line 59
    :cond_4
    const/4 p0, 0x0

    .line 60
    :goto_2
    return p0
.end method
