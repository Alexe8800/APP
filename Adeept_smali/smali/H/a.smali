.class public final LH/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LU/k;
.implements Lr/g;


# instance fields
.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LH/a;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LM/b;)V
    .locals 4

    const/4 v0, 0x7

    iput v0, p0, LH/a;->b:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, LC0/x;

    const/16 v1, 0x9

    invoke-direct {v0, v1, p0}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 4
    new-instance v1, LE/h;

    const-string v2, "flutter/deferredcomponent"

    sget-object v3, LU/p;->a:LU/p;

    invoke-direct {v1, p1, v2, v3}, LE/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 5
    invoke-virtual {v1, v0}, LE/h;->k(LU/k;)V

    .line 6
    invoke-static {}, LE/h;->f()LE/h;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    return-void
.end method

.method public static b(Ljava/io/Closeable;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    :catch_0
    :cond_0
    return-void
.end method

.method public static e(Lq/h;Lq/h;)V
    .locals 109

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v3, 0x1

    .line 6
    const-string v105, "GPSDifferential"

    .line 7
    .line 8
    const-string v106, "GPSHPositioningError"

    .line 9
    .line 10
    const-string v4, "ImageDescription"

    .line 11
    .line 12
    const-string v5, "Make"

    .line 13
    .line 14
    const-string v6, "Model"

    .line 15
    .line 16
    const-string v7, "Software"

    .line 17
    .line 18
    const-string v8, "DateTime"

    .line 19
    .line 20
    const-string v9, "Artist"

    .line 21
    .line 22
    const-string v10, "Copyright"

    .line 23
    .line 24
    const-string v11, "ExposureTime"

    .line 25
    .line 26
    const-string v12, "FNumber"

    .line 27
    .line 28
    const-string v13, "ExposureProgram"

    .line 29
    .line 30
    const-string v14, "SpectralSensitivity"

    .line 31
    .line 32
    const-string v15, "PhotographicSensitivity"

    .line 33
    .line 34
    const-string v16, "ISOSpeedRatings"

    .line 35
    .line 36
    const-string v17, "OECF"

    .line 37
    .line 38
    const-string v18, "SensitivityType"

    .line 39
    .line 40
    const-string v19, "StandardOutputSensitivity"

    .line 41
    .line 42
    const-string v20, "RecommendedExposureIndex"

    .line 43
    .line 44
    const-string v21, "ISOSpeed"

    .line 45
    .line 46
    const-string v22, "ISOSpeedLatitudeyyy"

    .line 47
    .line 48
    const-string v23, "ISOSpeedLatitudezzz"

    .line 49
    .line 50
    const-string v24, "ExifVersion"

    .line 51
    .line 52
    const-string v25, "DateTimeOriginal"

    .line 53
    .line 54
    const-string v26, "DateTimeDigitized"

    .line 55
    .line 56
    const-string v27, "OffsetTime"

    .line 57
    .line 58
    const-string v28, "OffsetTimeOriginal"

    .line 59
    .line 60
    const-string v29, "OffsetTimeDigitized"

    .line 61
    .line 62
    const-string v30, "ShutterSpeedValue"

    .line 63
    .line 64
    const-string v31, "ApertureValue"

    .line 65
    .line 66
    const-string v32, "BrightnessValue"

    .line 67
    .line 68
    const-string v33, "ExposureBiasValue"

    .line 69
    .line 70
    const-string v34, "MaxApertureValue"

    .line 71
    .line 72
    const-string v35, "SubjectDistance"

    .line 73
    .line 74
    const-string v36, "MeteringMode"

    .line 75
    .line 76
    const-string v37, "LightSource"

    .line 77
    .line 78
    const-string v38, "Flash"

    .line 79
    .line 80
    const-string v39, "FocalLength"

    .line 81
    .line 82
    const-string v40, "MakerNote"

    .line 83
    .line 84
    const-string v41, "UserComment"

    .line 85
    .line 86
    const-string v42, "SubSecTime"

    .line 87
    .line 88
    const-string v43, "SubSecTimeOriginal"

    .line 89
    .line 90
    const-string v44, "SubSecTimeDigitized"

    .line 91
    .line 92
    const-string v45, "FlashpixVersion"

    .line 93
    .line 94
    const-string v46, "FlashEnergy"

    .line 95
    .line 96
    const-string v47, "SpatialFrequencyResponse"

    .line 97
    .line 98
    const-string v48, "FocalPlaneXResolution"

    .line 99
    .line 100
    const-string v49, "FocalPlaneYResolution"

    .line 101
    .line 102
    const-string v50, "FocalPlaneResolutionUnit"

    .line 103
    .line 104
    const-string v51, "ExposureIndex"

    .line 105
    .line 106
    const-string v52, "SensingMethod"

    .line 107
    .line 108
    const-string v53, "FileSource"

    .line 109
    .line 110
    const-string v54, "SceneType"

    .line 111
    .line 112
    const-string v55, "CFAPattern"

    .line 113
    .line 114
    const-string v56, "CustomRendered"

    .line 115
    .line 116
    const-string v57, "ExposureMode"

    .line 117
    .line 118
    const-string v58, "WhiteBalance"

    .line 119
    .line 120
    const-string v59, "DigitalZoomRatio"

    .line 121
    .line 122
    const-string v60, "FocalLengthIn35mmFilm"

    .line 123
    .line 124
    const-string v61, "SceneCaptureType"

    .line 125
    .line 126
    const-string v62, "GainControl"

    .line 127
    .line 128
    const-string v63, "Contrast"

    .line 129
    .line 130
    const-string v64, "Saturation"

    .line 131
    .line 132
    const-string v65, "Sharpness"

    .line 133
    .line 134
    const-string v66, "DeviceSettingDescription"

    .line 135
    .line 136
    const-string v67, "SubjectDistanceRange"

    .line 137
    .line 138
    const-string v68, "ImageUniqueID"

    .line 139
    .line 140
    const-string v69, "CameraOwnerName"

    .line 141
    .line 142
    const-string v70, "BodySerialNumber"

    .line 143
    .line 144
    const-string v71, "LensSpecification"

    .line 145
    .line 146
    const-string v72, "LensMake"

    .line 147
    .line 148
    const-string v73, "LensModel"

    .line 149
    .line 150
    const-string v74, "LensSerialNumber"

    .line 151
    .line 152
    const-string v75, "GPSVersionID"

    .line 153
    .line 154
    const-string v76, "GPSLatitudeRef"

    .line 155
    .line 156
    const-string v77, "GPSLatitude"

    .line 157
    .line 158
    const-string v78, "GPSLongitudeRef"

    .line 159
    .line 160
    const-string v79, "GPSLongitude"

    .line 161
    .line 162
    const-string v80, "GPSAltitudeRef"

    .line 163
    .line 164
    const-string v81, "GPSAltitude"

    .line 165
    .line 166
    const-string v82, "GPSTimeStamp"

    .line 167
    .line 168
    const-string v83, "GPSSatellites"

    .line 169
    .line 170
    const-string v84, "GPSStatus"

    .line 171
    .line 172
    const-string v85, "GPSMeasureMode"

    .line 173
    .line 174
    const-string v86, "GPSDOP"

    .line 175
    .line 176
    const-string v87, "GPSSpeedRef"

    .line 177
    .line 178
    const-string v88, "GPSSpeed"

    .line 179
    .line 180
    const-string v89, "GPSTrackRef"

    .line 181
    .line 182
    const-string v90, "GPSTrack"

    .line 183
    .line 184
    const-string v91, "GPSImgDirectionRef"

    .line 185
    .line 186
    const-string v92, "GPSImgDirection"

    .line 187
    .line 188
    const-string v93, "GPSMapDatum"

    .line 189
    .line 190
    const-string v94, "GPSDestLatitudeRef"

    .line 191
    .line 192
    const-string v95, "GPSDestLatitude"

    .line 193
    .line 194
    const-string v96, "GPSDestLongitudeRef"

    .line 195
    .line 196
    const-string v97, "GPSDestLongitude"

    .line 197
    .line 198
    const-string v98, "GPSDestBearingRef"

    .line 199
    .line 200
    const-string v99, "GPSDestBearing"

    .line 201
    .line 202
    const-string v100, "GPSDestDistanceRef"

    .line 203
    .line 204
    const-string v101, "GPSDestDistance"

    .line 205
    .line 206
    const-string v102, "GPSProcessingMethod"

    .line 207
    .line 208
    const-string v103, "GPSAreaInformation"

    .line 209
    .line 210
    const-string v104, "GPSDateStamp"

    .line 211
    .line 212
    const-string v107, "InteroperabilityIndex"

    .line 213
    .line 214
    const-string v108, "Orientation"

    .line 215
    .line 216
    filled-new-array/range {v4 .. v108}, [Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    invoke-static {v4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 229
    .line 230
    .line 231
    move-result v5

    .line 232
    const/4 v6, 0x7

    .line 233
    const/4 v7, 0x4

    .line 234
    if-eqz v5, :cond_1f

    .line 235
    .line 236
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    check-cast v5, Ljava/lang/String;

    .line 241
    .line 242
    invoke-virtual {v0, v5}, Lq/h;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v8

    .line 246
    if-eqz v8, :cond_1e

    .line 247
    .line 248
    invoke-virtual {v0, v5}, Lq/h;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v8

    .line 252
    const-string v9, "DateTime"

    .line 253
    .line 254
    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v9

    .line 258
    const-string v10, " : "

    .line 259
    .line 260
    const-string v11, "Invalid value for "

    .line 261
    .line 262
    const-string v12, "ExifInterface"

    .line 263
    .line 264
    if-nez v9, :cond_0

    .line 265
    .line 266
    const-string v9, "DateTimeOriginal"

    .line 267
    .line 268
    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v9

    .line 272
    if-nez v9, :cond_0

    .line 273
    .line 274
    const-string v9, "DateTimeDigitized"

    .line 275
    .line 276
    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v9

    .line 280
    if-eqz v9, :cond_3

    .line 281
    .line 282
    :cond_0
    if-eqz v8, :cond_3

    .line 283
    .line 284
    sget-object v9, Lq/h;->c0:Ljava/util/regex/Pattern;

    .line 285
    .line 286
    invoke-virtual {v9, v8}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 287
    .line 288
    .line 289
    move-result-object v9

    .line 290
    invoke-virtual {v9}, Ljava/util/regex/Matcher;->find()Z

    .line 291
    .line 292
    .line 293
    move-result v9

    .line 294
    sget-object v13, Lq/h;->d0:Ljava/util/regex/Pattern;

    .line 295
    .line 296
    invoke-virtual {v13, v8}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 297
    .line 298
    .line 299
    move-result-object v13

    .line 300
    invoke-virtual {v13}, Ljava/util/regex/Matcher;->find()Z

    .line 301
    .line 302
    .line 303
    move-result v13

    .line 304
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 305
    .line 306
    .line 307
    move-result v14

    .line 308
    const/16 v15, 0x13

    .line 309
    .line 310
    if-ne v14, v15, :cond_2

    .line 311
    .line 312
    if-nez v9, :cond_1

    .line 313
    .line 314
    if-nez v13, :cond_1

    .line 315
    .line 316
    goto :goto_1

    .line 317
    :cond_1
    if-eqz v13, :cond_3

    .line 318
    .line 319
    const-string v9, "-"

    .line 320
    .line 321
    const-string v13, ":"

    .line 322
    .line 323
    invoke-virtual {v8, v9, v13}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v8

    .line 327
    goto :goto_2

    .line 328
    :cond_2
    :goto_1
    new-instance v6, Ljava/lang/StringBuilder;

    .line 329
    .line 330
    invoke-direct {v6, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v5

    .line 346
    invoke-static {v12, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 347
    .line 348
    .line 349
    goto/16 :goto_19

    .line 350
    .line 351
    :cond_3
    :goto_2
    const-string v9, "ISOSpeedRatings"

    .line 352
    .line 353
    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    move-result v9

    .line 357
    sget-boolean v13, Lq/h;->s:Z

    .line 358
    .line 359
    if-eqz v9, :cond_5

    .line 360
    .line 361
    if-eqz v13, :cond_4

    .line 362
    .line 363
    const-string v5, "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY."

    .line 364
    .line 365
    invoke-static {v12, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 366
    .line 367
    .line 368
    :cond_4
    const-string v5, "PhotographicSensitivity"

    .line 369
    .line 370
    :cond_5
    const/4 v9, 0x2

    .line 371
    const-string v14, "/"

    .line 372
    .line 373
    if-eqz v8, :cond_8

    .line 374
    .line 375
    sget-object v15, Lq/h;->W:Ljava/util/HashSet;

    .line 376
    .line 377
    invoke-virtual {v15, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    move-result v15

    .line 381
    if-eqz v15, :cond_8

    .line 382
    .line 383
    const-string v15, "GPSTimeStamp"

    .line 384
    .line 385
    invoke-virtual {v5, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v15

    .line 389
    if-eqz v15, :cond_7

    .line 390
    .line 391
    sget-object v15, Lq/h;->b0:Ljava/util/regex/Pattern;

    .line 392
    .line 393
    invoke-virtual {v15, v8}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 394
    .line 395
    .line 396
    move-result-object v15

    .line 397
    invoke-virtual {v15}, Ljava/util/regex/Matcher;->find()Z

    .line 398
    .line 399
    .line 400
    move-result v16

    .line 401
    if-nez v16, :cond_6

    .line 402
    .line 403
    new-instance v6, Ljava/lang/StringBuilder;

    .line 404
    .line 405
    invoke-direct {v6, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 409
    .line 410
    .line 411
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v5

    .line 421
    invoke-static {v12, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 422
    .line 423
    .line 424
    goto/16 :goto_19

    .line 425
    .line 426
    :cond_6
    new-instance v8, Ljava/lang/StringBuilder;

    .line 427
    .line 428
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v15, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v10

    .line 435
    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 436
    .line 437
    .line 438
    move-result v10

    .line 439
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 440
    .line 441
    .line 442
    const-string v10, "/1,"

    .line 443
    .line 444
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 445
    .line 446
    .line 447
    invoke-virtual {v15, v9}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v11

    .line 451
    invoke-static {v11}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 452
    .line 453
    .line 454
    move-result v11

    .line 455
    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 456
    .line 457
    .line 458
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 459
    .line 460
    .line 461
    const/4 v10, 0x3

    .line 462
    invoke-virtual {v15, v10}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v10

    .line 466
    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 467
    .line 468
    .line 469
    move-result v10

    .line 470
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 471
    .line 472
    .line 473
    const-string v10, "/1"

    .line 474
    .line 475
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 476
    .line 477
    .line 478
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v8

    .line 482
    goto :goto_3

    .line 483
    :cond_7
    :try_start_0
    invoke-static {v8}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 484
    .line 485
    .line 486
    move-result-wide v15

    .line 487
    const-wide v17, 0x40c3880000000000L    # 10000.0

    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    mul-double v2, v15, v17

    .line 493
    .line 494
    double-to-long v2, v2

    .line 495
    new-instance v15, Ljava/lang/StringBuilder;

    .line 496
    .line 497
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v15, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 501
    .line 502
    .line 503
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 504
    .line 505
    .line 506
    const-wide/16 v2, 0x2710

    .line 507
    .line 508
    invoke-virtual {v15, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 509
    .line 510
    .line 511
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v8
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 515
    goto :goto_3

    .line 516
    :catch_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 517
    .line 518
    invoke-direct {v2, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 522
    .line 523
    .line 524
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 525
    .line 526
    .line 527
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 528
    .line 529
    .line 530
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v2

    .line 534
    invoke-static {v12, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 535
    .line 536
    .line 537
    goto/16 :goto_19

    .line 538
    .line 539
    :cond_8
    :goto_3
    const/4 v2, 0x0

    .line 540
    :goto_4
    sget-object v3, Lq/h;->S:[[Lq/e;

    .line 541
    .line 542
    array-length v3, v3

    .line 543
    if-ge v2, v3, :cond_1e

    .line 544
    .line 545
    if-ne v2, v7, :cond_a

    .line 546
    .line 547
    iget-boolean v3, v1, Lq/h;->g:Z

    .line 548
    .line 549
    if-nez v3, :cond_a

    .line 550
    .line 551
    :cond_9
    :goto_5
    move-object/from16 v22, v12

    .line 552
    .line 553
    move/from16 v23, v13

    .line 554
    .line 555
    move-object v11, v14

    .line 556
    :goto_6
    const/4 v3, 0x0

    .line 557
    const/4 v6, 0x1

    .line 558
    goto/16 :goto_18

    .line 559
    .line 560
    :cond_a
    sget-object v3, Lq/h;->V:[Ljava/util/HashMap;

    .line 561
    .line 562
    aget-object v3, v3, v2

    .line 563
    .line 564
    invoke-virtual {v3, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object v3

    .line 568
    check-cast v3, Lq/e;

    .line 569
    .line 570
    if-eqz v3, :cond_9

    .line 571
    .line 572
    iget-object v10, v1, Lq/h;->d:[Ljava/util/HashMap;

    .line 573
    .line 574
    if-nez v8, :cond_b

    .line 575
    .line 576
    aget-object v3, v10, v2

    .line 577
    .line 578
    invoke-virtual {v3, v5}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    goto :goto_5

    .line 582
    :cond_b
    invoke-static {v8}, Lq/h;->m(Ljava/lang/String;)Landroid/util/Pair;

    .line 583
    .line 584
    .line 585
    move-result-object v11

    .line 586
    iget-object v15, v11, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 587
    .line 588
    check-cast v15, Ljava/lang/Integer;

    .line 589
    .line 590
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 591
    .line 592
    .line 593
    move-result v15

    .line 594
    const/4 v7, -0x1

    .line 595
    iget v9, v3, Lq/e;->c:I

    .line 596
    .line 597
    if-eq v9, v15, :cond_12

    .line 598
    .line 599
    iget-object v15, v11, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 600
    .line 601
    check-cast v15, Ljava/lang/Integer;

    .line 602
    .line 603
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 604
    .line 605
    .line 606
    move-result v15

    .line 607
    if-ne v9, v15, :cond_c

    .line 608
    .line 609
    goto/16 :goto_c

    .line 610
    .line 611
    :cond_c
    iget v3, v3, Lq/e;->d:I

    .line 612
    .line 613
    if-eq v3, v7, :cond_d

    .line 614
    .line 615
    iget-object v15, v11, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 616
    .line 617
    check-cast v15, Ljava/lang/Integer;

    .line 618
    .line 619
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 620
    .line 621
    .line 622
    move-result v15

    .line 623
    if-eq v3, v15, :cond_e

    .line 624
    .line 625
    iget-object v15, v11, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 626
    .line 627
    check-cast v15, Ljava/lang/Integer;

    .line 628
    .line 629
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 630
    .line 631
    .line 632
    move-result v15

    .line 633
    if-ne v3, v15, :cond_d

    .line 634
    .line 635
    goto :goto_7

    .line 636
    :cond_d
    const/4 v15, 0x1

    .line 637
    goto :goto_8

    .line 638
    :cond_e
    :goto_7
    move v9, v3

    .line 639
    goto/16 :goto_c

    .line 640
    .line 641
    :goto_8
    if-eq v9, v15, :cond_12

    .line 642
    .line 643
    if-eq v9, v6, :cond_12

    .line 644
    .line 645
    const/4 v15, 0x2

    .line 646
    if-ne v9, v15, :cond_f

    .line 647
    .line 648
    goto/16 :goto_c

    .line 649
    .line 650
    :cond_f
    if-eqz v13, :cond_9

    .line 651
    .line 652
    new-instance v10, Ljava/lang/StringBuilder;

    .line 653
    .line 654
    const-string v15, "Given tag ("

    .line 655
    .line 656
    invoke-direct {v10, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 657
    .line 658
    .line 659
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 660
    .line 661
    .line 662
    const-string v15, ") value didn\'t match with one of expected formats: "

    .line 663
    .line 664
    invoke-virtual {v10, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 665
    .line 666
    .line 667
    sget-object v15, Lq/h;->O:[Ljava/lang/String;

    .line 668
    .line 669
    aget-object v9, v15, v9

    .line 670
    .line 671
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 672
    .line 673
    .line 674
    const-string v9, ", "

    .line 675
    .line 676
    const-string v18, ""

    .line 677
    .line 678
    if-ne v3, v7, :cond_10

    .line 679
    .line 680
    move-object/from16 v3, v18

    .line 681
    .line 682
    goto :goto_9

    .line 683
    :cond_10
    new-instance v6, Ljava/lang/StringBuilder;

    .line 684
    .line 685
    invoke-direct {v6, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 686
    .line 687
    .line 688
    aget-object v3, v15, v3

    .line 689
    .line 690
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 691
    .line 692
    .line 693
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 694
    .line 695
    .line 696
    move-result-object v3

    .line 697
    :goto_9
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 698
    .line 699
    .line 700
    const-string v3, " (guess: "

    .line 701
    .line 702
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 703
    .line 704
    .line 705
    iget-object v3, v11, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 706
    .line 707
    check-cast v3, Ljava/lang/Integer;

    .line 708
    .line 709
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 710
    .line 711
    .line 712
    move-result v3

    .line 713
    aget-object v3, v15, v3

    .line 714
    .line 715
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 716
    .line 717
    .line 718
    iget-object v3, v11, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 719
    .line 720
    check-cast v3, Ljava/lang/Integer;

    .line 721
    .line 722
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 723
    .line 724
    .line 725
    move-result v3

    .line 726
    if-ne v3, v7, :cond_11

    .line 727
    .line 728
    :goto_a
    move-object/from16 v3, v18

    .line 729
    .line 730
    goto :goto_b

    .line 731
    :cond_11
    new-instance v3, Ljava/lang/StringBuilder;

    .line 732
    .line 733
    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 734
    .line 735
    .line 736
    iget-object v6, v11, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 737
    .line 738
    check-cast v6, Ljava/lang/Integer;

    .line 739
    .line 740
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 741
    .line 742
    .line 743
    move-result v6

    .line 744
    aget-object v6, v15, v6

    .line 745
    .line 746
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 747
    .line 748
    .line 749
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 750
    .line 751
    .line 752
    move-result-object v18

    .line 753
    goto :goto_a

    .line 754
    :goto_b
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 755
    .line 756
    .line 757
    const-string v3, ")"

    .line 758
    .line 759
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 760
    .line 761
    .line 762
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object v3

    .line 766
    invoke-static {v12, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 767
    .line 768
    .line 769
    goto/16 :goto_5

    .line 770
    .line 771
    :cond_12
    :goto_c
    sget-object v3, Lq/h;->P:[I

    .line 772
    .line 773
    const-string v6, ","

    .line 774
    .line 775
    packed-switch v9, :pswitch_data_0

    .line 776
    .line 777
    .line 778
    :pswitch_0
    if-eqz v13, :cond_9

    .line 779
    .line 780
    new-instance v3, Ljava/lang/StringBuilder;

    .line 781
    .line 782
    const-string v6, "Data format isn\'t one of expected formats: "

    .line 783
    .line 784
    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 785
    .line 786
    .line 787
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 788
    .line 789
    .line 790
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 791
    .line 792
    .line 793
    move-result-object v3

    .line 794
    invoke-static {v12, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 795
    .line 796
    .line 797
    goto/16 :goto_5

    .line 798
    .line 799
    :pswitch_1
    invoke-virtual {v8, v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 800
    .line 801
    .line 802
    move-result-object v6

    .line 803
    array-length v7, v6

    .line 804
    new-array v9, v7, [D

    .line 805
    .line 806
    const/4 v11, 0x0

    .line 807
    :goto_d
    array-length v15, v6

    .line 808
    if-ge v11, v15, :cond_13

    .line 809
    .line 810
    aget-object v15, v6, v11

    .line 811
    .line 812
    invoke-static {v15}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 813
    .line 814
    .line 815
    move-result-wide v22

    .line 816
    aput-wide v22, v9, v11

    .line 817
    .line 818
    const/4 v15, 0x1

    .line 819
    add-int/2addr v11, v15

    .line 820
    goto :goto_d

    .line 821
    :cond_13
    aget-object v6, v10, v2

    .line 822
    .line 823
    iget-object v10, v1, Lq/h;->f:Ljava/nio/ByteOrder;

    .line 824
    .line 825
    const/16 v11, 0xc

    .line 826
    .line 827
    aget v3, v3, v11

    .line 828
    .line 829
    mul-int v3, v3, v7

    .line 830
    .line 831
    new-array v3, v3, [B

    .line 832
    .line 833
    invoke-static {v3}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 834
    .line 835
    .line 836
    move-result-object v3

    .line 837
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 838
    .line 839
    .line 840
    const/4 v10, 0x0

    .line 841
    :goto_e
    if-ge v10, v7, :cond_14

    .line 842
    .line 843
    move-object v15, v12

    .line 844
    aget-wide v11, v9, v10

    .line 845
    .line 846
    invoke-virtual {v3, v11, v12}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 847
    .line 848
    .line 849
    const/4 v11, 0x1

    .line 850
    add-int/2addr v10, v11

    .line 851
    move-object v12, v15

    .line 852
    const/16 v11, 0xc

    .line 853
    .line 854
    goto :goto_e

    .line 855
    :cond_14
    move-object v15, v12

    .line 856
    new-instance v9, Lq/d;

    .line 857
    .line 858
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    .line 859
    .line 860
    .line 861
    move-result-object v3

    .line 862
    const/16 v10, 0xc

    .line 863
    .line 864
    invoke-direct {v9, v3, v10, v7}, Lq/d;-><init>([BII)V

    .line 865
    .line 866
    .line 867
    invoke-virtual {v6, v5, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 868
    .line 869
    .line 870
    move/from16 v23, v13

    .line 871
    .line 872
    move-object v11, v14

    .line 873
    move-object/from16 v22, v15

    .line 874
    .line 875
    goto/16 :goto_6

    .line 876
    .line 877
    :pswitch_2
    move-object v15, v12

    .line 878
    invoke-virtual {v8, v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 879
    .line 880
    .line 881
    move-result-object v6

    .line 882
    array-length v9, v6

    .line 883
    new-array v11, v9, [Lq/f;

    .line 884
    .line 885
    const/4 v12, 0x0

    .line 886
    :goto_f
    array-length v7, v6

    .line 887
    if-ge v12, v7, :cond_15

    .line 888
    .line 889
    aget-object v7, v6, v12

    .line 890
    .line 891
    const/4 v0, -0x1

    .line 892
    invoke-virtual {v7, v14, v0}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 893
    .line 894
    .line 895
    move-result-object v7

    .line 896
    new-instance v0, Lq/f;

    .line 897
    .line 898
    const/16 v19, 0x0

    .line 899
    .line 900
    aget-object v22, v7, v19

    .line 901
    .line 902
    move/from16 v23, v13

    .line 903
    .line 904
    move-object/from16 v24, v14

    .line 905
    .line 906
    invoke-static/range {v22 .. v22}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 907
    .line 908
    .line 909
    move-result-wide v13

    .line 910
    double-to-long v13, v13

    .line 911
    const/16 v20, 0x1

    .line 912
    .line 913
    aget-object v7, v7, v20

    .line 914
    .line 915
    move-object/from16 v22, v6

    .line 916
    .line 917
    invoke-static {v7}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 918
    .line 919
    .line 920
    move-result-wide v6

    .line 921
    double-to-long v6, v6

    .line 922
    invoke-direct {v0, v13, v14, v6, v7}, Lq/f;-><init>(JJ)V

    .line 923
    .line 924
    .line 925
    aput-object v0, v11, v12

    .line 926
    .line 927
    add-int/lit8 v12, v12, 0x1

    .line 928
    .line 929
    move-object/from16 v0, p0

    .line 930
    .line 931
    move-object/from16 v6, v22

    .line 932
    .line 933
    move/from16 v13, v23

    .line 934
    .line 935
    move-object/from16 v14, v24

    .line 936
    .line 937
    goto :goto_f

    .line 938
    :cond_15
    move/from16 v23, v13

    .line 939
    .line 940
    move-object/from16 v24, v14

    .line 941
    .line 942
    aget-object v0, v10, v2

    .line 943
    .line 944
    iget-object v6, v1, Lq/h;->f:Ljava/nio/ByteOrder;

    .line 945
    .line 946
    const/16 v7, 0xa

    .line 947
    .line 948
    aget v3, v3, v7

    .line 949
    .line 950
    mul-int v3, v3, v9

    .line 951
    .line 952
    new-array v3, v3, [B

    .line 953
    .line 954
    invoke-static {v3}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 955
    .line 956
    .line 957
    move-result-object v3

    .line 958
    invoke-virtual {v3, v6}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 959
    .line 960
    .line 961
    const/4 v6, 0x0

    .line 962
    :goto_10
    if-ge v6, v9, :cond_16

    .line 963
    .line 964
    aget-object v10, v11, v6

    .line 965
    .line 966
    iget-wide v12, v10, Lq/f;->a:J

    .line 967
    .line 968
    long-to-int v13, v12

    .line 969
    invoke-virtual {v3, v13}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 970
    .line 971
    .line 972
    iget-wide v12, v10, Lq/f;->b:J

    .line 973
    .line 974
    long-to-int v10, v12

    .line 975
    invoke-virtual {v3, v10}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 976
    .line 977
    .line 978
    const/4 v10, 0x1

    .line 979
    add-int/2addr v6, v10

    .line 980
    goto :goto_10

    .line 981
    :cond_16
    new-instance v6, Lq/d;

    .line 982
    .line 983
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    .line 984
    .line 985
    .line 986
    move-result-object v3

    .line 987
    invoke-direct {v6, v3, v7, v9}, Lq/d;-><init>([BII)V

    .line 988
    .line 989
    .line 990
    invoke-virtual {v0, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 991
    .line 992
    .line 993
    :goto_11
    move-object/from16 v22, v15

    .line 994
    .line 995
    move-object/from16 v11, v24

    .line 996
    .line 997
    goto/16 :goto_6

    .line 998
    .line 999
    :pswitch_3
    move-object v15, v12

    .line 1000
    move/from16 v23, v13

    .line 1001
    .line 1002
    move-object/from16 v24, v14

    .line 1003
    .line 1004
    const/4 v0, -0x1

    .line 1005
    invoke-virtual {v8, v6, v0}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v0

    .line 1009
    array-length v6, v0

    .line 1010
    new-array v7, v6, [I

    .line 1011
    .line 1012
    const/4 v9, 0x0

    .line 1013
    :goto_12
    array-length v11, v0

    .line 1014
    if-ge v9, v11, :cond_17

    .line 1015
    .line 1016
    aget-object v11, v0, v9

    .line 1017
    .line 1018
    invoke-static {v11}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1019
    .line 1020
    .line 1021
    move-result v11

    .line 1022
    aput v11, v7, v9

    .line 1023
    .line 1024
    const/4 v11, 0x1

    .line 1025
    add-int/2addr v9, v11

    .line 1026
    goto :goto_12

    .line 1027
    :cond_17
    aget-object v0, v10, v2

    .line 1028
    .line 1029
    iget-object v9, v1, Lq/h;->f:Ljava/nio/ByteOrder;

    .line 1030
    .line 1031
    const/16 v10, 0x9

    .line 1032
    .line 1033
    aget v3, v3, v10

    .line 1034
    .line 1035
    mul-int v3, v3, v6

    .line 1036
    .line 1037
    new-array v3, v3, [B

    .line 1038
    .line 1039
    invoke-static {v3}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v3

    .line 1043
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 1044
    .line 1045
    .line 1046
    const/4 v9, 0x0

    .line 1047
    :goto_13
    if-ge v9, v6, :cond_18

    .line 1048
    .line 1049
    aget v11, v7, v9

    .line 1050
    .line 1051
    invoke-virtual {v3, v11}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 1052
    .line 1053
    .line 1054
    const/4 v11, 0x1

    .line 1055
    add-int/2addr v9, v11

    .line 1056
    goto :goto_13

    .line 1057
    :cond_18
    new-instance v7, Lq/d;

    .line 1058
    .line 1059
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    .line 1060
    .line 1061
    .line 1062
    move-result-object v3

    .line 1063
    invoke-direct {v7, v3, v10, v6}, Lq/d;-><init>([BII)V

    .line 1064
    .line 1065
    .line 1066
    invoke-virtual {v0, v5, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1067
    .line 1068
    .line 1069
    goto :goto_11

    .line 1070
    :pswitch_4
    move-object v15, v12

    .line 1071
    move/from16 v23, v13

    .line 1072
    .line 1073
    move-object/from16 v24, v14

    .line 1074
    .line 1075
    const/4 v0, -0x1

    .line 1076
    invoke-virtual {v8, v6, v0}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v3

    .line 1080
    array-length v6, v3

    .line 1081
    new-array v6, v6, [Lq/f;

    .line 1082
    .line 1083
    const/4 v7, 0x0

    .line 1084
    :goto_14
    array-length v9, v3

    .line 1085
    if-ge v7, v9, :cond_19

    .line 1086
    .line 1087
    aget-object v9, v3, v7

    .line 1088
    .line 1089
    move-object/from16 v11, v24

    .line 1090
    .line 1091
    invoke-virtual {v9, v11, v0}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v9

    .line 1095
    new-instance v0, Lq/f;

    .line 1096
    .line 1097
    const/4 v12, 0x0

    .line 1098
    aget-object v13, v9, v12

    .line 1099
    .line 1100
    invoke-static {v13}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 1101
    .line 1102
    .line 1103
    move-result-wide v12

    .line 1104
    double-to-long v12, v12

    .line 1105
    const/4 v14, 0x1

    .line 1106
    aget-object v9, v9, v14

    .line 1107
    .line 1108
    move-object/from16 v22, v15

    .line 1109
    .line 1110
    invoke-static {v9}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 1111
    .line 1112
    .line 1113
    move-result-wide v14

    .line 1114
    double-to-long v14, v14

    .line 1115
    invoke-direct {v0, v12, v13, v14, v15}, Lq/f;-><init>(JJ)V

    .line 1116
    .line 1117
    .line 1118
    aput-object v0, v6, v7

    .line 1119
    .line 1120
    const/4 v9, 0x1

    .line 1121
    add-int/2addr v7, v9

    .line 1122
    move-object/from16 v15, v22

    .line 1123
    .line 1124
    const/4 v0, -0x1

    .line 1125
    goto :goto_14

    .line 1126
    :cond_19
    move-object/from16 v22, v15

    .line 1127
    .line 1128
    move-object/from16 v11, v24

    .line 1129
    .line 1130
    aget-object v0, v10, v2

    .line 1131
    .line 1132
    iget-object v3, v1, Lq/h;->f:Ljava/nio/ByteOrder;

    .line 1133
    .line 1134
    invoke-static {v6, v3}, Lq/d;->d([Lq/f;Ljava/nio/ByteOrder;)Lq/d;

    .line 1135
    .line 1136
    .line 1137
    move-result-object v3

    .line 1138
    invoke-virtual {v0, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1139
    .line 1140
    .line 1141
    goto/16 :goto_6

    .line 1142
    .line 1143
    :pswitch_5
    move-object/from16 v22, v12

    .line 1144
    .line 1145
    move/from16 v23, v13

    .line 1146
    .line 1147
    move-object v11, v14

    .line 1148
    const/4 v0, -0x1

    .line 1149
    invoke-virtual {v8, v6, v0}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v0

    .line 1153
    array-length v3, v0

    .line 1154
    new-array v3, v3, [J

    .line 1155
    .line 1156
    const/4 v6, 0x0

    .line 1157
    :goto_15
    array-length v7, v0

    .line 1158
    if-ge v6, v7, :cond_1a

    .line 1159
    .line 1160
    aget-object v7, v0, v6

    .line 1161
    .line 1162
    invoke-static {v7}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 1163
    .line 1164
    .line 1165
    move-result-wide v12

    .line 1166
    aput-wide v12, v3, v6

    .line 1167
    .line 1168
    const/4 v7, 0x1

    .line 1169
    add-int/2addr v6, v7

    .line 1170
    goto :goto_15

    .line 1171
    :cond_1a
    aget-object v0, v10, v2

    .line 1172
    .line 1173
    iget-object v6, v1, Lq/h;->f:Ljava/nio/ByteOrder;

    .line 1174
    .line 1175
    invoke-static {v3, v6}, Lq/d;->c([JLjava/nio/ByteOrder;)Lq/d;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v3

    .line 1179
    invoke-virtual {v0, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1180
    .line 1181
    .line 1182
    goto/16 :goto_6

    .line 1183
    .line 1184
    :pswitch_6
    move-object/from16 v22, v12

    .line 1185
    .line 1186
    move/from16 v23, v13

    .line 1187
    .line 1188
    move-object v11, v14

    .line 1189
    const/4 v0, -0x1

    .line 1190
    invoke-virtual {v8, v6, v0}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 1191
    .line 1192
    .line 1193
    move-result-object v0

    .line 1194
    array-length v3, v0

    .line 1195
    new-array v3, v3, [I

    .line 1196
    .line 1197
    const/4 v6, 0x0

    .line 1198
    :goto_16
    array-length v7, v0

    .line 1199
    if-ge v6, v7, :cond_1b

    .line 1200
    .line 1201
    aget-object v7, v0, v6

    .line 1202
    .line 1203
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1204
    .line 1205
    .line 1206
    move-result v7

    .line 1207
    aput v7, v3, v6

    .line 1208
    .line 1209
    const/4 v7, 0x1

    .line 1210
    add-int/2addr v6, v7

    .line 1211
    goto :goto_16

    .line 1212
    :cond_1b
    aget-object v0, v10, v2

    .line 1213
    .line 1214
    iget-object v6, v1, Lq/h;->f:Ljava/nio/ByteOrder;

    .line 1215
    .line 1216
    invoke-static {v3, v6}, Lq/d;->f([ILjava/nio/ByteOrder;)Lq/d;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v3

    .line 1220
    invoke-virtual {v0, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1221
    .line 1222
    .line 1223
    goto/16 :goto_6

    .line 1224
    .line 1225
    :pswitch_7
    move-object/from16 v22, v12

    .line 1226
    .line 1227
    move/from16 v23, v13

    .line 1228
    .line 1229
    move-object v11, v14

    .line 1230
    aget-object v0, v10, v2

    .line 1231
    .line 1232
    invoke-static {v8}, Lq/d;->a(Ljava/lang/String;)Lq/d;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v3

    .line 1236
    invoke-virtual {v0, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1237
    .line 1238
    .line 1239
    goto/16 :goto_6

    .line 1240
    .line 1241
    :pswitch_8
    move-object/from16 v22, v12

    .line 1242
    .line 1243
    move/from16 v23, v13

    .line 1244
    .line 1245
    move-object v11, v14

    .line 1246
    aget-object v0, v10, v2

    .line 1247
    .line 1248
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 1249
    .line 1250
    .line 1251
    move-result v3

    .line 1252
    const/4 v6, 0x1

    .line 1253
    if-ne v3, v6, :cond_1c

    .line 1254
    .line 1255
    const/4 v3, 0x0

    .line 1256
    invoke-virtual {v8, v3}, Ljava/lang/String;->charAt(I)C

    .line 1257
    .line 1258
    .line 1259
    move-result v7

    .line 1260
    const/16 v9, 0x30

    .line 1261
    .line 1262
    if-lt v7, v9, :cond_1d

    .line 1263
    .line 1264
    invoke-virtual {v8, v3}, Ljava/lang/String;->charAt(I)C

    .line 1265
    .line 1266
    .line 1267
    move-result v7

    .line 1268
    const/16 v10, 0x31

    .line 1269
    .line 1270
    if-gt v7, v10, :cond_1d

    .line 1271
    .line 1272
    invoke-virtual {v8, v3}, Ljava/lang/String;->charAt(I)C

    .line 1273
    .line 1274
    .line 1275
    move-result v7

    .line 1276
    sub-int/2addr v7, v9

    .line 1277
    int-to-byte v7, v7

    .line 1278
    new-array v9, v6, [B

    .line 1279
    .line 1280
    aput-byte v7, v9, v3

    .line 1281
    .line 1282
    new-instance v7, Lq/d;

    .line 1283
    .line 1284
    invoke-direct {v7, v9, v6, v6}, Lq/d;-><init>([BII)V

    .line 1285
    .line 1286
    .line 1287
    goto :goto_17

    .line 1288
    :cond_1c
    const/4 v3, 0x0

    .line 1289
    :cond_1d
    sget-object v7, Lq/h;->Y:Ljava/nio/charset/Charset;

    .line 1290
    .line 1291
    invoke-virtual {v8, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 1292
    .line 1293
    .line 1294
    move-result-object v7

    .line 1295
    new-instance v9, Lq/d;

    .line 1296
    .line 1297
    array-length v10, v7

    .line 1298
    invoke-direct {v9, v7, v6, v10}, Lq/d;-><init>([BII)V

    .line 1299
    .line 1300
    .line 1301
    move-object v7, v9

    .line 1302
    :goto_17
    invoke-virtual {v0, v5, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1303
    .line 1304
    .line 1305
    :goto_18
    add-int/2addr v2, v6

    .line 1306
    move-object/from16 v0, p0

    .line 1307
    .line 1308
    move-object v14, v11

    .line 1309
    move-object/from16 v12, v22

    .line 1310
    .line 1311
    move/from16 v13, v23

    .line 1312
    .line 1313
    const/4 v6, 0x7

    .line 1314
    const/4 v7, 0x4

    .line 1315
    const/4 v9, 0x2

    .line 1316
    goto/16 :goto_4

    .line 1317
    .line 1318
    :cond_1e
    :goto_19
    const/4 v3, 0x0

    .line 1319
    const/4 v6, 0x1

    .line 1320
    move-object/from16 v0, p0

    .line 1321
    .line 1322
    const/4 v3, 0x1

    .line 1323
    goto/16 :goto_0

    .line 1324
    .line 1325
    :cond_1f
    const/4 v3, 0x0

    .line 1326
    const/4 v6, 0x1

    .line 1327
    const-string v2, "Failed to save new file. Original file is stored in "

    .line 1328
    .line 1329
    iget v0, v1, Lq/h;->c:I

    .line 1330
    .line 1331
    const/16 v4, 0xe

    .line 1332
    .line 1333
    const/16 v5, 0xd

    .line 1334
    .line 1335
    const/4 v7, 0x4

    .line 1336
    if-eq v0, v7, :cond_21

    .line 1337
    .line 1338
    if-eq v0, v5, :cond_21

    .line 1339
    .line 1340
    if-ne v0, v4, :cond_20

    .line 1341
    .line 1342
    goto :goto_1a

    .line 1343
    :cond_20
    new-instance v0, Ljava/io/IOException;

    .line 1344
    .line 1345
    const-string v1, "ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats."

    .line 1346
    .line 1347
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 1348
    .line 1349
    .line 1350
    throw v0

    .line 1351
    :cond_21
    :goto_1a
    iget-object v0, v1, Lq/h;->b:Ljava/io/FileDescriptor;

    .line 1352
    .line 1353
    if-nez v0, :cond_23

    .line 1354
    .line 1355
    iget-object v0, v1, Lq/h;->a:Ljava/lang/String;

    .line 1356
    .line 1357
    if-eqz v0, :cond_22

    .line 1358
    .line 1359
    goto :goto_1b

    .line 1360
    :cond_22
    new-instance v0, Ljava/io/IOException;

    .line 1361
    .line 1362
    const-string v1, "ExifInterface does not support saving attributes for the current input."

    .line 1363
    .line 1364
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 1365
    .line 1366
    .line 1367
    throw v0

    .line 1368
    :cond_23
    :goto_1b
    iget-boolean v0, v1, Lq/h;->g:Z

    .line 1369
    .line 1370
    if-eqz v0, :cond_25

    .line 1371
    .line 1372
    iget-boolean v0, v1, Lq/h;->h:Z

    .line 1373
    .line 1374
    if-eqz v0, :cond_25

    .line 1375
    .line 1376
    iget-boolean v0, v1, Lq/h;->i:Z

    .line 1377
    .line 1378
    if-eqz v0, :cond_24

    .line 1379
    .line 1380
    goto :goto_1c

    .line 1381
    :cond_24
    new-instance v0, Ljava/io/IOException;

    .line 1382
    .line 1383
    const-string v1, "ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips"

    .line 1384
    .line 1385
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 1386
    .line 1387
    .line 1388
    throw v0

    .line 1389
    :cond_25
    :goto_1c
    iget v0, v1, Lq/h;->m:I

    .line 1390
    .line 1391
    const/4 v7, 0x6

    .line 1392
    const/4 v8, 0x0

    .line 1393
    if-eq v0, v7, :cond_27

    .line 1394
    .line 1395
    const/4 v7, 0x7

    .line 1396
    if-ne v0, v7, :cond_26

    .line 1397
    .line 1398
    goto :goto_1d

    .line 1399
    :cond_26
    move-object v0, v8

    .line 1400
    goto :goto_1e

    .line 1401
    :cond_27
    :goto_1d
    invoke-virtual/range {p1 .. p1}, Lq/h;->k()[B

    .line 1402
    .line 1403
    .line 1404
    move-result-object v0

    .line 1405
    :goto_1e
    iput-object v0, v1, Lq/h;->l:[B

    .line 1406
    .line 1407
    :try_start_1
    const-string v0, "temp"

    .line 1408
    .line 1409
    const-string v7, "tmp"

    .line 1410
    .line 1411
    invoke-static {v0, v7}, Ljava/io/File;->createTempFile(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 1412
    .line 1413
    .line 1414
    move-result-object v7

    .line 1415
    iget-object v0, v1, Lq/h;->a:Ljava/lang/String;

    .line 1416
    .line 1417
    const-wide/16 v9, 0x0

    .line 1418
    .line 1419
    if-eqz v0, :cond_28

    .line 1420
    .line 1421
    new-instance v0, Ljava/io/FileInputStream;

    .line 1422
    .line 1423
    iget-object v11, v1, Lq/h;->a:Ljava/lang/String;

    .line 1424
    .line 1425
    invoke-direct {v0, v11}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V

    .line 1426
    .line 1427
    .line 1428
    :goto_1f
    move-object v11, v0

    .line 1429
    goto :goto_20

    .line 1430
    :catchall_0
    move-exception v0

    .line 1431
    move-object v12, v8

    .line 1432
    goto/16 :goto_32

    .line 1433
    .line 1434
    :catch_1
    move-exception v0

    .line 1435
    move-object v12, v8

    .line 1436
    goto/16 :goto_31

    .line 1437
    .line 1438
    :cond_28
    iget-object v0, v1, Lq/h;->b:Ljava/io/FileDescriptor;

    .line 1439
    .line 1440
    sget v11, Landroid/system/OsConstants;->SEEK_SET:I

    .line 1441
    .line 1442
    invoke-static {v0, v9, v10, v11}, Lq/i;->c(Ljava/io/FileDescriptor;JI)J

    .line 1443
    .line 1444
    .line 1445
    new-instance v0, Ljava/io/FileInputStream;

    .line 1446
    .line 1447
    iget-object v11, v1, Lq/h;->b:Ljava/io/FileDescriptor;

    .line 1448
    .line 1449
    invoke-direct {v0, v11}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1450
    .line 1451
    .line 1452
    goto :goto_1f

    .line 1453
    :goto_20
    :try_start_2
    new-instance v12, Ljava/io/FileOutputStream;

    .line 1454
    .line 1455
    invoke-direct {v12, v7}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_a
    .catchall {:try_start_2 .. :try_end_2} :catchall_9

    .line 1456
    .line 1457
    .line 1458
    :try_start_3
    invoke-static {v11, v12}, LE0/a;->h(Ljava/io/InputStream;Ljava/io/OutputStream;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_9
    .catchall {:try_start_3 .. :try_end_3} :catchall_8

    .line 1459
    .line 1460
    .line 1461
    invoke-static {v11}, LE0/a;->f(Ljava/io/Closeable;)V

    .line 1462
    .line 1463
    .line 1464
    invoke-static {v12}, LE0/a;->f(Ljava/io/Closeable;)V

    .line 1465
    .line 1466
    .line 1467
    :try_start_4
    new-instance v11, Ljava/io/FileInputStream;

    .line 1468
    .line 1469
    invoke-direct {v11, v7}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_6
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 1470
    .line 1471
    .line 1472
    :try_start_5
    iget-object v0, v1, Lq/h;->a:Ljava/lang/String;

    .line 1473
    .line 1474
    if-eqz v0, :cond_29

    .line 1475
    .line 1476
    new-instance v0, Ljava/io/FileOutputStream;

    .line 1477
    .line 1478
    iget-object v12, v1, Lq/h;->a:Ljava/lang/String;

    .line 1479
    .line 1480
    invoke-direct {v0, v12}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;)V

    .line 1481
    .line 1482
    .line 1483
    :goto_21
    move-object v12, v0

    .line 1484
    goto :goto_25

    .line 1485
    :catchall_1
    move-exception v0

    .line 1486
    move-object v14, v8

    .line 1487
    :goto_22
    const/4 v2, 0x0

    .line 1488
    goto/16 :goto_2e

    .line 1489
    .line 1490
    :catch_2
    move-exception v0

    .line 1491
    move-object v12, v8

    .line 1492
    move-object v13, v12

    .line 1493
    :goto_23
    move-object v14, v13

    .line 1494
    :goto_24
    move-object v8, v11

    .line 1495
    goto :goto_28

    .line 1496
    :cond_29
    iget-object v0, v1, Lq/h;->b:Ljava/io/FileDescriptor;

    .line 1497
    .line 1498
    sget v12, Landroid/system/OsConstants;->SEEK_SET:I

    .line 1499
    .line 1500
    invoke-static {v0, v9, v10, v12}, Lq/i;->c(Ljava/io/FileDescriptor;JI)J

    .line 1501
    .line 1502
    .line 1503
    new-instance v0, Ljava/io/FileOutputStream;

    .line 1504
    .line 1505
    iget-object v12, v1, Lq/h;->b:Ljava/io/FileDescriptor;

    .line 1506
    .line 1507
    invoke-direct {v0, v12}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 1508
    .line 1509
    .line 1510
    goto :goto_21

    .line 1511
    :goto_25
    :try_start_6
    new-instance v13, Ljava/io/BufferedInputStream;

    .line 1512
    .line 1513
    invoke-direct {v13, v11}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 1514
    .line 1515
    .line 1516
    :try_start_7
    new-instance v14, Ljava/io/BufferedOutputStream;

    .line 1517
    .line 1518
    invoke-direct {v14, v12}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 1519
    .line 1520
    .line 1521
    :try_start_8
    iget v0, v1, Lq/h;->c:I

    .line 1522
    .line 1523
    const/4 v15, 0x4

    .line 1524
    if-ne v0, v15, :cond_2a

    .line 1525
    .line 1526
    invoke-virtual {v1, v13, v14}, Lq/h;->x(Ljava/io/BufferedInputStream;Ljava/io/BufferedOutputStream;)V

    .line 1527
    .line 1528
    .line 1529
    goto :goto_27

    .line 1530
    :goto_26
    move-object v8, v13

    .line 1531
    goto :goto_22

    .line 1532
    :cond_2a
    if-ne v0, v5, :cond_2b

    .line 1533
    .line 1534
    invoke-virtual {v1, v13, v14}, Lq/h;->y(Ljava/io/BufferedInputStream;Ljava/io/BufferedOutputStream;)V

    .line 1535
    .line 1536
    .line 1537
    goto :goto_27

    .line 1538
    :cond_2b
    if-ne v0, v4, :cond_2c

    .line 1539
    .line 1540
    invoke-virtual {v1, v13, v14}, Lq/h;->z(Ljava/io/BufferedInputStream;Ljava/io/BufferedOutputStream;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 1541
    .line 1542
    .line 1543
    :cond_2c
    :goto_27
    invoke-static {v13}, LE0/a;->f(Ljava/io/Closeable;)V

    .line 1544
    .line 1545
    .line 1546
    invoke-static {v14}, LE0/a;->f(Ljava/io/Closeable;)V

    .line 1547
    .line 1548
    .line 1549
    invoke-virtual {v7}, Ljava/io/File;->delete()Z

    .line 1550
    .line 1551
    .line 1552
    iput-object v8, v1, Lq/h;->l:[B

    .line 1553
    .line 1554
    return-void

    .line 1555
    :catchall_2
    move-exception v0

    .line 1556
    goto :goto_26

    .line 1557
    :catch_3
    move-exception v0

    .line 1558
    goto :goto_24

    .line 1559
    :catchall_3
    move-exception v0

    .line 1560
    move-object v14, v8

    .line 1561
    goto :goto_26

    .line 1562
    :catch_4
    move-exception v0

    .line 1563
    move-object v14, v8

    .line 1564
    goto :goto_24

    .line 1565
    :catch_5
    move-exception v0

    .line 1566
    move-object v13, v8

    .line 1567
    goto :goto_23

    .line 1568
    :catch_6
    move-exception v0

    .line 1569
    move-object v12, v8

    .line 1570
    move-object v13, v12

    .line 1571
    move-object v14, v13

    .line 1572
    :goto_28
    :try_start_9
    new-instance v4, Ljava/io/FileInputStream;

    .line 1573
    .line 1574
    invoke-direct {v4, v7}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_8
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 1575
    .line 1576
    .line 1577
    :try_start_a
    iget-object v5, v1, Lq/h;->a:Ljava/lang/String;

    .line 1578
    .line 1579
    if-nez v5, :cond_2d

    .line 1580
    .line 1581
    iget-object v5, v1, Lq/h;->b:Ljava/io/FileDescriptor;

    .line 1582
    .line 1583
    sget v8, Landroid/system/OsConstants;->SEEK_SET:I

    .line 1584
    .line 1585
    invoke-static {v5, v9, v10, v8}, Lq/i;->c(Ljava/io/FileDescriptor;JI)J

    .line 1586
    .line 1587
    .line 1588
    new-instance v5, Ljava/io/FileOutputStream;

    .line 1589
    .line 1590
    iget-object v1, v1, Lq/h;->b:Ljava/io/FileDescriptor;

    .line 1591
    .line 1592
    invoke-direct {v5, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 1593
    .line 1594
    .line 1595
    :goto_29
    move-object v12, v5

    .line 1596
    goto :goto_2b

    .line 1597
    :catchall_4
    move-exception v0

    .line 1598
    move-object v8, v4

    .line 1599
    :goto_2a
    const/4 v2, 0x0

    .line 1600
    goto :goto_2d

    .line 1601
    :catch_7
    move-exception v0

    .line 1602
    move-object v8, v4

    .line 1603
    goto :goto_2c

    .line 1604
    :cond_2d
    new-instance v5, Ljava/io/FileOutputStream;

    .line 1605
    .line 1606
    iget-object v1, v1, Lq/h;->a:Ljava/lang/String;

    .line 1607
    .line 1608
    invoke-direct {v5, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;)V

    .line 1609
    .line 1610
    .line 1611
    goto :goto_29

    .line 1612
    :goto_2b
    invoke-static {v4, v12}, LE0/a;->h(Ljava/io/InputStream;Ljava/io/OutputStream;)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_7
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 1613
    .line 1614
    .line 1615
    :try_start_b
    invoke-static {v4}, LE0/a;->f(Ljava/io/Closeable;)V

    .line 1616
    .line 1617
    .line 1618
    invoke-static {v12}, LE0/a;->f(Ljava/io/Closeable;)V

    .line 1619
    .line 1620
    .line 1621
    new-instance v1, Ljava/io/IOException;

    .line 1622
    .line 1623
    const-string v2, "Failed to save new file"

    .line 1624
    .line 1625
    invoke-direct {v1, v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1626
    .line 1627
    .line 1628
    throw v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 1629
    :catchall_5
    move-exception v0

    .line 1630
    goto :goto_2a

    .line 1631
    :catch_8
    move-exception v0

    .line 1632
    :goto_2c
    :try_start_c
    new-instance v1, Ljava/io/IOException;

    .line 1633
    .line 1634
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1635
    .line 1636
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1637
    .line 1638
    .line 1639
    invoke-virtual {v7}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1640
    .line 1641
    .line 1642
    move-result-object v2

    .line 1643
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1644
    .line 1645
    .line 1646
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1647
    .line 1648
    .line 1649
    move-result-object v2

    .line 1650
    invoke-direct {v1, v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1651
    .line 1652
    .line 1653
    throw v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 1654
    :catchall_6
    move-exception v0

    .line 1655
    const/4 v2, 0x1

    .line 1656
    :goto_2d
    :try_start_d
    invoke-static {v8}, LE0/a;->f(Ljava/io/Closeable;)V

    .line 1657
    .line 1658
    .line 1659
    invoke-static {v12}, LE0/a;->f(Ljava/io/Closeable;)V

    .line 1660
    .line 1661
    .line 1662
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 1663
    :catchall_7
    move-exception v0

    .line 1664
    move-object v8, v13

    .line 1665
    :goto_2e
    invoke-static {v8}, LE0/a;->f(Ljava/io/Closeable;)V

    .line 1666
    .line 1667
    .line 1668
    invoke-static {v14}, LE0/a;->f(Ljava/io/Closeable;)V

    .line 1669
    .line 1670
    .line 1671
    if-nez v2, :cond_2e

    .line 1672
    .line 1673
    invoke-virtual {v7}, Ljava/io/File;->delete()Z

    .line 1674
    .line 1675
    .line 1676
    :cond_2e
    throw v0

    .line 1677
    :catchall_8
    move-exception v0

    .line 1678
    :goto_2f
    move-object v8, v11

    .line 1679
    goto :goto_32

    .line 1680
    :catch_9
    move-exception v0

    .line 1681
    :goto_30
    move-object v8, v11

    .line 1682
    goto :goto_31

    .line 1683
    :catchall_9
    move-exception v0

    .line 1684
    move-object v12, v8

    .line 1685
    goto :goto_2f

    .line 1686
    :catch_a
    move-exception v0

    .line 1687
    move-object v12, v8

    .line 1688
    goto :goto_30

    .line 1689
    :goto_31
    :try_start_e
    new-instance v1, Ljava/io/IOException;

    .line 1690
    .line 1691
    const-string v2, "Failed to copy original file to temp file"

    .line 1692
    .line 1693
    invoke-direct {v1, v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1694
    .line 1695
    .line 1696
    throw v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_a

    .line 1697
    :catchall_a
    move-exception v0

    .line 1698
    :goto_32
    invoke-static {v8}, LE0/a;->f(Ljava/io/Closeable;)V

    .line 1699
    .line 1700
    .line 1701
    invoke-static {v12}, LE0/a;->f(Ljava/io/Closeable;)V

    .line 1702
    .line 1703
    .line 1704
    throw v0

    .line 1705
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_7
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public static f(Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;LE/h;)LA/a;
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static/range {p0 .. p0}, LH/a;->n(Landroid/content/Context;)[Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    array-length v3, v2

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    :goto_0
    const/4 v6, 0x0

    .line 12
    if-ge v5, v3, :cond_5

    .line 13
    .line 14
    aget-object v7, v2, v5

    .line 15
    .line 16
    const/4 v8, 0x0

    .line 17
    :goto_1
    add-int/lit8 v9, v8, 0x1

    .line 18
    .line 19
    const/4 v10, 0x5

    .line 20
    if-ge v8, v10, :cond_0

    .line 21
    .line 22
    :try_start_0
    new-instance v8, Ljava/util/zip/ZipFile;

    .line 23
    .line 24
    new-instance v11, Ljava/io/File;

    .line 25
    .line 26
    invoke-direct {v11, v7}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {v8, v11, v1}, Ljava/util/zip/ZipFile;-><init>(Ljava/io/File;I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    move-object v6, v8

    .line 33
    goto :goto_2

    .line 34
    :catch_0
    nop

    .line 35
    move v8, v9

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    :goto_2
    if-nez v6, :cond_1

    .line 38
    .line 39
    move-object/from16 v12, p2

    .line 40
    .line 41
    goto :goto_5

    .line 42
    :cond_1
    const/4 v8, 0x0

    .line 43
    :goto_3
    add-int/lit8 v9, v8, 0x1

    .line 44
    .line 45
    if-ge v8, v10, :cond_4

    .line 46
    .line 47
    array-length v8, v0

    .line 48
    const/4 v11, 0x0

    .line 49
    :goto_4
    if-ge v11, v8, :cond_3

    .line 50
    .line 51
    aget-object v12, v0, v11

    .line 52
    .line 53
    new-instance v13, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    const-string v14, "lib"

    .line 56
    .line 57
    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    sget-char v14, Ljava/io/File;->separatorChar:C

    .line 61
    .line 62
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    move-object/from16 v12, p2

    .line 72
    .line 73
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v13

    .line 80
    const/4 v14, 0x2

    .line 81
    new-array v14, v14, [Ljava/lang/Object;

    .line 82
    .line 83
    aput-object v13, v14, v4

    .line 84
    .line 85
    aput-object v7, v14, v1

    .line 86
    .line 87
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    const-string v15, "Looking for %s in APK %s..."

    .line 91
    .line 92
    invoke-static {v15, v14}, LE/h;->h(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v6, v13}, Ljava/util/zip/ZipFile;->getEntry(Ljava/lang/String;)Ljava/util/zip/ZipEntry;

    .line 96
    .line 97
    .line 98
    move-result-object v13

    .line 99
    if-eqz v13, :cond_2

    .line 100
    .line 101
    new-instance v0, LA/a;

    .line 102
    .line 103
    invoke-direct {v0, v1, v4}, LA/a;-><init>(IZ)V

    .line 104
    .line 105
    .line 106
    iput-object v6, v0, LA/a;->c:Ljava/lang/Object;

    .line 107
    .line 108
    iput-object v13, v0, LA/a;->d:Ljava/lang/Object;

    .line 109
    .line 110
    return-object v0

    .line 111
    :cond_2
    add-int/2addr v11, v1

    .line 112
    goto :goto_4

    .line 113
    :cond_3
    move-object/from16 v12, p2

    .line 114
    .line 115
    move v8, v9

    .line 116
    goto :goto_3

    .line 117
    :cond_4
    move-object/from16 v12, p2

    .line 118
    .line 119
    :try_start_1
    invoke-virtual {v6}, Ljava/util/zip/ZipFile;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 120
    .line 121
    .line 122
    :catch_1
    :goto_5
    add-int/2addr v5, v1

    .line 123
    goto :goto_0

    .line 124
    :cond_5
    return-object v6
.end method

.method public static g(LK/f;Landroid/net/Uri;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const-string v2, "content"

    .line 7
    .line 8
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0, p1}, Landroid/content/ContentResolver;->getType(Landroid/net/Uri;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {v1, p0}, Landroid/webkit/MimeTypeMap;->getExtensionFromMimeType(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance p0, Ljava/io/File;

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {p0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {p0}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p0}, Landroid/webkit/MimeTypeMap;->getFileExtensionFromUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    :goto_0
    if-eqz p0, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    const-string v0, "."

    .line 64
    .line 65
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p0}, LH/a;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :catch_0
    :cond_2
    :goto_1
    return-object v0
.end method

.method public static h(LK/f;Landroid/net/Uri;)Ljava/lang/String;
    .locals 13

    .line 1
    const-string v0, "image_picker"

    .line 2
    .line 3
    const-string v1, "Cannot get file name for "

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    invoke-virtual {v3, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 11
    .line 12
    .line 13
    move-result-object v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    :try_start_1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {v4}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    new-instance v5, Ljava/io/File;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    invoke-direct {v5, v6, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v5}, Ljava/io/File;->mkdir()Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {v5}, Ljava/io/File;->deleteOnExit()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    const-string v4, "_display_name"

    .line 42
    .line 43
    filled-new-array {v4}, [Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    const/4 v11, 0x0

    .line 48
    const/4 v12, 0x0

    .line 49
    const/4 v10, 0x0

    .line 50
    move-object v8, p1

    .line 51
    invoke-virtual/range {v7 .. v12}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 52
    .line 53
    .line 54
    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 55
    const/4 v6, 0x0

    .line 56
    if-eqz v4, :cond_1

    .line 57
    .line 58
    :try_start_2
    invoke-interface {v4}, Landroid/database/Cursor;->moveToFirst()Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-eqz v7, :cond_1

    .line 63
    .line 64
    invoke-interface {v4}, Landroid/database/Cursor;->getColumnCount()I

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    const/4 v8, 0x1

    .line 69
    if-ge v7, v8, :cond_0

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_0
    invoke-interface {v4, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    invoke-static {v7}, LH/a;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    :try_start_3
    invoke-interface {v4}, Landroid/database/Cursor;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :catchall_0
    move-exception p0

    .line 85
    :try_start_4
    invoke-interface {v4}, Landroid/database/Cursor;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :catchall_1
    move-exception p1

    .line 90
    :try_start_5
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    :goto_0
    throw p0

    .line 94
    :cond_1
    :goto_1
    if-eqz v4, :cond_2

    .line 95
    .line 96
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 97
    .line 98
    .line 99
    :cond_2
    move-object v7, v2

    .line 100
    :goto_2
    invoke-static {p0, p1}, LH/a;->g(LK/f;Landroid/net/Uri;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    if-nez v7, :cond_4

    .line 105
    .line 106
    const-string v4, "FileUtils"

    .line 107
    .line 108
    new-instance v7, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v7, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-static {v4, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    if-nez p0, :cond_3

    .line 124
    .line 125
    const-string p0, ".jpg"

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :catchall_2
    move-exception p0

    .line 129
    goto :goto_8

    .line 130
    :cond_3
    :goto_3
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    goto :goto_5

    .line 135
    :cond_4
    if-eqz p0, :cond_6

    .line 136
    .line 137
    new-instance p1, Ljava/lang/StringBuilder;

    .line 138
    .line 139
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 140
    .line 141
    .line 142
    const/16 v0, 0x2e

    .line 143
    .line 144
    invoke-virtual {v7, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-gez v0, :cond_5

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_5
    invoke-virtual {v7, v6, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v7

    .line 155
    :goto_4
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    :cond_6
    :goto_5
    new-instance p0, Ljava/io/File;

    .line 166
    .line 167
    invoke-direct {p0, v5, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    invoke-virtual {v5}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-static {p0, p1}, LH/a;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    new-instance p1, Ljava/io/FileOutputStream;

    .line 183
    .line 184
    invoke-direct {p1, p0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 185
    .line 186
    .line 187
    const/16 v0, 0x1000

    .line 188
    .line 189
    :try_start_6
    new-array v0, v0, [B

    .line 190
    .line 191
    :goto_6
    invoke-virtual {v3, v0}, Ljava/io/InputStream;->read([B)I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    const/4 v4, -0x1

    .line 196
    if-eq v1, v4, :cond_7

    .line 197
    .line 198
    invoke-virtual {p1, v0, v6, v1}, Ljava/io/OutputStream;->write([BII)V

    .line 199
    .line 200
    .line 201
    goto :goto_6

    .line 202
    :cond_7
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 209
    :try_start_7
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 210
    .line 211
    .line 212
    :try_start_8
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_8 .. :try_end_8} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_8 .. :try_end_8} :catch_0

    .line 213
    .line 214
    .line 215
    return-object p0

    .line 216
    :catchall_3
    move-exception p0

    .line 217
    :try_start_9
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 218
    .line 219
    .line 220
    goto :goto_7

    .line 221
    :catchall_4
    move-exception p1

    .line 222
    :try_start_a
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 223
    .line 224
    .line 225
    :goto_7
    throw p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 226
    :goto_8
    if-eqz v3, :cond_8

    .line 227
    .line 228
    :try_start_b
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 229
    .line 230
    .line 231
    goto :goto_9

    .line 232
    :catchall_5
    move-exception p1

    .line 233
    :try_start_c
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 234
    .line 235
    .line 236
    :cond_8
    :goto_9
    throw p0
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_c .. :try_end_c} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_c .. :try_end_c} :catch_0

    .line 237
    :catch_0
    return-object v2
.end method

.method public static i(Landroid/content/Context;Ljava/lang/String;)[Ljava/lang/String;
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "lib"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-char v1, Ljava/io/File;->separatorChar:C

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, "([^\\"

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v2, "]*)"

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-instance v0, Ljava/util/HashSet;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-static {p0}, LH/a;->n(Landroid/content/Context;)[Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    array-length v1, p0

    .line 50
    const/4 v2, 0x0

    .line 51
    :goto_0
    if-ge v2, v1, :cond_2

    .line 52
    .line 53
    aget-object v3, p0, v2

    .line 54
    .line 55
    :try_start_0
    new-instance v4, Ljava/util/zip/ZipFile;

    .line 56
    .line 57
    new-instance v5, Ljava/io/File;

    .line 58
    .line 59
    invoke-direct {v5, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const/4 v3, 0x1

    .line 63
    invoke-direct {v4, v5, v3}, Ljava/util/zip/ZipFile;-><init>(Ljava/io/File;I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4}, Ljava/util/zip/ZipFile;->entries()Ljava/util/Enumeration;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    :cond_0
    :goto_1
    invoke-interface {v4}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eqz v5, :cond_1

    .line 75
    .line 76
    invoke-interface {v4}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    check-cast v5, Ljava/util/zip/ZipEntry;

    .line 81
    .line 82
    invoke-virtual {v5}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {p1, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->matches()Z

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    if-eqz v6, :cond_0

    .line 95
    .line 96
    invoke-virtual {v5, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-virtual {v0, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :catch_0
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_2
    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    new-array p0, p0, [Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    check-cast p0, [Ljava/lang/String;

    .line 118
    .line 119
    return-object p0
.end method

.method private final j()V
    .locals 0

    .line 1
    return-void
.end method

.method private final k(ILjava/io/Serializable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public static l(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v2, "Trying to open path outside of the expected directory. File: "

    .line 22
    .line 23
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, " was expected to be within directory: "

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p1, "."

    .line 42
    .line 43
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0
.end method

.method public static m(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const-string v0, ".."

    .line 6
    .line 7
    const-string v1, "/"

    .line 8
    .line 9
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    array-length v1, p0

    .line 18
    add-int/lit8 v1, v1, -0x1

    .line 19
    .line 20
    aget-object p0, p0, v1

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    :goto_0
    const/4 v2, 0x2

    .line 24
    if-ge v1, v2, :cond_1

    .line 25
    .line 26
    aget-object v2, v0, v1

    .line 27
    .line 28
    const-string v3, "_"

    .line 29
    .line 30
    invoke-virtual {p0, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return-object p0
.end method

.method public static n(Landroid/content/Context;)[Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object v0, p0, Landroid/content/pm/ApplicationInfo;->splitSourceDirs:[Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    array-length v1, v0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    array-length v1, v0

    .line 13
    const/4 v2, 0x1

    .line 14
    add-int/2addr v1, v2

    .line 15
    new-array v1, v1, [Ljava/lang/String;

    .line 16
    .line 17
    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    aput-object p0, v1, v3

    .line 21
    .line 22
    array-length p0, v0

    .line 23
    invoke-static {v0, v3, v1, v2, p0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 24
    .line 25
    .line 26
    return-object v1

    .line 27
    :cond_0
    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 28
    .line 29
    filled-new-array {p0}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method


# virtual methods
.method public a(ILjava/io/Serializable;)V
    .locals 3

    .line 1
    iget v0, p0, LH/a;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    packed-switch p1, :pswitch_data_1

    .line 7
    .line 8
    .line 9
    :pswitch_0
    const-string v0, ""

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :pswitch_1
    const-string v0, "RESULT_DELETE_SKIP_FILE_SUCCESS"

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_2
    const-string v0, "RESULT_INSTALL_SKIP_FILE_SUCCESS"

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :pswitch_3
    const-string v0, "RESULT_PARSE_EXCEPTION"

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :pswitch_4
    const-string v0, "RESULT_IO_EXCEPTION"

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :pswitch_5
    const-string v0, "RESULT_BASELINE_PROFILE_NOT_FOUND"

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :pswitch_6
    const-string v0, "RESULT_DESIRED_FORMAT_UNSUPPORTED"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :pswitch_7
    const-string v0, "RESULT_NOT_WRITABLE"

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :pswitch_8
    const-string v0, "RESULT_UNSUPPORTED_ART_VERSION"

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :pswitch_9
    const-string v0, "RESULT_ALREADY_INSTALLED"

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :pswitch_a
    const-string v0, "RESULT_INSTALL_SUCCESS"

    .line 40
    .line 41
    :goto_0
    const/4 v1, 0x6

    .line 42
    const-string v2, "ProfileInstaller"

    .line 43
    .line 44
    if-eq p1, v1, :cond_0

    .line 45
    .line 46
    const/4 v1, 0x7

    .line 47
    if-eq p1, v1, :cond_0

    .line 48
    .line 49
    const/16 v1, 0x8

    .line 50
    .line 51
    if-eq p1, v1, :cond_0

    .line 52
    .line 53
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    check-cast p2, Ljava/lang/Throwable;

    .line 58
    .line 59
    invoke-static {v2, v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 60
    .line 61
    .line 62
    :goto_1
    :pswitch_b
    return-void

    .line 63
    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_b
    .end packed-switch

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public c()V
    .locals 2

    .line 1
    iget v0, p0, LH/a;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "ProfileInstaller"

    .line 7
    .line 8
    const-string v1, "DIAGNOSTIC_PROFILE_IS_COMPRESSED"

    .line 9
    .line 10
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    :pswitch_0
    return-void

    .line 14
    nop

    .line 15
    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_0
    .end packed-switch
.end method

.method public d(LA/a;LT/k;)V
    .locals 0

    .line 1
    iget p1, p0, LH/a;->b:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-virtual {p2, p1}, LT/k;->c(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :pswitch_0
    const/4 p1, 0x0

    .line 12
    invoke-virtual {p2, p1}, LT/k;->c(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_0
    .end packed-switch
.end method
