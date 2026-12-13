.class public final LA0/g;
.super LB0/a;
.source "SourceFile"

# interfaces
.implements LA0/c;
.implements LA0/d;


# static fields
.field public static final f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile _state:Ljava/lang/Object;

.field public e:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    const-string v1, "_state"

    .line 4
    .line 5
    const-class v2, LA0/g;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, LA0/g;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA0/g;->_state:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LA0/d;Lg0/d;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    instance-of v2, v0, LA0/f;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, LA0/f;

    .line 11
    .line 12
    iget v3, v2, LA0/f;->l:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, LA0/f;->l:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, LA0/f;

    .line 25
    .line 26
    check-cast v0, Li0/b;

    .line 27
    .line 28
    invoke-direct {v2, v1, v0}, LA0/f;-><init>(LA0/g;Li0/b;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v0, v2, LA0/f;->j:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v3, Lh0/a;->b:Lh0/a;

    .line 34
    .line 35
    iget v4, v2, LA0/f;->l:I

    .line 36
    .line 37
    const/4 v5, 0x1

    .line 38
    const/4 v6, 0x0

    .line 39
    const/4 v7, 0x3

    .line 40
    const/4 v8, 0x2

    .line 41
    if-eqz v4, :cond_4

    .line 42
    .line 43
    if-eq v4, v5, :cond_3

    .line 44
    .line 45
    if-eq v4, v8, :cond_2

    .line 46
    .line 47
    if-ne v4, v7, :cond_1

    .line 48
    .line 49
    iget-object v4, v2, LA0/f;->i:Ljava/lang/Object;

    .line 50
    .line 51
    iget-object v9, v2, LA0/f;->h:Lx0/K;

    .line 52
    .line 53
    iget-object v10, v2, LA0/f;->g:LA0/i;

    .line 54
    .line 55
    iget-object v11, v2, LA0/f;->f:LA0/d;

    .line 56
    .line 57
    iget-object v12, v2, LA0/f;->e:LA0/g;

    .line 58
    .line 59
    :try_start_0
    invoke-static {v0}, LE0/a;->x(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    move-object v0, v4

    .line 63
    goto/16 :goto_a

    .line 64
    .line 65
    :catchall_0
    move-exception v0

    .line 66
    goto/16 :goto_b

    .line 67
    .line 68
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 69
    .line 70
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 71
    .line 72
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw v0

    .line 76
    :cond_2
    iget-object v4, v2, LA0/f;->i:Ljava/lang/Object;

    .line 77
    .line 78
    iget-object v9, v2, LA0/f;->h:Lx0/K;

    .line 79
    .line 80
    iget-object v10, v2, LA0/f;->g:LA0/i;

    .line 81
    .line 82
    iget-object v11, v2, LA0/f;->f:LA0/d;

    .line 83
    .line 84
    iget-object v12, v2, LA0/f;->e:LA0/g;

    .line 85
    .line 86
    :try_start_1
    invoke-static {v0}, LE0/a;->x(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    .line 88
    .line 89
    goto/16 :goto_7

    .line 90
    .line 91
    :cond_3
    iget-object v10, v2, LA0/f;->g:LA0/i;

    .line 92
    .line 93
    iget-object v4, v2, LA0/f;->f:LA0/d;

    .line 94
    .line 95
    iget-object v12, v2, LA0/f;->e:LA0/g;

    .line 96
    .line 97
    :try_start_2
    invoke-static {v0}, LE0/a;->x(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 98
    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_4
    invoke-static {v0}, LE0/a;->x(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    monitor-enter p0

    .line 105
    :try_start_3
    iget-object v0, v1, LB0/a;->b:[LB0/b;

    .line 106
    .line 107
    if-nez v0, :cond_5

    .line 108
    .line 109
    new-array v0, v8, [LA0/i;

    .line 110
    .line 111
    iput-object v0, v1, LB0/a;->b:[LB0/b;

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :catchall_1
    move-exception v0

    .line 115
    goto/16 :goto_c

    .line 116
    .line 117
    :cond_5
    iget v4, v1, LB0/a;->c:I

    .line 118
    .line 119
    array-length v9, v0

    .line 120
    if-lt v4, v9, :cond_6

    .line 121
    .line 122
    array-length v4, v0

    .line 123
    mul-int/lit8 v4, v4, 0x2

    .line 124
    .line 125
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const-string v4, "copyOf(this, newSize)"

    .line 130
    .line 131
    invoke-static {v0, v4}, Lp0/h;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    move-object v4, v0

    .line 135
    check-cast v4, [LB0/b;

    .line 136
    .line 137
    iput-object v4, v1, LB0/a;->b:[LB0/b;

    .line 138
    .line 139
    check-cast v0, [LB0/b;

    .line 140
    .line 141
    :cond_6
    :goto_1
    iget v4, v1, LB0/a;->d:I

    .line 142
    .line 143
    :goto_2
    aget-object v9, v0, v4

    .line 144
    .line 145
    if-nez v9, :cond_7

    .line 146
    .line 147
    new-instance v9, LA0/i;

    .line 148
    .line 149
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 150
    .line 151
    .line 152
    aput-object v9, v0, v4

    .line 153
    .line 154
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 155
    .line 156
    array-length v10, v0

    .line 157
    if-lt v4, v10, :cond_8

    .line 158
    .line 159
    const/4 v4, 0x0

    .line 160
    :cond_8
    move-object v10, v9

    .line 161
    check-cast v10, LA0/i;

    .line 162
    .line 163
    sget-object v11, LA0/i;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 164
    .line 165
    invoke-virtual {v11, v10}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v12

    .line 169
    if-eqz v12, :cond_9

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_9
    sget-object v0, LA0/h;->a:LC0/x;

    .line 173
    .line 174
    invoke-virtual {v11, v10, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    iput v4, v1, LB0/a;->d:I

    .line 178
    .line 179
    iget v0, v1, LB0/a;->c:I

    .line 180
    .line 181
    add-int/2addr v0, v5

    .line 182
    iput v0, v1, LB0/a;->c:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 183
    .line 184
    monitor-exit p0

    .line 185
    check-cast v9, LA0/i;

    .line 186
    .line 187
    move-object/from16 v4, p1

    .line 188
    .line 189
    move-object v12, v1

    .line 190
    move-object v10, v9

    .line 191
    :goto_3
    :try_start_4
    iget-object v0, v2, Li0/b;->c:Lg0/i;

    .line 192
    .line 193
    invoke-static {v0}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    sget-object v9, Lx0/q;->c:Lx0/q;

    .line 197
    .line 198
    invoke-interface {v0, v9}, Lg0/i;->h(Lg0/h;)Lg0/g;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    check-cast v0, Lx0/K;

    .line 203
    .line 204
    move-object v9, v0

    .line 205
    move-object v11, v4

    .line 206
    move-object v0, v6

    .line 207
    :goto_4
    sget-object v4, LA0/g;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 208
    .line 209
    invoke-virtual {v4, v12}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    if-eqz v9, :cond_b

    .line 214
    .line 215
    invoke-interface {v9}, Lx0/K;->b()Z

    .line 216
    .line 217
    .line 218
    move-result v13

    .line 219
    if-eqz v13, :cond_a

    .line 220
    .line 221
    goto :goto_5

    .line 222
    :cond_a
    check-cast v9, Lx0/T;

    .line 223
    .line 224
    invoke-virtual {v9}, Lx0/T;->v()Ljava/util/concurrent/CancellationException;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    throw v0

    .line 229
    :cond_b
    :goto_5
    if-eqz v0, :cond_c

    .line 230
    .line 231
    invoke-virtual {v0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v13

    .line 235
    if-nez v13, :cond_f

    .line 236
    .line 237
    :cond_c
    sget-object v0, LB0/e;->a:LC0/x;

    .line 238
    .line 239
    if-ne v4, v0, :cond_d

    .line 240
    .line 241
    move-object v0, v6

    .line 242
    goto :goto_6

    .line 243
    :cond_d
    move-object v0, v4

    .line 244
    :goto_6
    iput-object v12, v2, LA0/f;->e:LA0/g;

    .line 245
    .line 246
    iput-object v11, v2, LA0/f;->f:LA0/d;

    .line 247
    .line 248
    iput-object v10, v2, LA0/f;->g:LA0/i;

    .line 249
    .line 250
    iput-object v9, v2, LA0/f;->h:Lx0/K;

    .line 251
    .line 252
    iput-object v4, v2, LA0/f;->i:Ljava/lang/Object;

    .line 253
    .line 254
    iput v8, v2, LA0/f;->l:I

    .line 255
    .line 256
    invoke-interface {v11, v0, v2}, LA0/d;->b(Ljava/lang/Object;Li0/b;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    if-ne v0, v3, :cond_e

    .line 261
    .line 262
    return-object v3

    .line 263
    :cond_e
    :goto_7
    move-object v0, v4

    .line 264
    :cond_f
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 265
    .line 266
    .line 267
    sget-object v4, LA0/h;->a:LC0/x;

    .line 268
    .line 269
    sget-object v13, LA0/i;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 270
    .line 271
    invoke-virtual {v13, v10, v4}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->getAndSet(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v13

    .line 275
    invoke-static {v13}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    sget-object v14, LA0/h;->b:LC0/x;

    .line 279
    .line 280
    if-ne v13, v14, :cond_10

    .line 281
    .line 282
    goto :goto_4

    .line 283
    :cond_10
    iput-object v12, v2, LA0/f;->e:LA0/g;

    .line 284
    .line 285
    iput-object v11, v2, LA0/f;->f:LA0/d;

    .line 286
    .line 287
    iput-object v10, v2, LA0/f;->g:LA0/i;

    .line 288
    .line 289
    iput-object v9, v2, LA0/f;->h:Lx0/K;

    .line 290
    .line 291
    iput-object v0, v2, LA0/f;->i:Ljava/lang/Object;

    .line 292
    .line 293
    iput v7, v2, LA0/f;->l:I

    .line 294
    .line 295
    new-instance v13, Lx0/e;

    .line 296
    .line 297
    invoke-static {v2}, La/a;->m(Lg0/d;)Lg0/d;

    .line 298
    .line 299
    .line 300
    move-result-object v14

    .line 301
    invoke-direct {v13, v14, v5}, Lx0/e;-><init>(Lg0/d;I)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v13}, Lx0/e;->q()V

    .line 305
    .line 306
    .line 307
    :goto_8
    sget-object v14, LA0/i;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 308
    .line 309
    invoke-virtual {v14, v10, v4, v13}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v15

    .line 313
    sget-object v5, Le0/g;->a:Le0/g;

    .line 314
    .line 315
    if-eqz v15, :cond_11

    .line 316
    .line 317
    goto :goto_9

    .line 318
    :cond_11
    invoke-virtual {v14, v10}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v14

    .line 322
    if-eq v14, v4, :cond_14

    .line 323
    .line 324
    invoke-virtual {v13, v5}, Lx0/e;->c(Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    :goto_9
    invoke-virtual {v13}, Lx0/e;->p()Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    sget-object v13, Lh0/a;->b:Lh0/a;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 332
    .line 333
    if-ne v4, v13, :cond_12

    .line 334
    .line 335
    move-object v5, v4

    .line 336
    :cond_12
    if-ne v5, v3, :cond_13

    .line 337
    .line 338
    return-object v3

    .line 339
    :cond_13
    :goto_a
    const/4 v5, 0x1

    .line 340
    goto/16 :goto_4

    .line 341
    .line 342
    :cond_14
    const/4 v5, 0x1

    .line 343
    goto :goto_8

    .line 344
    :goto_b
    invoke-virtual {v12, v10}, LB0/a;->c(LA0/i;)V

    .line 345
    .line 346
    .line 347
    throw v0

    .line 348
    :goto_c
    monitor-exit p0

    .line 349
    throw v0
.end method

.method public final b(Ljava/lang/Object;Li0/b;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA0/g;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Le0/g;->a:Le0/g;

    .line 5
    .line 6
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)V
    .locals 9

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LB0/e;->a:LC0/x;

    .line 4
    .line 5
    :cond_0
    monitor-enter p0

    .line 6
    :try_start_0
    sget-object v0, LA0/g;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1, p1}, Lp0/h;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    goto/16 :goto_5

    .line 20
    .line 21
    :cond_1
    :try_start_1
    invoke-virtual {v0, p0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget p1, p0, LA0/g;->e:I

    .line 25
    .line 26
    and-int/lit8 v0, p1, 0x1

    .line 27
    .line 28
    if-nez v0, :cond_b

    .line 29
    .line 30
    add-int/lit8 p1, p1, 0x1

    .line 31
    .line 32
    iput p1, p0, LA0/g;->e:I

    .line 33
    .line 34
    iget-object v0, p0, LB0/a;->b:[LB0/b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    :goto_0
    check-cast v0, [LA0/i;

    .line 38
    .line 39
    if-eqz v0, :cond_9

    .line 40
    .line 41
    array-length v1, v0

    .line 42
    const/4 v2, 0x0

    .line 43
    :goto_1
    if-ge v2, v1, :cond_9

    .line 44
    .line 45
    aget-object v3, v0, v2

    .line 46
    .line 47
    if-eqz v3, :cond_8

    .line 48
    .line 49
    :goto_2
    sget-object v4, LA0/i;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 50
    .line 51
    invoke-virtual {v4, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    if-nez v5, :cond_2

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_2
    sget-object v6, LA0/h;->b:LC0/x;

    .line 59
    .line 60
    if-ne v5, v6, :cond_3

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    sget-object v7, LA0/h;->a:LC0/x;

    .line 64
    .line 65
    if-ne v5, v7, :cond_6

    .line 66
    .line 67
    :cond_4
    invoke-virtual {v4, v3, v5, v6}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    if-eqz v7, :cond_5

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_5
    invoke-virtual {v4, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    if-eq v7, v5, :cond_4

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_6
    invoke-virtual {v4, v3, v5, v7}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_7

    .line 86
    .line 87
    check-cast v5, Lx0/e;

    .line 88
    .line 89
    sget-object v3, Le0/g;->a:Le0/g;

    .line 90
    .line 91
    invoke-virtual {v5, v3}, Lx0/e;->c(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_7
    invoke-virtual {v4, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    if-eq v6, v5, :cond_6

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_8
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_9
    monitor-enter p0

    .line 106
    :try_start_2
    iget v0, p0, LA0/g;->e:I

    .line 107
    .line 108
    if-ne v0, p1, :cond_a

    .line 109
    .line 110
    add-int/lit8 p1, p1, 0x1

    .line 111
    .line 112
    iput p1, p0, LA0/g;->e:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 113
    .line 114
    monitor-exit p0

    .line 115
    goto :goto_5

    .line 116
    :catchall_0
    move-exception p1

    .line 117
    goto :goto_4

    .line 118
    :cond_a
    :try_start_3
    iget-object p1, p0, LB0/a;->b:[LB0/b;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 119
    .line 120
    monitor-exit p0

    .line 121
    move v8, v0

    .line 122
    move-object v0, p1

    .line 123
    move p1, v8

    .line 124
    goto :goto_0

    .line 125
    :goto_4
    monitor-exit p0

    .line 126
    throw p1

    .line 127
    :catchall_1
    move-exception p1

    .line 128
    goto :goto_6

    .line 129
    :cond_b
    add-int/lit8 p1, p1, 0x2

    .line 130
    .line 131
    :try_start_4
    iput p1, p0, LA0/g;->e:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 132
    .line 133
    monitor-exit p0

    .line 134
    :goto_5
    return-void

    .line 135
    :goto_6
    monitor-exit p0

    .line 136
    throw p1
.end method
