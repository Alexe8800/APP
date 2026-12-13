.class public final Lz0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx0/d0;


# instance fields
.field public b:Ljava/lang/Object;

.field public c:Lx0/e;

.field public final synthetic d:Lz0/c;


# direct methods
.method public constructor <init>(Lz0/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/a;->d:Lz0/c;

    .line 5
    .line 6
    sget-object p1, Lz0/e;->p:LC0/x;

    .line 7
    .line 8
    iput-object p1, p0, Lz0/a;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Lz0/k;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/a;->c:Lx0/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lx0/e;->a(Lz0/k;I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final b(LA0/e;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    sget-object v0, Lz0/c;->i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 4
    .line 5
    iget-object v8, v7, Lz0/a;->d:Lz0/c;

    .line 6
    .line 7
    invoke-virtual {v0, v8}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lz0/k;

    .line 12
    .line 13
    :cond_0
    :goto_0
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget-object v1, Lz0/c;->d:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 17
    .line 18
    invoke-virtual {v1, v8}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->get(Ljava/lang/Object;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    const/4 v9, 0x1

    .line 23
    invoke-virtual {v8, v1, v2, v9}, Lz0/c;->o(JZ)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    sget-object v0, Lz0/e;->l:LC0/x;

    .line 30
    .line 31
    iput-object v0, v7, Lz0/a;->b:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-virtual {v8}, Lz0/c;->k()Ljava/lang/Throwable;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 40
    .line 41
    goto/16 :goto_6

    .line 42
    .line 43
    :cond_1
    sget v1, LC0/w;->a:I

    .line 44
    .line 45
    throw v0

    .line 46
    :cond_2
    sget-object v1, Lz0/c;->e:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 47
    .line 48
    invoke-virtual {v1, v8}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    .line 49
    .line 50
    .line 51
    move-result-wide v10

    .line 52
    sget v1, Lz0/e;->b:I

    .line 53
    .line 54
    int-to-long v1, v1

    .line 55
    div-long v3, v10, v1

    .line 56
    .line 57
    rem-long v1, v10, v1

    .line 58
    .line 59
    long-to-int v12, v1

    .line 60
    iget-wide v1, v0, LC0/v;->c:J

    .line 61
    .line 62
    cmp-long v5, v1, v3

    .line 63
    .line 64
    if-eqz v5, :cond_4

    .line 65
    .line 66
    invoke-virtual {v8, v3, v4, v0}, Lz0/c;->i(JLz0/k;)Lz0/k;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    if-nez v1, :cond_3

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    move-object v0, v1

    .line 74
    :cond_4
    const/4 v6, 0x0

    .line 75
    move-object v1, v8

    .line 76
    move-object v2, v0

    .line 77
    move v3, v12

    .line 78
    move-wide v4, v10

    .line 79
    invoke-virtual/range {v1 .. v6}, Lz0/c;->w(Lz0/k;IJLz0/a;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    sget-object v13, Lz0/e;->m:LC0/x;

    .line 84
    .line 85
    if-eq v1, v13, :cond_14

    .line 86
    .line 87
    sget-object v14, Lz0/e;->o:LC0/x;

    .line 88
    .line 89
    if-ne v1, v14, :cond_5

    .line 90
    .line 91
    invoke-virtual {v8}, Lz0/c;->m()J

    .line 92
    .line 93
    .line 94
    move-result-wide v1

    .line 95
    cmp-long v3, v10, v1

    .line 96
    .line 97
    if-gez v3, :cond_0

    .line 98
    .line 99
    invoke-virtual {v0}, LC0/d;->a()V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_5
    sget-object v2, Lz0/e;->n:LC0/x;

    .line 104
    .line 105
    if-ne v1, v2, :cond_13

    .line 106
    .line 107
    iget-object v15, v7, Lz0/a;->d:Lz0/c;

    .line 108
    .line 109
    invoke-static/range {p1 .. p1}, La/a;->m(Lg0/d;)Lg0/d;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-static {v1}, Lx0/t;->b(Lg0/d;)Lx0/e;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    :try_start_0
    iput-object v6, v7, Lz0/a;->c:Lx0/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 118
    .line 119
    move-object v1, v15

    .line 120
    move-object v2, v0

    .line 121
    move v3, v12

    .line 122
    move-wide v4, v10

    .line 123
    move-object v9, v6

    .line 124
    move-object/from16 v6, p0

    .line 125
    .line 126
    :try_start_1
    invoke-virtual/range {v1 .. v6}, Lz0/c;->w(Lz0/k;IJLz0/a;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    if-ne v1, v13, :cond_6

    .line 131
    .line 132
    invoke-virtual {v7, v0, v12}, Lz0/a;->a(Lz0/k;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 133
    .line 134
    .line 135
    goto/16 :goto_4

    .line 136
    .line 137
    :cond_6
    const/4 v12, 0x0

    .line 138
    iget-object v13, v9, Lx0/e;->f:Lg0/i;

    .line 139
    .line 140
    iget-object v6, v15, Lz0/c;->c:Lo0/l;

    .line 141
    .line 142
    if-ne v1, v14, :cond_11

    .line 143
    .line 144
    :try_start_2
    invoke-virtual {v15}, Lz0/c;->m()J

    .line 145
    .line 146
    .line 147
    move-result-wide v1

    .line 148
    cmp-long v3, v10, v1

    .line 149
    .line 150
    if-gez v3, :cond_7

    .line 151
    .line 152
    invoke-virtual {v0}, LC0/d;->a()V

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    :catchall_0
    move-exception v0

    .line 157
    goto/16 :goto_5

    .line 158
    .line 159
    :cond_7
    :goto_1
    sget-object v0, Lz0/c;->i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 160
    .line 161
    invoke-virtual {v0, v15}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    check-cast v0, Lz0/k;

    .line 166
    .line 167
    :goto_2
    sget-object v1, Lz0/c;->d:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 168
    .line 169
    invoke-virtual {v1, v15}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->get(Ljava/lang/Object;)J

    .line 170
    .line 171
    .line 172
    move-result-wide v1

    .line 173
    const/4 v10, 0x1

    .line 174
    invoke-virtual {v15, v1, v2, v10}, Lz0/c;->o(JZ)Z

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    if-eqz v1, :cond_9

    .line 179
    .line 180
    iget-object v0, v7, Lz0/a;->c:Lx0/e;

    .line 181
    .line 182
    invoke-static {v0}, Lp0/h;->b(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    iput-object v12, v7, Lz0/a;->c:Lx0/e;

    .line 186
    .line 187
    sget-object v1, Lz0/e;->l:LC0/x;

    .line 188
    .line 189
    iput-object v1, v7, Lz0/a;->b:Ljava/lang/Object;

    .line 190
    .line 191
    invoke-virtual {v8}, Lz0/c;->k()Ljava/lang/Throwable;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    if-nez v1, :cond_8

    .line 196
    .line 197
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 198
    .line 199
    invoke-virtual {v0, v1}, Lx0/e;->c(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    goto/16 :goto_4

    .line 203
    .line 204
    :cond_8
    invoke-static {v1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-virtual {v0, v1}, Lx0/e;->c(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    goto/16 :goto_4

    .line 212
    .line 213
    :cond_9
    sget-object v1, Lz0/c;->e:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 214
    .line 215
    invoke-virtual {v1, v15}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    .line 216
    .line 217
    .line 218
    move-result-wide v16

    .line 219
    sget v1, Lz0/e;->b:I

    .line 220
    .line 221
    int-to-long v1, v1

    .line 222
    div-long v3, v16, v1

    .line 223
    .line 224
    rem-long v1, v16, v1

    .line 225
    .line 226
    long-to-int v11, v1

    .line 227
    iget-wide v1, v0, LC0/v;->c:J

    .line 228
    .line 229
    cmp-long v5, v1, v3

    .line 230
    .line 231
    if-eqz v5, :cond_b

    .line 232
    .line 233
    invoke-virtual {v15, v3, v4, v0}, Lz0/c;->i(JLz0/k;)Lz0/k;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    if-nez v1, :cond_a

    .line 238
    .line 239
    goto :goto_2

    .line 240
    :cond_a
    move-object v0, v1

    .line 241
    :cond_b
    move-object v1, v15

    .line 242
    move-object v2, v0

    .line 243
    move v3, v11

    .line 244
    move-wide/from16 v4, v16

    .line 245
    .line 246
    move-object v14, v6

    .line 247
    move-object/from16 v6, p0

    .line 248
    .line 249
    invoke-virtual/range {v1 .. v6}, Lz0/c;->w(Lz0/k;IJLz0/a;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    sget-object v2, Lz0/e;->m:LC0/x;

    .line 254
    .line 255
    if-ne v1, v2, :cond_c

    .line 256
    .line 257
    invoke-virtual {v7, v0, v11}, Lz0/a;->a(Lz0/k;I)V

    .line 258
    .line 259
    .line 260
    goto :goto_4

    .line 261
    :cond_c
    sget-object v2, Lz0/e;->o:LC0/x;

    .line 262
    .line 263
    if-ne v1, v2, :cond_e

    .line 264
    .line 265
    invoke-virtual {v15}, Lz0/c;->m()J

    .line 266
    .line 267
    .line 268
    move-result-wide v1

    .line 269
    cmp-long v3, v16, v1

    .line 270
    .line 271
    if-gez v3, :cond_d

    .line 272
    .line 273
    invoke-virtual {v0}, LC0/d;->a()V

    .line 274
    .line 275
    .line 276
    :cond_d
    move-object v6, v14

    .line 277
    goto :goto_2

    .line 278
    :cond_e
    sget-object v2, Lz0/e;->n:LC0/x;

    .line 279
    .line 280
    if-eq v1, v2, :cond_10

    .line 281
    .line 282
    invoke-virtual {v0}, LC0/d;->a()V

    .line 283
    .line 284
    .line 285
    iput-object v1, v7, Lz0/a;->b:Ljava/lang/Object;

    .line 286
    .line 287
    iput-object v12, v7, Lz0/a;->c:Lx0/e;

    .line 288
    .line 289
    if-eqz v14, :cond_f

    .line 290
    .line 291
    new-instance v12, LC0/q;

    .line 292
    .line 293
    invoke-direct {v12, v14, v1, v13}, LC0/q;-><init>(Lo0/l;Ljava/lang/Object;Lg0/i;)V

    .line 294
    .line 295
    .line 296
    :cond_f
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 297
    .line 298
    iget v1, v9, Lx0/x;->d:I

    .line 299
    .line 300
    :goto_3
    invoke-virtual {v9, v0, v1, v12}, Lx0/e;->v(Ljava/lang/Object;ILo0/l;)V

    .line 301
    .line 302
    .line 303
    goto :goto_4

    .line 304
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 305
    .line 306
    const-string v1, "unexpected"

    .line 307
    .line 308
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    throw v0

    .line 312
    :cond_11
    move-object v14, v6

    .line 313
    invoke-virtual {v0}, LC0/d;->a()V

    .line 314
    .line 315
    .line 316
    iput-object v1, v7, Lz0/a;->b:Ljava/lang/Object;

    .line 317
    .line 318
    iput-object v12, v7, Lz0/a;->c:Lx0/e;

    .line 319
    .line 320
    if-eqz v14, :cond_12

    .line 321
    .line 322
    new-instance v12, LC0/q;

    .line 323
    .line 324
    invoke-direct {v12, v14, v1, v13}, LC0/q;-><init>(Lo0/l;Ljava/lang/Object;Lg0/i;)V

    .line 325
    .line 326
    .line 327
    :cond_12
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 328
    .line 329
    iget v1, v9, Lx0/x;->d:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 330
    .line 331
    goto :goto_3

    .line 332
    :goto_4
    invoke-virtual {v9}, Lx0/e;->p()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    return-object v0

    .line 337
    :catchall_1
    move-exception v0

    .line 338
    move-object v9, v6

    .line 339
    :goto_5
    invoke-virtual {v9}, Lx0/e;->u()V

    .line 340
    .line 341
    .line 342
    throw v0

    .line 343
    :cond_13
    invoke-virtual {v0}, LC0/d;->a()V

    .line 344
    .line 345
    .line 346
    iput-object v1, v7, Lz0/a;->b:Ljava/lang/Object;

    .line 347
    .line 348
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 349
    .line 350
    :goto_6
    return-object v0

    .line 351
    :cond_14
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 352
    .line 353
    const-string v1, "unreachable"

    .line 354
    .line 355
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    throw v0
.end method
