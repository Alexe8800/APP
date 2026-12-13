.class public final Lio/flutter/view/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/k;
.implements LL/l;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/flutter/view/b;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/nio/ByteBuffer;[Ljava/lang/String;[Ljava/nio/ByteBuffer;)V
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 6
    .line 7
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    .line 10
    array-length v2, v1

    .line 11
    const/4 v4, 0x0

    .line 12
    :goto_0
    if-ge v4, v2, :cond_0

    .line 13
    .line 14
    aget-object v5, v1, v4

    .line 15
    .line 16
    sget-object v6, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 17
    .line 18
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v4, v4, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object/from16 v4, p0

    .line 25
    .line 26
    iget-object v2, v4, Lio/flutter/view/b;->a:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v2, Lio/flutter/view/k;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    new-instance v5, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    :goto_1
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    const/16 v7, 0x10

    .line 43
    .line 44
    const/4 v8, -0x1

    .line 45
    const/4 v9, 0x1

    .line 46
    const/4 v11, 0x2

    .line 47
    iget-object v12, v2, Lio/flutter/view/k;->e:Lio/flutter/plugin/platform/n;

    .line 48
    .line 49
    const/4 v13, 0x0

    .line 50
    if-eqz v6, :cond_15

    .line 51
    .line 52
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    invoke-virtual {v2, v6}, Lio/flutter/view/k;->c(I)Lio/flutter/view/h;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    iput-boolean v9, v6, Lio/flutter/view/h;->B:Z

    .line 61
    .line 62
    iget-object v14, v6, Lio/flutter/view/h;->r:Ljava/lang/String;

    .line 63
    .line 64
    iput-object v14, v6, Lio/flutter/view/h;->H:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v14, v6, Lio/flutter/view/h;->p:Ljava/lang/String;

    .line 67
    .line 68
    iput-object v14, v6, Lio/flutter/view/h;->I:Ljava/lang/String;

    .line 69
    .line 70
    iget v14, v6, Lio/flutter/view/h;->c:I

    .line 71
    .line 72
    iput v14, v6, Lio/flutter/view/h;->C:I

    .line 73
    .line 74
    iget v14, v6, Lio/flutter/view/h;->d:I

    .line 75
    .line 76
    iput v14, v6, Lio/flutter/view/h;->D:I

    .line 77
    .line 78
    iget v14, v6, Lio/flutter/view/h;->g:I

    .line 79
    .line 80
    iput v14, v6, Lio/flutter/view/h;->E:I

    .line 81
    .line 82
    iget v14, v6, Lio/flutter/view/h;->h:I

    .line 83
    .line 84
    iput v14, v6, Lio/flutter/view/h;->F:I

    .line 85
    .line 86
    iget v14, v6, Lio/flutter/view/h;->l:F

    .line 87
    .line 88
    iput v14, v6, Lio/flutter/view/h;->G:F

    .line 89
    .line 90
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 91
    .line 92
    .line 93
    move-result v14

    .line 94
    iput v14, v6, Lio/flutter/view/h;->c:I

    .line 95
    .line 96
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 97
    .line 98
    .line 99
    move-result v14

    .line 100
    iput v14, v6, Lio/flutter/view/h;->d:I

    .line 101
    .line 102
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 103
    .line 104
    .line 105
    move-result v14

    .line 106
    iput v14, v6, Lio/flutter/view/h;->e:I

    .line 107
    .line 108
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 109
    .line 110
    .line 111
    move-result v14

    .line 112
    iput v14, v6, Lio/flutter/view/h;->f:I

    .line 113
    .line 114
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 115
    .line 116
    .line 117
    move-result v14

    .line 118
    iput v14, v6, Lio/flutter/view/h;->g:I

    .line 119
    .line 120
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 121
    .line 122
    .line 123
    move-result v14

    .line 124
    iput v14, v6, Lio/flutter/view/h;->h:I

    .line 125
    .line 126
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 127
    .line 128
    .line 129
    move-result v14

    .line 130
    iput v14, v6, Lio/flutter/view/h;->i:I

    .line 131
    .line 132
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 133
    .line 134
    .line 135
    move-result v14

    .line 136
    iput v14, v6, Lio/flutter/view/h;->j:I

    .line 137
    .line 138
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 139
    .line 140
    .line 141
    move-result v14

    .line 142
    iput v14, v6, Lio/flutter/view/h;->k:I

    .line 143
    .line 144
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 145
    .line 146
    .line 147
    move-result v14

    .line 148
    iput v14, v6, Lio/flutter/view/h;->l:F

    .line 149
    .line 150
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 151
    .line 152
    .line 153
    move-result v14

    .line 154
    iput v14, v6, Lio/flutter/view/h;->m:F

    .line 155
    .line 156
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 157
    .line 158
    .line 159
    move-result v14

    .line 160
    iput v14, v6, Lio/flutter/view/h;->n:F

    .line 161
    .line 162
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 163
    .line 164
    .line 165
    move-result v14

    .line 166
    if-ne v14, v8, :cond_1

    .line 167
    .line 168
    move-object v14, v13

    .line 169
    goto :goto_2

    .line 170
    :cond_1
    aget-object v14, p2, v14

    .line 171
    .line 172
    :goto_2
    iput-object v14, v6, Lio/flutter/view/h;->o:Ljava/lang/String;

    .line 173
    .line 174
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 175
    .line 176
    .line 177
    move-result v14

    .line 178
    if-ne v14, v8, :cond_2

    .line 179
    .line 180
    move-object v14, v13

    .line 181
    goto :goto_3

    .line 182
    :cond_2
    aget-object v14, p2, v14

    .line 183
    .line 184
    :goto_3
    iput-object v14, v6, Lio/flutter/view/h;->p:Ljava/lang/String;

    .line 185
    .line 186
    invoke-static {v0, v1}, Lio/flutter/view/h;->g(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 187
    .line 188
    .line 189
    move-result-object v14

    .line 190
    iput-object v14, v6, Lio/flutter/view/h;->q:Ljava/util/ArrayList;

    .line 191
    .line 192
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 193
    .line 194
    .line 195
    move-result v14

    .line 196
    if-ne v14, v8, :cond_3

    .line 197
    .line 198
    move-object v14, v13

    .line 199
    goto :goto_4

    .line 200
    :cond_3
    aget-object v14, p2, v14

    .line 201
    .line 202
    :goto_4
    iput-object v14, v6, Lio/flutter/view/h;->r:Ljava/lang/String;

    .line 203
    .line 204
    invoke-static {v0, v1}, Lio/flutter/view/h;->g(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 205
    .line 206
    .line 207
    move-result-object v14

    .line 208
    iput-object v14, v6, Lio/flutter/view/h;->s:Ljava/util/ArrayList;

    .line 209
    .line 210
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 211
    .line 212
    .line 213
    move-result v14

    .line 214
    if-ne v14, v8, :cond_4

    .line 215
    .line 216
    move-object v14, v13

    .line 217
    goto :goto_5

    .line 218
    :cond_4
    aget-object v14, p2, v14

    .line 219
    .line 220
    :goto_5
    iput-object v14, v6, Lio/flutter/view/h;->t:Ljava/lang/String;

    .line 221
    .line 222
    invoke-static {v0, v1}, Lio/flutter/view/h;->g(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 223
    .line 224
    .line 225
    move-result-object v14

    .line 226
    iput-object v14, v6, Lio/flutter/view/h;->u:Ljava/util/ArrayList;

    .line 227
    .line 228
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 229
    .line 230
    .line 231
    move-result v14

    .line 232
    if-ne v14, v8, :cond_5

    .line 233
    .line 234
    move-object v14, v13

    .line 235
    goto :goto_6

    .line 236
    :cond_5
    aget-object v14, p2, v14

    .line 237
    .line 238
    :goto_6
    iput-object v14, v6, Lio/flutter/view/h;->v:Ljava/lang/String;

    .line 239
    .line 240
    invoke-static {v0, v1}, Lio/flutter/view/h;->g(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 241
    .line 242
    .line 243
    move-result-object v14

    .line 244
    iput-object v14, v6, Lio/flutter/view/h;->w:Ljava/util/ArrayList;

    .line 245
    .line 246
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 247
    .line 248
    .line 249
    move-result v14

    .line 250
    if-ne v14, v8, :cond_6

    .line 251
    .line 252
    move-object v14, v13

    .line 253
    goto :goto_7

    .line 254
    :cond_6
    aget-object v14, p2, v14

    .line 255
    .line 256
    :goto_7
    iput-object v14, v6, Lio/flutter/view/h;->x:Ljava/lang/String;

    .line 257
    .line 258
    invoke-static {v0, v1}, Lio/flutter/view/h;->g(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 259
    .line 260
    .line 261
    move-result-object v14

    .line 262
    iput-object v14, v6, Lio/flutter/view/h;->y:Ljava/util/ArrayList;

    .line 263
    .line 264
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 265
    .line 266
    .line 267
    move-result v14

    .line 268
    if-ne v14, v8, :cond_7

    .line 269
    .line 270
    move-object v14, v13

    .line 271
    goto :goto_8

    .line 272
    :cond_7
    aget-object v14, p2, v14

    .line 273
    .line 274
    :goto_8
    iput-object v14, v6, Lio/flutter/view/h;->z:Ljava/lang/String;

    .line 275
    .line 276
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 277
    .line 278
    .line 279
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 280
    .line 281
    .line 282
    move-result v14

    .line 283
    iput v14, v6, Lio/flutter/view/h;->J:F

    .line 284
    .line 285
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 286
    .line 287
    .line 288
    move-result v14

    .line 289
    iput v14, v6, Lio/flutter/view/h;->K:F

    .line 290
    .line 291
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 292
    .line 293
    .line 294
    move-result v14

    .line 295
    iput v14, v6, Lio/flutter/view/h;->L:F

    .line 296
    .line 297
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 298
    .line 299
    .line 300
    move-result v14

    .line 301
    iput v14, v6, Lio/flutter/view/h;->M:F

    .line 302
    .line 303
    iget-object v14, v6, Lio/flutter/view/h;->N:[F

    .line 304
    .line 305
    if-nez v14, :cond_8

    .line 306
    .line 307
    new-array v14, v7, [F

    .line 308
    .line 309
    iput-object v14, v6, Lio/flutter/view/h;->N:[F

    .line 310
    .line 311
    :cond_8
    const/4 v14, 0x0

    .line 312
    :goto_9
    if-ge v14, v7, :cond_9

    .line 313
    .line 314
    iget-object v15, v6, Lio/flutter/view/h;->N:[F

    .line 315
    .line 316
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 317
    .line 318
    .line 319
    move-result v16

    .line 320
    aput v16, v15, v14

    .line 321
    .line 322
    add-int/lit8 v14, v14, 0x1

    .line 323
    .line 324
    goto :goto_9

    .line 325
    :cond_9
    iput-boolean v9, v6, Lio/flutter/view/h;->U:Z

    .line 326
    .line 327
    iput-boolean v9, v6, Lio/flutter/view/h;->W:Z

    .line 328
    .line 329
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 330
    .line 331
    .line 332
    move-result v7

    .line 333
    iget-object v14, v6, Lio/flutter/view/h;->P:Ljava/util/ArrayList;

    .line 334
    .line 335
    invoke-virtual {v14}, Ljava/util/ArrayList;->clear()V

    .line 336
    .line 337
    .line 338
    iget-object v15, v6, Lio/flutter/view/h;->Q:Ljava/util/ArrayList;

    .line 339
    .line 340
    invoke-virtual {v15}, Ljava/util/ArrayList;->clear()V

    .line 341
    .line 342
    .line 343
    const/4 v3, 0x0

    .line 344
    :goto_a
    iget-object v8, v6, Lio/flutter/view/h;->a:Lio/flutter/view/k;

    .line 345
    .line 346
    if-ge v3, v7, :cond_a

    .line 347
    .line 348
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 349
    .line 350
    .line 351
    move-result v10

    .line 352
    invoke-virtual {v8, v10}, Lio/flutter/view/k;->c(I)Lio/flutter/view/h;

    .line 353
    .line 354
    .line 355
    move-result-object v8

    .line 356
    iput-object v6, v8, Lio/flutter/view/h;->O:Lio/flutter/view/h;

    .line 357
    .line 358
    invoke-virtual {v14, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    add-int/lit8 v3, v3, 0x1

    .line 362
    .line 363
    goto :goto_a

    .line 364
    :cond_a
    const/4 v3, 0x0

    .line 365
    :goto_b
    if-ge v3, v7, :cond_b

    .line 366
    .line 367
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 368
    .line 369
    .line 370
    move-result v10

    .line 371
    invoke-virtual {v8, v10}, Lio/flutter/view/k;->c(I)Lio/flutter/view/h;

    .line 372
    .line 373
    .line 374
    move-result-object v10

    .line 375
    iput-object v6, v10, Lio/flutter/view/h;->O:Lio/flutter/view/h;

    .line 376
    .line 377
    invoke-virtual {v15, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    add-int/lit8 v3, v3, 0x1

    .line 381
    .line 382
    goto :goto_b

    .line 383
    :cond_b
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 384
    .line 385
    .line 386
    move-result v3

    .line 387
    if-nez v3, :cond_d

    .line 388
    .line 389
    iput-object v13, v6, Lio/flutter/view/h;->R:Ljava/util/ArrayList;

    .line 390
    .line 391
    :cond_c
    const/16 v3, 0xe

    .line 392
    .line 393
    goto :goto_f

    .line 394
    :cond_d
    iget-object v7, v6, Lio/flutter/view/h;->R:Ljava/util/ArrayList;

    .line 395
    .line 396
    if-nez v7, :cond_e

    .line 397
    .line 398
    new-instance v7, Ljava/util/ArrayList;

    .line 399
    .line 400
    invoke-direct {v7, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 401
    .line 402
    .line 403
    iput-object v7, v6, Lio/flutter/view/h;->R:Ljava/util/ArrayList;

    .line 404
    .line 405
    goto :goto_c

    .line 406
    :cond_e
    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    .line 407
    .line 408
    .line 409
    :goto_c
    const/4 v7, 0x0

    .line 410
    :goto_d
    if-ge v7, v3, :cond_c

    .line 411
    .line 412
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 413
    .line 414
    .line 415
    move-result v10

    .line 416
    invoke-virtual {v8, v10}, Lio/flutter/view/k;->b(I)Lio/flutter/view/f;

    .line 417
    .line 418
    .line 419
    move-result-object v10

    .line 420
    iget v13, v10, Lio/flutter/view/f;->c:I

    .line 421
    .line 422
    if-ne v13, v9, :cond_f

    .line 423
    .line 424
    iput-object v10, v6, Lio/flutter/view/h;->S:Lio/flutter/view/f;

    .line 425
    .line 426
    goto :goto_e

    .line 427
    :cond_f
    if-ne v13, v11, :cond_10

    .line 428
    .line 429
    iput-object v10, v6, Lio/flutter/view/h;->T:Lio/flutter/view/f;

    .line 430
    .line 431
    goto :goto_e

    .line 432
    :cond_10
    iget-object v13, v6, Lio/flutter/view/h;->R:Ljava/util/ArrayList;

    .line 433
    .line 434
    invoke-virtual {v13, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    :goto_e
    iget-object v13, v6, Lio/flutter/view/h;->R:Ljava/util/ArrayList;

    .line 438
    .line 439
    invoke-virtual {v13, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    add-int/lit8 v7, v7, 0x1

    .line 443
    .line 444
    goto :goto_d

    .line 445
    :goto_f
    invoke-virtual {v6, v3}, Lio/flutter/view/h;->h(I)Z

    .line 446
    .line 447
    .line 448
    move-result v3

    .line 449
    if-eqz v3, :cond_11

    .line 450
    .line 451
    goto/16 :goto_1

    .line 452
    .line 453
    :cond_11
    const/4 v3, 0x6

    .line 454
    invoke-virtual {v6, v3}, Lio/flutter/view/h;->h(I)Z

    .line 455
    .line 456
    .line 457
    move-result v3

    .line 458
    if-eqz v3, :cond_12

    .line 459
    .line 460
    iput-object v6, v2, Lio/flutter/view/k;->m:Lio/flutter/view/h;

    .line 461
    .line 462
    :cond_12
    iget-boolean v3, v6, Lio/flutter/view/h;->B:Z

    .line 463
    .line 464
    if-eqz v3, :cond_13

    .line 465
    .line 466
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 467
    .line 468
    .line 469
    :cond_13
    iget v3, v6, Lio/flutter/view/h;->i:I

    .line 470
    .line 471
    const/4 v7, -0x1

    .line 472
    if-eq v3, v7, :cond_14

    .line 473
    .line 474
    invoke-virtual {v12, v3}, Lio/flutter/plugin/platform/n;->m(I)Z

    .line 475
    .line 476
    .line 477
    move-result v3

    .line 478
    if-nez v3, :cond_14

    .line 479
    .line 480
    iget v3, v6, Lio/flutter/view/h;->i:I

    .line 481
    .line 482
    invoke-virtual {v12, v3}, Lio/flutter/plugin/platform/n;->g(I)Landroid/view/View;

    .line 483
    .line 484
    .line 485
    move-result-object v3

    .line 486
    if-eqz v3, :cond_14

    .line 487
    .line 488
    const/4 v6, 0x0

    .line 489
    invoke-virtual {v3, v6}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 490
    .line 491
    .line 492
    goto/16 :goto_1

    .line 493
    .line 494
    :cond_14
    const/4 v6, 0x0

    .line 495
    goto/16 :goto_1

    .line 496
    .line 497
    :cond_15
    const/4 v6, 0x0

    .line 498
    new-instance v0, Ljava/util/HashSet;

    .line 499
    .line 500
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 501
    .line 502
    .line 503
    iget-object v1, v2, Lio/flutter/view/k;->g:Ljava/util/HashMap;

    .line 504
    .line 505
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 506
    .line 507
    .line 508
    move-result-object v3

    .line 509
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 510
    .line 511
    .line 512
    move-result-object v3

    .line 513
    check-cast v3, Lio/flutter/view/h;

    .line 514
    .line 515
    new-instance v8, Ljava/util/ArrayList;

    .line 516
    .line 517
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 518
    .line 519
    .line 520
    const/16 v10, 0x1c

    .line 521
    .line 522
    iget-object v14, v2, Lio/flutter/view/k;->a:Landroid/view/View;

    .line 523
    .line 524
    if-eqz v3, :cond_1a

    .line 525
    .line 526
    new-array v15, v7, [F

    .line 527
    .line 528
    invoke-static {v15, v6}, Landroid/opengl/Matrix;->setIdentityM([FI)V

    .line 529
    .line 530
    .line 531
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 532
    .line 533
    const/16 v7, 0x17

    .line 534
    .line 535
    if-lt v6, v7, :cond_17

    .line 536
    .line 537
    if-lt v6, v10, :cond_18

    .line 538
    .line 539
    invoke-virtual {v14}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 540
    .line 541
    .line 542
    move-result-object v6

    .line 543
    invoke-static {v6}, La/a;->g(Landroid/content/Context;)Landroid/app/Activity;

    .line 544
    .line 545
    .line 546
    move-result-object v6

    .line 547
    if-eqz v6, :cond_17

    .line 548
    .line 549
    invoke-virtual {v6}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 550
    .line 551
    .line 552
    move-result-object v7

    .line 553
    if-nez v7, :cond_16

    .line 554
    .line 555
    goto :goto_10

    .line 556
    :cond_16
    invoke-virtual {v6}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 557
    .line 558
    .line 559
    move-result-object v6

    .line 560
    invoke-virtual {v6}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 561
    .line 562
    .line 563
    move-result-object v6

    .line 564
    invoke-static {v6}, LB/p;->b(Landroid/view/WindowManager$LayoutParams;)I

    .line 565
    .line 566
    .line 567
    move-result v6

    .line 568
    if-eq v6, v11, :cond_18

    .line 569
    .line 570
    if-nez v6, :cond_17

    .line 571
    .line 572
    goto :goto_11

    .line 573
    :cond_17
    :goto_10
    const/4 v11, 0x0

    .line 574
    goto :goto_12

    .line 575
    :cond_18
    :goto_11
    invoke-static {v14}, LF/b;->c(Landroid/view/View;)Landroid/view/WindowInsets;

    .line 576
    .line 577
    .line 578
    move-result-object v6

    .line 579
    if-eqz v6, :cond_17

    .line 580
    .line 581
    iget-object v7, v2, Lio/flutter/view/k;->r:Ljava/lang/Integer;

    .line 582
    .line 583
    invoke-virtual {v6}, Landroid/view/WindowInsets;->getSystemWindowInsetLeft()I

    .line 584
    .line 585
    .line 586
    move-result v11

    .line 587
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 588
    .line 589
    .line 590
    move-result-object v11

    .line 591
    invoke-virtual {v7, v11}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 592
    .line 593
    .line 594
    move-result v7

    .line 595
    if-nez v7, :cond_19

    .line 596
    .line 597
    iput-boolean v9, v3, Lio/flutter/view/h;->W:Z

    .line 598
    .line 599
    iput-boolean v9, v3, Lio/flutter/view/h;->U:Z

    .line 600
    .line 601
    :cond_19
    invoke-virtual {v6}, Landroid/view/WindowInsets;->getSystemWindowInsetLeft()I

    .line 602
    .line 603
    .line 604
    move-result v6

    .line 605
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 606
    .line 607
    .line 608
    move-result-object v7

    .line 609
    iput-object v7, v2, Lio/flutter/view/k;->r:Ljava/lang/Integer;

    .line 610
    .line 611
    int-to-float v6, v6

    .line 612
    const/4 v7, 0x0

    .line 613
    const/4 v11, 0x0

    .line 614
    invoke-static {v15, v11, v6, v7, v7}, Landroid/opengl/Matrix;->translateM([FIFFF)V

    .line 615
    .line 616
    .line 617
    :goto_12
    invoke-virtual {v3, v15, v0, v11}, Lio/flutter/view/h;->l([FLjava/util/HashSet;Z)V

    .line 618
    .line 619
    .line 620
    invoke-virtual {v3, v8}, Lio/flutter/view/h;->d(Ljava/util/ArrayList;)V

    .line 621
    .line 622
    .line 623
    :cond_1a
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 624
    .line 625
    .line 626
    move-result-object v3

    .line 627
    move-object v6, v13

    .line 628
    :cond_1b
    :goto_13
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 629
    .line 630
    .line 631
    move-result v7

    .line 632
    iget-object v11, v2, Lio/flutter/view/k;->p:Ljava/util/ArrayList;

    .line 633
    .line 634
    if-eqz v7, :cond_1c

    .line 635
    .line 636
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 637
    .line 638
    .line 639
    move-result-object v7

    .line 640
    check-cast v7, Lio/flutter/view/h;

    .line 641
    .line 642
    iget v15, v7, Lio/flutter/view/h;->b:I

    .line 643
    .line 644
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 645
    .line 646
    .line 647
    move-result-object v15

    .line 648
    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 649
    .line 650
    .line 651
    move-result v11

    .line 652
    if-nez v11, :cond_1b

    .line 653
    .line 654
    move-object v6, v7

    .line 655
    goto :goto_13

    .line 656
    :cond_1c
    if-nez v6, :cond_1d

    .line 657
    .line 658
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 659
    .line 660
    .line 661
    move-result v3

    .line 662
    if-lez v3, :cond_1d

    .line 663
    .line 664
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 665
    .line 666
    .line 667
    move-result v3

    .line 668
    sub-int/2addr v3, v9

    .line 669
    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 670
    .line 671
    .line 672
    move-result-object v3

    .line 673
    move-object v6, v3

    .line 674
    check-cast v6, Lio/flutter/view/h;

    .line 675
    .line 676
    :cond_1d
    if-eqz v6, :cond_21

    .line 677
    .line 678
    iget v3, v6, Lio/flutter/view/h;->b:I

    .line 679
    .line 680
    iget v7, v2, Lio/flutter/view/k;->q:I

    .line 681
    .line 682
    if-ne v3, v7, :cond_1e

    .line 683
    .line 684
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 685
    .line 686
    .line 687
    move-result v3

    .line 688
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 689
    .line 690
    .line 691
    move-result v7

    .line 692
    if-eq v3, v7, :cond_21

    .line 693
    .line 694
    :cond_1e
    iget v3, v6, Lio/flutter/view/h;->b:I

    .line 695
    .line 696
    iput v3, v2, Lio/flutter/view/k;->q:I

    .line 697
    .line 698
    invoke-virtual {v6}, Lio/flutter/view/h;->f()Ljava/lang/String;

    .line 699
    .line 700
    .line 701
    move-result-object v3

    .line 702
    if-nez v3, :cond_1f

    .line 703
    .line 704
    const-string v3, " "

    .line 705
    .line 706
    :cond_1f
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 707
    .line 708
    if-lt v7, v10, :cond_20

    .line 709
    .line 710
    invoke-static {v14, v3}, LB/p;->o(Landroid/view/View;Ljava/lang/String;)V

    .line 711
    .line 712
    .line 713
    goto :goto_14

    .line 714
    :cond_20
    iget v6, v6, Lio/flutter/view/h;->b:I

    .line 715
    .line 716
    const/16 v7, 0x20

    .line 717
    .line 718
    invoke-virtual {v2, v6, v7}, Lio/flutter/view/k;->d(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 719
    .line 720
    .line 721
    move-result-object v6

    .line 722
    invoke-virtual {v6}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 723
    .line 724
    .line 725
    move-result-object v7

    .line 726
    invoke-interface {v7, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 727
    .line 728
    .line 729
    invoke-virtual {v2, v6}, Lio/flutter/view/k;->h(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 730
    .line 731
    .line 732
    :cond_21
    :goto_14
    invoke-virtual {v11}, Ljava/util/ArrayList;->clear()V

    .line 733
    .line 734
    .line 735
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 736
    .line 737
    .line 738
    move-result-object v3

    .line 739
    :goto_15
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 740
    .line 741
    .line 742
    move-result v6

    .line 743
    if-eqz v6, :cond_22

    .line 744
    .line 745
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    move-result-object v6

    .line 749
    check-cast v6, Lio/flutter/view/h;

    .line 750
    .line 751
    iget v6, v6, Lio/flutter/view/h;->b:I

    .line 752
    .line 753
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 754
    .line 755
    .line 756
    move-result-object v6

    .line 757
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 758
    .line 759
    .line 760
    goto :goto_15

    .line 761
    :cond_22
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 762
    .line 763
    .line 764
    move-result-object v1

    .line 765
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 766
    .line 767
    .line 768
    move-result-object v1

    .line 769
    :goto_16
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 770
    .line 771
    .line 772
    move-result v3

    .line 773
    const/4 v6, 0x4

    .line 774
    if-eqz v3, :cond_29

    .line 775
    .line 776
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    move-result-object v3

    .line 780
    check-cast v3, Ljava/util/Map$Entry;

    .line 781
    .line 782
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 783
    .line 784
    .line 785
    move-result-object v3

    .line 786
    check-cast v3, Lio/flutter/view/h;

    .line 787
    .line 788
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 789
    .line 790
    .line 791
    move-result v7

    .line 792
    if-nez v7, :cond_28

    .line 793
    .line 794
    iput-object v13, v3, Lio/flutter/view/h;->O:Lio/flutter/view/h;

    .line 795
    .line 796
    iget v7, v3, Lio/flutter/view/h;->i:I

    .line 797
    .line 798
    const/high16 v8, 0x10000

    .line 799
    .line 800
    const/4 v10, -0x1

    .line 801
    if-eq v7, v10, :cond_23

    .line 802
    .line 803
    iget-object v7, v2, Lio/flutter/view/k;->j:Ljava/lang/Integer;

    .line 804
    .line 805
    if-eqz v7, :cond_23

    .line 806
    .line 807
    iget-object v10, v2, Lio/flutter/view/k;->d:Lio/flutter/view/AccessibilityViewEmbedder;

    .line 808
    .line 809
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 810
    .line 811
    .line 812
    move-result v7

    .line 813
    invoke-virtual {v10, v7}, Lio/flutter/view/AccessibilityViewEmbedder;->platformViewOfNode(I)Landroid/view/View;

    .line 814
    .line 815
    .line 816
    move-result-object v7

    .line 817
    iget v10, v3, Lio/flutter/view/h;->i:I

    .line 818
    .line 819
    invoke-virtual {v12, v10}, Lio/flutter/plugin/platform/n;->g(I)Landroid/view/View;

    .line 820
    .line 821
    .line 822
    move-result-object v10

    .line 823
    if-ne v7, v10, :cond_23

    .line 824
    .line 825
    iget-object v7, v2, Lio/flutter/view/k;->j:Ljava/lang/Integer;

    .line 826
    .line 827
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 828
    .line 829
    .line 830
    move-result v7

    .line 831
    invoke-virtual {v2, v7, v8}, Lio/flutter/view/k;->g(II)V

    .line 832
    .line 833
    .line 834
    iput-object v13, v2, Lio/flutter/view/k;->j:Ljava/lang/Integer;

    .line 835
    .line 836
    :cond_23
    iget v7, v3, Lio/flutter/view/h;->i:I

    .line 837
    .line 838
    const/4 v10, -0x1

    .line 839
    if-eq v7, v10, :cond_24

    .line 840
    .line 841
    invoke-virtual {v12, v7}, Lio/flutter/plugin/platform/n;->g(I)Landroid/view/View;

    .line 842
    .line 843
    .line 844
    move-result-object v7

    .line 845
    if-eqz v7, :cond_24

    .line 846
    .line 847
    invoke-virtual {v7, v6}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 848
    .line 849
    .line 850
    :cond_24
    iget-object v6, v2, Lio/flutter/view/k;->i:Lio/flutter/view/h;

    .line 851
    .line 852
    if-ne v6, v3, :cond_25

    .line 853
    .line 854
    iget v6, v6, Lio/flutter/view/h;->b:I

    .line 855
    .line 856
    invoke-virtual {v2, v6, v8}, Lio/flutter/view/k;->g(II)V

    .line 857
    .line 858
    .line 859
    iput-object v13, v2, Lio/flutter/view/k;->i:Lio/flutter/view/h;

    .line 860
    .line 861
    :cond_25
    iget-object v6, v2, Lio/flutter/view/k;->m:Lio/flutter/view/h;

    .line 862
    .line 863
    if-ne v6, v3, :cond_26

    .line 864
    .line 865
    iput-object v13, v2, Lio/flutter/view/k;->m:Lio/flutter/view/h;

    .line 866
    .line 867
    :cond_26
    iget-object v6, v2, Lio/flutter/view/k;->o:Lio/flutter/view/h;

    .line 868
    .line 869
    if-ne v6, v3, :cond_27

    .line 870
    .line 871
    iput-object v13, v2, Lio/flutter/view/k;->o:Lio/flutter/view/h;

    .line 872
    .line 873
    :cond_27
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 874
    .line 875
    .line 876
    goto :goto_16

    .line 877
    :cond_28
    const/4 v10, -0x1

    .line 878
    goto :goto_16

    .line 879
    :cond_29
    const/16 v0, 0x800

    .line 880
    .line 881
    const/4 v1, 0x0

    .line 882
    invoke-virtual {v2, v1, v0}, Lio/flutter/view/k;->d(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 883
    .line 884
    .line 885
    move-result-object v3

    .line 886
    invoke-virtual {v3, v9}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 887
    .line 888
    .line 889
    invoke-virtual {v2, v3}, Lio/flutter/view/k;->h(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 890
    .line 891
    .line 892
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 893
    .line 894
    .line 895
    move-result-object v3

    .line 896
    :goto_17
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 897
    .line 898
    .line 899
    move-result v5

    .line 900
    if-eqz v5, :cond_4a

    .line 901
    .line 902
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 903
    .line 904
    .line 905
    move-result-object v5

    .line 906
    check-cast v5, Lio/flutter/view/h;

    .line 907
    .line 908
    iget v7, v5, Lio/flutter/view/h;->l:F

    .line 909
    .line 910
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 911
    .line 912
    .line 913
    move-result v7

    .line 914
    if-nez v7, :cond_35

    .line 915
    .line 916
    iget v7, v5, Lio/flutter/view/h;->G:F

    .line 917
    .line 918
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 919
    .line 920
    .line 921
    move-result v7

    .line 922
    if-nez v7, :cond_35

    .line 923
    .line 924
    iget v7, v5, Lio/flutter/view/h;->G:F

    .line 925
    .line 926
    iget v8, v5, Lio/flutter/view/h;->l:F

    .line 927
    .line 928
    cmpl-float v7, v7, v8

    .line 929
    .line 930
    if-eqz v7, :cond_35

    .line 931
    .line 932
    iget v7, v5, Lio/flutter/view/h;->b:I

    .line 933
    .line 934
    const/16 v8, 0x1000

    .line 935
    .line 936
    invoke-virtual {v2, v7, v8}, Lio/flutter/view/k;->d(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 937
    .line 938
    .line 939
    move-result-object v7

    .line 940
    iget v8, v5, Lio/flutter/view/h;->l:F

    .line 941
    .line 942
    iget v10, v5, Lio/flutter/view/h;->m:F

    .line 943
    .line 944
    invoke-static {v10}, Ljava/lang/Float;->isInfinite(F)Z

    .line 945
    .line 946
    .line 947
    move-result v11

    .line 948
    const v12, 0x47c35000    # 100000.0f

    .line 949
    .line 950
    .line 951
    if-eqz v11, :cond_2b

    .line 952
    .line 953
    const v10, 0x4788b800    # 70000.0f

    .line 954
    .line 955
    .line 956
    cmpl-float v11, v8, v10

    .line 957
    .line 958
    if-lez v11, :cond_2a

    .line 959
    .line 960
    const v8, 0x4788b800    # 70000.0f

    .line 961
    .line 962
    .line 963
    :cond_2a
    const v10, 0x47c35000    # 100000.0f

    .line 964
    .line 965
    .line 966
    :cond_2b
    iget v11, v5, Lio/flutter/view/h;->n:F

    .line 967
    .line 968
    invoke-static {v11}, Ljava/lang/Float;->isInfinite(F)Z

    .line 969
    .line 970
    .line 971
    move-result v11

    .line 972
    if-eqz v11, :cond_2d

    .line 973
    .line 974
    add-float/2addr v10, v12

    .line 975
    const v11, -0x38774800    # -70000.0f

    .line 976
    .line 977
    .line 978
    cmpg-float v14, v8, v11

    .line 979
    .line 980
    if-gez v14, :cond_2c

    .line 981
    .line 982
    const v8, -0x38774800    # -70000.0f

    .line 983
    .line 984
    .line 985
    :cond_2c
    add-float/2addr v8, v12

    .line 986
    goto :goto_18

    .line 987
    :cond_2d
    iget v11, v5, Lio/flutter/view/h;->n:F

    .line 988
    .line 989
    sub-float/2addr v10, v11

    .line 990
    sub-float/2addr v8, v11

    .line 991
    :goto_18
    sget-object v11, Lio/flutter/view/e;->g:Lio/flutter/view/e;

    .line 992
    .line 993
    invoke-static {v5, v11}, Lio/flutter/view/h;->c(Lio/flutter/view/h;Lio/flutter/view/e;)Z

    .line 994
    .line 995
    .line 996
    move-result v11

    .line 997
    if-nez v11, :cond_30

    .line 998
    .line 999
    sget-object v11, Lio/flutter/view/e;->h:Lio/flutter/view/e;

    .line 1000
    .line 1001
    invoke-static {v5, v11}, Lio/flutter/view/h;->c(Lio/flutter/view/h;Lio/flutter/view/e;)Z

    .line 1002
    .line 1003
    .line 1004
    move-result v11

    .line 1005
    if-eqz v11, :cond_2e

    .line 1006
    .line 1007
    goto :goto_19

    .line 1008
    :cond_2e
    sget-object v11, Lio/flutter/view/e;->e:Lio/flutter/view/e;

    .line 1009
    .line 1010
    invoke-static {v5, v11}, Lio/flutter/view/h;->c(Lio/flutter/view/h;Lio/flutter/view/e;)Z

    .line 1011
    .line 1012
    .line 1013
    move-result v11

    .line 1014
    if-nez v11, :cond_2f

    .line 1015
    .line 1016
    sget-object v11, Lio/flutter/view/e;->f:Lio/flutter/view/e;

    .line 1017
    .line 1018
    invoke-static {v5, v11}, Lio/flutter/view/h;->c(Lio/flutter/view/h;Lio/flutter/view/e;)Z

    .line 1019
    .line 1020
    .line 1021
    move-result v11

    .line 1022
    if-eqz v11, :cond_31

    .line 1023
    .line 1024
    :cond_2f
    float-to-int v8, v8

    .line 1025
    invoke-virtual {v7, v8}, Landroid/view/accessibility/AccessibilityRecord;->setScrollX(I)V

    .line 1026
    .line 1027
    .line 1028
    float-to-int v8, v10

    .line 1029
    invoke-virtual {v7, v8}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollX(I)V

    .line 1030
    .line 1031
    .line 1032
    goto :goto_1a

    .line 1033
    :cond_30
    :goto_19
    float-to-int v8, v8

    .line 1034
    invoke-virtual {v7, v8}, Landroid/view/accessibility/AccessibilityRecord;->setScrollY(I)V

    .line 1035
    .line 1036
    .line 1037
    float-to-int v8, v10

    .line 1038
    invoke-virtual {v7, v8}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollY(I)V

    .line 1039
    .line 1040
    .line 1041
    :cond_31
    :goto_1a
    iget v8, v5, Lio/flutter/view/h;->j:I

    .line 1042
    .line 1043
    if-lez v8, :cond_34

    .line 1044
    .line 1045
    invoke-virtual {v7, v8}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 1046
    .line 1047
    .line 1048
    iget v8, v5, Lio/flutter/view/h;->k:I

    .line 1049
    .line 1050
    invoke-virtual {v7, v8}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 1051
    .line 1052
    .line 1053
    iget-object v8, v5, Lio/flutter/view/h;->Q:Ljava/util/ArrayList;

    .line 1054
    .line 1055
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v8

    .line 1059
    const/4 v10, 0x0

    .line 1060
    :cond_32
    :goto_1b
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 1061
    .line 1062
    .line 1063
    move-result v11

    .line 1064
    if-eqz v11, :cond_33

    .line 1065
    .line 1066
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v11

    .line 1070
    check-cast v11, Lio/flutter/view/h;

    .line 1071
    .line 1072
    const/16 v12, 0xe

    .line 1073
    .line 1074
    invoke-virtual {v11, v12}, Lio/flutter/view/h;->h(I)Z

    .line 1075
    .line 1076
    .line 1077
    move-result v11

    .line 1078
    if-nez v11, :cond_32

    .line 1079
    .line 1080
    add-int/lit8 v10, v10, 0x1

    .line 1081
    .line 1082
    goto :goto_1b

    .line 1083
    :cond_33
    const/16 v12, 0xe

    .line 1084
    .line 1085
    iget v8, v5, Lio/flutter/view/h;->k:I

    .line 1086
    .line 1087
    add-int/2addr v8, v10

    .line 1088
    sub-int/2addr v8, v9

    .line 1089
    invoke-virtual {v7, v8}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 1090
    .line 1091
    .line 1092
    goto :goto_1c

    .line 1093
    :cond_34
    const/16 v12, 0xe

    .line 1094
    .line 1095
    :goto_1c
    invoke-virtual {v2, v7}, Lio/flutter/view/k;->h(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1096
    .line 1097
    .line 1098
    :goto_1d
    const/16 v7, 0x10

    .line 1099
    .line 1100
    goto :goto_1e

    .line 1101
    :cond_35
    const/16 v12, 0xe

    .line 1102
    .line 1103
    goto :goto_1d

    .line 1104
    :goto_1e
    invoke-virtual {v5, v7}, Lio/flutter/view/h;->h(I)Z

    .line 1105
    .line 1106
    .line 1107
    move-result v8

    .line 1108
    if-eqz v8, :cond_38

    .line 1109
    .line 1110
    iget-object v7, v5, Lio/flutter/view/h;->p:Ljava/lang/String;

    .line 1111
    .line 1112
    if-nez v7, :cond_36

    .line 1113
    .line 1114
    iget-object v8, v5, Lio/flutter/view/h;->I:Ljava/lang/String;

    .line 1115
    .line 1116
    if-nez v8, :cond_36

    .line 1117
    .line 1118
    goto :goto_1f

    .line 1119
    :cond_36
    if-eqz v7, :cond_37

    .line 1120
    .line 1121
    iget-object v8, v5, Lio/flutter/view/h;->I:Ljava/lang/String;

    .line 1122
    .line 1123
    if-eqz v8, :cond_37

    .line 1124
    .line 1125
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1126
    .line 1127
    .line 1128
    move-result v7

    .line 1129
    if-nez v7, :cond_38

    .line 1130
    .line 1131
    :cond_37
    iget v7, v5, Lio/flutter/view/h;->b:I

    .line 1132
    .line 1133
    invoke-virtual {v2, v7, v0}, Lio/flutter/view/k;->d(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v7

    .line 1137
    invoke-virtual {v7, v9}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 1138
    .line 1139
    .line 1140
    invoke-virtual {v2, v7}, Lio/flutter/view/k;->h(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1141
    .line 1142
    .line 1143
    :cond_38
    :goto_1f
    iget-object v7, v2, Lio/flutter/view/k;->i:Lio/flutter/view/h;

    .line 1144
    .line 1145
    if-eqz v7, :cond_3a

    .line 1146
    .line 1147
    iget v7, v7, Lio/flutter/view/h;->b:I

    .line 1148
    .line 1149
    iget v8, v5, Lio/flutter/view/h;->b:I

    .line 1150
    .line 1151
    if-ne v7, v8, :cond_3a

    .line 1152
    .line 1153
    iget v7, v5, Lio/flutter/view/h;->C:I

    .line 1154
    .line 1155
    const/4 v8, 0x3

    .line 1156
    invoke-static {v8}, LC0/z;->d(I)I

    .line 1157
    .line 1158
    .line 1159
    move-result v10

    .line 1160
    and-int/2addr v7, v10

    .line 1161
    if-eqz v7, :cond_39

    .line 1162
    .line 1163
    goto :goto_20

    .line 1164
    :cond_39
    invoke-virtual {v5, v8}, Lio/flutter/view/h;->h(I)Z

    .line 1165
    .line 1166
    .line 1167
    move-result v7

    .line 1168
    if-eqz v7, :cond_3a

    .line 1169
    .line 1170
    iget v7, v5, Lio/flutter/view/h;->b:I

    .line 1171
    .line 1172
    invoke-virtual {v2, v7, v6}, Lio/flutter/view/k;->d(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v7

    .line 1176
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 1177
    .line 1178
    .line 1179
    move-result-object v8

    .line 1180
    iget-object v10, v5, Lio/flutter/view/h;->p:Ljava/lang/String;

    .line 1181
    .line 1182
    invoke-interface {v8, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1183
    .line 1184
    .line 1185
    invoke-virtual {v2, v7}, Lio/flutter/view/k;->h(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1186
    .line 1187
    .line 1188
    :cond_3a
    :goto_20
    iget-object v7, v2, Lio/flutter/view/k;->m:Lio/flutter/view/h;

    .line 1189
    .line 1190
    if-eqz v7, :cond_3c

    .line 1191
    .line 1192
    iget v8, v7, Lio/flutter/view/h;->b:I

    .line 1193
    .line 1194
    iget v10, v5, Lio/flutter/view/h;->b:I

    .line 1195
    .line 1196
    if-ne v8, v10, :cond_3c

    .line 1197
    .line 1198
    iget-object v11, v2, Lio/flutter/view/k;->n:Lio/flutter/view/h;

    .line 1199
    .line 1200
    if-eqz v11, :cond_3b

    .line 1201
    .line 1202
    iget v11, v11, Lio/flutter/view/h;->b:I

    .line 1203
    .line 1204
    if-eq v11, v8, :cond_3c

    .line 1205
    .line 1206
    :cond_3b
    iput-object v7, v2, Lio/flutter/view/k;->n:Lio/flutter/view/h;

    .line 1207
    .line 1208
    const/16 v7, 0x8

    .line 1209
    .line 1210
    invoke-virtual {v2, v10, v7}, Lio/flutter/view/k;->d(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v7

    .line 1214
    invoke-virtual {v2, v7}, Lio/flutter/view/k;->h(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1215
    .line 1216
    .line 1217
    goto :goto_21

    .line 1218
    :cond_3c
    if-nez v7, :cond_3d

    .line 1219
    .line 1220
    iput-object v13, v2, Lio/flutter/view/k;->n:Lio/flutter/view/h;

    .line 1221
    .line 1222
    :cond_3d
    :goto_21
    iget-object v7, v2, Lio/flutter/view/k;->m:Lio/flutter/view/h;

    .line 1223
    .line 1224
    if-eqz v7, :cond_3e

    .line 1225
    .line 1226
    iget v7, v7, Lio/flutter/view/h;->b:I

    .line 1227
    .line 1228
    iget v8, v5, Lio/flutter/view/h;->b:I

    .line 1229
    .line 1230
    if-ne v7, v8, :cond_3e

    .line 1231
    .line 1232
    iget v7, v5, Lio/flutter/view/h;->C:I

    .line 1233
    .line 1234
    const/4 v8, 0x5

    .line 1235
    invoke-static {v8}, LC0/z;->d(I)I

    .line 1236
    .line 1237
    .line 1238
    move-result v10

    .line 1239
    and-int/2addr v7, v10

    .line 1240
    if-eqz v7, :cond_3e

    .line 1241
    .line 1242
    invoke-virtual {v5, v8}, Lio/flutter/view/h;->h(I)Z

    .line 1243
    .line 1244
    .line 1245
    move-result v7

    .line 1246
    if-eqz v7, :cond_3e

    .line 1247
    .line 1248
    iget-object v7, v2, Lio/flutter/view/k;->i:Lio/flutter/view/h;

    .line 1249
    .line 1250
    if-eqz v7, :cond_3f

    .line 1251
    .line 1252
    iget v7, v7, Lio/flutter/view/h;->b:I

    .line 1253
    .line 1254
    iget-object v8, v2, Lio/flutter/view/k;->m:Lio/flutter/view/h;

    .line 1255
    .line 1256
    iget v8, v8, Lio/flutter/view/h;->b:I

    .line 1257
    .line 1258
    if-ne v7, v8, :cond_3e

    .line 1259
    .line 1260
    goto :goto_22

    .line 1261
    :cond_3e
    const/16 v11, 0x10

    .line 1262
    .line 1263
    goto/16 :goto_29

    .line 1264
    .line 1265
    :cond_3f
    :goto_22
    iget-object v7, v5, Lio/flutter/view/h;->H:Ljava/lang/String;

    .line 1266
    .line 1267
    const-string v8, ""

    .line 1268
    .line 1269
    if-eqz v7, :cond_40

    .line 1270
    .line 1271
    goto :goto_23

    .line 1272
    :cond_40
    move-object v7, v8

    .line 1273
    :goto_23
    iget-object v10, v5, Lio/flutter/view/h;->r:Ljava/lang/String;

    .line 1274
    .line 1275
    if-eqz v10, :cond_41

    .line 1276
    .line 1277
    move-object v8, v10

    .line 1278
    :cond_41
    iget v10, v5, Lio/flutter/view/h;->b:I

    .line 1279
    .line 1280
    const/16 v11, 0x10

    .line 1281
    .line 1282
    invoke-virtual {v2, v10, v11}, Lio/flutter/view/k;->d(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v10

    .line 1286
    invoke-virtual {v10, v7}, Landroid/view/accessibility/AccessibilityRecord;->setBeforeText(Ljava/lang/CharSequence;)V

    .line 1287
    .line 1288
    .line 1289
    invoke-virtual {v10}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 1290
    .line 1291
    .line 1292
    move-result-object v14

    .line 1293
    invoke-interface {v14, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1294
    .line 1295
    .line 1296
    const/4 v14, 0x0

    .line 1297
    :goto_24
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 1298
    .line 1299
    .line 1300
    move-result v15

    .line 1301
    if-ge v14, v15, :cond_43

    .line 1302
    .line 1303
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 1304
    .line 1305
    .line 1306
    move-result v15

    .line 1307
    if-ge v14, v15, :cond_43

    .line 1308
    .line 1309
    invoke-virtual {v7, v14}, Ljava/lang/String;->charAt(I)C

    .line 1310
    .line 1311
    .line 1312
    move-result v15

    .line 1313
    invoke-virtual {v8, v14}, Ljava/lang/String;->charAt(I)C

    .line 1314
    .line 1315
    .line 1316
    move-result v0

    .line 1317
    if-eq v15, v0, :cond_42

    .line 1318
    .line 1319
    goto :goto_25

    .line 1320
    :cond_42
    add-int/lit8 v14, v14, 0x1

    .line 1321
    .line 1322
    const/16 v0, 0x800

    .line 1323
    .line 1324
    goto :goto_24

    .line 1325
    :cond_43
    :goto_25
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 1326
    .line 1327
    .line 1328
    move-result v0

    .line 1329
    if-lt v14, v0, :cond_44

    .line 1330
    .line 1331
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 1332
    .line 1333
    .line 1334
    move-result v0

    .line 1335
    if-lt v14, v0, :cond_44

    .line 1336
    .line 1337
    move-object v10, v13

    .line 1338
    goto :goto_28

    .line 1339
    :cond_44
    invoke-virtual {v10, v14}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 1340
    .line 1341
    .line 1342
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 1343
    .line 1344
    .line 1345
    move-result v0

    .line 1346
    sub-int/2addr v0, v9

    .line 1347
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 1348
    .line 1349
    .line 1350
    move-result v15

    .line 1351
    sub-int/2addr v15, v9

    .line 1352
    :goto_26
    if-lt v0, v14, :cond_46

    .line 1353
    .line 1354
    if-lt v15, v14, :cond_46

    .line 1355
    .line 1356
    invoke-virtual {v7, v0}, Ljava/lang/String;->charAt(I)C

    .line 1357
    .line 1358
    .line 1359
    move-result v1

    .line 1360
    invoke-virtual {v8, v15}, Ljava/lang/String;->charAt(I)C

    .line 1361
    .line 1362
    .line 1363
    move-result v6

    .line 1364
    if-eq v1, v6, :cond_45

    .line 1365
    .line 1366
    goto :goto_27

    .line 1367
    :cond_45
    add-int/lit8 v0, v0, -0x1

    .line 1368
    .line 1369
    add-int/lit8 v15, v15, -0x1

    .line 1370
    .line 1371
    const/4 v1, 0x0

    .line 1372
    const/4 v6, 0x4

    .line 1373
    goto :goto_26

    .line 1374
    :cond_46
    :goto_27
    sub-int/2addr v0, v14

    .line 1375
    add-int/2addr v0, v9

    .line 1376
    invoke-virtual {v10, v0}, Landroid/view/accessibility/AccessibilityRecord;->setRemovedCount(I)V

    .line 1377
    .line 1378
    .line 1379
    sub-int/2addr v15, v14

    .line 1380
    add-int/2addr v15, v9

    .line 1381
    invoke-virtual {v10, v15}, Landroid/view/accessibility/AccessibilityRecord;->setAddedCount(I)V

    .line 1382
    .line 1383
    .line 1384
    :goto_28
    if-eqz v10, :cond_47

    .line 1385
    .line 1386
    invoke-virtual {v2, v10}, Lio/flutter/view/k;->h(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1387
    .line 1388
    .line 1389
    :cond_47
    iget v0, v5, Lio/flutter/view/h;->E:I

    .line 1390
    .line 1391
    iget v1, v5, Lio/flutter/view/h;->g:I

    .line 1392
    .line 1393
    if-ne v0, v1, :cond_48

    .line 1394
    .line 1395
    iget v0, v5, Lio/flutter/view/h;->F:I

    .line 1396
    .line 1397
    iget v1, v5, Lio/flutter/view/h;->h:I

    .line 1398
    .line 1399
    if-eq v0, v1, :cond_49

    .line 1400
    .line 1401
    :cond_48
    iget v0, v5, Lio/flutter/view/h;->b:I

    .line 1402
    .line 1403
    const/16 v1, 0x2000

    .line 1404
    .line 1405
    invoke-virtual {v2, v0, v1}, Lio/flutter/view/k;->d(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1406
    .line 1407
    .line 1408
    move-result-object v0

    .line 1409
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 1410
    .line 1411
    .line 1412
    move-result-object v1

    .line 1413
    invoke-interface {v1, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1414
    .line 1415
    .line 1416
    iget v1, v5, Lio/flutter/view/h;->g:I

    .line 1417
    .line 1418
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 1419
    .line 1420
    .line 1421
    iget v1, v5, Lio/flutter/view/h;->h:I

    .line 1422
    .line 1423
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 1424
    .line 1425
    .line 1426
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 1427
    .line 1428
    .line 1429
    move-result v1

    .line 1430
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 1431
    .line 1432
    .line 1433
    invoke-virtual {v2, v0}, Lio/flutter/view/k;->h(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1434
    .line 1435
    .line 1436
    :cond_49
    :goto_29
    const/16 v0, 0x800

    .line 1437
    .line 1438
    const/4 v1, 0x0

    .line 1439
    const/4 v6, 0x4

    .line 1440
    goto/16 :goto_17

    .line 1441
    .line 1442
    :cond_4a
    return-void
.end method
