.class public final LL/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/flutter/embedding/engine/FlutterJNI;

.field public final b:Lio/flutter/embedding/engine/renderer/l;

.field public final c:LM/b;

.field public final d:LL/e;

.field public final e:LV/a;

.field public final f:LE/h;

.field public final g:LT/d;

.field public final h:LC0/x;

.field public final i:LT/b;

.field public final j:LT/b;

.field public final k:LT/l;

.field public final l:LA/a;

.field public final m:LC0/x;

.field public final n:LT/n;

.field public final o:LC0/x;

.field public final p:LT/c;

.field public final q:LA/a;

.field public final r:Lio/flutter/plugin/platform/n;

.field public final s:Ljava/util/HashSet;

.field public final t:LL/a;


# direct methods
.method public constructor <init>(LK/f;Lio/flutter/embedding/engine/FlutterJNI;Lio/flutter/plugin/platform/n;ZZ)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LL/c;->s:Ljava/util/HashSet;

    .line 10
    .line 11
    new-instance v0, LL/a;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LL/a;-><init>(LL/c;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LL/c;->t:LL/a;

    .line 17
    .line 18
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 28
    .line 29
    .line 30
    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    goto :goto_0

    .line 32
    :catch_0
    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :goto_0
    invoke-static {}, LE/h;->f()LE/h;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-nez p2, :cond_0

    .line 41
    .line 42
    iget-object p2, v1, LE/h;->b:Ljava/lang/Object;

    .line 43
    .line 44
    new-instance p2, Lio/flutter/embedding/engine/FlutterJNI;

    .line 45
    .line 46
    invoke-direct {p2}, Lio/flutter/embedding/engine/FlutterJNI;-><init>()V

    .line 47
    .line 48
    .line 49
    :cond_0
    iput-object p2, p0, LL/c;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 50
    .line 51
    new-instance v2, LM/b;

    .line 52
    .line 53
    invoke-direct {v2, p2, v0}, LM/b;-><init>(Lio/flutter/embedding/engine/FlutterJNI;Landroid/content/res/AssetManager;)V

    .line 54
    .line 55
    .line 56
    iput-object v2, p0, LL/c;->c:LM/b;

    .line 57
    .line 58
    iget-object v0, v2, LM/b;->e:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, LM/j;

    .line 61
    .line 62
    invoke-virtual {p2, v0}, Lio/flutter/embedding/engine/FlutterJNI;->setPlatformMessageHandler(LM/k;)V

    .line 63
    .line 64
    .line 65
    invoke-static {}, LE/h;->f()LE/h;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    new-instance v0, LE/h;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 75
    .line 76
    .line 77
    new-instance v3, LC0/x;

    .line 78
    .line 79
    const/16 v4, 0x8

    .line 80
    .line 81
    invoke-direct {v3, v4, v0}, LC0/x;-><init>(ILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    new-instance v4, LQ/a;

    .line 85
    .line 86
    sget-object v5, LU/o;->a:LU/o;

    .line 87
    .line 88
    const/4 v6, 0x0

    .line 89
    const-string v7, "flutter/accessibility"

    .line 90
    .line 91
    invoke-direct {v4, v2, v7, v5, v6}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 92
    .line 93
    .line 94
    iput-object v4, v0, LE/h;->a:Ljava/lang/Object;

    .line 95
    .line 96
    invoke-virtual {v4, v3}, LQ/a;->e(LU/b;)V

    .line 97
    .line 98
    .line 99
    iput-object p2, v0, LE/h;->b:Ljava/lang/Object;

    .line 100
    .line 101
    iput-object v0, p0, LL/c;->f:LE/h;

    .line 102
    .line 103
    new-instance v0, LH/a;

    .line 104
    .line 105
    invoke-direct {v0, v2}, LH/a;-><init>(LM/b;)V

    .line 106
    .line 107
    .line 108
    new-instance v0, LT/d;

    .line 109
    .line 110
    invoke-direct {v0, v2}, LT/d;-><init>(LM/b;)V

    .line 111
    .line 112
    .line 113
    iput-object v0, p0, LL/c;->g:LT/d;

    .line 114
    .line 115
    new-instance v0, LA/a;

    .line 116
    .line 117
    const/4 v3, 0x5

    .line 118
    invoke-direct {v0, v2, v3}, LA/a;-><init>(LM/b;I)V

    .line 119
    .line 120
    .line 121
    new-instance v3, LC0/x;

    .line 122
    .line 123
    const/16 v4, 0xd

    .line 124
    .line 125
    invoke-direct {v3, v2, v4}, LC0/x;-><init>(LM/b;I)V

    .line 126
    .line 127
    .line 128
    iput-object v3, p0, LL/c;->h:LC0/x;

    .line 129
    .line 130
    new-instance v3, LT/b;

    .line 131
    .line 132
    const/4 v4, 0x1

    .line 133
    invoke-direct {v3, v2, v4}, LT/b;-><init>(LM/b;I)V

    .line 134
    .line 135
    .line 136
    iput-object v3, p0, LL/c;->i:LT/b;

    .line 137
    .line 138
    new-instance v3, LT/b;

    .line 139
    .line 140
    const/4 v4, 0x0

    .line 141
    invoke-direct {v3, v2, v4}, LT/b;-><init>(LM/b;I)V

    .line 142
    .line 143
    .line 144
    iput-object v3, p0, LL/c;->j:LT/b;

    .line 145
    .line 146
    new-instance v3, LA/a;

    .line 147
    .line 148
    const/4 v4, 0x6

    .line 149
    invoke-direct {v3, v2, v4}, LA/a;-><init>(LM/b;I)V

    .line 150
    .line 151
    .line 152
    iput-object v3, p0, LL/c;->l:LA/a;

    .line 153
    .line 154
    new-instance v3, LA/a;

    .line 155
    .line 156
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    invoke-direct {v3, v2, v4}, LA/a;-><init>(LM/b;Landroid/content/pm/PackageManager;)V

    .line 161
    .line 162
    .line 163
    new-instance v4, LT/l;

    .line 164
    .line 165
    invoke-direct {v4, v2, p5}, LT/l;-><init>(LM/b;Z)V

    .line 166
    .line 167
    .line 168
    iput-object v4, p0, LL/c;->k:LT/l;

    .line 169
    .line 170
    new-instance p5, LC0/x;

    .line 171
    .line 172
    const/16 v4, 0x13

    .line 173
    .line 174
    invoke-direct {p5, v2, v4}, LC0/x;-><init>(LM/b;I)V

    .line 175
    .line 176
    .line 177
    iput-object p5, p0, LL/c;->m:LC0/x;

    .line 178
    .line 179
    new-instance p5, LT/n;

    .line 180
    .line 181
    invoke-direct {p5, v2}, LT/n;-><init>(LM/b;)V

    .line 182
    .line 183
    .line 184
    iput-object p5, p0, LL/c;->n:LT/n;

    .line 185
    .line 186
    new-instance p5, LC0/x;

    .line 187
    .line 188
    const/16 v4, 0x15

    .line 189
    .line 190
    invoke-direct {p5, v2, v4}, LC0/x;-><init>(LM/b;I)V

    .line 191
    .line 192
    .line 193
    iput-object p5, p0, LL/c;->o:LC0/x;

    .line 194
    .line 195
    new-instance p5, LT/c;

    .line 196
    .line 197
    invoke-direct {p5, v2}, LT/c;-><init>(LM/b;)V

    .line 198
    .line 199
    .line 200
    iput-object p5, p0, LL/c;->p:LT/c;

    .line 201
    .line 202
    new-instance p5, LA/a;

    .line 203
    .line 204
    const/16 v4, 0xa

    .line 205
    .line 206
    invoke-direct {p5, v2, v4}, LA/a;-><init>(LM/b;I)V

    .line 207
    .line 208
    .line 209
    iput-object p5, p0, LL/c;->q:LA/a;

    .line 210
    .line 211
    new-instance p5, LV/a;

    .line 212
    .line 213
    invoke-direct {p5, p1, v0}, LV/a;-><init>(LK/f;LA/a;)V

    .line 214
    .line 215
    .line 216
    iput-object p5, p0, LL/c;->e:LV/a;

    .line 217
    .line 218
    iget-object v0, v1, LE/h;->a:Ljava/lang/Object;

    .line 219
    .line 220
    check-cast v0, LO/e;

    .line 221
    .line 222
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    const/4 v4, 0x0

    .line 227
    if-nez v2, :cond_1

    .line 228
    .line 229
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-virtual {v0, v2}, LO/e;->c(Landroid/content/Context;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0, p1, v4}, LO/e;->a(Landroid/content/Context;[Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    :cond_1
    iget-object v2, p0, LL/c;->t:LL/a;

    .line 240
    .line 241
    invoke-virtual {p2, v2}, Lio/flutter/embedding/engine/FlutterJNI;->addEngineLifecycleListener(LL/b;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p2, p3}, Lio/flutter/embedding/engine/FlutterJNI;->setPlatformViewsController(Lio/flutter/plugin/platform/n;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p2, p5}, Lio/flutter/embedding/engine/FlutterJNI;->setLocalizationPlugin(LV/a;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    invoke-virtual {p2, v4}, Lio/flutter/embedding/engine/FlutterJNI;->setDeferredComponentManager(LN/a;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-nez v1, :cond_3

    .line 261
    .line 262
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->attachToNative()V

    .line 263
    .line 264
    .line 265
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    if-eqz v1, :cond_2

    .line 270
    .line 271
    goto :goto_1

    .line 272
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 273
    .line 274
    const-string p2, "FlutterEngine failed to attach to its native Object reference."

    .line 275
    .line 276
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    throw p1

    .line 280
    :cond_3
    :goto_1
    new-instance v1, Lio/flutter/embedding/engine/renderer/l;

    .line 281
    .line 282
    invoke-direct {v1, p2}, Lio/flutter/embedding/engine/renderer/l;-><init>(Lio/flutter/embedding/engine/FlutterJNI;)V

    .line 283
    .line 284
    .line 285
    iput-object v1, p0, LL/c;->b:Lio/flutter/embedding/engine/renderer/l;

    .line 286
    .line 287
    iput-object p3, p0, LL/c;->r:Lio/flutter/plugin/platform/n;

    .line 288
    .line 289
    new-instance p2, LL/e;

    .line 290
    .line 291
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 292
    .line 293
    .line 294
    move-result-object p3

    .line 295
    invoke-direct {p2, p3, p0, v0}, LL/e;-><init>(Landroid/content/Context;LL/c;LO/e;)V

    .line 296
    .line 297
    .line 298
    iput-object p2, p0, LL/c;->d:LL/e;

    .line 299
    .line 300
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 301
    .line 302
    .line 303
    move-result-object p3

    .line 304
    invoke-virtual {p3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 305
    .line 306
    .line 307
    move-result-object p3

    .line 308
    invoke-virtual {p5, p3}, LV/a;->b(Landroid/content/res/Configuration;)V

    .line 309
    .line 310
    .line 311
    if-eqz p4, :cond_4

    .line 312
    .line 313
    iget-object p3, v0, LO/e;->d:LM/b;

    .line 314
    .line 315
    iget-boolean p3, p3, LM/b;->b:Z

    .line 316
    .line 317
    if-eqz p3, :cond_4

    .line 318
    .line 319
    invoke-static {p0}, La/a;->q(LL/c;)V

    .line 320
    .line 321
    .line 322
    :cond_4
    invoke-static {p1, p0}, La/a;->d(Landroid/content/Context;LL/c;)V

    .line 323
    .line 324
    .line 325
    new-instance p1, LX/a;

    .line 326
    .line 327
    invoke-direct {p1, v3}, LX/a;-><init>(LA/a;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {p2, p1}, LL/e;->a(LQ/b;)V

    .line 331
    .line 332
    .line 333
    return-void
.end method
