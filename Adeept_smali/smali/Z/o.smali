.class public final synthetic LZ/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LU/b;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:LZ/i;


# direct methods
.method public synthetic constructor <init>(LZ/i;I)V
    .locals 0

    .line 1
    iput p2, p0, LZ/o;->b:I

    iput-object p1, p0, LZ/o;->c:LZ/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/Object;LA/a;)V
    .locals 10

    .line 1
    iget v0, p0, LZ/o;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LZ/o;->c:LZ/i;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    :try_start_0
    invoke-virtual {p1}, LZ/i;->c()LZ/k;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    invoke-static {p1}, LE0/a;->A(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    invoke-virtual {p2, v0}, LA/a;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_0
    new-instance v0, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    check-cast p1, Ljava/util/ArrayList;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, LZ/r;

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, LZ/n;

    .line 51
    .line 52
    new-instance v2, LZ/p;

    .line 53
    .line 54
    const/4 v3, 0x2

    .line 55
    invoke-direct {v2, v0, p2, v3}, LZ/p;-><init>(Ljava/util/ArrayList;LA/a;I)V

    .line 56
    .line 57
    .line 58
    iget-object p2, p0, LZ/o;->c:LZ/i;

    .line 59
    .line 60
    iget-object p2, p2, LZ/i;->c:LL/d;

    .line 61
    .line 62
    const/4 v0, 0x0

    .line 63
    if-eqz p2, :cond_1

    .line 64
    .line 65
    iget-object v3, p2, LL/d;->a:LK/f;

    .line 66
    .line 67
    if-nez v3, :cond_0

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_0
    iget-object p2, p2, LL/d;->c:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p2, LZ/g;

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_1
    :goto_1
    move-object p2, v0

    .line 76
    :goto_2
    if-nez p2, :cond_2

    .line 77
    .line 78
    new-instance p1, LZ/m;

    .line 79
    .line 80
    const-string p2, "no_activity"

    .line 81
    .line 82
    const-string v0, "image_picker plugin requires a foreground activity."

    .line 83
    .line 84
    invoke-direct {p1, p2, v0}, LZ/m;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, p1}, LZ/p;->a(Ljava/lang/RuntimeException;)V

    .line 88
    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_2
    iget-object v1, v1, LZ/r;->a:LZ/q;

    .line 92
    .line 93
    invoke-virtual {p2, v1, v0, v2}, LZ/g;->l(LZ/q;LZ/w;LZ/p;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-nez v0, :cond_3

    .line 98
    .line 99
    invoke-static {v2}, LZ/g;->a(LZ/p;)V

    .line 100
    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_3
    iget-object v0, p1, LZ/n;->b:Ljava/lang/Boolean;

    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    iget-object p2, p2, LZ/g;->c:LK/f;

    .line 110
    .line 111
    if-eqz v0, :cond_5

    .line 112
    .line 113
    iget-object v0, p1, LZ/n;->a:Ljava/lang/Boolean;

    .line 114
    .line 115
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    sget-object v1, Lc/b;->a:Lc/b;

    .line 120
    .line 121
    if-eqz v0, :cond_4

    .line 122
    .line 123
    invoke-static {p1}, La/a;->i(LZ/n;)I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    new-instance v0, Lc/a;

    .line 128
    .line 129
    invoke-direct {v0, p1}, Lc/a;-><init>(I)V

    .line 130
    .line 131
    .line 132
    new-instance p1, LC0/x;

    .line 133
    .line 134
    const/16 v2, 0x1a

    .line 135
    .line 136
    invoke-direct {p1, v2}, LC0/x;-><init>(I)V

    .line 137
    .line 138
    .line 139
    iput-object v1, p1, LC0/x;->c:Ljava/lang/Object;

    .line 140
    .line 141
    invoke-virtual {v0, p2, p1}, Lc/a;->C(Landroid/app/Activity;LC0/x;)Landroid/content/Intent;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    goto :goto_3

    .line 146
    :cond_4
    new-instance p1, Lc/f;

    .line 147
    .line 148
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 149
    .line 150
    .line 151
    new-instance v0, LC0/x;

    .line 152
    .line 153
    const/16 v2, 0x1a

    .line 154
    .line 155
    invoke-direct {v0, v2}, LC0/x;-><init>(I)V

    .line 156
    .line 157
    .line 158
    iput-object v1, v0, LC0/x;->c:Ljava/lang/Object;

    .line 159
    .line 160
    invoke-virtual {p1, p2, v0}, Lc/f;->C(Landroid/app/Activity;LC0/x;)Landroid/content/Intent;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    goto :goto_3

    .line 165
    :cond_5
    new-instance v0, Landroid/content/Intent;

    .line 166
    .line 167
    const-string v1, "android.intent.action.GET_CONTENT"

    .line 168
    .line 169
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    const-string v1, "*/*"

    .line 173
    .line 174
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 175
    .line 176
    .line 177
    const-string v1, "video/*"

    .line 178
    .line 179
    const-string v2, "image/*"

    .line 180
    .line 181
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    const-string v2, "CONTENT_TYPE"

    .line 186
    .line 187
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    .line 188
    .line 189
    .line 190
    iget-object p1, p1, LZ/n;->a:Ljava/lang/Boolean;

    .line 191
    .line 192
    const-string v1, "android.intent.extra.ALLOW_MULTIPLE"

    .line 193
    .line 194
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 195
    .line 196
    .line 197
    move-object p1, v0

    .line 198
    :goto_3
    const/16 v0, 0x92b

    .line 199
    .line 200
    invoke-virtual {p2, p1, v0}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 201
    .line 202
    .line 203
    :goto_4
    return-void

    .line 204
    :pswitch_1
    new-instance v0, Ljava/util/ArrayList;

    .line 205
    .line 206
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 207
    .line 208
    .line 209
    check-cast p1, Ljava/util/ArrayList;

    .line 210
    .line 211
    const/4 v1, 0x0

    .line 212
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    check-cast v1, LZ/u;

    .line 217
    .line 218
    const/4 v2, 0x1

    .line 219
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    check-cast v3, LZ/w;

    .line 224
    .line 225
    const/4 v4, 0x2

    .line 226
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    check-cast p1, LZ/n;

    .line 231
    .line 232
    new-instance v5, LZ/p;

    .line 233
    .line 234
    const/4 v6, 0x1

    .line 235
    invoke-direct {v5, v0, p2, v6}, LZ/p;-><init>(Ljava/util/ArrayList;LA/a;I)V

    .line 236
    .line 237
    .line 238
    iget-object p2, p0, LZ/o;->c:LZ/i;

    .line 239
    .line 240
    iget-object p2, p2, LZ/i;->c:LL/d;

    .line 241
    .line 242
    const/4 v0, 0x0

    .line 243
    if-eqz p2, :cond_7

    .line 244
    .line 245
    iget-object v6, p2, LL/d;->a:LK/f;

    .line 246
    .line 247
    if-nez v6, :cond_6

    .line 248
    .line 249
    goto :goto_5

    .line 250
    :cond_6
    iget-object p2, p2, LL/d;->c:Ljava/lang/Object;

    .line 251
    .line 252
    check-cast p2, LZ/g;

    .line 253
    .line 254
    goto :goto_6

    .line 255
    :cond_7
    :goto_5
    move-object p2, v0

    .line 256
    :goto_6
    if-nez p2, :cond_8

    .line 257
    .line 258
    new-instance p1, LZ/m;

    .line 259
    .line 260
    const-string p2, "no_activity"

    .line 261
    .line 262
    const-string v0, "image_picker plugin requires a foreground activity."

    .line 263
    .line 264
    invoke-direct {p1, p2, v0}, LZ/m;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v5, p1}, LZ/p;->a(Ljava/lang/RuntimeException;)V

    .line 268
    .line 269
    .line 270
    goto/16 :goto_8

    .line 271
    .line 272
    :cond_8
    iget-object v6, v1, LZ/u;->b:LZ/t;

    .line 273
    .line 274
    if-eqz v6, :cond_a

    .line 275
    .line 276
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 277
    .line 278
    .line 279
    move-result v6

    .line 280
    if-eq v6, v2, :cond_9

    .line 281
    .line 282
    const/4 v4, 0x1

    .line 283
    :cond_9
    iput v4, p2, LZ/g;->j:I

    .line 284
    .line 285
    :cond_a
    iget-object v4, p1, LZ/n;->a:Ljava/lang/Boolean;

    .line 286
    .line 287
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 288
    .line 289
    .line 290
    move-result v4

    .line 291
    if-eqz v4, :cond_b

    .line 292
    .line 293
    new-instance p1, Ljava/lang/RuntimeException;

    .line 294
    .line 295
    const-string p2, "Multi-video selection is not implemented"

    .line 296
    .line 297
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v5, p1}, LZ/p;->a(Ljava/lang/RuntimeException;)V

    .line 301
    .line 302
    .line 303
    goto :goto_8

    .line 304
    :cond_b
    iget-object v1, v1, LZ/u;->a:LZ/v;

    .line 305
    .line 306
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    if-eqz v1, :cond_f

    .line 311
    .line 312
    if-eq v1, v2, :cond_c

    .line 313
    .line 314
    goto :goto_8

    .line 315
    :cond_c
    iget-object p1, p1, LZ/n;->b:Ljava/lang/Boolean;

    .line 316
    .line 317
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 318
    .line 319
    .line 320
    move-result p1

    .line 321
    invoke-virtual {p2, v0, v3, v5}, LZ/g;->l(LZ/q;LZ/w;LZ/p;)Z

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    if-nez v0, :cond_d

    .line 326
    .line 327
    invoke-static {v5}, LZ/g;->a(LZ/p;)V

    .line 328
    .line 329
    .line 330
    goto :goto_8

    .line 331
    :cond_d
    iget-object p2, p2, LZ/g;->c:LK/f;

    .line 332
    .line 333
    if-eqz p1, :cond_e

    .line 334
    .line 335
    new-instance p1, Lc/f;

    .line 336
    .line 337
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 338
    .line 339
    .line 340
    sget-object v0, Lc/d;->a:Lc/d;

    .line 341
    .line 342
    new-instance v1, LC0/x;

    .line 343
    .line 344
    const/16 v2, 0x1a

    .line 345
    .line 346
    invoke-direct {v1, v2}, LC0/x;-><init>(I)V

    .line 347
    .line 348
    .line 349
    iput-object v0, v1, LC0/x;->c:Ljava/lang/Object;

    .line 350
    .line 351
    invoke-virtual {p1, p2, v1}, Lc/f;->C(Landroid/app/Activity;LC0/x;)Landroid/content/Intent;

    .line 352
    .line 353
    .line 354
    move-result-object p1

    .line 355
    goto :goto_7

    .line 356
    :cond_e
    new-instance p1, Landroid/content/Intent;

    .line 357
    .line 358
    const-string v0, "android.intent.action.GET_CONTENT"

    .line 359
    .line 360
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    const-string v0, "video/*"

    .line 364
    .line 365
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 366
    .line 367
    .line 368
    :goto_7
    const/16 v0, 0x930

    .line 369
    .line 370
    invoke-virtual {p2, p1, v0}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 371
    .line 372
    .line 373
    goto :goto_8

    .line 374
    :cond_f
    invoke-virtual {p2, v0, v3, v5}, LZ/g;->l(LZ/q;LZ/w;LZ/p;)Z

    .line 375
    .line 376
    .line 377
    move-result p1

    .line 378
    if-nez p1, :cond_10

    .line 379
    .line 380
    invoke-static {v5}, LZ/g;->a(LZ/p;)V

    .line 381
    .line 382
    .line 383
    goto :goto_8

    .line 384
    :cond_10
    invoke-virtual {p2}, LZ/g;->k()Z

    .line 385
    .line 386
    .line 387
    move-result p1

    .line 388
    if-eqz p1, :cond_11

    .line 389
    .line 390
    iget-object p1, p2, LZ/g;->f:LZ/a;

    .line 391
    .line 392
    invoke-virtual {p1}, LZ/a;->b()Z

    .line 393
    .line 394
    .line 395
    move-result v0

    .line 396
    if-nez v0, :cond_11

    .line 397
    .line 398
    const/16 p2, 0x933

    .line 399
    .line 400
    invoke-virtual {p1, p2}, LZ/a;->a(I)V

    .line 401
    .line 402
    .line 403
    goto :goto_8

    .line 404
    :cond_11
    invoke-virtual {p2}, LZ/g;->j()V

    .line 405
    .line 406
    .line 407
    :goto_8
    return-void

    .line 408
    :pswitch_2
    new-instance v0, Ljava/util/ArrayList;

    .line 409
    .line 410
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 411
    .line 412
    .line 413
    check-cast p1, Ljava/util/ArrayList;

    .line 414
    .line 415
    const/4 v1, 0x0

    .line 416
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    check-cast v1, LZ/u;

    .line 421
    .line 422
    const/4 v2, 0x1

    .line 423
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v3

    .line 427
    check-cast v3, LZ/q;

    .line 428
    .line 429
    const/4 v4, 0x2

    .line 430
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object p1

    .line 434
    check-cast p1, LZ/n;

    .line 435
    .line 436
    new-instance v5, LZ/p;

    .line 437
    .line 438
    const/4 v6, 0x0

    .line 439
    invoke-direct {v5, v0, p2, v6}, LZ/p;-><init>(Ljava/util/ArrayList;LA/a;I)V

    .line 440
    .line 441
    .line 442
    iget-object p2, p0, LZ/o;->c:LZ/i;

    .line 443
    .line 444
    iget-object p2, p2, LZ/i;->c:LL/d;

    .line 445
    .line 446
    const/4 v0, 0x0

    .line 447
    if-eqz p2, :cond_13

    .line 448
    .line 449
    iget-object v6, p2, LL/d;->a:LK/f;

    .line 450
    .line 451
    if-nez v6, :cond_12

    .line 452
    .line 453
    goto :goto_9

    .line 454
    :cond_12
    iget-object p2, p2, LL/d;->c:Ljava/lang/Object;

    .line 455
    .line 456
    check-cast p2, LZ/g;

    .line 457
    .line 458
    goto :goto_a

    .line 459
    :cond_13
    :goto_9
    move-object p2, v0

    .line 460
    :goto_a
    if-nez p2, :cond_14

    .line 461
    .line 462
    new-instance p1, LZ/m;

    .line 463
    .line 464
    const-string p2, "no_activity"

    .line 465
    .line 466
    const-string v0, "image_picker plugin requires a foreground activity."

    .line 467
    .line 468
    invoke-direct {p1, p2, v0}, LZ/m;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v5, p1}, LZ/p;->a(Ljava/lang/RuntimeException;)V

    .line 472
    .line 473
    .line 474
    goto/16 :goto_d

    .line 475
    .line 476
    :cond_14
    iget-object v6, v1, LZ/u;->b:LZ/t;

    .line 477
    .line 478
    if-eqz v6, :cond_16

    .line 479
    .line 480
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 481
    .line 482
    .line 483
    move-result v6

    .line 484
    if-eq v6, v2, :cond_15

    .line 485
    .line 486
    const/4 v4, 0x1

    .line 487
    :cond_15
    iput v4, p2, LZ/g;->j:I

    .line 488
    .line 489
    :cond_16
    iget-object v4, p1, LZ/n;->a:Ljava/lang/Boolean;

    .line 490
    .line 491
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 492
    .line 493
    .line 494
    move-result v4

    .line 495
    sget-object v6, Lc/c;->a:Lc/c;

    .line 496
    .line 497
    const-string v7, "image/*"

    .line 498
    .line 499
    const-string v8, "android.intent.action.GET_CONTENT"

    .line 500
    .line 501
    iget-object v9, p2, LZ/g;->c:LK/f;

    .line 502
    .line 503
    if-eqz v4, :cond_19

    .line 504
    .line 505
    invoke-static {p1}, La/a;->i(LZ/n;)I

    .line 506
    .line 507
    .line 508
    move-result v1

    .line 509
    iget-object p1, p1, LZ/n;->b:Ljava/lang/Boolean;

    .line 510
    .line 511
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 512
    .line 513
    .line 514
    move-result p1

    .line 515
    invoke-virtual {p2, v3, v0, v5}, LZ/g;->l(LZ/q;LZ/w;LZ/p;)Z

    .line 516
    .line 517
    .line 518
    move-result p2

    .line 519
    if-nez p2, :cond_17

    .line 520
    .line 521
    invoke-static {v5}, LZ/g;->a(LZ/p;)V

    .line 522
    .line 523
    .line 524
    goto/16 :goto_d

    .line 525
    .line 526
    :cond_17
    if-eqz p1, :cond_18

    .line 527
    .line 528
    new-instance p1, Lc/a;

    .line 529
    .line 530
    invoke-direct {p1, v1}, Lc/a;-><init>(I)V

    .line 531
    .line 532
    .line 533
    new-instance p2, LC0/x;

    .line 534
    .line 535
    const/16 v0, 0x1a

    .line 536
    .line 537
    invoke-direct {p2, v0}, LC0/x;-><init>(I)V

    .line 538
    .line 539
    .line 540
    iput-object v6, p2, LC0/x;->c:Ljava/lang/Object;

    .line 541
    .line 542
    invoke-virtual {p1, v9, p2}, Lc/a;->C(Landroid/app/Activity;LC0/x;)Landroid/content/Intent;

    .line 543
    .line 544
    .line 545
    move-result-object p1

    .line 546
    goto :goto_b

    .line 547
    :cond_18
    new-instance p1, Landroid/content/Intent;

    .line 548
    .line 549
    invoke-direct {p1, v8}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 550
    .line 551
    .line 552
    invoke-virtual {p1, v7}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 553
    .line 554
    .line 555
    const-string p2, "android.intent.extra.ALLOW_MULTIPLE"

    .line 556
    .line 557
    invoke-virtual {p1, p2, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 558
    .line 559
    .line 560
    :goto_b
    const/16 p2, 0x92a

    .line 561
    .line 562
    invoke-virtual {v9, p1, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 563
    .line 564
    .line 565
    goto :goto_d

    .line 566
    :cond_19
    iget-object v1, v1, LZ/u;->a:LZ/v;

    .line 567
    .line 568
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 569
    .line 570
    .line 571
    move-result v1

    .line 572
    if-eqz v1, :cond_1d

    .line 573
    .line 574
    if-eq v1, v2, :cond_1a

    .line 575
    .line 576
    goto :goto_d

    .line 577
    :cond_1a
    iget-object p1, p1, LZ/n;->b:Ljava/lang/Boolean;

    .line 578
    .line 579
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 580
    .line 581
    .line 582
    move-result p1

    .line 583
    invoke-virtual {p2, v3, v0, v5}, LZ/g;->l(LZ/q;LZ/w;LZ/p;)Z

    .line 584
    .line 585
    .line 586
    move-result p2

    .line 587
    if-nez p2, :cond_1b

    .line 588
    .line 589
    invoke-static {v5}, LZ/g;->a(LZ/p;)V

    .line 590
    .line 591
    .line 592
    goto :goto_d

    .line 593
    :cond_1b
    if-eqz p1, :cond_1c

    .line 594
    .line 595
    new-instance p1, Lc/f;

    .line 596
    .line 597
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 598
    .line 599
    .line 600
    new-instance p2, LC0/x;

    .line 601
    .line 602
    const/16 v0, 0x1a

    .line 603
    .line 604
    invoke-direct {p2, v0}, LC0/x;-><init>(I)V

    .line 605
    .line 606
    .line 607
    iput-object v6, p2, LC0/x;->c:Ljava/lang/Object;

    .line 608
    .line 609
    invoke-virtual {p1, v9, p2}, Lc/f;->C(Landroid/app/Activity;LC0/x;)Landroid/content/Intent;

    .line 610
    .line 611
    .line 612
    move-result-object p1

    .line 613
    goto :goto_c

    .line 614
    :cond_1c
    new-instance p1, Landroid/content/Intent;

    .line 615
    .line 616
    invoke-direct {p1, v8}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 617
    .line 618
    .line 619
    invoke-virtual {p1, v7}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 620
    .line 621
    .line 622
    :goto_c
    const/16 p2, 0x926

    .line 623
    .line 624
    invoke-virtual {v9, p1, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 625
    .line 626
    .line 627
    goto :goto_d

    .line 628
    :cond_1d
    invoke-virtual {p2, v3, v0, v5}, LZ/g;->l(LZ/q;LZ/w;LZ/p;)Z

    .line 629
    .line 630
    .line 631
    move-result p1

    .line 632
    if-nez p1, :cond_1e

    .line 633
    .line 634
    invoke-static {v5}, LZ/g;->a(LZ/p;)V

    .line 635
    .line 636
    .line 637
    goto :goto_d

    .line 638
    :cond_1e
    invoke-virtual {p2}, LZ/g;->k()Z

    .line 639
    .line 640
    .line 641
    move-result p1

    .line 642
    if-eqz p1, :cond_1f

    .line 643
    .line 644
    iget-object p1, p2, LZ/g;->f:LZ/a;

    .line 645
    .line 646
    invoke-virtual {p1}, LZ/a;->b()Z

    .line 647
    .line 648
    .line 649
    move-result v0

    .line 650
    if-nez v0, :cond_1f

    .line 651
    .line 652
    const/16 p2, 0x929

    .line 653
    .line 654
    invoke-virtual {p1, p2}, LZ/a;->a(I)V

    .line 655
    .line 656
    .line 657
    goto :goto_d

    .line 658
    :cond_1f
    invoke-virtual {p2}, LZ/g;->i()V

    .line 659
    .line 660
    .line 661
    :goto_d
    return-void

    .line 662
    nop

    .line 663
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
