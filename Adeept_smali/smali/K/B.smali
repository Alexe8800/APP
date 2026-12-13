.class public final LK/B;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK/E;


# instance fields
.field public final b:LU/f;

.field public final c:Ljava/util/HashMap;

.field public final d:Ljava/util/HashMap;

.field public final e:LD0/i;


# direct methods
.method public constructor <init>(LU/f;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    .line 4
    .line 5
    new-instance v1, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v1, p0, LK/B;->c:Ljava/util/HashMap;

    .line 11
    .line 12
    new-instance v1, Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, LK/B;->d:Ljava/util/HashMap;

    .line 18
    .line 19
    new-instance v2, LD0/i;

    .line 20
    .line 21
    invoke-direct {v2}, LD0/i;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v2, p0, LK/B;->e:LD0/i;

    .line 25
    .line 26
    iput-object p1, p0, LK/B;->b:LU/f;

    .line 27
    .line 28
    sget-object p1, LK/K;->a:LK/G;

    .line 29
    .line 30
    new-instance p1, LK/J;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-boolean v0, p1, LK/J;->a:Z

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    new-array v2, v2, [LK/J;

    .line 39
    .line 40
    aput-object p1, v2, v0

    .line 41
    .line 42
    aget-object p1, v2, v0

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    const-wide v2, 0x100000104L

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v1, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/KeyEvent;LK/C;)V
    .locals 28

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v7, p2

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getScanCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-wide/16 v9, 0x0

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    move-wide v0, v9

    .line 20
    goto/16 :goto_1e

    .line 21
    .line 22
    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getScanCode()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    int-to-long v0, v0

    .line 27
    const-wide v2, 0x1100000000L

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    const-wide v4, 0xffffffffL

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    cmp-long v11, v0, v9

    .line 38
    .line 39
    if-nez v11, :cond_1

    .line 40
    .line 41
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    int-to-long v0, v0

    .line 46
    and-long/2addr v0, v4

    .line 47
    or-long/2addr v0, v2

    .line 48
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :goto_0
    move-object v11, v0

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    sget-object v11, LK/K;->a:LK/G;

    .line 55
    .line 56
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v11, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Ljava/lang/Long;

    .line 65
    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getScanCode()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    int-to-long v0, v0

    .line 74
    and-long/2addr v0, v4

    .line 75
    or-long/2addr v0, v2

    .line 76
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    goto :goto_0

    .line 81
    :goto_1
    sget-object v0, LK/K;->b:LK/G;

    .line 82
    .line 83
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    int-to-long v12, v1

    .line 88
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Ljava/lang/Long;

    .line 97
    .line 98
    if-eqz v0, :cond_3

    .line 99
    .line 100
    :goto_2
    move-object v12, v0

    .line 101
    goto :goto_3

    .line 102
    :cond_3
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    int-to-long v0, v0

    .line 107
    and-long/2addr v0, v4

    .line 108
    or-long/2addr v0, v2

    .line 109
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    goto :goto_2

    .line 114
    :goto_3
    new-instance v13, Ljava/util/ArrayList;

    .line 115
    .line 116
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 117
    .line 118
    .line 119
    sget-object v14, LK/K;->c:[LK/I;

    .line 120
    .line 121
    array-length v15, v14

    .line 122
    const/4 v3, 0x0

    .line 123
    :goto_4
    iget-object v4, v6, LK/B;->c:Ljava/util/HashMap;

    .line 124
    .line 125
    const/4 v1, 0x2

    .line 126
    if-ge v3, v15, :cond_1b

    .line 127
    .line 128
    aget-object v0, v14, v3

    .line 129
    .line 130
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getMetaState()I

    .line 131
    .line 132
    .line 133
    move-result v16

    .line 134
    iget v2, v0, LK/I;->a:I

    .line 135
    .line 136
    and-int v2, v16, v2

    .line 137
    .line 138
    if-eqz v2, :cond_4

    .line 139
    .line 140
    const/16 v16, 0x1

    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_4
    const/16 v16, 0x0

    .line 144
    .line 145
    :goto_5
    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    .line 146
    .line 147
    .line 148
    move-result-wide v17

    .line 149
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 150
    .line 151
    .line 152
    move-result-wide v19

    .line 153
    iget-object v2, v0, LK/I;->b:[LK/H;

    .line 154
    .line 155
    new-array v0, v1, [Z

    .line 156
    .line 157
    new-array v9, v1, [Ljava/lang/Boolean;

    .line 158
    .line 159
    const/4 v10, 0x0

    .line 160
    const/16 v21, 0x0

    .line 161
    .line 162
    :goto_6
    if-ge v10, v1, :cond_11

    .line 163
    .line 164
    aget-object v5, v2, v10

    .line 165
    .line 166
    move-object/from16 v24, v2

    .line 167
    .line 168
    iget-wide v1, v5, LK/H;->a:J

    .line 169
    .line 170
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    invoke-virtual {v4, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    aput-boolean v1, v0, v10

    .line 179
    .line 180
    move-object/from16 v25, v9

    .line 181
    .line 182
    iget-wide v8, v5, LK/H;->b:J

    .line 183
    .line 184
    cmp-long v2, v8, v17

    .line 185
    .line 186
    if-nez v2, :cond_e

    .line 187
    .line 188
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-lez v1, :cond_5

    .line 193
    .line 194
    const/4 v1, 0x1

    .line 195
    goto :goto_7

    .line 196
    :cond_5
    const/4 v1, 0x0

    .line 197
    :goto_7
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getAction()I

    .line 198
    .line 199
    .line 200
    move-result v2

    .line 201
    if-eqz v2, :cond_7

    .line 202
    .line 203
    const/4 v8, 0x1

    .line 204
    if-ne v2, v8, :cond_6

    .line 205
    .line 206
    const/4 v1, 0x2

    .line 207
    goto :goto_8

    .line 208
    :cond_6
    new-instance v0, Ljava/lang/AssertionError;

    .line 209
    .line 210
    const-string v1, "Unexpected event type"

    .line 211
    .line 212
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    throw v0

    .line 216
    :cond_7
    if-eqz v1, :cond_8

    .line 217
    .line 218
    const/4 v1, 0x3

    .line 219
    goto :goto_8

    .line 220
    :cond_8
    const/4 v1, 0x1

    .line 221
    :goto_8
    invoke-static {v1}, Lr/d;->a(I)I

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_d

    .line 226
    .line 227
    const/4 v2, 0x1

    .line 228
    if-eq v1, v2, :cond_c

    .line 229
    .line 230
    const/4 v2, 0x2

    .line 231
    if-eq v1, v2, :cond_9

    .line 232
    .line 233
    move-object/from16 v9, p1

    .line 234
    .line 235
    goto :goto_b

    .line 236
    :cond_9
    if-nez v16, :cond_a

    .line 237
    .line 238
    new-instance v1, LK/A;

    .line 239
    .line 240
    const/4 v8, 0x0

    .line 241
    move-object/from16 v9, p1

    .line 242
    .line 243
    invoke-direct {v1, v6, v5, v9, v8}, LK/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    goto :goto_9

    .line 250
    :cond_a
    move-object/from16 v9, p1

    .line 251
    .line 252
    :goto_9
    aget-boolean v1, v0, v10

    .line 253
    .line 254
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    aput-object v1, v25, v10

    .line 259
    .line 260
    :cond_b
    move-object/from16 v23, v0

    .line 261
    .line 262
    move/from16 v26, v3

    .line 263
    .line 264
    move-object/from16 v27, v4

    .line 265
    .line 266
    const/4 v9, 0x2

    .line 267
    :goto_a
    const/16 v21, 0x1

    .line 268
    .line 269
    goto :goto_e

    .line 270
    :cond_c
    move-object/from16 v9, p1

    .line 271
    .line 272
    const/4 v2, 0x2

    .line 273
    aget-boolean v1, v0, v10

    .line 274
    .line 275
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    aput-object v1, v25, v10

    .line 280
    .line 281
    :goto_b
    move-object/from16 v23, v0

    .line 282
    .line 283
    move/from16 v26, v3

    .line 284
    .line 285
    move-object/from16 v27, v4

    .line 286
    .line 287
    const/4 v9, 0x2

    .line 288
    goto :goto_e

    .line 289
    :cond_d
    move-object/from16 v9, p1

    .line 290
    .line 291
    const/4 v2, 0x2

    .line 292
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 293
    .line 294
    aput-object v1, v25, v10

    .line 295
    .line 296
    if-nez v16, :cond_b

    .line 297
    .line 298
    new-instance v8, LK/z;

    .line 299
    .line 300
    move-object/from16 v23, v0

    .line 301
    .line 302
    move-object v0, v8

    .line 303
    move-object/from16 v1, p0

    .line 304
    .line 305
    const/4 v9, 0x2

    .line 306
    move-object v2, v5

    .line 307
    move/from16 v26, v3

    .line 308
    .line 309
    move-object v5, v4

    .line 310
    move-wide/from16 v3, v19

    .line 311
    .line 312
    move-object/from16 v27, v5

    .line 313
    .line 314
    move-object/from16 v5, p1

    .line 315
    .line 316
    invoke-direct/range {v0 .. v5}, LK/z;-><init>(LK/B;LK/H;JLandroid/view/KeyEvent;)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v13, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    goto :goto_a

    .line 323
    :cond_e
    move-object/from16 v23, v0

    .line 324
    .line 325
    move/from16 v26, v3

    .line 326
    .line 327
    move-object/from16 v27, v4

    .line 328
    .line 329
    const/4 v9, 0x2

    .line 330
    if-nez v21, :cond_10

    .line 331
    .line 332
    if-eqz v1, :cond_f

    .line 333
    .line 334
    goto :goto_c

    .line 335
    :cond_f
    const/4 v5, 0x0

    .line 336
    goto :goto_d

    .line 337
    :cond_10
    :goto_c
    const/4 v5, 0x1

    .line 338
    :goto_d
    move/from16 v21, v5

    .line 339
    .line 340
    :goto_e
    add-int/lit8 v10, v10, 0x1

    .line 341
    .line 342
    move-object/from16 v0, v23

    .line 343
    .line 344
    move-object/from16 v2, v24

    .line 345
    .line 346
    move-object/from16 v9, v25

    .line 347
    .line 348
    move/from16 v3, v26

    .line 349
    .line 350
    move-object/from16 v4, v27

    .line 351
    .line 352
    const/4 v1, 0x2

    .line 353
    goto/16 :goto_6

    .line 354
    .line 355
    :cond_11
    move-object/from16 v23, v0

    .line 356
    .line 357
    move-object/from16 v24, v2

    .line 358
    .line 359
    move/from16 v26, v3

    .line 360
    .line 361
    move-object/from16 v25, v9

    .line 362
    .line 363
    const/4 v9, 0x2

    .line 364
    if-eqz v16, :cond_16

    .line 365
    .line 366
    const/4 v5, 0x0

    .line 367
    :goto_f
    if-ge v5, v9, :cond_14

    .line 368
    .line 369
    aget-object v0, v25, v5

    .line 370
    .line 371
    if-eqz v0, :cond_12

    .line 372
    .line 373
    goto :goto_10

    .line 374
    :cond_12
    if-eqz v21, :cond_13

    .line 375
    .line 376
    aget-boolean v0, v23, v5

    .line 377
    .line 378
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    aput-object v0, v25, v5

    .line 383
    .line 384
    goto :goto_10

    .line 385
    :cond_13
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 386
    .line 387
    aput-object v0, v25, v5

    .line 388
    .line 389
    const/16 v21, 0x1

    .line 390
    .line 391
    :goto_10
    add-int/lit8 v5, v5, 0x1

    .line 392
    .line 393
    goto :goto_f

    .line 394
    :cond_14
    if-nez v21, :cond_15

    .line 395
    .line 396
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 397
    .line 398
    const/4 v8, 0x0

    .line 399
    aput-object v0, v25, v8

    .line 400
    .line 401
    goto :goto_13

    .line 402
    :cond_15
    const/4 v8, 0x0

    .line 403
    goto :goto_13

    .line 404
    :cond_16
    const/4 v8, 0x0

    .line 405
    const/4 v5, 0x0

    .line 406
    :goto_11
    if-ge v5, v9, :cond_18

    .line 407
    .line 408
    aget-object v0, v25, v5

    .line 409
    .line 410
    if-eqz v0, :cond_17

    .line 411
    .line 412
    goto :goto_12

    .line 413
    :cond_17
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 414
    .line 415
    aput-object v0, v25, v5

    .line 416
    .line 417
    :goto_12
    add-int/lit8 v5, v5, 0x1

    .line 418
    .line 419
    goto :goto_11

    .line 420
    :cond_18
    :goto_13
    const/4 v10, 0x0

    .line 421
    :goto_14
    if-ge v10, v9, :cond_1a

    .line 422
    .line 423
    aget-boolean v0, v23, v10

    .line 424
    .line 425
    aget-object v1, v25, v10

    .line 426
    .line 427
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 428
    .line 429
    .line 430
    move-result v1

    .line 431
    if-eq v0, v1, :cond_19

    .line 432
    .line 433
    aget-object v0, v24, v10

    .line 434
    .line 435
    aget-object v1, v25, v10

    .line 436
    .line 437
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 438
    .line 439
    .line 440
    move-result v1

    .line 441
    iget-wide v2, v0, LK/H;->b:J

    .line 442
    .line 443
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    iget-wide v3, v0, LK/H;->a:J

    .line 448
    .line 449
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 450
    .line 451
    .line 452
    move-result-object v3

    .line 453
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getEventTime()J

    .line 454
    .line 455
    .line 456
    move-result-wide v4

    .line 457
    move-object/from16 v0, p0

    .line 458
    .line 459
    invoke-virtual/range {v0 .. v5}, LK/B;->c(ZLjava/lang/Long;Ljava/lang/Long;J)V

    .line 460
    .line 461
    .line 462
    :cond_19
    add-int/lit8 v10, v10, 0x1

    .line 463
    .line 464
    goto :goto_14

    .line 465
    :cond_1a
    add-int/lit8 v3, v26, 0x1

    .line 466
    .line 467
    const-wide/16 v9, 0x0

    .line 468
    .line 469
    goto/16 :goto_4

    .line 470
    .line 471
    :cond_1b
    move-object/from16 v27, v4

    .line 472
    .line 473
    const/4 v8, 0x0

    .line 474
    const/4 v9, 0x2

    .line 475
    iget-object v10, v6, LK/B;->d:Ljava/util/HashMap;

    .line 476
    .line 477
    invoke-virtual {v10}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 482
    .line 483
    .line 484
    move-result-object v14

    .line 485
    :goto_15
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 486
    .line 487
    .line 488
    move-result v0

    .line 489
    if-eqz v0, :cond_21

    .line 490
    .line 491
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    move-object v15, v0

    .line 496
    check-cast v15, LK/J;

    .line 497
    .line 498
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getMetaState()I

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 503
    .line 504
    .line 505
    const/high16 v1, 0x100000

    .line 506
    .line 507
    and-int/2addr v0, v1

    .line 508
    if-eqz v0, :cond_1c

    .line 509
    .line 510
    const/4 v5, 0x1

    .line 511
    goto :goto_16

    .line 512
    :cond_1c
    const/4 v5, 0x0

    .line 513
    :goto_16
    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    .line 514
    .line 515
    .line 516
    move-result-wide v0

    .line 517
    const-wide v2, 0x100000104L

    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 523
    .line 524
    .line 525
    move-result-object v16

    .line 526
    cmp-long v4, v2, v0

    .line 527
    .line 528
    if-nez v4, :cond_1e

    .line 529
    .line 530
    :cond_1d
    move-object/from16 v8, v27

    .line 531
    .line 532
    goto :goto_17

    .line 533
    :cond_1e
    iget-boolean v0, v15, LK/J;->a:Z

    .line 534
    .line 535
    if-eq v0, v5, :cond_1d

    .line 536
    .line 537
    const-wide/32 v17, 0x70039

    .line 538
    .line 539
    .line 540
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    move-object/from16 v4, v27

    .line 545
    .line 546
    invoke-virtual {v4, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 547
    .line 548
    .line 549
    move-result v19

    .line 550
    xor-int/lit8 v1, v19, 0x1

    .line 551
    .line 552
    if-nez v19, :cond_1f

    .line 553
    .line 554
    iget-boolean v0, v15, LK/J;->a:Z

    .line 555
    .line 556
    const/4 v2, 0x1

    .line 557
    xor-int/2addr v0, v2

    .line 558
    iput-boolean v0, v15, LK/J;->a:Z

    .line 559
    .line 560
    :cond_1f
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 561
    .line 562
    .line 563
    move-result-object v3

    .line 564
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getEventTime()J

    .line 565
    .line 566
    .line 567
    move-result-wide v21

    .line 568
    move-object/from16 v0, p0

    .line 569
    .line 570
    move-object/from16 v2, v16

    .line 571
    .line 572
    move-object v8, v4

    .line 573
    move-wide/from16 v4, v21

    .line 574
    .line 575
    invoke-virtual/range {v0 .. v5}, LK/B;->c(ZLjava/lang/Long;Ljava/lang/Long;J)V

    .line 576
    .line 577
    .line 578
    if-eqz v19, :cond_20

    .line 579
    .line 580
    iget-boolean v0, v15, LK/J;->a:Z

    .line 581
    .line 582
    const/4 v1, 0x1

    .line 583
    xor-int/2addr v0, v1

    .line 584
    iput-boolean v0, v15, LK/J;->a:Z

    .line 585
    .line 586
    :cond_20
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 587
    .line 588
    .line 589
    move-result-object v3

    .line 590
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getEventTime()J

    .line 591
    .line 592
    .line 593
    move-result-wide v4

    .line 594
    move-object/from16 v0, p0

    .line 595
    .line 596
    move/from16 v1, v19

    .line 597
    .line 598
    move-object/from16 v2, v16

    .line 599
    .line 600
    invoke-virtual/range {v0 .. v5}, LK/B;->c(ZLjava/lang/Long;Ljava/lang/Long;J)V

    .line 601
    .line 602
    .line 603
    :goto_17
    move-object/from16 v27, v8

    .line 604
    .line 605
    const/4 v8, 0x0

    .line 606
    goto :goto_15

    .line 607
    :cond_21
    move-object/from16 v8, v27

    .line 608
    .line 609
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getAction()I

    .line 610
    .line 611
    .line 612
    move-result v0

    .line 613
    if-eqz v0, :cond_23

    .line 614
    .line 615
    const/4 v1, 0x1

    .line 616
    if-eq v0, v1, :cond_22

    .line 617
    .line 618
    :goto_18
    const-wide/16 v0, 0x0

    .line 619
    .line 620
    goto :goto_1e

    .line 621
    :cond_22
    const/4 v14, 0x0

    .line 622
    goto :goto_19

    .line 623
    :cond_23
    const/4 v14, 0x1

    .line 624
    :goto_19
    invoke-virtual {v8, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 625
    .line 626
    .line 627
    move-result-object v0

    .line 628
    move-object v2, v0

    .line 629
    check-cast v2, Ljava/lang/Long;

    .line 630
    .line 631
    const/4 v8, 0x0

    .line 632
    if-eqz v14, :cond_27

    .line 633
    .line 634
    if-nez v2, :cond_24

    .line 635
    .line 636
    :goto_1a
    const/4 v2, 0x1

    .line 637
    goto :goto_1b

    .line 638
    :cond_24
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 639
    .line 640
    .line 641
    move-result v0

    .line 642
    if-lez v0, :cond_25

    .line 643
    .line 644
    const/4 v2, 0x3

    .line 645
    goto :goto_1b

    .line 646
    :cond_25
    const/4 v1, 0x0

    .line 647
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getEventTime()J

    .line 648
    .line 649
    .line 650
    move-result-wide v4

    .line 651
    move-object/from16 v0, p0

    .line 652
    .line 653
    move-object v3, v11

    .line 654
    invoke-virtual/range {v0 .. v5}, LK/B;->c(ZLjava/lang/Long;Ljava/lang/Long;J)V

    .line 655
    .line 656
    .line 657
    goto :goto_1a

    .line 658
    :goto_1b
    iget-object v0, v6, LK/B;->e:LD0/i;

    .line 659
    .line 660
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getUnicodeChar()I

    .line 661
    .line 662
    .line 663
    move-result v1

    .line 664
    invoke-virtual {v0, v1}, LD0/i;->a(I)Ljava/lang/Character;

    .line 665
    .line 666
    .line 667
    move-result-object v0

    .line 668
    invoke-virtual {v0}, Ljava/lang/Character;->charValue()C

    .line 669
    .line 670
    .line 671
    move-result v0

    .line 672
    if-eqz v0, :cond_26

    .line 673
    .line 674
    new-instance v1, Ljava/lang/StringBuilder;

    .line 675
    .line 676
    const-string v3, ""

    .line 677
    .line 678
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 679
    .line 680
    .line 681
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 682
    .line 683
    .line 684
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 685
    .line 686
    .line 687
    move-result-object v0

    .line 688
    goto :goto_1c

    .line 689
    :cond_26
    move-object v0, v8

    .line 690
    :goto_1c
    move-object v1, v0

    .line 691
    const/4 v0, 0x1

    .line 692
    :goto_1d
    const/4 v3, 0x3

    .line 693
    goto :goto_1f

    .line 694
    :cond_27
    if-nez v2, :cond_28

    .line 695
    .line 696
    goto :goto_18

    .line 697
    :goto_1e
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 698
    .line 699
    .line 700
    move-result-object v2

    .line 701
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 702
    .line 703
    .line 704
    move-result-object v3

    .line 705
    const-wide/16 v4, 0x0

    .line 706
    .line 707
    const/4 v1, 0x1

    .line 708
    move-object/from16 v0, p0

    .line 709
    .line 710
    invoke-virtual/range {v0 .. v5}, LK/B;->c(ZLjava/lang/Long;Ljava/lang/Long;J)V

    .line 711
    .line 712
    .line 713
    const/4 v0, 0x1

    .line 714
    invoke-virtual {v7, v0}, LK/C;->a(Z)V

    .line 715
    .line 716
    .line 717
    goto/16 :goto_22

    .line 718
    .line 719
    :cond_28
    const/4 v0, 0x1

    .line 720
    move-object v1, v8

    .line 721
    const/4 v2, 0x2

    .line 722
    goto :goto_1d

    .line 723
    :goto_1f
    if-eq v2, v3, :cond_2a

    .line 724
    .line 725
    if-eqz v14, :cond_29

    .line 726
    .line 727
    move-object v8, v12

    .line 728
    :cond_29
    invoke-virtual {v6, v11, v8}, LK/B;->d(Ljava/lang/Long;Ljava/lang/Long;)V

    .line 729
    .line 730
    .line 731
    :cond_2a
    if-ne v2, v0, :cond_2b

    .line 732
    .line 733
    invoke-virtual {v10, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 734
    .line 735
    .line 736
    move-result-object v3

    .line 737
    check-cast v3, LK/J;

    .line 738
    .line 739
    if-eqz v3, :cond_2b

    .line 740
    .line 741
    iget-boolean v4, v3, LK/J;->a:Z

    .line 742
    .line 743
    xor-int/2addr v4, v0

    .line 744
    iput-boolean v4, v3, LK/J;->a:Z

    .line 745
    .line 746
    :cond_2b
    new-instance v0, LK/x;

    .line 747
    .line 748
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 749
    .line 750
    .line 751
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getSource()I

    .line 752
    .line 753
    .line 754
    move-result v3

    .line 755
    const/16 v4, 0x201

    .line 756
    .line 757
    if-eq v3, v4, :cond_2f

    .line 758
    .line 759
    const/16 v4, 0x401

    .line 760
    .line 761
    if-eq v3, v4, :cond_2e

    .line 762
    .line 763
    const v4, 0x1000010

    .line 764
    .line 765
    .line 766
    if-eq v3, v4, :cond_2d

    .line 767
    .line 768
    const v4, 0x2000001

    .line 769
    .line 770
    .line 771
    if-eq v3, v4, :cond_2c

    .line 772
    .line 773
    const/4 v3, 0x1

    .line 774
    iput v3, v0, LK/x;->f:I

    .line 775
    .line 776
    goto :goto_20

    .line 777
    :cond_2c
    const/4 v3, 0x5

    .line 778
    iput v3, v0, LK/x;->f:I

    .line 779
    .line 780
    goto :goto_20

    .line 781
    :cond_2d
    const/4 v3, 0x4

    .line 782
    iput v3, v0, LK/x;->f:I

    .line 783
    .line 784
    goto :goto_20

    .line 785
    :cond_2e
    const/4 v3, 0x3

    .line 786
    iput v3, v0, LK/x;->f:I

    .line 787
    .line 788
    goto :goto_20

    .line 789
    :cond_2f
    iput v9, v0, LK/x;->f:I

    .line 790
    .line 791
    :goto_20
    invoke-virtual/range {p1 .. p1}, Landroid/view/KeyEvent;->getEventTime()J

    .line 792
    .line 793
    .line 794
    move-result-wide v3

    .line 795
    iput-wide v3, v0, LK/x;->a:J

    .line 796
    .line 797
    iput v2, v0, LK/x;->b:I

    .line 798
    .line 799
    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    .line 800
    .line 801
    .line 802
    move-result-wide v2

    .line 803
    iput-wide v2, v0, LK/x;->d:J

    .line 804
    .line 805
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 806
    .line 807
    .line 808
    move-result-wide v2

    .line 809
    iput-wide v2, v0, LK/x;->c:J

    .line 810
    .line 811
    iput-object v1, v0, LK/x;->g:Ljava/lang/String;

    .line 812
    .line 813
    const/4 v1, 0x0

    .line 814
    iput-boolean v1, v0, LK/x;->e:Z

    .line 815
    .line 816
    invoke-virtual {v6, v0, v7}, LK/B;->b(LK/x;LK/C;)V

    .line 817
    .line 818
    .line 819
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 820
    .line 821
    .line 822
    move-result-object v0

    .line 823
    :goto_21
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 824
    .line 825
    .line 826
    move-result v1

    .line 827
    if-eqz v1, :cond_30

    .line 828
    .line 829
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 830
    .line 831
    .line 832
    move-result-object v1

    .line 833
    check-cast v1, Ljava/lang/Runnable;

    .line 834
    .line 835
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    .line 836
    .line 837
    .line 838
    goto :goto_21

    .line 839
    :cond_30
    :goto_22
    return-void
.end method

.method public final b(LK/x;LK/C;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    move-object v1, v0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v1, LK/y;

    .line 7
    .line 8
    invoke-direct {v1, p2}, LK/y;-><init>(LK/C;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    :try_start_0
    iget-object p2, p1, LK/x;->g:Ljava/lang/String;

    .line 12
    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    const-string v0, "UTF-8"

    .line 17
    .line 18
    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 19
    .line 20
    .line 21
    move-result-object v0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    :goto_1
    if-nez v0, :cond_2

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    array-length p2, v0

    .line 27
    :goto_2
    add-int/lit8 v2, p2, 0x38

    .line 28
    .line 29
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    sget-object v3, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 36
    .line 37
    .line 38
    int-to-long v3, p2

    .line 39
    invoke-virtual {v2, v3, v4}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 40
    .line 41
    .line 42
    iget-wide v3, p1, LK/x;->a:J

    .line 43
    .line 44
    invoke-virtual {v2, v3, v4}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 45
    .line 46
    .line 47
    iget p2, p1, LK/x;->b:I

    .line 48
    .line 49
    const/4 v3, 0x1

    .line 50
    if-eq p2, v3, :cond_5

    .line 51
    .line 52
    const/4 v3, 0x2

    .line 53
    if-eq p2, v3, :cond_4

    .line 54
    .line 55
    const/4 v3, 0x3

    .line 56
    if-ne p2, v3, :cond_3

    .line 57
    .line 58
    const-wide/16 v3, 0x2

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    const/4 p1, 0x0

    .line 62
    throw p1

    .line 63
    :cond_4
    const-wide/16 v3, 0x1

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_5
    const-wide/16 v3, 0x0

    .line 67
    .line 68
    :goto_3
    invoke-virtual {v2, v3, v4}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 69
    .line 70
    .line 71
    iget-wide v3, p1, LK/x;->c:J

    .line 72
    .line 73
    invoke-virtual {v2, v3, v4}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 74
    .line 75
    .line 76
    iget-wide v3, p1, LK/x;->d:J

    .line 77
    .line 78
    invoke-virtual {v2, v3, v4}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 79
    .line 80
    .line 81
    iget-boolean p2, p1, LK/x;->e:Z

    .line 82
    .line 83
    if-eqz p2, :cond_6

    .line 84
    .line 85
    const-wide/16 v3, 0x1

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    const-wide/16 v3, 0x0

    .line 89
    .line 90
    :goto_4
    invoke-virtual {v2, v3, v4}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 91
    .line 92
    .line 93
    iget p1, p1, LK/x;->f:I

    .line 94
    .line 95
    const/4 p2, 0x1

    .line 96
    if-eq p1, p2, :cond_b

    .line 97
    .line 98
    const/4 p2, 0x2

    .line 99
    if-eq p1, p2, :cond_a

    .line 100
    .line 101
    const/4 p2, 0x3

    .line 102
    if-eq p1, p2, :cond_9

    .line 103
    .line 104
    const/4 p2, 0x4

    .line 105
    if-eq p1, p2, :cond_8

    .line 106
    .line 107
    const/4 p2, 0x5

    .line 108
    if-ne p1, p2, :cond_7

    .line 109
    .line 110
    const-wide/16 p1, 0x4

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_7
    const/4 p1, 0x0

    .line 114
    throw p1

    .line 115
    :cond_8
    const-wide/16 p1, 0x3

    .line 116
    .line 117
    goto :goto_5

    .line 118
    :cond_9
    const-wide/16 p1, 0x2

    .line 119
    .line 120
    goto :goto_5

    .line 121
    :cond_a
    const-wide/16 p1, 0x1

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_b
    const-wide/16 p1, 0x0

    .line 125
    .line 126
    :goto_5
    invoke-virtual {v2, p1, p2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 127
    .line 128
    .line 129
    if-eqz v0, :cond_c

    .line 130
    .line 131
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 132
    .line 133
    .line 134
    :cond_c
    iget-object p1, p0, LK/B;->b:LU/f;

    .line 135
    .line 136
    const-string p2, "flutter/keydata"

    .line 137
    .line 138
    invoke-interface {p1, p2, v2, v1}, LU/f;->a(Ljava/lang/String;Ljava/nio/ByteBuffer;LU/e;)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :catch_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 143
    .line 144
    const-string p2, "UTF-8 not supported"

    .line 145
    .line 146
    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    throw p1
.end method

.method public final c(ZLjava/lang/Long;Ljava/lang/Long;J)V
    .locals 5

    .line 1
    new-instance v0, LK/x;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-wide p4, v0, LK/x;->a:J

    .line 7
    .line 8
    const/4 p4, 0x1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p5, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p5, 0x2

    .line 14
    :goto_0
    iput p5, v0, LK/x;->b:I

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    iput-wide v1, v0, LK/x;->d:J

    .line 21
    .line 22
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    iput-wide v1, v0, LK/x;->c:J

    .line 27
    .line 28
    const/4 p5, 0x0

    .line 29
    iput-object p5, v0, LK/x;->g:Ljava/lang/String;

    .line 30
    .line 31
    iput-boolean p4, v0, LK/x;->e:Z

    .line 32
    .line 33
    iput p4, v0, LK/x;->f:I

    .line 34
    .line 35
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 36
    .line 37
    .line 38
    move-result-wide v1

    .line 39
    const-wide/16 v3, 0x0

    .line 40
    .line 41
    cmp-long p4, v1, v3

    .line 42
    .line 43
    if-eqz p4, :cond_2

    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 46
    .line 47
    .line 48
    move-result-wide v1

    .line 49
    cmp-long p4, v1, v3

    .line 50
    .line 51
    if-eqz p4, :cond_2

    .line 52
    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    move-object p2, p5

    .line 57
    :goto_1
    invoke-virtual {p0, p3, p2}, LK/B;->d(Ljava/lang/Long;Ljava/lang/Long;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    invoke-virtual {p0, v0, p5}, LK/B;->b(LK/x;LK/C;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final d(Ljava/lang/Long;Ljava/lang/Long;)V
    .locals 1

    .line 1
    iget-object v0, p0, LK/B;->c:Ljava/util/HashMap;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/lang/Long;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 15
    .line 16
    const-string p2, "The key was not empty"

    .line 17
    .line 18
    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Ljava/lang/Long;

    .line 27
    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    :goto_0
    return-void

    .line 31
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 32
    .line 33
    const-string p2, "The key was empty"

    .line 34
    .line 35
    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    throw p1
.end method
