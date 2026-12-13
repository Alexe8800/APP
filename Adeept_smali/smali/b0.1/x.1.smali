.class public final synthetic Lb0/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LU/c;
.implements LU/b;


# instance fields
.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lb0/x;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p1, p0, Lb0/x;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;)V
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    const-string v1, "null cannot be cast to non-null type kotlin.String"

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    iget v4, p0, Lb0/x;->b:I

    .line 7
    .line 8
    packed-switch v4, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    :pswitch_0
    instance-of v4, p1, Ljava/util/List;

    .line 12
    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    check-cast p1, Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-le v4, v3, :cond_1

    .line 22
    .line 23
    new-instance v4, Lb0/a;

    .line 24
    .line 25
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast v2, Ljava/lang/String;

    .line 33
    .line 34
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    check-cast v3, Ljava/lang/String;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Ljava/lang/String;

    .line 48
    .line 49
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance"

    .line 57
    .line 58
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 63
    .line 64
    .line 65
    :cond_1
    :goto_0
    return-void

    .line 66
    :pswitch_1
    instance-of v4, p1, Ljava/util/List;

    .line 67
    .line 68
    if-eqz v4, :cond_2

    .line 69
    .line 70
    check-cast p1, Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-le v4, v3, :cond_3

    .line 77
    .line 78
    new-instance v4, Lb0/a;

    .line 79
    .line 80
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    check-cast v2, Ljava/lang/String;

    .line 88
    .line 89
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    check-cast v3, Ljava/lang/String;

    .line 97
    .line 98
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Ljava/lang/String;

    .line 103
    .line 104
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_2
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance"

    .line 112
    .line 113
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 118
    .line 119
    .line 120
    :cond_3
    :goto_1
    return-void

    .line 121
    :pswitch_2
    instance-of v4, p1, Ljava/util/List;

    .line 122
    .line 123
    if-eqz v4, :cond_4

    .line 124
    .line 125
    check-cast p1, Ljava/util/List;

    .line 126
    .line 127
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    if-le v4, v3, :cond_5

    .line 132
    .line 133
    new-instance v4, Lb0/a;

    .line 134
    .line 135
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    check-cast v2, Ljava/lang/String;

    .line 143
    .line 144
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    check-cast v3, Ljava/lang/String;

    .line 152
    .line 153
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    check-cast p1, Ljava/lang/String;

    .line 158
    .line 159
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 163
    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_4
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance"

    .line 167
    .line 168
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 173
    .line 174
    .line 175
    :cond_5
    :goto_2
    return-void

    .line 176
    :pswitch_3
    instance-of v4, p1, Ljava/util/List;

    .line 177
    .line 178
    if-eqz v4, :cond_6

    .line 179
    .line 180
    check-cast p1, Ljava/util/List;

    .line 181
    .line 182
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    if-le v4, v3, :cond_7

    .line 187
    .line 188
    new-instance v4, Lb0/a;

    .line 189
    .line 190
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    check-cast v2, Ljava/lang/String;

    .line 198
    .line 199
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    check-cast v3, Ljava/lang/String;

    .line 207
    .line 208
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    check-cast p1, Ljava/lang/String;

    .line 213
    .line 214
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 218
    .line 219
    .line 220
    goto :goto_3

    .line 221
    :cond_6
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance"

    .line 222
    .line 223
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 228
    .line 229
    .line 230
    :cond_7
    :goto_3
    return-void

    .line 231
    :pswitch_4
    instance-of v4, p1, Ljava/util/List;

    .line 232
    .line 233
    if-eqz v4, :cond_8

    .line 234
    .line 235
    check-cast p1, Ljava/util/List;

    .line 236
    .line 237
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 238
    .line 239
    .line 240
    move-result v4

    .line 241
    if-le v4, v3, :cond_9

    .line 242
    .line 243
    new-instance v4, Lb0/a;

    .line 244
    .line 245
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    check-cast v2, Ljava/lang/String;

    .line 253
    .line 254
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    check-cast v3, Ljava/lang/String;

    .line 262
    .line 263
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    check-cast p1, Ljava/lang/String;

    .line 268
    .line 269
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 273
    .line 274
    .line 275
    goto :goto_4

    .line 276
    :cond_8
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebResourceErrorCompat.pigeon_newInstance"

    .line 277
    .line 278
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 283
    .line 284
    .line 285
    :cond_9
    :goto_4
    return-void

    .line 286
    :pswitch_5
    instance-of v4, p1, Ljava/util/List;

    .line 287
    .line 288
    if-eqz v4, :cond_a

    .line 289
    .line 290
    check-cast p1, Ljava/util/List;

    .line 291
    .line 292
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 293
    .line 294
    .line 295
    move-result v4

    .line 296
    if-le v4, v3, :cond_b

    .line 297
    .line 298
    new-instance v4, Lb0/a;

    .line 299
    .line 300
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    check-cast v2, Ljava/lang/String;

    .line 308
    .line 309
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    check-cast v3, Ljava/lang/String;

    .line 317
    .line 318
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    check-cast p1, Ljava/lang/String;

    .line 323
    .line 324
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 328
    .line 329
    .line 330
    goto :goto_5

    .line 331
    :cond_a
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance"

    .line 332
    .line 333
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 334
    .line 335
    .line 336
    move-result-object p1

    .line 337
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 338
    .line 339
    .line 340
    :cond_b
    :goto_5
    return-void

    .line 341
    :pswitch_6
    instance-of v4, p1, Ljava/util/List;

    .line 342
    .line 343
    if-eqz v4, :cond_d

    .line 344
    .line 345
    check-cast p1, Ljava/util/List;

    .line 346
    .line 347
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 348
    .line 349
    .line 350
    move-result v4

    .line 351
    if-le v4, v3, :cond_c

    .line 352
    .line 353
    new-instance v4, Lb0/a;

    .line 354
    .line 355
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v2

    .line 359
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    check-cast v2, Ljava/lang/String;

    .line 363
    .line 364
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    check-cast v3, Ljava/lang/String;

    .line 372
    .line 373
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    check-cast p1, Ljava/lang/String;

    .line 378
    .line 379
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 383
    .line 384
    .line 385
    sget p1, Lb0/S;->h:I

    .line 386
    .line 387
    goto :goto_6

    .line 388
    :cond_c
    sget p1, Lb0/S;->h:I

    .line 389
    .line 390
    goto :goto_6

    .line 391
    :cond_d
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt"

    .line 392
    .line 393
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 394
    .line 395
    .line 396
    move-result-object p1

    .line 397
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 398
    .line 399
    .line 400
    sget p1, Lb0/S;->h:I

    .line 401
    .line 402
    :goto_6
    return-void

    .line 403
    :pswitch_7
    instance-of v4, p1, Ljava/util/List;

    .line 404
    .line 405
    if-eqz v4, :cond_f

    .line 406
    .line 407
    check-cast p1, Ljava/util/List;

    .line 408
    .line 409
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 410
    .line 411
    .line 412
    move-result v4

    .line 413
    if-le v4, v3, :cond_e

    .line 414
    .line 415
    new-instance v4, Lb0/a;

    .line 416
    .line 417
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v2

    .line 421
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    check-cast v2, Ljava/lang/String;

    .line 425
    .line 426
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v3

    .line 430
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    check-cast v3, Ljava/lang/String;

    .line 434
    .line 435
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object p1

    .line 439
    check-cast p1, Ljava/lang/String;

    .line 440
    .line 441
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 445
    .line 446
    .line 447
    sget p1, Lb0/S;->h:I

    .line 448
    .line 449
    goto :goto_7

    .line 450
    :cond_e
    sget p1, Lb0/S;->h:I

    .line 451
    .line 452
    goto :goto_7

    .line 453
    :cond_f
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage"

    .line 454
    .line 455
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 456
    .line 457
    .line 458
    move-result-object p1

    .line 459
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 460
    .line 461
    .line 462
    sget p1, Lb0/S;->h:I

    .line 463
    .line 464
    :goto_7
    return-void

    .line 465
    :pswitch_8
    instance-of v4, p1, Ljava/util/List;

    .line 466
    .line 467
    if-eqz v4, :cond_11

    .line 468
    .line 469
    check-cast p1, Ljava/util/List;

    .line 470
    .line 471
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 472
    .line 473
    .line 474
    move-result v4

    .line 475
    if-le v4, v3, :cond_10

    .line 476
    .line 477
    new-instance v4, Lb0/a;

    .line 478
    .line 479
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v2

    .line 483
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 484
    .line 485
    .line 486
    check-cast v2, Ljava/lang/String;

    .line 487
    .line 488
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v3

    .line 492
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 493
    .line 494
    .line 495
    check-cast v3, Ljava/lang/String;

    .line 496
    .line 497
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object p1

    .line 501
    check-cast p1, Ljava/lang/String;

    .line 502
    .line 503
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 507
    .line 508
    .line 509
    sget p1, Lb0/S;->h:I

    .line 510
    .line 511
    goto :goto_8

    .line 512
    :cond_10
    sget p1, Lb0/S;->h:I

    .line 513
    .line 514
    goto :goto_8

    .line 515
    :cond_11
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView"

    .line 516
    .line 517
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 518
    .line 519
    .line 520
    move-result-object p1

    .line 521
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 522
    .line 523
    .line 524
    sget p1, Lb0/S;->h:I

    .line 525
    .line 526
    :goto_8
    return-void

    .line 527
    :pswitch_9
    instance-of v4, p1, Ljava/util/List;

    .line 528
    .line 529
    if-eqz v4, :cond_13

    .line 530
    .line 531
    check-cast p1, Ljava/util/List;

    .line 532
    .line 533
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 534
    .line 535
    .line 536
    move-result v4

    .line 537
    if-le v4, v3, :cond_12

    .line 538
    .line 539
    new-instance v4, Lb0/a;

    .line 540
    .line 541
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 542
    .line 543
    .line 544
    move-result-object v2

    .line 545
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 546
    .line 547
    .line 548
    check-cast v2, Ljava/lang/String;

    .line 549
    .line 550
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    move-result-object v3

    .line 554
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 555
    .line 556
    .line 557
    check-cast v3, Ljava/lang/String;

    .line 558
    .line 559
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 560
    .line 561
    .line 562
    move-result-object p1

    .line 563
    check-cast p1, Ljava/lang/String;

    .line 564
    .line 565
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 566
    .line 567
    .line 568
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 569
    .line 570
    .line 571
    sget p1, Lb0/S;->h:I

    .line 572
    .line 573
    goto :goto_9

    .line 574
    :cond_12
    sget p1, Lb0/S;->h:I

    .line 575
    .line 576
    goto :goto_9

    .line 577
    :cond_13
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest"

    .line 578
    .line 579
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 580
    .line 581
    .line 582
    move-result-object p1

    .line 583
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 584
    .line 585
    .line 586
    sget p1, Lb0/S;->h:I

    .line 587
    .line 588
    :goto_9
    return-void

    .line 589
    :pswitch_a
    instance-of v4, p1, Ljava/util/List;

    .line 590
    .line 591
    if-eqz v4, :cond_15

    .line 592
    .line 593
    check-cast p1, Ljava/util/List;

    .line 594
    .line 595
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 596
    .line 597
    .line 598
    move-result v4

    .line 599
    if-le v4, v3, :cond_14

    .line 600
    .line 601
    new-instance v4, Lb0/a;

    .line 602
    .line 603
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 604
    .line 605
    .line 606
    move-result-object v2

    .line 607
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    check-cast v2, Ljava/lang/String;

    .line 611
    .line 612
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    move-result-object v3

    .line 616
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 617
    .line 618
    .line 619
    check-cast v3, Ljava/lang/String;

    .line 620
    .line 621
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 622
    .line 623
    .line 624
    move-result-object p1

    .line 625
    check-cast p1, Ljava/lang/String;

    .line 626
    .line 627
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 628
    .line 629
    .line 630
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 631
    .line 632
    .line 633
    sget p1, Lb0/S;->h:I

    .line 634
    .line 635
    goto :goto_a

    .line 636
    :cond_14
    sget p1, Lb0/S;->h:I

    .line 637
    .line 638
    goto :goto_a

    .line 639
    :cond_15
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView"

    .line 640
    .line 641
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 642
    .line 643
    .line 644
    move-result-object p1

    .line 645
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 646
    .line 647
    .line 648
    sget p1, Lb0/S;->h:I

    .line 649
    .line 650
    :goto_a
    return-void

    .line 651
    :pswitch_b
    instance-of v4, p1, Ljava/util/List;

    .line 652
    .line 653
    if-eqz v4, :cond_17

    .line 654
    .line 655
    check-cast p1, Ljava/util/List;

    .line 656
    .line 657
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 658
    .line 659
    .line 660
    move-result v4

    .line 661
    if-le v4, v3, :cond_16

    .line 662
    .line 663
    new-instance v4, Lb0/a;

    .line 664
    .line 665
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 666
    .line 667
    .line 668
    move-result-object v2

    .line 669
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 670
    .line 671
    .line 672
    check-cast v2, Ljava/lang/String;

    .line 673
    .line 674
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 675
    .line 676
    .line 677
    move-result-object v3

    .line 678
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 679
    .line 680
    .line 681
    check-cast v3, Ljava/lang/String;

    .line 682
    .line 683
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object p1

    .line 687
    check-cast p1, Ljava/lang/String;

    .line 688
    .line 689
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 690
    .line 691
    .line 692
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 693
    .line 694
    .line 695
    sget p1, Lb0/S;->h:I

    .line 696
    .line 697
    goto :goto_b

    .line 698
    :cond_16
    sget p1, Lb0/S;->h:I

    .line 699
    .line 700
    goto :goto_b

    .line 701
    :cond_17
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged"

    .line 702
    .line 703
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 704
    .line 705
    .line 706
    move-result-object p1

    .line 707
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 708
    .line 709
    .line 710
    sget p1, Lb0/S;->h:I

    .line 711
    .line 712
    :goto_b
    return-void

    .line 713
    :pswitch_c
    instance-of v4, p1, Ljava/util/List;

    .line 714
    .line 715
    if-eqz v4, :cond_19

    .line 716
    .line 717
    check-cast p1, Ljava/util/List;

    .line 718
    .line 719
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 720
    .line 721
    .line 722
    move-result v4

    .line 723
    if-le v4, v3, :cond_18

    .line 724
    .line 725
    new-instance v4, Lb0/a;

    .line 726
    .line 727
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 728
    .line 729
    .line 730
    move-result-object v2

    .line 731
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 732
    .line 733
    .line 734
    check-cast v2, Ljava/lang/String;

    .line 735
    .line 736
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 737
    .line 738
    .line 739
    move-result-object v3

    .line 740
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 741
    .line 742
    .line 743
    check-cast v3, Ljava/lang/String;

    .line 744
    .line 745
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    move-result-object p1

    .line 749
    check-cast p1, Ljava/lang/String;

    .line 750
    .line 751
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 752
    .line 753
    .line 754
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 755
    .line 756
    .line 757
    sget p1, Lb0/S;->h:I

    .line 758
    .line 759
    goto :goto_c

    .line 760
    :cond_18
    sget p1, Lb0/S;->h:I

    .line 761
    .line 762
    goto :goto_c

    .line 763
    :cond_19
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt"

    .line 764
    .line 765
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 766
    .line 767
    .line 768
    move-result-object p1

    .line 769
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 770
    .line 771
    .line 772
    sget p1, Lb0/S;->h:I

    .line 773
    .line 774
    :goto_c
    return-void

    .line 775
    :pswitch_d
    instance-of v4, p1, Ljava/util/List;

    .line 776
    .line 777
    if-eqz v4, :cond_1a

    .line 778
    .line 779
    check-cast p1, Ljava/util/List;

    .line 780
    .line 781
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 782
    .line 783
    .line 784
    move-result v4

    .line 785
    if-le v4, v3, :cond_1b

    .line 786
    .line 787
    new-instance v4, Lb0/a;

    .line 788
    .line 789
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v2

    .line 793
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 794
    .line 795
    .line 796
    check-cast v2, Ljava/lang/String;

    .line 797
    .line 798
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 799
    .line 800
    .line 801
    move-result-object v3

    .line 802
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 803
    .line 804
    .line 805
    check-cast v3, Ljava/lang/String;

    .line 806
    .line 807
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 808
    .line 809
    .line 810
    move-result-object p1

    .line 811
    check-cast p1, Ljava/lang/String;

    .line 812
    .line 813
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 814
    .line 815
    .line 816
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 817
    .line 818
    .line 819
    goto :goto_d

    .line 820
    :cond_1a
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.pigeon_newInstance"

    .line 821
    .line 822
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 823
    .line 824
    .line 825
    move-result-object p1

    .line 826
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 827
    .line 828
    .line 829
    :cond_1b
    :goto_d
    return-void

    .line 830
    :pswitch_e
    instance-of v4, p1, Ljava/util/List;

    .line 831
    .line 832
    if-eqz v4, :cond_1c

    .line 833
    .line 834
    check-cast p1, Ljava/util/List;

    .line 835
    .line 836
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 837
    .line 838
    .line 839
    move-result v4

    .line 840
    if-le v4, v3, :cond_1d

    .line 841
    .line 842
    new-instance v4, Lb0/a;

    .line 843
    .line 844
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 845
    .line 846
    .line 847
    move-result-object v2

    .line 848
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 849
    .line 850
    .line 851
    check-cast v2, Ljava/lang/String;

    .line 852
    .line 853
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 854
    .line 855
    .line 856
    move-result-object v3

    .line 857
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 858
    .line 859
    .line 860
    check-cast v3, Ljava/lang/String;

    .line 861
    .line 862
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 863
    .line 864
    .line 865
    move-result-object p1

    .line 866
    check-cast p1, Ljava/lang/String;

    .line 867
    .line 868
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 869
    .line 870
    .line 871
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 872
    .line 873
    .line 874
    goto :goto_e

    .line 875
    :cond_1c
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance"

    .line 876
    .line 877
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 878
    .line 879
    .line 880
    move-result-object p1

    .line 881
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 882
    .line 883
    .line 884
    :cond_1d
    :goto_e
    return-void

    .line 885
    :pswitch_f
    instance-of v4, p1, Ljava/util/List;

    .line 886
    .line 887
    if-eqz v4, :cond_1e

    .line 888
    .line 889
    check-cast p1, Ljava/util/List;

    .line 890
    .line 891
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 892
    .line 893
    .line 894
    move-result v4

    .line 895
    if-le v4, v3, :cond_1f

    .line 896
    .line 897
    new-instance v4, Lb0/a;

    .line 898
    .line 899
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 900
    .line 901
    .line 902
    move-result-object v2

    .line 903
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 904
    .line 905
    .line 906
    check-cast v2, Ljava/lang/String;

    .line 907
    .line 908
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 909
    .line 910
    .line 911
    move-result-object v3

    .line 912
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 913
    .line 914
    .line 915
    check-cast v3, Ljava/lang/String;

    .line 916
    .line 917
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 918
    .line 919
    .line 920
    move-result-object p1

    .line 921
    check-cast p1, Ljava/lang/String;

    .line 922
    .line 923
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 924
    .line 925
    .line 926
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 927
    .line 928
    .line 929
    goto :goto_f

    .line 930
    :cond_1e
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance"

    .line 931
    .line 932
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 933
    .line 934
    .line 935
    move-result-object p1

    .line 936
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 937
    .line 938
    .line 939
    :cond_1f
    :goto_f
    return-void

    .line 940
    :pswitch_10
    instance-of v4, p1, Ljava/util/List;

    .line 941
    .line 942
    if-eqz v4, :cond_20

    .line 943
    .line 944
    check-cast p1, Ljava/util/List;

    .line 945
    .line 946
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 947
    .line 948
    .line 949
    move-result v4

    .line 950
    if-le v4, v3, :cond_21

    .line 951
    .line 952
    new-instance v4, Lb0/a;

    .line 953
    .line 954
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 955
    .line 956
    .line 957
    move-result-object v2

    .line 958
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 959
    .line 960
    .line 961
    check-cast v2, Ljava/lang/String;

    .line 962
    .line 963
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 964
    .line 965
    .line 966
    move-result-object v3

    .line 967
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 968
    .line 969
    .line 970
    check-cast v3, Ljava/lang/String;

    .line 971
    .line 972
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 973
    .line 974
    .line 975
    move-result-object p1

    .line 976
    check-cast p1, Ljava/lang/String;

    .line 977
    .line 978
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 979
    .line 980
    .line 981
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 982
    .line 983
    .line 984
    goto :goto_10

    .line 985
    :cond_20
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage"

    .line 986
    .line 987
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 988
    .line 989
    .line 990
    move-result-object p1

    .line 991
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 992
    .line 993
    .line 994
    :cond_21
    :goto_10
    return-void

    .line 995
    :pswitch_11
    instance-of v4, p1, Ljava/util/List;

    .line 996
    .line 997
    if-eqz v4, :cond_22

    .line 998
    .line 999
    check-cast p1, Ljava/util/List;

    .line 1000
    .line 1001
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 1002
    .line 1003
    .line 1004
    move-result v4

    .line 1005
    if-le v4, v3, :cond_23

    .line 1006
    .line 1007
    new-instance v4, Lb0/a;

    .line 1008
    .line 1009
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v2

    .line 1013
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1014
    .line 1015
    .line 1016
    check-cast v2, Ljava/lang/String;

    .line 1017
    .line 1018
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v3

    .line 1022
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1023
    .line 1024
    .line 1025
    check-cast v3, Ljava/lang/String;

    .line 1026
    .line 1027
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1028
    .line 1029
    .line 1030
    move-result-object p1

    .line 1031
    check-cast p1, Ljava/lang/String;

    .line 1032
    .line 1033
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1034
    .line 1035
    .line 1036
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1037
    .line 1038
    .line 1039
    goto :goto_11

    .line 1040
    :cond_22
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance"

    .line 1041
    .line 1042
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 1043
    .line 1044
    .line 1045
    move-result-object p1

    .line 1046
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1047
    .line 1048
    .line 1049
    :cond_23
    :goto_11
    return-void

    .line 1050
    :pswitch_12
    instance-of v4, p1, Ljava/util/List;

    .line 1051
    .line 1052
    if-eqz v4, :cond_24

    .line 1053
    .line 1054
    check-cast p1, Ljava/util/List;

    .line 1055
    .line 1056
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 1057
    .line 1058
    .line 1059
    move-result v4

    .line 1060
    if-le v4, v3, :cond_25

    .line 1061
    .line 1062
    new-instance v4, Lb0/a;

    .line 1063
    .line 1064
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v2

    .line 1068
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1069
    .line 1070
    .line 1071
    check-cast v2, Ljava/lang/String;

    .line 1072
    .line 1073
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v3

    .line 1077
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1078
    .line 1079
    .line 1080
    check-cast v3, Ljava/lang/String;

    .line 1081
    .line 1082
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1083
    .line 1084
    .line 1085
    move-result-object p1

    .line 1086
    check-cast p1, Ljava/lang/String;

    .line 1087
    .line 1088
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1089
    .line 1090
    .line 1091
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1092
    .line 1093
    .line 1094
    goto :goto_12

    .line 1095
    :cond_24
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance"

    .line 1096
    .line 1097
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 1098
    .line 1099
    .line 1100
    move-result-object p1

    .line 1101
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1102
    .line 1103
    .line 1104
    :cond_25
    :goto_12
    return-void

    .line 1105
    :pswitch_13
    instance-of v4, p1, Ljava/util/List;

    .line 1106
    .line 1107
    if-eqz v4, :cond_26

    .line 1108
    .line 1109
    check-cast p1, Ljava/util/List;

    .line 1110
    .line 1111
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 1112
    .line 1113
    .line 1114
    move-result v4

    .line 1115
    if-le v4, v3, :cond_27

    .line 1116
    .line 1117
    new-instance v4, Lb0/a;

    .line 1118
    .line 1119
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v2

    .line 1123
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1124
    .line 1125
    .line 1126
    check-cast v2, Ljava/lang/String;

    .line 1127
    .line 1128
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v3

    .line 1132
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1133
    .line 1134
    .line 1135
    check-cast v3, Ljava/lang/String;

    .line 1136
    .line 1137
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1138
    .line 1139
    .line 1140
    move-result-object p1

    .line 1141
    check-cast p1, Ljava/lang/String;

    .line 1142
    .line 1143
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1144
    .line 1145
    .line 1146
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1147
    .line 1148
    .line 1149
    goto :goto_13

    .line 1150
    :cond_26
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance"

    .line 1151
    .line 1152
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 1153
    .line 1154
    .line 1155
    move-result-object p1

    .line 1156
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1157
    .line 1158
    .line 1159
    :cond_27
    :goto_13
    return-void

    .line 1160
    :pswitch_14
    instance-of v4, p1, Ljava/util/List;

    .line 1161
    .line 1162
    if-eqz v4, :cond_28

    .line 1163
    .line 1164
    check-cast p1, Ljava/util/List;

    .line 1165
    .line 1166
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 1167
    .line 1168
    .line 1169
    move-result v4

    .line 1170
    if-le v4, v3, :cond_29

    .line 1171
    .line 1172
    new-instance v4, Lb0/a;

    .line 1173
    .line 1174
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v2

    .line 1178
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1179
    .line 1180
    .line 1181
    check-cast v2, Ljava/lang/String;

    .line 1182
    .line 1183
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1184
    .line 1185
    .line 1186
    move-result-object v3

    .line 1187
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1188
    .line 1189
    .line 1190
    check-cast v3, Ljava/lang/String;

    .line 1191
    .line 1192
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1193
    .line 1194
    .line 1195
    move-result-object p1

    .line 1196
    check-cast p1, Ljava/lang/String;

    .line 1197
    .line 1198
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1199
    .line 1200
    .line 1201
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1202
    .line 1203
    .line 1204
    goto :goto_14

    .line 1205
    :cond_28
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance"

    .line 1206
    .line 1207
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 1208
    .line 1209
    .line 1210
    move-result-object p1

    .line 1211
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1212
    .line 1213
    .line 1214
    :cond_29
    :goto_14
    return-void

    .line 1215
    :pswitch_15
    instance-of v4, p1, Ljava/util/List;

    .line 1216
    .line 1217
    if-eqz v4, :cond_2a

    .line 1218
    .line 1219
    check-cast p1, Ljava/util/List;

    .line 1220
    .line 1221
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 1222
    .line 1223
    .line 1224
    move-result v4

    .line 1225
    if-le v4, v3, :cond_2b

    .line 1226
    .line 1227
    new-instance v4, Lb0/a;

    .line 1228
    .line 1229
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v2

    .line 1233
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1234
    .line 1235
    .line 1236
    check-cast v2, Ljava/lang/String;

    .line 1237
    .line 1238
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v3

    .line 1242
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1243
    .line 1244
    .line 1245
    check-cast v3, Ljava/lang/String;

    .line 1246
    .line 1247
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1248
    .line 1249
    .line 1250
    move-result-object p1

    .line 1251
    check-cast p1, Ljava/lang/String;

    .line 1252
    .line 1253
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1254
    .line 1255
    .line 1256
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1257
    .line 1258
    .line 1259
    goto :goto_15

    .line 1260
    :cond_2a
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart"

    .line 1261
    .line 1262
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 1263
    .line 1264
    .line 1265
    move-result-object p1

    .line 1266
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1267
    .line 1268
    .line 1269
    :cond_2b
    :goto_15
    return-void

    .line 1270
    :pswitch_16
    instance-of v4, p1, Ljava/util/List;

    .line 1271
    .line 1272
    if-eqz v4, :cond_2c

    .line 1273
    .line 1274
    check-cast p1, Ljava/util/List;

    .line 1275
    .line 1276
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 1277
    .line 1278
    .line 1279
    move-result v4

    .line 1280
    if-le v4, v3, :cond_2d

    .line 1281
    .line 1282
    new-instance v4, Lb0/a;

    .line 1283
    .line 1284
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v2

    .line 1288
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1289
    .line 1290
    .line 1291
    check-cast v2, Ljava/lang/String;

    .line 1292
    .line 1293
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1294
    .line 1295
    .line 1296
    move-result-object v3

    .line 1297
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1298
    .line 1299
    .line 1300
    check-cast v3, Ljava/lang/String;

    .line 1301
    .line 1302
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1303
    .line 1304
    .line 1305
    move-result-object p1

    .line 1306
    check-cast p1, Ljava/lang/String;

    .line 1307
    .line 1308
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1309
    .line 1310
    .line 1311
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1312
    .line 1313
    .line 1314
    goto :goto_16

    .line 1315
    :cond_2c
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance"

    .line 1316
    .line 1317
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 1318
    .line 1319
    .line 1320
    move-result-object p1

    .line 1321
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1322
    .line 1323
    .line 1324
    :cond_2d
    :goto_16
    return-void

    .line 1325
    :pswitch_17
    instance-of v4, p1, Ljava/util/List;

    .line 1326
    .line 1327
    if-eqz v4, :cond_2e

    .line 1328
    .line 1329
    check-cast p1, Ljava/util/List;

    .line 1330
    .line 1331
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 1332
    .line 1333
    .line 1334
    move-result v4

    .line 1335
    if-le v4, v3, :cond_2f

    .line 1336
    .line 1337
    new-instance v4, Lb0/a;

    .line 1338
    .line 1339
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1340
    .line 1341
    .line 1342
    move-result-object v2

    .line 1343
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1344
    .line 1345
    .line 1346
    check-cast v2, Ljava/lang/String;

    .line 1347
    .line 1348
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v3

    .line 1352
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1353
    .line 1354
    .line 1355
    check-cast v3, Ljava/lang/String;

    .line 1356
    .line 1357
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1358
    .line 1359
    .line 1360
    move-result-object p1

    .line 1361
    check-cast p1, Ljava/lang/String;

    .line 1362
    .line 1363
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1364
    .line 1365
    .line 1366
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1367
    .line 1368
    .line 1369
    goto :goto_17

    .line 1370
    :cond_2e
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance"

    .line 1371
    .line 1372
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 1373
    .line 1374
    .line 1375
    move-result-object p1

    .line 1376
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1377
    .line 1378
    .line 1379
    :cond_2f
    :goto_17
    return-void

    .line 1380
    :pswitch_18
    instance-of v4, p1, Ljava/util/List;

    .line 1381
    .line 1382
    if-eqz v4, :cond_30

    .line 1383
    .line 1384
    check-cast p1, Ljava/util/List;

    .line 1385
    .line 1386
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 1387
    .line 1388
    .line 1389
    move-result v4

    .line 1390
    if-le v4, v3, :cond_31

    .line 1391
    .line 1392
    new-instance v4, Lb0/a;

    .line 1393
    .line 1394
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1395
    .line 1396
    .line 1397
    move-result-object v2

    .line 1398
    invoke-static {v2, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1399
    .line 1400
    .line 1401
    check-cast v2, Ljava/lang/String;

    .line 1402
    .line 1403
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1404
    .line 1405
    .line 1406
    move-result-object v3

    .line 1407
    invoke-static {v3, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1408
    .line 1409
    .line 1410
    check-cast v3, Ljava/lang/String;

    .line 1411
    .line 1412
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1413
    .line 1414
    .line 1415
    move-result-object p1

    .line 1416
    check-cast p1, Ljava/lang/String;

    .line 1417
    .line 1418
    invoke-direct {v4, v2, v3, p1}, Lb0/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1419
    .line 1420
    .line 1421
    invoke-static {v4}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1422
    .line 1423
    .line 1424
    goto :goto_18

    .line 1425
    :cond_30
    const-string p1, "dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance"

    .line 1426
    .line 1427
    invoke-static {p1}, La/a;->a(Ljava/lang/String;)Lb0/a;

    .line 1428
    .line 1429
    .line 1430
    move-result-object p1

    .line 1431
    invoke-static {p1}, LE0/a;->j(Ljava/lang/Throwable;)Le0/c;

    .line 1432
    .line 1433
    .line 1434
    :cond_31
    :goto_18
    return-void

    .line 1435
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_0
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_0
        :pswitch_0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public e(Ljava/lang/Object;LA/a;)V
    .locals 5

    .line 1
    iget v0, p0, Lb0/x;->b:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/util/List;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "null cannot be cast to non-null type android.webkit.WebStorage"

    .line 19
    .line 20
    invoke-static {p1, v0}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast p1, Landroid/webkit/WebStorage;

    .line 24
    .line 25
    :try_start_0
    invoke-virtual {p1}, Landroid/webkit/WebStorage;->deleteAllData()V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    invoke-static {p1}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    invoke-static {p1}, La/a;->b(Ljava/lang/Throwable;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    :goto_0
    invoke-virtual {p2, p1}, LA/a;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :sswitch_0
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 44
    .line 45
    invoke-static {p1, v0}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    check-cast p1, Ljava/util/List;

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const-string v0, "null cannot be cast to non-null type android.webkit.PermissionRequest"

    .line 56
    .line 57
    invoke-static {p1, v0}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    check-cast p1, Landroid/webkit/PermissionRequest;

    .line 61
    .line 62
    :try_start_1
    invoke-virtual {p1}, Landroid/webkit/PermissionRequest;->deny()V

    .line 63
    .line 64
    .line 65
    const/4 p1, 0x0

    .line 66
    invoke-static {p1}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 70
    goto :goto_1

    .line 71
    :catchall_1
    move-exception p1

    .line 72
    invoke-static {p1}, La/a;->b(Ljava/lang/Throwable;)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    :goto_1
    invoke-virtual {p2, p1}, LA/a;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :sswitch_1
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 81
    .line 82
    invoke-static {p1, v0}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    check-cast p1, Ljava/util/List;

    .line 86
    .line 87
    const/4 v0, 0x0

    .line 88
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    const-string v2, "null cannot be cast to non-null type android.webkit.PermissionRequest"

    .line 93
    .line 94
    invoke-static {v1, v2}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    check-cast v1, Landroid/webkit/PermissionRequest;

    .line 98
    .line 99
    const/4 v2, 0x1

    .line 100
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const-string v2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"

    .line 105
    .line 106
    invoke-static {p1, v2}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    check-cast p1, Ljava/util/List;

    .line 110
    .line 111
    :try_start_2
    new-array v0, v0, [Ljava/lang/String;

    .line 112
    .line 113
    invoke-interface {p1, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, [Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v1, p1}, Landroid/webkit/PermissionRequest;->grant([Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    const/4 p1, 0x0

    .line 123
    invoke-static {p1}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 127
    goto :goto_2

    .line 128
    :catchall_2
    move-exception p1

    .line 129
    invoke-static {p1}, La/a;->b(Ljava/lang/Throwable;)Ljava/util/List;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    :goto_2
    invoke-virtual {p2, p1}, LA/a;->b(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :sswitch_2
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 138
    .line 139
    invoke-static {p1, v0}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    check-cast p1, Ljava/util/List;

    .line 143
    .line 144
    const/4 v0, 0x0

    .line 145
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    const-string v1, "null cannot be cast to non-null type android.webkit.GeolocationPermissions.Callback"

    .line 150
    .line 151
    invoke-static {v0, v1}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    check-cast v0, Landroid/webkit/GeolocationPermissions$Callback;

    .line 155
    .line 156
    const/4 v1, 0x1

    .line 157
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    const-string v2, "null cannot be cast to non-null type kotlin.String"

    .line 162
    .line 163
    invoke-static {v1, v2}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    check-cast v1, Ljava/lang/String;

    .line 167
    .line 168
    const/4 v2, 0x2

    .line 169
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    const-string v3, "null cannot be cast to non-null type kotlin.Boolean"

    .line 174
    .line 175
    invoke-static {v2, v3}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    check-cast v2, Ljava/lang/Boolean;

    .line 179
    .line 180
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    const/4 v4, 0x3

    .line 185
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-static {p1, v3}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    check-cast p1, Ljava/lang/Boolean;

    .line 193
    .line 194
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    :try_start_3
    invoke-interface {v0, v1, v2, p1}, Landroid/webkit/GeolocationPermissions$Callback;->invoke(Ljava/lang/String;ZZ)V

    .line 199
    .line 200
    .line 201
    const/4 p1, 0x0

    .line 202
    invoke-static {p1}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 203
    .line 204
    .line 205
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 206
    goto :goto_3

    .line 207
    :catchall_3
    move-exception p1

    .line 208
    invoke-static {p1}, La/a;->b(Ljava/lang/Throwable;)Ljava/util/List;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    :goto_3
    invoke-virtual {p2, p1}, LA/a;->b(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :sswitch_3
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 217
    .line 218
    invoke-static {p1, v0}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    check-cast p1, Ljava/util/List;

    .line 222
    .line 223
    const/4 v0, 0x0

    .line 224
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    const-string v0, "null cannot be cast to non-null type android.webkit.WebChromeClient.CustomViewCallback"

    .line 229
    .line 230
    invoke-static {p1, v0}, Lp0/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    check-cast p1, Landroid/webkit/WebChromeClient$CustomViewCallback;

    .line 234
    .line 235
    :try_start_4
    invoke-interface {p1}, Landroid/webkit/WebChromeClient$CustomViewCallback;->onCustomViewHidden()V

    .line 236
    .line 237
    .line 238
    const/4 p1, 0x0

    .line 239
    invoke-static {p1}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 240
    .line 241
    .line 242
    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 243
    goto :goto_4

    .line 244
    :catchall_4
    move-exception p1

    .line 245
    invoke-static {p1}, La/a;->b(Ljava/lang/Throwable;)Ljava/util/List;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    :goto_4
    invoke-virtual {p2, p1}, LA/a;->b(Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    return-void

    .line 253
    :sswitch_data_0
    .sparse-switch
        0x3 -> :sswitch_3
        0x8 -> :sswitch_2
        0xc -> :sswitch_1
        0xd -> :sswitch_0
    .end sparse-switch
.end method
