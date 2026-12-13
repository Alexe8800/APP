.class public LZ/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ/b;
.implements LR/a;


# instance fields
.field public b:LQ/a;

.field public c:LL/d;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(LL/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ/i;->d(LL/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final b()V
    .locals 7

    .line 1
    iget-object v0, p0, LZ/i;->c:LL/d;

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    iget-object v1, v0, LL/d;->e:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LL/d;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v3, v0, LL/d;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v3, LZ/g;

    .line 15
    .line 16
    iget-object v1, v1, LL/d;->d:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Ljava/util/HashSet;

    .line 19
    .line 20
    invoke-virtual {v1, v3}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, LL/d;->e:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, LL/d;

    .line 26
    .line 27
    iget-object v3, v0, LL/d;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v3, LZ/g;

    .line 30
    .line 31
    iget-object v1, v1, LL/d;->c:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v1, Ljava/util/HashSet;

    .line 34
    .line 35
    invoke-virtual {v1, v3}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    iput-object v2, v0, LL/d;->e:Ljava/lang/Object;

    .line 39
    .line 40
    :cond_0
    iget-object v1, v0, LL/d;->g:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v1, Landroidx/lifecycle/h;

    .line 43
    .line 44
    if-eqz v1, :cond_5

    .line 45
    .line 46
    iget-object v3, v0, LL/d;->d:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v3, LZ/h;

    .line 49
    .line 50
    check-cast v1, Landroidx/lifecycle/n;

    .line 51
    .line 52
    const-string v4, "observer"

    .line 53
    .line 54
    invoke-static {v3, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v4, "removeObserver"

    .line 58
    .line 59
    invoke-virtual {v1, v4}, Landroidx/lifecycle/n;->c(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object v1, v1, Landroidx/lifecycle/n;->b:Lf/a;

    .line 63
    .line 64
    iget-object v4, v1, Lf/a;->f:Ljava/util/HashMap;

    .line 65
    .line 66
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    check-cast v4, Lf/c;

    .line 71
    .line 72
    if-nez v4, :cond_1

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_1
    iget v5, v1, Lf/a;->e:I

    .line 76
    .line 77
    add-int/lit8 v5, v5, -0x1

    .line 78
    .line 79
    iput v5, v1, Lf/a;->e:I

    .line 80
    .line 81
    iget-object v5, v1, Lf/a;->d:Ljava/util/WeakHashMap;

    .line 82
    .line 83
    invoke-virtual {v5}, Ljava/util/WeakHashMap;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-nez v6, :cond_2

    .line 88
    .line 89
    invoke-virtual {v5}, Ljava/util/WeakHashMap;->keySet()Ljava/util/Set;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    if-eqz v6, :cond_2

    .line 102
    .line 103
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    check-cast v6, Lf/e;

    .line 108
    .line 109
    invoke-virtual {v6, v4}, Lf/e;->a(Lf/c;)V

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_2
    iget-object v5, v4, Lf/c;->e:Lf/c;

    .line 114
    .line 115
    if-eqz v5, :cond_3

    .line 116
    .line 117
    iget-object v6, v4, Lf/c;->d:Lf/c;

    .line 118
    .line 119
    iput-object v6, v5, Lf/c;->d:Lf/c;

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_3
    iget-object v6, v4, Lf/c;->d:Lf/c;

    .line 123
    .line 124
    iput-object v6, v1, Lf/a;->b:Lf/c;

    .line 125
    .line 126
    :goto_1
    iget-object v6, v4, Lf/c;->d:Lf/c;

    .line 127
    .line 128
    if-eqz v6, :cond_4

    .line 129
    .line 130
    iput-object v5, v6, Lf/c;->e:Lf/c;

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_4
    iput-object v5, v1, Lf/a;->c:Lf/c;

    .line 134
    .line 135
    :goto_2
    iput-object v2, v4, Lf/c;->d:Lf/c;

    .line 136
    .line 137
    iput-object v2, v4, Lf/c;->e:Lf/c;

    .line 138
    .line 139
    :goto_3
    iget-object v1, v1, Lf/a;->f:Ljava/util/HashMap;

    .line 140
    .line 141
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    iput-object v2, v0, LL/d;->g:Ljava/lang/Object;

    .line 145
    .line 146
    :cond_5
    iget-object v1, v0, LL/d;->f:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v1, LU/f;

    .line 149
    .line 150
    invoke-static {v1, v2}, LC0/z;->g(LU/f;LZ/i;)V

    .line 151
    .line 152
    .line 153
    iget-object v1, v0, LL/d;->b:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v1, Landroid/app/Application;

    .line 156
    .line 157
    if-eqz v1, :cond_6

    .line 158
    .line 159
    iget-object v3, v0, LL/d;->d:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v3, LZ/h;

    .line 162
    .line 163
    invoke-virtual {v1, v3}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 164
    .line 165
    .line 166
    iput-object v2, v0, LL/d;->b:Ljava/lang/Object;

    .line 167
    .line 168
    :cond_6
    iput-object v2, v0, LL/d;->a:LK/f;

    .line 169
    .line 170
    iput-object v2, v0, LL/d;->d:Ljava/lang/Object;

    .line 171
    .line 172
    iput-object v2, v0, LL/d;->c:Ljava/lang/Object;

    .line 173
    .line 174
    iput-object v2, p0, LZ/i;->c:LL/d;

    .line 175
    .line 176
    :cond_7
    return-void
.end method

.method public final c()LZ/k;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LZ/i;->c:LL/d;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    iget-object v3, v1, LL/d;->a:LK/f;

    .line 9
    .line 10
    if-nez v3, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v1, v1, LL/d;->c:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, LZ/g;

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    :goto_0
    move-object v1, v2

    .line 19
    :goto_1
    if-eqz v1, :cond_12

    .line 20
    .line 21
    iget-object v3, v1, LZ/g;->e:LZ/a;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    new-instance v4, Ljava/util/HashMap;

    .line 27
    .line 28
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 29
    .line 30
    .line 31
    iget-object v3, v3, LZ/a;->a:LK/f;

    .line 32
    .line 33
    const-string v5, "flutter_image_picker_shared_preference"

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    invoke-virtual {v3, v5, v6}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    const-string v8, "flutter_image_picker_image_path"

    .line 41
    .line 42
    invoke-interface {v7, v8}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result v9

    .line 46
    const-string v10, "pathList"

    .line 47
    .line 48
    const/4 v11, 0x1

    .line 49
    if-eqz v9, :cond_2

    .line 50
    .line 51
    invoke-interface {v7, v8, v2}, Landroid/content/SharedPreferences;->getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    if-eqz v8, :cond_2

    .line 56
    .line 57
    new-instance v9, Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-direct {v9, v8}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4, v10, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    const/4 v8, 0x1

    .line 66
    goto :goto_2

    .line 67
    :cond_2
    const/4 v8, 0x0

    .line 68
    :goto_2
    const-string v9, "flutter_image_picker_error_code"

    .line 69
    .line 70
    invoke-interface {v7, v9}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    move-result v12

    .line 74
    const-string v13, "error"

    .line 75
    .line 76
    const-string v14, ""

    .line 77
    .line 78
    if-eqz v12, :cond_5

    .line 79
    .line 80
    invoke-interface {v7, v9, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    const-string v9, "flutter_image_picker_error_message"

    .line 85
    .line 86
    invoke-interface {v7, v9}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 87
    .line 88
    .line 89
    move-result v12

    .line 90
    if-eqz v12, :cond_3

    .line 91
    .line 92
    invoke-interface {v7, v9, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v9

    .line 96
    goto :goto_3

    .line 97
    :cond_3
    move-object v9, v2

    .line 98
    :goto_3
    new-instance v12, LZ/j;

    .line 99
    .line 100
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 101
    .line 102
    .line 103
    if-eqz v8, :cond_4

    .line 104
    .line 105
    iput-object v8, v12, LZ/j;->a:Ljava/lang/String;

    .line 106
    .line 107
    iput-object v9, v12, LZ/j;->b:Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {v4, v13, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_4
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 114
    .line 115
    const-string v2, "Nonnull field \"code\" is null."

    .line 116
    .line 117
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw v1

    .line 121
    :cond_5
    move v11, v8

    .line 122
    :goto_4
    const-string v8, "imageQuality"

    .line 123
    .line 124
    const-string v12, "maxHeight"

    .line 125
    .line 126
    const-string v15, "maxWidth"

    .line 127
    .line 128
    const-string v2, "type"

    .line 129
    .line 130
    if-eqz v11, :cond_a

    .line 131
    .line 132
    const-string v11, "flutter_image_picker_type"

    .line 133
    .line 134
    invoke-interface {v7, v11}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 135
    .line 136
    .line 137
    move-result v17

    .line 138
    if-eqz v17, :cond_7

    .line 139
    .line 140
    invoke-interface {v7, v11, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v11

    .line 144
    const-string v14, "video"

    .line 145
    .line 146
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v11

    .line 150
    if-eqz v11, :cond_6

    .line 151
    .line 152
    sget-object v11, LZ/l;->d:LZ/l;

    .line 153
    .line 154
    goto :goto_5

    .line 155
    :cond_6
    sget-object v11, LZ/l;->c:LZ/l;

    .line 156
    .line 157
    :goto_5
    invoke-virtual {v4, v2, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    :cond_7
    const-string v11, "flutter_image_picker_max_width"

    .line 161
    .line 162
    invoke-interface {v7, v11}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 163
    .line 164
    .line 165
    move-result v14

    .line 166
    move-object/from16 v17, v10

    .line 167
    .line 168
    const-wide/16 v9, 0x0

    .line 169
    .line 170
    if-eqz v14, :cond_8

    .line 171
    .line 172
    invoke-interface {v7, v11, v9, v10}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 173
    .line 174
    .line 175
    move-result-wide v18

    .line 176
    invoke-static/range {v18 .. v19}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 177
    .line 178
    .line 179
    move-result-wide v18

    .line 180
    invoke-static/range {v18 .. v19}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 181
    .line 182
    .line 183
    move-result-object v11

    .line 184
    invoke-virtual {v4, v15, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    :cond_8
    const-string v11, "flutter_image_picker_max_height"

    .line 188
    .line 189
    invoke-interface {v7, v11}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 190
    .line 191
    .line 192
    move-result v14

    .line 193
    if-eqz v14, :cond_9

    .line 194
    .line 195
    invoke-interface {v7, v11, v9, v10}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 196
    .line 197
    .line 198
    move-result-wide v9

    .line 199
    invoke-static {v9, v10}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 200
    .line 201
    .line 202
    move-result-wide v9

    .line 203
    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    invoke-virtual {v4, v12, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    :cond_9
    const-string v9, "flutter_image_picker_image_quality"

    .line 211
    .line 212
    const/16 v10, 0x64

    .line 213
    .line 214
    invoke-interface {v7, v9, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 215
    .line 216
    .line 217
    move-result v7

    .line 218
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    invoke-virtual {v4, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    goto :goto_6

    .line 226
    :cond_a
    move-object/from16 v17, v10

    .line 227
    .line 228
    const/16 v10, 0x64

    .line 229
    .line 230
    :goto_6
    invoke-virtual {v4}, Ljava/util/HashMap;->isEmpty()Z

    .line 231
    .line 232
    .line 233
    move-result v7

    .line 234
    if-eqz v7, :cond_b

    .line 235
    .line 236
    const/4 v2, 0x0

    .line 237
    goto/16 :goto_b

    .line 238
    .line 239
    :cond_b
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    check-cast v2, LZ/l;

    .line 244
    .line 245
    if-eqz v2, :cond_c

    .line 246
    .line 247
    goto :goto_7

    .line 248
    :cond_c
    const/4 v2, 0x0

    .line 249
    :goto_7
    invoke-virtual {v4, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    check-cast v7, LZ/j;

    .line 254
    .line 255
    move-object/from16 v9, v17

    .line 256
    .line 257
    invoke-virtual {v4, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v9

    .line 261
    check-cast v9, Ljava/util/ArrayList;

    .line 262
    .line 263
    if-eqz v9, :cond_f

    .line 264
    .line 265
    new-instance v11, Ljava/util/ArrayList;

    .line 266
    .line 267
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 271
    .line 272
    .line 273
    move-result-object v9

    .line 274
    :goto_8
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 275
    .line 276
    .line 277
    move-result v13

    .line 278
    if-eqz v13, :cond_e

    .line 279
    .line 280
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v13

    .line 284
    check-cast v13, Ljava/lang/String;

    .line 285
    .line 286
    invoke-virtual {v4, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v14

    .line 290
    check-cast v14, Ljava/lang/Double;

    .line 291
    .line 292
    invoke-virtual {v4, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v16

    .line 296
    move-object/from16 v10, v16

    .line 297
    .line 298
    check-cast v10, Ljava/lang/Double;

    .line 299
    .line 300
    invoke-virtual {v4, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v16

    .line 304
    check-cast v16, Ljava/lang/Integer;

    .line 305
    .line 306
    if-nez v16, :cond_d

    .line 307
    .line 308
    const/16 v6, 0x64

    .line 309
    .line 310
    goto :goto_9

    .line 311
    :cond_d
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 312
    .line 313
    .line 314
    move-result v16

    .line 315
    move/from16 v6, v16

    .line 316
    .line 317
    :goto_9
    iget-object v0, v1, LZ/g;->d:LZ/a;

    .line 318
    .line 319
    invoke-virtual {v0, v13, v14, v10, v6}, LZ/a;->c(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;I)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-object/from16 v0, p0

    .line 327
    .line 328
    const/4 v6, 0x0

    .line 329
    const/16 v10, 0x64

    .line 330
    .line 331
    goto :goto_8

    .line 332
    :cond_e
    const/4 v0, 0x0

    .line 333
    goto :goto_a

    .line 334
    :cond_f
    const/4 v0, 0x0

    .line 335
    const/4 v11, 0x0

    .line 336
    :goto_a
    invoke-virtual {v3, v5, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 349
    .line 350
    .line 351
    new-instance v0, LZ/k;

    .line 352
    .line 353
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 354
    .line 355
    .line 356
    if-eqz v2, :cond_11

    .line 357
    .line 358
    iput-object v2, v0, LZ/k;->a:LZ/l;

    .line 359
    .line 360
    iput-object v7, v0, LZ/k;->b:LZ/j;

    .line 361
    .line 362
    if-eqz v11, :cond_10

    .line 363
    .line 364
    iput-object v11, v0, LZ/k;->c:Ljava/util/List;

    .line 365
    .line 366
    move-object v2, v0

    .line 367
    :goto_b
    return-object v2

    .line 368
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 369
    .line 370
    const-string v1, "Nonnull field \"paths\" is null."

    .line 371
    .line 372
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    throw v0

    .line 376
    :cond_11
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 377
    .line 378
    const-string v1, "Nonnull field \"type\" is null."

    .line 379
    .line 380
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    throw v0

    .line 384
    :cond_12
    new-instance v0, LZ/m;

    .line 385
    .line 386
    const-string v1, "no_activity"

    .line 387
    .line 388
    const-string v2, "image_picker plugin requires a foreground activity."

    .line 389
    .line 390
    invoke-direct {v0, v1, v2}, LZ/m;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    throw v0
.end method

.method public final d(LL/d;)V
    .locals 6

    .line 1
    iget-object v0, p0, LZ/i;->b:LQ/a;

    .line 2
    .line 3
    iget-object v1, v0, LQ/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, LU/f;

    .line 6
    .line 7
    iget-object v0, v0, LQ/a;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Landroid/content/Context;

    .line 10
    .line 11
    check-cast v0, Landroid/app/Application;

    .line 12
    .line 13
    iget-object v2, p1, LL/d;->a:LK/f;

    .line 14
    .line 15
    new-instance v3, LL/d;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, v3, LL/d;->b:Ljava/lang/Object;

    .line 21
    .line 22
    iput-object v2, v3, LL/d;->a:LK/f;

    .line 23
    .line 24
    iput-object p1, v3, LL/d;->e:Ljava/lang/Object;

    .line 25
    .line 26
    iput-object v1, v3, LL/d;->f:Ljava/lang/Object;

    .line 27
    .line 28
    new-instance v0, LZ/a;

    .line 29
    .line 30
    invoke-direct {v0, v2}, LZ/a;-><init>(LK/f;)V

    .line 31
    .line 32
    .line 33
    new-instance v4, LH/a;

    .line 34
    .line 35
    const/16 v5, 0x9

    .line 36
    .line 37
    invoke-direct {v4, v5}, LH/a;-><init>(I)V

    .line 38
    .line 39
    .line 40
    new-instance v5, LZ/a;

    .line 41
    .line 42
    invoke-direct {v5, v2, v4}, LZ/a;-><init>(LK/f;LH/a;)V

    .line 43
    .line 44
    .line 45
    new-instance v4, LZ/g;

    .line 46
    .line 47
    invoke-direct {v4, v2, v5, v0}, LZ/g;-><init>(LK/f;LZ/a;LZ/a;)V

    .line 48
    .line 49
    .line 50
    iput-object v4, v3, LL/d;->c:Ljava/lang/Object;

    .line 51
    .line 52
    invoke-static {v1, p0}, LC0/z;->g(LU/f;LZ/i;)V

    .line 53
    .line 54
    .line 55
    new-instance v0, LZ/h;

    .line 56
    .line 57
    invoke-direct {v0, p0, v2}, LZ/h;-><init>(LZ/i;LK/f;)V

    .line 58
    .line 59
    .line 60
    iput-object v0, v3, LL/d;->d:Ljava/lang/Object;

    .line 61
    .line 62
    iget-object v0, v3, LL/d;->c:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, LZ/g;

    .line 65
    .line 66
    iget-object v1, p1, LL/d;->d:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v1, Ljava/util/HashSet;

    .line 69
    .line 70
    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    iget-object v0, v3, LL/d;->c:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v0, LZ/g;

    .line 76
    .line 77
    iget-object v1, p1, LL/d;->c:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v1, Ljava/util/HashSet;

    .line 80
    .line 81
    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    iget-object p1, p1, LL/d;->b:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast p1, Lio/flutter/embedding/engine/plugins/lifecycle/HiddenLifecycleReference;

    .line 87
    .line 88
    invoke-virtual {p1}, Lio/flutter/embedding/engine/plugins/lifecycle/HiddenLifecycleReference;->getLifecycle()Landroidx/lifecycle/h;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iput-object p1, v3, LL/d;->g:Ljava/lang/Object;

    .line 93
    .line 94
    iget-object v0, v3, LL/d;->d:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v0, LZ/h;

    .line 97
    .line 98
    invoke-virtual {p1, v0}, Landroidx/lifecycle/h;->a(Landroidx/lifecycle/DefaultLifecycleObserver;)V

    .line 99
    .line 100
    .line 101
    iput-object v3, p0, LZ/i;->c:LL/d;

    .line 102
    .line 103
    return-void
.end method

.method public final e(LQ/a;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, LZ/i;->b:LQ/a;

    .line 3
    .line 4
    return-void
.end method

.method public final f()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LZ/i;->b()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final g(LQ/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ/i;->b:LQ/a;

    .line 2
    .line 3
    return-void
.end method
