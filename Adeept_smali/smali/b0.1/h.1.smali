.class public final Lb0/h;
.super Lb0/b;
.source "SourceFile"


# instance fields
.field public final d:Lb0/K;


# direct methods
.method public constructor <init>(Lb0/K;)V
    .locals 1

    .line 1
    const-string v0, "registrar"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lb0/h;->d:Lb0/K;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;
    .locals 2

    .line 1
    const-string v0, "buffer"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/16 v0, -0x80

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lb0/h;->d:Lb0/K;

    .line 11
    .line 12
    iget-object p1, p1, Lb0/K;->b:Lb0/d;

    .line 13
    .line 14
    invoke-virtual {p0, p2}, LU/o;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const-string v0, "null cannot be cast to non-null type kotlin.Long"

    .line 19
    .line 20
    invoke-static {p2, v0}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast p2, Ljava/lang/Long;

    .line 24
    .line 25
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    invoke-virtual {p1, v0, v1}, Lb0/d;->e(J)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_0
    invoke-super {p0, p1, p2}, Lb0/b;->f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public final k(LU/n;Ljava/lang/Object;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/16 v3, 0x17

    .line 8
    .line 9
    const/4 v5, 0x7

    .line 10
    const/16 v6, 0x18

    .line 11
    .line 12
    const/4 v10, 0x1

    .line 13
    const/4 v11, 0x0

    .line 14
    instance-of v13, v2, Ljava/lang/Boolean;

    .line 15
    .line 16
    if-nez v13, :cond_3f

    .line 17
    .line 18
    instance-of v13, v2, [B

    .line 19
    .line 20
    if-nez v13, :cond_3f

    .line 21
    .line 22
    instance-of v13, v2, Ljava/lang/Double;

    .line 23
    .line 24
    if-nez v13, :cond_3f

    .line 25
    .line 26
    instance-of v13, v2, [D

    .line 27
    .line 28
    if-nez v13, :cond_3f

    .line 29
    .line 30
    instance-of v13, v2, [F

    .line 31
    .line 32
    if-nez v13, :cond_3f

    .line 33
    .line 34
    instance-of v13, v2, Ljava/lang/Integer;

    .line 35
    .line 36
    if-nez v13, :cond_3f

    .line 37
    .line 38
    instance-of v13, v2, [I

    .line 39
    .line 40
    if-nez v13, :cond_3f

    .line 41
    .line 42
    instance-of v13, v2, Ljava/util/List;

    .line 43
    .line 44
    if-nez v13, :cond_3f

    .line 45
    .line 46
    instance-of v13, v2, Ljava/lang/Long;

    .line 47
    .line 48
    if-nez v13, :cond_3f

    .line 49
    .line 50
    instance-of v13, v2, [J

    .line 51
    .line 52
    if-nez v13, :cond_3f

    .line 53
    .line 54
    instance-of v13, v2, Ljava/util/Map;

    .line 55
    .line 56
    if-nez v13, :cond_3f

    .line 57
    .line 58
    instance-of v13, v2, Ljava/lang/String;

    .line 59
    .line 60
    if-nez v13, :cond_3f

    .line 61
    .line 62
    instance-of v13, v2, Lb0/r;

    .line 63
    .line 64
    if-nez v13, :cond_3f

    .line 65
    .line 66
    instance-of v13, v2, Lb0/j;

    .line 67
    .line 68
    if-nez v13, :cond_3f

    .line 69
    .line 70
    if-nez v2, :cond_0

    .line 71
    .line 72
    goto/16 :goto_7

    .line 73
    .line 74
    :cond_0
    instance-of v13, v2, Landroid/webkit/WebResourceRequest;

    .line 75
    .line 76
    const/4 v14, 0x0

    .line 77
    iget-object v15, v0, Lb0/h;->d:Lb0/K;

    .line 78
    .line 79
    if-eqz v13, :cond_4

    .line 80
    .line 81
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    move-object v3, v2

    .line 85
    check-cast v3, Landroid/webkit/WebResourceRequest;

    .line 86
    .line 87
    iget-object v13, v15, Lb0/K;->b:Lb0/d;

    .line 88
    .line 89
    invoke-virtual {v13, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v16

    .line 93
    if-eqz v16, :cond_1

    .line 94
    .line 95
    goto/16 :goto_6

    .line 96
    .line 97
    :cond_1
    invoke-virtual {v13, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 98
    .line 99
    .line 100
    move-result-wide v16

    .line 101
    invoke-interface {v3}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 102
    .line 103
    .line 104
    move-result-object v13

    .line 105
    invoke-virtual {v13}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v13

    .line 109
    invoke-interface {v3}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    .line 110
    .line 111
    .line 112
    move-result v18

    .line 113
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 114
    .line 115
    if-lt v4, v6, :cond_2

    .line 116
    .line 117
    invoke-static {v3}, LF/a;->n(Landroid/webkit/WebResourceRequest;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    goto :goto_0

    .line 126
    :cond_2
    move-object v4, v14

    .line 127
    :goto_0
    invoke-interface {v3}, Landroid/webkit/WebResourceRequest;->hasGesture()Z

    .line 128
    .line 129
    .line 130
    move-result v6

    .line 131
    invoke-interface {v3}, Landroid/webkit/WebResourceRequest;->getMethod()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v19

    .line 135
    invoke-interface {v3}, Landroid/webkit/WebResourceRequest;->getRequestHeaders()Ljava/util/Map;

    .line 136
    .line 137
    .line 138
    move-result-object v20

    .line 139
    if-nez v20, :cond_3

    .line 140
    .line 141
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    goto :goto_1

    .line 146
    :cond_3
    invoke-interface {v3}, Landroid/webkit/WebResourceRequest;->getRequestHeaders()Ljava/util/Map;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    :goto_1
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    new-instance v7, LQ/a;

    .line 155
    .line 156
    iget-object v9, v15, Lb0/K;->a:LU/f;

    .line 157
    .line 158
    const-string v12, "dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance"

    .line 159
    .line 160
    invoke-direct {v7, v9, v12, v8, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 161
    .line 162
    .line 163
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    invoke-static/range {v18 .. v18}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 168
    .line 169
    .line 170
    move-result-object v9

    .line 171
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    new-array v5, v5, [Ljava/lang/Object;

    .line 176
    .line 177
    aput-object v8, v5, v11

    .line 178
    .line 179
    aput-object v13, v5, v10

    .line 180
    .line 181
    const/4 v8, 0x2

    .line 182
    aput-object v9, v5, v8

    .line 183
    .line 184
    const/4 v8, 0x3

    .line 185
    aput-object v4, v5, v8

    .line 186
    .line 187
    const/4 v4, 0x4

    .line 188
    aput-object v6, v5, v4

    .line 189
    .line 190
    const/4 v4, 0x5

    .line 191
    aput-object v19, v5, v4

    .line 192
    .line 193
    const/4 v4, 0x6

    .line 194
    aput-object v3, v5, v4

    .line 195
    .line 196
    invoke-static {v5}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    new-instance v4, Lb0/x;

    .line 201
    .line 202
    const/16 v5, 0x19

    .line 203
    .line 204
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v7, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 208
    .line 209
    .line 210
    goto/16 :goto_6

    .line 211
    .line 212
    :cond_4
    instance-of v4, v2, Landroid/webkit/WebResourceResponse;

    .line 213
    .line 214
    if-eqz v4, :cond_6

    .line 215
    .line 216
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 217
    .line 218
    .line 219
    move-object v3, v2

    .line 220
    check-cast v3, Landroid/webkit/WebResourceResponse;

    .line 221
    .line 222
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 223
    .line 224
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v5, :cond_5

    .line 229
    .line 230
    goto/16 :goto_6

    .line 231
    .line 232
    :cond_5
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 233
    .line 234
    .line 235
    move-result-wide v4

    .line 236
    invoke-virtual {v3}, Landroid/webkit/WebResourceResponse;->getStatusCode()I

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    int-to-long v6, v3

    .line 241
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    new-instance v8, LQ/a;

    .line 246
    .line 247
    iget-object v9, v15, Lb0/K;->a:LU/f;

    .line 248
    .line 249
    const-string v12, "dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance"

    .line 250
    .line 251
    invoke-direct {v8, v9, v12, v3, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 252
    .line 253
    .line 254
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    const/4 v5, 0x2

    .line 263
    new-array v5, v5, [Ljava/lang/Long;

    .line 264
    .line 265
    aput-object v3, v5, v11

    .line 266
    .line 267
    aput-object v4, v5, v10

    .line 268
    .line 269
    invoke-static {v5}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    new-instance v4, Lb0/x;

    .line 274
    .line 275
    const/16 v5, 0x1a

    .line 276
    .line 277
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v8, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 281
    .line 282
    .line 283
    goto/16 :goto_6

    .line 284
    .line 285
    :cond_6
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 286
    .line 287
    if-lt v4, v3, :cond_8

    .line 288
    .line 289
    invoke-static/range {p2 .. p2}, LF/b;->k(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v4

    .line 293
    if-eqz v4, :cond_8

    .line 294
    .line 295
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 296
    .line 297
    .line 298
    invoke-static/range {p2 .. p2}, LF/b;->d(Ljava/lang/Object;)Landroid/webkit/WebResourceError;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    const-string v5, "pigeon_instanceArg"

    .line 303
    .line 304
    invoke-static {v4, v5}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    iget-object v5, v15, Lb0/K;->b:Lb0/d;

    .line 308
    .line 309
    invoke-virtual {v5, v4}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v6

    .line 313
    if-eqz v6, :cond_7

    .line 314
    .line 315
    goto/16 :goto_6

    .line 316
    .line 317
    :cond_7
    invoke-virtual {v5, v4}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 318
    .line 319
    .line 320
    move-result-wide v5

    .line 321
    invoke-static {v4}, LF/b;->a(Landroid/webkit/WebResourceError;)I

    .line 322
    .line 323
    .line 324
    move-result v7

    .line 325
    int-to-long v7, v7

    .line 326
    invoke-static {v4}, LF/b;->e(Landroid/webkit/WebResourceError;)Ljava/lang/CharSequence;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    invoke-interface {v4}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v4

    .line 334
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 335
    .line 336
    .line 337
    move-result-object v9

    .line 338
    new-instance v12, LQ/a;

    .line 339
    .line 340
    iget-object v13, v15, Lb0/K;->a:LU/f;

    .line 341
    .line 342
    const-string v3, "dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance"

    .line 343
    .line 344
    invoke-direct {v12, v13, v3, v9, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 345
    .line 346
    .line 347
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 348
    .line 349
    .line 350
    move-result-object v3

    .line 351
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 352
    .line 353
    .line 354
    move-result-object v5

    .line 355
    const/4 v6, 0x3

    .line 356
    new-array v6, v6, [Ljava/lang/Object;

    .line 357
    .line 358
    aput-object v3, v6, v11

    .line 359
    .line 360
    aput-object v5, v6, v10

    .line 361
    .line 362
    const/4 v3, 0x2

    .line 363
    aput-object v4, v6, v3

    .line 364
    .line 365
    invoke-static {v6}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    new-instance v4, Lb0/x;

    .line 370
    .line 371
    const/16 v5, 0x17

    .line 372
    .line 373
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v12, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 377
    .line 378
    .line 379
    goto/16 :goto_6

    .line 380
    .line 381
    :cond_8
    instance-of v3, v2, Lw/h;

    .line 382
    .line 383
    if-eqz v3, :cond_12

    .line 384
    .line 385
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 386
    .line 387
    .line 388
    move-object v3, v2

    .line 389
    check-cast v3, Lw/h;

    .line 390
    .line 391
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 392
    .line 393
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v5

    .line 397
    if-eqz v5, :cond_9

    .line 398
    .line 399
    goto/16 :goto_6

    .line 400
    .line 401
    :cond_9
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 402
    .line 403
    .line 404
    move-result-wide v4

    .line 405
    sget-object v7, Lw/k;->b:Lw/b;

    .line 406
    .line 407
    invoke-virtual {v7}, Lw/b;->a()Z

    .line 408
    .line 409
    .line 410
    move-result v8

    .line 411
    const-string v9, "This method is not supported by the current version of the framework and the current WebView APK"

    .line 412
    .line 413
    const-class v12, Lorg/chromium/support_lib_boundary/WebResourceErrorBoundaryInterface;

    .line 414
    .line 415
    if-eqz v8, :cond_b

    .line 416
    .line 417
    iget-object v7, v3, Lw/h;->a:Landroid/webkit/WebResourceError;

    .line 418
    .line 419
    if-nez v7, :cond_a

    .line 420
    .line 421
    sget-object v7, Lw/l;->a:Lr/f;

    .line 422
    .line 423
    iget-object v8, v3, Lw/h;->b:Lorg/chromium/support_lib_boundary/WebResourceErrorBoundaryInterface;

    .line 424
    .line 425
    invoke-static {v8}, Ljava/lang/reflect/Proxy;->getInvocationHandler(Ljava/lang/Object;)Ljava/lang/reflect/InvocationHandler;

    .line 426
    .line 427
    .line 428
    move-result-object v8

    .line 429
    iget-object v7, v7, Lr/f;->b:Ljava/lang/Object;

    .line 430
    .line 431
    check-cast v7, Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;

    .line 432
    .line 433
    invoke-interface {v7, v8}, Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;->convertWebResourceError(Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v7

    .line 437
    invoke-static {v7}, LF/b;->d(Ljava/lang/Object;)Landroid/webkit/WebResourceError;

    .line 438
    .line 439
    .line 440
    move-result-object v7

    .line 441
    iput-object v7, v3, Lw/h;->a:Landroid/webkit/WebResourceError;

    .line 442
    .line 443
    :cond_a
    iget-object v7, v3, Lw/h;->a:Landroid/webkit/WebResourceError;

    .line 444
    .line 445
    invoke-static {v7}, LF/b;->a(Landroid/webkit/WebResourceError;)I

    .line 446
    .line 447
    .line 448
    move-result v7

    .line 449
    goto :goto_2

    .line 450
    :cond_b
    invoke-virtual {v7}, Lw/c;->b()Z

    .line 451
    .line 452
    .line 453
    move-result v7

    .line 454
    if-eqz v7, :cond_11

    .line 455
    .line 456
    iget-object v7, v3, Lw/h;->b:Lorg/chromium/support_lib_boundary/WebResourceErrorBoundaryInterface;

    .line 457
    .line 458
    if-nez v7, :cond_c

    .line 459
    .line 460
    sget-object v7, Lw/l;->a:Lr/f;

    .line 461
    .line 462
    iget-object v8, v3, Lw/h;->a:Landroid/webkit/WebResourceError;

    .line 463
    .line 464
    iget-object v7, v7, Lr/f;->b:Ljava/lang/Object;

    .line 465
    .line 466
    check-cast v7, Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;

    .line 467
    .line 468
    invoke-interface {v7, v8}, Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;->convertWebResourceError(Ljava/lang/Object;)Ljava/lang/reflect/InvocationHandler;

    .line 469
    .line 470
    .line 471
    move-result-object v7

    .line 472
    invoke-static {v12, v7}, LE0/a;->d(Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v7

    .line 476
    check-cast v7, Lorg/chromium/support_lib_boundary/WebResourceErrorBoundaryInterface;

    .line 477
    .line 478
    iput-object v7, v3, Lw/h;->b:Lorg/chromium/support_lib_boundary/WebResourceErrorBoundaryInterface;

    .line 479
    .line 480
    :cond_c
    iget-object v7, v3, Lw/h;->b:Lorg/chromium/support_lib_boundary/WebResourceErrorBoundaryInterface;

    .line 481
    .line 482
    invoke-interface {v7}, Lorg/chromium/support_lib_boundary/WebResourceErrorBoundaryInterface;->getErrorCode()I

    .line 483
    .line 484
    .line 485
    move-result v7

    .line 486
    :goto_2
    int-to-long v7, v7

    .line 487
    sget-object v13, Lw/k;->a:Lw/b;

    .line 488
    .line 489
    invoke-virtual {v13}, Lw/b;->a()Z

    .line 490
    .line 491
    .line 492
    move-result v16

    .line 493
    if-eqz v16, :cond_e

    .line 494
    .line 495
    iget-object v9, v3, Lw/h;->a:Landroid/webkit/WebResourceError;

    .line 496
    .line 497
    if-nez v9, :cond_d

    .line 498
    .line 499
    sget-object v9, Lw/l;->a:Lr/f;

    .line 500
    .line 501
    iget-object v12, v3, Lw/h;->b:Lorg/chromium/support_lib_boundary/WebResourceErrorBoundaryInterface;

    .line 502
    .line 503
    invoke-static {v12}, Ljava/lang/reflect/Proxy;->getInvocationHandler(Ljava/lang/Object;)Ljava/lang/reflect/InvocationHandler;

    .line 504
    .line 505
    .line 506
    move-result-object v12

    .line 507
    iget-object v9, v9, Lr/f;->b:Ljava/lang/Object;

    .line 508
    .line 509
    check-cast v9, Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;

    .line 510
    .line 511
    invoke-interface {v9, v12}, Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;->convertWebResourceError(Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    move-result-object v9

    .line 515
    invoke-static {v9}, LF/b;->d(Ljava/lang/Object;)Landroid/webkit/WebResourceError;

    .line 516
    .line 517
    .line 518
    move-result-object v9

    .line 519
    iput-object v9, v3, Lw/h;->a:Landroid/webkit/WebResourceError;

    .line 520
    .line 521
    :cond_d
    iget-object v3, v3, Lw/h;->a:Landroid/webkit/WebResourceError;

    .line 522
    .line 523
    invoke-static {v3}, LF/b;->e(Landroid/webkit/WebResourceError;)Ljava/lang/CharSequence;

    .line 524
    .line 525
    .line 526
    move-result-object v3

    .line 527
    goto :goto_3

    .line 528
    :cond_e
    invoke-virtual {v13}, Lw/c;->b()Z

    .line 529
    .line 530
    .line 531
    move-result v13

    .line 532
    if-eqz v13, :cond_10

    .line 533
    .line 534
    iget-object v9, v3, Lw/h;->b:Lorg/chromium/support_lib_boundary/WebResourceErrorBoundaryInterface;

    .line 535
    .line 536
    if-nez v9, :cond_f

    .line 537
    .line 538
    sget-object v9, Lw/l;->a:Lr/f;

    .line 539
    .line 540
    iget-object v13, v3, Lw/h;->a:Landroid/webkit/WebResourceError;

    .line 541
    .line 542
    iget-object v9, v9, Lr/f;->b:Ljava/lang/Object;

    .line 543
    .line 544
    check-cast v9, Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;

    .line 545
    .line 546
    invoke-interface {v9, v13}, Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;->convertWebResourceError(Ljava/lang/Object;)Ljava/lang/reflect/InvocationHandler;

    .line 547
    .line 548
    .line 549
    move-result-object v9

    .line 550
    invoke-static {v12, v9}, LE0/a;->d(Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    move-result-object v9

    .line 554
    check-cast v9, Lorg/chromium/support_lib_boundary/WebResourceErrorBoundaryInterface;

    .line 555
    .line 556
    iput-object v9, v3, Lw/h;->b:Lorg/chromium/support_lib_boundary/WebResourceErrorBoundaryInterface;

    .line 557
    .line 558
    :cond_f
    iget-object v3, v3, Lw/h;->b:Lorg/chromium/support_lib_boundary/WebResourceErrorBoundaryInterface;

    .line 559
    .line 560
    invoke-interface {v3}, Lorg/chromium/support_lib_boundary/WebResourceErrorBoundaryInterface;->getDescription()Ljava/lang/CharSequence;

    .line 561
    .line 562
    .line 563
    move-result-object v3

    .line 564
    :goto_3
    invoke-interface {v3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 565
    .line 566
    .line 567
    move-result-object v3

    .line 568
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 569
    .line 570
    .line 571
    move-result-object v9

    .line 572
    new-instance v12, LQ/a;

    .line 573
    .line 574
    iget-object v13, v15, Lb0/K;->a:LU/f;

    .line 575
    .line 576
    const-string v6, "dev.flutter.pigeon.webview_flutter_android.WebResourceErrorCompat.pigeon_newInstance"

    .line 577
    .line 578
    invoke-direct {v12, v13, v6, v9, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 579
    .line 580
    .line 581
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 582
    .line 583
    .line 584
    move-result-object v4

    .line 585
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 586
    .line 587
    .line 588
    move-result-object v5

    .line 589
    const/4 v6, 0x3

    .line 590
    new-array v6, v6, [Ljava/lang/Object;

    .line 591
    .line 592
    aput-object v4, v6, v11

    .line 593
    .line 594
    aput-object v5, v6, v10

    .line 595
    .line 596
    const/4 v4, 0x2

    .line 597
    aput-object v3, v6, v4

    .line 598
    .line 599
    invoke-static {v6}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 600
    .line 601
    .line 602
    move-result-object v3

    .line 603
    new-instance v4, Lb0/x;

    .line 604
    .line 605
    const/16 v5, 0x18

    .line 606
    .line 607
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 608
    .line 609
    .line 610
    invoke-virtual {v12, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 611
    .line 612
    .line 613
    goto/16 :goto_6

    .line 614
    .line 615
    :cond_10
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    .line 616
    .line 617
    invoke-direct {v1, v9}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    throw v1

    .line 621
    :cond_11
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    .line 622
    .line 623
    invoke-direct {v1, v9}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 624
    .line 625
    .line 626
    throw v1

    .line 627
    :cond_12
    instance-of v3, v2, Lb0/c0;

    .line 628
    .line 629
    if-eqz v3, :cond_14

    .line 630
    .line 631
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 632
    .line 633
    .line 634
    move-object v3, v2

    .line 635
    check-cast v3, Lb0/c0;

    .line 636
    .line 637
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 638
    .line 639
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 640
    .line 641
    .line 642
    move-result v5

    .line 643
    if-eqz v5, :cond_13

    .line 644
    .line 645
    goto/16 :goto_6

    .line 646
    .line 647
    :cond_13
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 648
    .line 649
    .line 650
    move-result-wide v4

    .line 651
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 652
    .line 653
    .line 654
    move-result-object v6

    .line 655
    new-instance v7, LQ/a;

    .line 656
    .line 657
    iget-object v8, v15, Lb0/K;->a:LU/f;

    .line 658
    .line 659
    const-string v9, "dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance"

    .line 660
    .line 661
    invoke-direct {v7, v8, v9, v6, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 662
    .line 663
    .line 664
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 665
    .line 666
    .line 667
    move-result-object v4

    .line 668
    iget-wide v5, v3, Lb0/c0;->a:J

    .line 669
    .line 670
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 671
    .line 672
    .line 673
    move-result-object v5

    .line 674
    iget-wide v8, v3, Lb0/c0;->b:J

    .line 675
    .line 676
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 677
    .line 678
    .line 679
    move-result-object v3

    .line 680
    const/4 v6, 0x3

    .line 681
    new-array v6, v6, [Ljava/lang/Long;

    .line 682
    .line 683
    aput-object v4, v6, v11

    .line 684
    .line 685
    aput-object v5, v6, v10

    .line 686
    .line 687
    const/4 v4, 0x2

    .line 688
    aput-object v3, v6, v4

    .line 689
    .line 690
    invoke-static {v6}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 691
    .line 692
    .line 693
    move-result-object v3

    .line 694
    new-instance v4, Lb0/G;

    .line 695
    .line 696
    const/4 v5, 0x5

    .line 697
    invoke-direct {v4, v5}, Lb0/G;-><init>(I)V

    .line 698
    .line 699
    .line 700
    invoke-virtual {v7, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 701
    .line 702
    .line 703
    goto/16 :goto_6

    .line 704
    .line 705
    :cond_14
    instance-of v3, v2, Landroid/webkit/ConsoleMessage;

    .line 706
    .line 707
    if-eqz v3, :cond_1b

    .line 708
    .line 709
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 710
    .line 711
    .line 712
    move-object v3, v2

    .line 713
    check-cast v3, Landroid/webkit/ConsoleMessage;

    .line 714
    .line 715
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 716
    .line 717
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 718
    .line 719
    .line 720
    move-result v5

    .line 721
    if-eqz v5, :cond_15

    .line 722
    .line 723
    goto/16 :goto_6

    .line 724
    .line 725
    :cond_15
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 726
    .line 727
    .line 728
    move-result-wide v4

    .line 729
    invoke-virtual {v3}, Landroid/webkit/ConsoleMessage;->lineNumber()I

    .line 730
    .line 731
    .line 732
    move-result v6

    .line 733
    int-to-long v6, v6

    .line 734
    invoke-virtual {v3}, Landroid/webkit/ConsoleMessage;->message()Ljava/lang/String;

    .line 735
    .line 736
    .line 737
    move-result-object v8

    .line 738
    sget-object v9, Lb0/k;->a:[I

    .line 739
    .line 740
    invoke-virtual {v3}, Landroid/webkit/ConsoleMessage;->messageLevel()Landroid/webkit/ConsoleMessage$MessageLevel;

    .line 741
    .line 742
    .line 743
    move-result-object v12

    .line 744
    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    .line 745
    .line 746
    .line 747
    move-result v12

    .line 748
    aget v9, v9, v12

    .line 749
    .line 750
    if-eq v9, v10, :cond_1a

    .line 751
    .line 752
    const/4 v12, 0x2

    .line 753
    if-eq v9, v12, :cond_19

    .line 754
    .line 755
    const/4 v12, 0x3

    .line 756
    if-eq v9, v12, :cond_18

    .line 757
    .line 758
    const/4 v12, 0x4

    .line 759
    if-eq v9, v12, :cond_17

    .line 760
    .line 761
    const/4 v12, 0x5

    .line 762
    if-eq v9, v12, :cond_16

    .line 763
    .line 764
    sget-object v9, Lb0/j;->i:Lb0/j;

    .line 765
    .line 766
    goto :goto_4

    .line 767
    :cond_16
    sget-object v9, Lb0/j;->d:Lb0/j;

    .line 768
    .line 769
    goto :goto_4

    .line 770
    :cond_17
    sget-object v9, Lb0/j;->e:Lb0/j;

    .line 771
    .line 772
    goto :goto_4

    .line 773
    :cond_18
    sget-object v9, Lb0/j;->h:Lb0/j;

    .line 774
    .line 775
    goto :goto_4

    .line 776
    :cond_19
    sget-object v9, Lb0/j;->f:Lb0/j;

    .line 777
    .line 778
    goto :goto_4

    .line 779
    :cond_1a
    sget-object v9, Lb0/j;->g:Lb0/j;

    .line 780
    .line 781
    :goto_4
    invoke-virtual {v3}, Landroid/webkit/ConsoleMessage;->sourceId()Ljava/lang/String;

    .line 782
    .line 783
    .line 784
    move-result-object v3

    .line 785
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 786
    .line 787
    .line 788
    move-result-object v12

    .line 789
    new-instance v13, LQ/a;

    .line 790
    .line 791
    iget-object v10, v15, Lb0/K;->a:LU/f;

    .line 792
    .line 793
    const-string v11, "dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance"

    .line 794
    .line 795
    invoke-direct {v13, v10, v11, v12, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 796
    .line 797
    .line 798
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 799
    .line 800
    .line 801
    move-result-object v4

    .line 802
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 803
    .line 804
    .line 805
    move-result-object v5

    .line 806
    const/4 v6, 0x5

    .line 807
    new-array v6, v6, [Ljava/lang/Object;

    .line 808
    .line 809
    const/4 v7, 0x0

    .line 810
    aput-object v4, v6, v7

    .line 811
    .line 812
    const/4 v4, 0x1

    .line 813
    aput-object v5, v6, v4

    .line 814
    .line 815
    const/4 v4, 0x2

    .line 816
    aput-object v8, v6, v4

    .line 817
    .line 818
    const/4 v4, 0x3

    .line 819
    aput-object v9, v6, v4

    .line 820
    .line 821
    const/4 v4, 0x4

    .line 822
    aput-object v3, v6, v4

    .line 823
    .line 824
    invoke-static {v6}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 825
    .line 826
    .line 827
    move-result-object v3

    .line 828
    new-instance v4, Lb0/x;

    .line 829
    .line 830
    invoke-direct {v4, v7}, Lb0/x;-><init>(I)V

    .line 831
    .line 832
    .line 833
    invoke-virtual {v13, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 834
    .line 835
    .line 836
    goto/16 :goto_6

    .line 837
    .line 838
    :cond_1b
    instance-of v3, v2, Landroid/webkit/CookieManager;

    .line 839
    .line 840
    if-eqz v3, :cond_1d

    .line 841
    .line 842
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 843
    .line 844
    .line 845
    move-object v3, v2

    .line 846
    check-cast v3, Landroid/webkit/CookieManager;

    .line 847
    .line 848
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 849
    .line 850
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 851
    .line 852
    .line 853
    move-result v5

    .line 854
    if-eqz v5, :cond_1c

    .line 855
    .line 856
    goto/16 :goto_6

    .line 857
    .line 858
    :cond_1c
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 859
    .line 860
    .line 861
    move-result-wide v3

    .line 862
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 863
    .line 864
    .line 865
    move-result-object v5

    .line 866
    new-instance v6, LQ/a;

    .line 867
    .line 868
    iget-object v7, v15, Lb0/K;->a:LU/f;

    .line 869
    .line 870
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance"

    .line 871
    .line 872
    invoke-direct {v6, v7, v8, v5, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 873
    .line 874
    .line 875
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 876
    .line 877
    .line 878
    move-result-object v3

    .line 879
    invoke-static {v3}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 880
    .line 881
    .line 882
    move-result-object v3

    .line 883
    new-instance v4, Lb0/x;

    .line 884
    .line 885
    const/4 v5, 0x1

    .line 886
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 887
    .line 888
    .line 889
    invoke-virtual {v6, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 890
    .line 891
    .line 892
    goto/16 :goto_6

    .line 893
    .line 894
    :cond_1d
    instance-of v3, v2, Landroid/webkit/WebView;

    .line 895
    .line 896
    if-eqz v3, :cond_1f

    .line 897
    .line 898
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 899
    .line 900
    .line 901
    move-object v3, v2

    .line 902
    check-cast v3, Landroid/webkit/WebView;

    .line 903
    .line 904
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 905
    .line 906
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 907
    .line 908
    .line 909
    move-result v5

    .line 910
    if-eqz v5, :cond_1e

    .line 911
    .line 912
    goto/16 :goto_6

    .line 913
    .line 914
    :cond_1e
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 915
    .line 916
    .line 917
    move-result-wide v3

    .line 918
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 919
    .line 920
    .line 921
    move-result-object v5

    .line 922
    new-instance v6, LQ/a;

    .line 923
    .line 924
    iget-object v7, v15, Lb0/K;->a:LU/f;

    .line 925
    .line 926
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance"

    .line 927
    .line 928
    invoke-direct {v6, v7, v8, v5, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 929
    .line 930
    .line 931
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 932
    .line 933
    .line 934
    move-result-object v3

    .line 935
    invoke-static {v3}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 936
    .line 937
    .line 938
    move-result-object v3

    .line 939
    new-instance v4, Lb0/G;

    .line 940
    .line 941
    const/4 v5, 0x0

    .line 942
    invoke-direct {v4, v5}, Lb0/G;-><init>(I)V

    .line 943
    .line 944
    .line 945
    invoke-virtual {v6, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 946
    .line 947
    .line 948
    goto/16 :goto_6

    .line 949
    .line 950
    :cond_1f
    instance-of v3, v2, Landroid/webkit/WebSettings;

    .line 951
    .line 952
    if-eqz v3, :cond_21

    .line 953
    .line 954
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 955
    .line 956
    .line 957
    move-object v3, v2

    .line 958
    check-cast v3, Landroid/webkit/WebSettings;

    .line 959
    .line 960
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 961
    .line 962
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 963
    .line 964
    .line 965
    move-result v5

    .line 966
    if-eqz v5, :cond_20

    .line 967
    .line 968
    goto/16 :goto_6

    .line 969
    .line 970
    :cond_20
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 971
    .line 972
    .line 973
    move-result-wide v3

    .line 974
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 975
    .line 976
    .line 977
    move-result-object v5

    .line 978
    new-instance v6, LQ/a;

    .line 979
    .line 980
    iget-object v7, v15, Lb0/K;->a:LU/f;

    .line 981
    .line 982
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance"

    .line 983
    .line 984
    invoke-direct {v6, v7, v8, v5, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 985
    .line 986
    .line 987
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 988
    .line 989
    .line 990
    move-result-object v3

    .line 991
    invoke-static {v3}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 992
    .line 993
    .line 994
    move-result-object v3

    .line 995
    new-instance v4, Lb0/x;

    .line 996
    .line 997
    const/16 v5, 0x1b

    .line 998
    .line 999
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 1000
    .line 1001
    .line 1002
    invoke-virtual {v6, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 1003
    .line 1004
    .line 1005
    goto/16 :goto_6

    .line 1006
    .line 1007
    :cond_21
    instance-of v3, v2, Lb0/w;

    .line 1008
    .line 1009
    if-eqz v3, :cond_23

    .line 1010
    .line 1011
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1012
    .line 1013
    .line 1014
    move-object v3, v2

    .line 1015
    check-cast v3, Lb0/w;

    .line 1016
    .line 1017
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 1018
    .line 1019
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 1020
    .line 1021
    .line 1022
    move-result v3

    .line 1023
    if-eqz v3, :cond_22

    .line 1024
    .line 1025
    goto/16 :goto_6

    .line 1026
    .line 1027
    :cond_22
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1028
    .line 1029
    const-string v2, "Attempting to create a new Dart instance of JavaScriptChannel, but the class has a nonnull callback method."

    .line 1030
    .line 1031
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1032
    .line 1033
    .line 1034
    throw v1

    .line 1035
    :cond_23
    instance-of v3, v2, Landroid/webkit/WebViewClient;

    .line 1036
    .line 1037
    if-eqz v3, :cond_25

    .line 1038
    .line 1039
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1040
    .line 1041
    .line 1042
    move-object v3, v2

    .line 1043
    check-cast v3, Landroid/webkit/WebViewClient;

    .line 1044
    .line 1045
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 1046
    .line 1047
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 1048
    .line 1049
    .line 1050
    move-result v5

    .line 1051
    if-eqz v5, :cond_24

    .line 1052
    .line 1053
    goto/16 :goto_6

    .line 1054
    .line 1055
    :cond_24
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 1056
    .line 1057
    .line 1058
    move-result-wide v3

    .line 1059
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v5

    .line 1063
    new-instance v6, LQ/a;

    .line 1064
    .line 1065
    iget-object v7, v15, Lb0/K;->a:LU/f;

    .line 1066
    .line 1067
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance"

    .line 1068
    .line 1069
    invoke-direct {v6, v7, v8, v5, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 1070
    .line 1071
    .line 1072
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v3

    .line 1076
    invoke-static {v3}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v3

    .line 1080
    new-instance v4, Lb0/G;

    .line 1081
    .line 1082
    const/4 v5, 0x2

    .line 1083
    invoke-direct {v4, v5}, Lb0/G;-><init>(I)V

    .line 1084
    .line 1085
    .line 1086
    invoke-virtual {v6, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 1087
    .line 1088
    .line 1089
    goto/16 :goto_6

    .line 1090
    .line 1091
    :cond_25
    instance-of v3, v2, Landroid/webkit/DownloadListener;

    .line 1092
    .line 1093
    if-eqz v3, :cond_27

    .line 1094
    .line 1095
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1096
    .line 1097
    .line 1098
    move-object v3, v2

    .line 1099
    check-cast v3, Landroid/webkit/DownloadListener;

    .line 1100
    .line 1101
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 1102
    .line 1103
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 1104
    .line 1105
    .line 1106
    move-result v3

    .line 1107
    if-eqz v3, :cond_26

    .line 1108
    .line 1109
    goto/16 :goto_6

    .line 1110
    .line 1111
    :cond_26
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1112
    .line 1113
    const-string v2, "Attempting to create a new Dart instance of DownloadListener, but the class has a nonnull callback method."

    .line 1114
    .line 1115
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1116
    .line 1117
    .line 1118
    throw v1

    .line 1119
    :cond_27
    instance-of v3, v2, Lb0/S;

    .line 1120
    .line 1121
    if-eqz v3, :cond_29

    .line 1122
    .line 1123
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1124
    .line 1125
    .line 1126
    move-object v3, v2

    .line 1127
    check-cast v3, Lb0/S;

    .line 1128
    .line 1129
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 1130
    .line 1131
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 1132
    .line 1133
    .line 1134
    move-result v5

    .line 1135
    if-eqz v5, :cond_28

    .line 1136
    .line 1137
    goto/16 :goto_6

    .line 1138
    .line 1139
    :cond_28
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 1140
    .line 1141
    .line 1142
    move-result-wide v3

    .line 1143
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 1144
    .line 1145
    .line 1146
    move-result-object v5

    .line 1147
    new-instance v6, LQ/a;

    .line 1148
    .line 1149
    iget-object v7, v15, Lb0/K;->a:LU/f;

    .line 1150
    .line 1151
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.pigeon_newInstance"

    .line 1152
    .line 1153
    invoke-direct {v6, v7, v8, v5, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 1154
    .line 1155
    .line 1156
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v3

    .line 1160
    invoke-static {v3}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 1161
    .line 1162
    .line 1163
    move-result-object v3

    .line 1164
    new-instance v4, Lb0/x;

    .line 1165
    .line 1166
    const/16 v5, 0xf

    .line 1167
    .line 1168
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 1169
    .line 1170
    .line 1171
    invoke-virtual {v6, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 1172
    .line 1173
    .line 1174
    goto/16 :goto_6

    .line 1175
    .line 1176
    :cond_29
    instance-of v3, v2, Lb0/s;

    .line 1177
    .line 1178
    if-eqz v3, :cond_2b

    .line 1179
    .line 1180
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1181
    .line 1182
    .line 1183
    move-object v3, v2

    .line 1184
    check-cast v3, Lb0/s;

    .line 1185
    .line 1186
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 1187
    .line 1188
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 1189
    .line 1190
    .line 1191
    move-result v5

    .line 1192
    if-eqz v5, :cond_2a

    .line 1193
    .line 1194
    goto/16 :goto_6

    .line 1195
    .line 1196
    :cond_2a
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 1197
    .line 1198
    .line 1199
    move-result-wide v3

    .line 1200
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v5

    .line 1204
    new-instance v6, LQ/a;

    .line 1205
    .line 1206
    iget-object v7, v15, Lb0/K;->a:LU/f;

    .line 1207
    .line 1208
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance"

    .line 1209
    .line 1210
    invoke-direct {v6, v7, v8, v5, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 1211
    .line 1212
    .line 1213
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v3

    .line 1217
    invoke-static {v3}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 1218
    .line 1219
    .line 1220
    move-result-object v3

    .line 1221
    new-instance v4, Lb0/x;

    .line 1222
    .line 1223
    const/4 v5, 0x6

    .line 1224
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 1225
    .line 1226
    .line 1227
    invoke-virtual {v6, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 1228
    .line 1229
    .line 1230
    goto/16 :goto_6

    .line 1231
    .line 1232
    :cond_2b
    instance-of v3, v2, Landroid/webkit/WebStorage;

    .line 1233
    .line 1234
    if-eqz v3, :cond_2d

    .line 1235
    .line 1236
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1237
    .line 1238
    .line 1239
    move-object v3, v2

    .line 1240
    check-cast v3, Landroid/webkit/WebStorage;

    .line 1241
    .line 1242
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 1243
    .line 1244
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 1245
    .line 1246
    .line 1247
    move-result v5

    .line 1248
    if-eqz v5, :cond_2c

    .line 1249
    .line 1250
    goto/16 :goto_6

    .line 1251
    .line 1252
    :cond_2c
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 1253
    .line 1254
    .line 1255
    move-result-wide v3

    .line 1256
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 1257
    .line 1258
    .line 1259
    move-result-object v5

    .line 1260
    new-instance v6, LQ/a;

    .line 1261
    .line 1262
    iget-object v7, v15, Lb0/K;->a:LU/f;

    .line 1263
    .line 1264
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance"

    .line 1265
    .line 1266
    invoke-direct {v6, v7, v8, v5, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 1267
    .line 1268
    .line 1269
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v3

    .line 1273
    invoke-static {v3}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 1274
    .line 1275
    .line 1276
    move-result-object v3

    .line 1277
    new-instance v4, Lb0/x;

    .line 1278
    .line 1279
    const/16 v5, 0x1c

    .line 1280
    .line 1281
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 1282
    .line 1283
    .line 1284
    invoke-virtual {v6, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 1285
    .line 1286
    .line 1287
    goto/16 :goto_6

    .line 1288
    .line 1289
    :cond_2d
    instance-of v3, v2, Landroid/webkit/WebChromeClient$FileChooserParams;

    .line 1290
    .line 1291
    if-eqz v3, :cond_32

    .line 1292
    .line 1293
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1294
    .line 1295
    .line 1296
    move-object v3, v2

    .line 1297
    check-cast v3, Landroid/webkit/WebChromeClient$FileChooserParams;

    .line 1298
    .line 1299
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 1300
    .line 1301
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 1302
    .line 1303
    .line 1304
    move-result v5

    .line 1305
    if-eqz v5, :cond_2e

    .line 1306
    .line 1307
    goto/16 :goto_6

    .line 1308
    .line 1309
    :cond_2e
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 1310
    .line 1311
    .line 1312
    move-result-wide v4

    .line 1313
    invoke-virtual {v3}, Landroid/webkit/WebChromeClient$FileChooserParams;->isCaptureEnabled()Z

    .line 1314
    .line 1315
    .line 1316
    move-result v6

    .line 1317
    invoke-virtual {v3}, Landroid/webkit/WebChromeClient$FileChooserParams;->getAcceptTypes()[Ljava/lang/String;

    .line 1318
    .line 1319
    .line 1320
    move-result-object v7

    .line 1321
    invoke-static {v7}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 1322
    .line 1323
    .line 1324
    move-result-object v7

    .line 1325
    invoke-virtual {v3}, Landroid/webkit/WebChromeClient$FileChooserParams;->getMode()I

    .line 1326
    .line 1327
    .line 1328
    move-result v8

    .line 1329
    if-eqz v8, :cond_31

    .line 1330
    .line 1331
    const/4 v9, 0x1

    .line 1332
    if-eq v8, v9, :cond_30

    .line 1333
    .line 1334
    const/4 v9, 0x3

    .line 1335
    if-eq v8, v9, :cond_2f

    .line 1336
    .line 1337
    sget-object v8, Lb0/r;->g:Lb0/r;

    .line 1338
    .line 1339
    goto :goto_5

    .line 1340
    :cond_2f
    sget-object v8, Lb0/r;->f:Lb0/r;

    .line 1341
    .line 1342
    goto :goto_5

    .line 1343
    :cond_30
    sget-object v8, Lb0/r;->e:Lb0/r;

    .line 1344
    .line 1345
    goto :goto_5

    .line 1346
    :cond_31
    sget-object v8, Lb0/r;->d:Lb0/r;

    .line 1347
    .line 1348
    :goto_5
    invoke-virtual {v3}, Landroid/webkit/WebChromeClient$FileChooserParams;->getFilenameHint()Ljava/lang/String;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v3

    .line 1352
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 1353
    .line 1354
    .line 1355
    move-result-object v9

    .line 1356
    new-instance v10, LQ/a;

    .line 1357
    .line 1358
    iget-object v11, v15, Lb0/K;->a:LU/f;

    .line 1359
    .line 1360
    const-string v12, "dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance"

    .line 1361
    .line 1362
    invoke-direct {v10, v11, v12, v9, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 1363
    .line 1364
    .line 1365
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1366
    .line 1367
    .line 1368
    move-result-object v4

    .line 1369
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1370
    .line 1371
    .line 1372
    move-result-object v5

    .line 1373
    const/4 v6, 0x5

    .line 1374
    new-array v9, v6, [Ljava/lang/Object;

    .line 1375
    .line 1376
    const/4 v11, 0x0

    .line 1377
    aput-object v4, v9, v11

    .line 1378
    .line 1379
    const/4 v4, 0x1

    .line 1380
    aput-object v5, v9, v4

    .line 1381
    .line 1382
    const/4 v4, 0x2

    .line 1383
    aput-object v7, v9, v4

    .line 1384
    .line 1385
    const/4 v4, 0x3

    .line 1386
    aput-object v8, v9, v4

    .line 1387
    .line 1388
    const/4 v4, 0x4

    .line 1389
    aput-object v3, v9, v4

    .line 1390
    .line 1391
    invoke-static {v9}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 1392
    .line 1393
    .line 1394
    move-result-object v3

    .line 1395
    new-instance v4, Lb0/x;

    .line 1396
    .line 1397
    invoke-direct {v4, v6}, Lb0/x;-><init>(I)V

    .line 1398
    .line 1399
    .line 1400
    invoke-virtual {v10, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 1401
    .line 1402
    .line 1403
    goto/16 :goto_6

    .line 1404
    .line 1405
    :cond_32
    instance-of v3, v2, Landroid/webkit/PermissionRequest;

    .line 1406
    .line 1407
    if-eqz v3, :cond_34

    .line 1408
    .line 1409
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1410
    .line 1411
    .line 1412
    move-object v3, v2

    .line 1413
    check-cast v3, Landroid/webkit/PermissionRequest;

    .line 1414
    .line 1415
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 1416
    .line 1417
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 1418
    .line 1419
    .line 1420
    move-result v5

    .line 1421
    if-eqz v5, :cond_33

    .line 1422
    .line 1423
    goto/16 :goto_6

    .line 1424
    .line 1425
    :cond_33
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 1426
    .line 1427
    .line 1428
    move-result-wide v4

    .line 1429
    invoke-virtual {v3}, Landroid/webkit/PermissionRequest;->getResources()[Ljava/lang/String;

    .line 1430
    .line 1431
    .line 1432
    move-result-object v3

    .line 1433
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 1434
    .line 1435
    .line 1436
    move-result-object v3

    .line 1437
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 1438
    .line 1439
    .line 1440
    move-result-object v6

    .line 1441
    new-instance v7, LQ/a;

    .line 1442
    .line 1443
    iget-object v8, v15, Lb0/K;->a:LU/f;

    .line 1444
    .line 1445
    const-string v9, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance"

    .line 1446
    .line 1447
    invoke-direct {v7, v8, v9, v6, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 1448
    .line 1449
    .line 1450
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1451
    .line 1452
    .line 1453
    move-result-object v4

    .line 1454
    const/4 v5, 0x2

    .line 1455
    new-array v5, v5, [Ljava/lang/Object;

    .line 1456
    .line 1457
    const/4 v6, 0x0

    .line 1458
    aput-object v4, v5, v6

    .line 1459
    .line 1460
    const/4 v4, 0x1

    .line 1461
    aput-object v3, v5, v4

    .line 1462
    .line 1463
    invoke-static {v5}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 1464
    .line 1465
    .line 1466
    move-result-object v3

    .line 1467
    new-instance v4, Lb0/x;

    .line 1468
    .line 1469
    const/16 v5, 0xb

    .line 1470
    .line 1471
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 1472
    .line 1473
    .line 1474
    invoke-virtual {v7, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 1475
    .line 1476
    .line 1477
    goto/16 :goto_6

    .line 1478
    .line 1479
    :cond_34
    instance-of v3, v2, Landroid/webkit/WebChromeClient$CustomViewCallback;

    .line 1480
    .line 1481
    if-eqz v3, :cond_36

    .line 1482
    .line 1483
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1484
    .line 1485
    .line 1486
    move-object v3, v2

    .line 1487
    check-cast v3, Landroid/webkit/WebChromeClient$CustomViewCallback;

    .line 1488
    .line 1489
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 1490
    .line 1491
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 1492
    .line 1493
    .line 1494
    move-result v5

    .line 1495
    if-eqz v5, :cond_35

    .line 1496
    .line 1497
    goto/16 :goto_6

    .line 1498
    .line 1499
    :cond_35
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 1500
    .line 1501
    .line 1502
    move-result-wide v3

    .line 1503
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 1504
    .line 1505
    .line 1506
    move-result-object v5

    .line 1507
    new-instance v6, LQ/a;

    .line 1508
    .line 1509
    iget-object v7, v15, Lb0/K;->a:LU/f;

    .line 1510
    .line 1511
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance"

    .line 1512
    .line 1513
    invoke-direct {v6, v7, v8, v5, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 1514
    .line 1515
    .line 1516
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1517
    .line 1518
    .line 1519
    move-result-object v3

    .line 1520
    invoke-static {v3}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 1521
    .line 1522
    .line 1523
    move-result-object v3

    .line 1524
    new-instance v4, Lb0/x;

    .line 1525
    .line 1526
    const/4 v5, 0x2

    .line 1527
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 1528
    .line 1529
    .line 1530
    invoke-virtual {v6, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 1531
    .line 1532
    .line 1533
    goto/16 :goto_6

    .line 1534
    .line 1535
    :cond_36
    instance-of v3, v2, Landroid/view/View;

    .line 1536
    .line 1537
    if-eqz v3, :cond_38

    .line 1538
    .line 1539
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1540
    .line 1541
    .line 1542
    move-object v3, v2

    .line 1543
    check-cast v3, Landroid/view/View;

    .line 1544
    .line 1545
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 1546
    .line 1547
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 1548
    .line 1549
    .line 1550
    move-result v5

    .line 1551
    if-eqz v5, :cond_37

    .line 1552
    .line 1553
    goto/16 :goto_6

    .line 1554
    .line 1555
    :cond_37
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 1556
    .line 1557
    .line 1558
    move-result-wide v3

    .line 1559
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 1560
    .line 1561
    .line 1562
    move-result-object v5

    .line 1563
    new-instance v6, LQ/a;

    .line 1564
    .line 1565
    iget-object v7, v15, Lb0/K;->a:LU/f;

    .line 1566
    .line 1567
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance"

    .line 1568
    .line 1569
    invoke-direct {v6, v7, v8, v5, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 1570
    .line 1571
    .line 1572
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1573
    .line 1574
    .line 1575
    move-result-object v3

    .line 1576
    invoke-static {v3}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 1577
    .line 1578
    .line 1579
    move-result-object v3

    .line 1580
    new-instance v4, Lb0/x;

    .line 1581
    .line 1582
    const/16 v5, 0xe

    .line 1583
    .line 1584
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 1585
    .line 1586
    .line 1587
    invoke-virtual {v6, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 1588
    .line 1589
    .line 1590
    goto :goto_6

    .line 1591
    :cond_38
    instance-of v3, v2, Landroid/webkit/GeolocationPermissions$Callback;

    .line 1592
    .line 1593
    if-eqz v3, :cond_3a

    .line 1594
    .line 1595
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1596
    .line 1597
    .line 1598
    move-object v3, v2

    .line 1599
    check-cast v3, Landroid/webkit/GeolocationPermissions$Callback;

    .line 1600
    .line 1601
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 1602
    .line 1603
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 1604
    .line 1605
    .line 1606
    move-result v6

    .line 1607
    if-eqz v6, :cond_39

    .line 1608
    .line 1609
    goto :goto_6

    .line 1610
    :cond_39
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 1611
    .line 1612
    .line 1613
    move-result-wide v3

    .line 1614
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 1615
    .line 1616
    .line 1617
    move-result-object v6

    .line 1618
    new-instance v7, LQ/a;

    .line 1619
    .line 1620
    iget-object v8, v15, Lb0/K;->a:LU/f;

    .line 1621
    .line 1622
    const-string v9, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance"

    .line 1623
    .line 1624
    invoke-direct {v7, v8, v9, v6, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 1625
    .line 1626
    .line 1627
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1628
    .line 1629
    .line 1630
    move-result-object v3

    .line 1631
    invoke-static {v3}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 1632
    .line 1633
    .line 1634
    move-result-object v3

    .line 1635
    new-instance v4, Lb0/x;

    .line 1636
    .line 1637
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 1638
    .line 1639
    .line 1640
    invoke-virtual {v7, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 1641
    .line 1642
    .line 1643
    goto :goto_6

    .line 1644
    :cond_3a
    instance-of v3, v2, Landroid/webkit/HttpAuthHandler;

    .line 1645
    .line 1646
    if-eqz v3, :cond_3c

    .line 1647
    .line 1648
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1649
    .line 1650
    .line 1651
    move-object v3, v2

    .line 1652
    check-cast v3, Landroid/webkit/HttpAuthHandler;

    .line 1653
    .line 1654
    iget-object v4, v15, Lb0/K;->b:Lb0/d;

    .line 1655
    .line 1656
    invoke-virtual {v4, v3}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 1657
    .line 1658
    .line 1659
    move-result v5

    .line 1660
    if-eqz v5, :cond_3b

    .line 1661
    .line 1662
    goto :goto_6

    .line 1663
    :cond_3b
    invoke-virtual {v4, v3}, Lb0/d;->b(Ljava/lang/Object;)J

    .line 1664
    .line 1665
    .line 1666
    move-result-wide v3

    .line 1667
    invoke-virtual {v15}, Lb0/K;->a()LU/j;

    .line 1668
    .line 1669
    .line 1670
    move-result-object v5

    .line 1671
    new-instance v6, LQ/a;

    .line 1672
    .line 1673
    iget-object v7, v15, Lb0/K;->a:LU/f;

    .line 1674
    .line 1675
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance"

    .line 1676
    .line 1677
    invoke-direct {v6, v7, v8, v5, v14}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 1678
    .line 1679
    .line 1680
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1681
    .line 1682
    .line 1683
    move-result-object v3

    .line 1684
    invoke-static {v3}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 1685
    .line 1686
    .line 1687
    move-result-object v3

    .line 1688
    new-instance v4, Lb0/x;

    .line 1689
    .line 1690
    const/16 v5, 0x9

    .line 1691
    .line 1692
    invoke-direct {v4, v5}, Lb0/x;-><init>(I)V

    .line 1693
    .line 1694
    .line 1695
    invoke-virtual {v6, v3, v4}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 1696
    .line 1697
    .line 1698
    :cond_3c
    :goto_6
    iget-object v3, v15, Lb0/K;->b:Lb0/d;

    .line 1699
    .line 1700
    invoke-virtual {v3, v2}, Lb0/d;->d(Ljava/lang/Object;)Z

    .line 1701
    .line 1702
    .line 1703
    move-result v3

    .line 1704
    if-eqz v3, :cond_3e

    .line 1705
    .line 1706
    const/16 v3, 0x80

    .line 1707
    .line 1708
    invoke-virtual {v1, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 1709
    .line 1710
    .line 1711
    iget-object v3, v15, Lb0/K;->b:Lb0/d;

    .line 1712
    .line 1713
    invoke-virtual {v3}, Lb0/d;->f()V

    .line 1714
    .line 1715
    .line 1716
    iget-object v4, v3, Lb0/d;->b:Ljava/util/WeakHashMap;

    .line 1717
    .line 1718
    invoke-virtual {v4, v2}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1719
    .line 1720
    .line 1721
    move-result-object v4

    .line 1722
    check-cast v4, Ljava/lang/Long;

    .line 1723
    .line 1724
    if-eqz v4, :cond_3d

    .line 1725
    .line 1726
    iget-object v3, v3, Lb0/d;->d:Ljava/util/HashMap;

    .line 1727
    .line 1728
    invoke-virtual {v3, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1729
    .line 1730
    .line 1731
    :cond_3d
    invoke-virtual {v0, v1, v4}, Lb0/h;->k(LU/n;Ljava/lang/Object;)V

    .line 1732
    .line 1733
    .line 1734
    return-void

    .line 1735
    :cond_3e
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1736
    .line 1737
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1738
    .line 1739
    .line 1740
    move-result-object v3

    .line 1741
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 1742
    .line 1743
    .line 1744
    move-result-object v3

    .line 1745
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1746
    .line 1747
    const-string v5, "Unsupported value: \'"

    .line 1748
    .line 1749
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1750
    .line 1751
    .line 1752
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1753
    .line 1754
    .line 1755
    const-string v2, "\' of type \'"

    .line 1756
    .line 1757
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1758
    .line 1759
    .line 1760
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1761
    .line 1762
    .line 1763
    const-string v2, "\'"

    .line 1764
    .line 1765
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1766
    .line 1767
    .line 1768
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1769
    .line 1770
    .line 1771
    move-result-object v2

    .line 1772
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1773
    .line 1774
    .line 1775
    throw v1

    .line 1776
    :cond_3f
    :goto_7
    invoke-super/range {p0 .. p2}, Lb0/b;->k(LU/n;Ljava/lang/Object;)V

    .line 1777
    .line 1778
    .line 1779
    return-void
.end method
