.class public Lb0/b0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ/b;
.implements LR/a;


# instance fields
.field public b:LQ/a;

.field public c:Lb0/K;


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
    .locals 1

    .line 1
    iget-object v0, p0, Lb0/b0;->c:Lb0/K;

    .line 2
    .line 3
    iget-object p1, p1, LL/d;->a:LK/f;

    .line 4
    .line 5
    iput-object p1, v0, Lb0/K;->d:Landroid/content/Context;

    .line 6
    .line 7
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lb0/b0;->c:Lb0/K;

    .line 2
    .line 3
    iget-object v1, p0, Lb0/b0;->b:LQ/a;

    .line 4
    .line 5
    iget-object v1, v1, LQ/a;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroid/content/Context;

    .line 8
    .line 9
    iput-object v1, v0, Lb0/K;->d:Landroid/content/Context;

    .line 10
    .line 11
    return-void
.end method

.method public final d(LL/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lb0/b0;->c:Lb0/K;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p1, LL/d;->a:LK/f;

    .line 6
    .line 7
    iput-object p1, v0, Lb0/K;->d:Landroid/content/Context;

    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final e(LQ/a;)V
    .locals 5

    .line 1
    const/4 p1, 0x1

    .line 2
    iget-object v0, p0, Lb0/b0;->c:Lb0/K;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v1, Lb0/g;->b:Le0/e;

    .line 7
    .line 8
    iget-object v0, v0, Lb0/K;->a:LU/f;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v0, v1}, LE0/a;->t(LU/f;Lb0/d;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, La/a;->t(LU/f;Lb0/m;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, La/a;->w(LU/f;Lb0/m;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0, v1}, LE0/a;->w(LU/f;Lb0/m;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lb0/b;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v3, LQ/a;

    .line 29
    .line 30
    const-string v4, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor"

    .line 31
    .line 32
    invoke-direct {v3, v0, v4, v2, v1}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3, v1}, LQ/a;->e(LU/b;)V

    .line 36
    .line 37
    .line 38
    new-instance v2, Lb0/b;

    .line 39
    .line 40
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v3, LQ/a;

    .line 44
    .line 45
    const-string v4, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor"

    .line 46
    .line 47
    invoke-direct {v3, v0, v4, v2, v1}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v1}, LQ/a;->e(LU/b;)V

    .line 51
    .line 52
    .line 53
    new-instance v3, LQ/a;

    .line 54
    .line 55
    const-string v4, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading"

    .line 56
    .line 57
    invoke-direct {v3, v0, v4, v2, v1}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v1}, LQ/a;->e(LU/b;)V

    .line 61
    .line 62
    .line 63
    new-instance v2, Lb0/b;

    .line 64
    .line 65
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 66
    .line 67
    .line 68
    new-instance v3, LQ/a;

    .line 69
    .line 70
    const-string v4, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor"

    .line 71
    .line 72
    invoke-direct {v3, v0, v4, v2, v1}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3, v1}, LQ/a;->e(LU/b;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v0, v1}, La/a;->v(LU/f;Lb0/m;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v0, v1}, LE0/a;->u(LU/f;Lb0/m;)V

    .line 82
    .line 83
    .line 84
    new-instance v2, Lb0/b;

    .line 85
    .line 86
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 87
    .line 88
    .line 89
    new-instance v3, LQ/a;

    .line 90
    .line 91
    const-string v4, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance"

    .line 92
    .line 93
    invoke-direct {v3, v0, v4, v2, v1}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3, v1}, LQ/a;->e(LU/b;)V

    .line 97
    .line 98
    .line 99
    new-instance v3, LQ/a;

    .line 100
    .line 101
    const-string v4, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData"

    .line 102
    .line 103
    invoke-direct {v3, v0, v4, v2, v1}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3, v1}, LQ/a;->e(LU/b;)V

    .line 107
    .line 108
    .line 109
    new-instance v2, Lb0/b;

    .line 110
    .line 111
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 112
    .line 113
    .line 114
    new-instance v3, LQ/a;

    .line 115
    .line 116
    const-string v4, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant"

    .line 117
    .line 118
    invoke-direct {v3, v0, v4, v2, v1}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v3, v1}, LQ/a;->e(LU/b;)V

    .line 122
    .line 123
    .line 124
    new-instance v3, LQ/a;

    .line 125
    .line 126
    const-string v4, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny"

    .line 127
    .line 128
    invoke-direct {v3, v0, v4, v2, v1}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v3, v1}, LQ/a;->e(LU/b;)V

    .line 132
    .line 133
    .line 134
    new-instance v2, Lb0/b;

    .line 135
    .line 136
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 137
    .line 138
    .line 139
    new-instance v3, LQ/a;

    .line 140
    .line 141
    const-string v4, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden"

    .line 142
    .line 143
    invoke-direct {v3, v0, v4, v2, v1}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v3, v1}, LQ/a;->e(LU/b;)V

    .line 147
    .line 148
    .line 149
    invoke-static {v0, v1}, LE0/a;->v(LU/f;Lb0/m;)V

    .line 150
    .line 151
    .line 152
    new-instance v2, Lb0/b;

    .line 153
    .line 154
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 155
    .line 156
    .line 157
    new-instance v3, LQ/a;

    .line 158
    .line 159
    const-string v4, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke"

    .line 160
    .line 161
    invoke-direct {v3, v0, v4, v2, v1}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v3, v1}, LQ/a;->e(LU/b;)V

    .line 165
    .line 166
    .line 167
    invoke-static {v0, v1}, La/a;->u(LU/f;Lb0/m;)V

    .line 168
    .line 169
    .line 170
    iget-object v0, p0, Lb0/b0;->c:Lb0/K;

    .line 171
    .line 172
    iget-object v0, v0, Lb0/K;->b:Lb0/d;

    .line 173
    .line 174
    iget-object v2, v0, Lb0/d;->g:Landroid/os/Handler;

    .line 175
    .line 176
    new-instance v3, Lb0/c;

    .line 177
    .line 178
    invoke-direct {v3, v0, p1}, Lb0/c;-><init>(Lb0/d;I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 182
    .line 183
    .line 184
    iput-boolean p1, v0, Lb0/d;->i:Z

    .line 185
    .line 186
    iput-object v1, p0, Lb0/b0;->c:Lb0/K;

    .line 187
    .line 188
    :cond_0
    return-void
.end method

.method public final f()V
    .locals 2

    .line 1
    iget-object v0, p0, Lb0/b0;->c:Lb0/K;

    .line 2
    .line 3
    iget-object v1, p0, Lb0/b0;->b:LQ/a;

    .line 4
    .line 5
    iget-object v1, v1, LQ/a;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroid/content/Context;

    .line 8
    .line 9
    iput-object v1, v0, Lb0/K;->d:Landroid/content/Context;

    .line 10
    .line 11
    return-void
.end method

.method public final g(LQ/a;)V
    .locals 14

    .line 1
    const/4 v0, 0x3

    .line 2
    const/16 v1, 0xc

    .line 3
    .line 4
    const/16 v2, 0x8

    .line 5
    .line 6
    const/4 v3, 0x6

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x5

    .line 9
    const/4 v6, 0x4

    .line 10
    const/4 v7, 0x0

    .line 11
    iput-object p1, p0, Lb0/b0;->b:LQ/a;

    .line 12
    .line 13
    new-instance v8, Lb0/K;

    .line 14
    .line 15
    iget-object v9, p1, LQ/a;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v9, LU/f;

    .line 18
    .line 19
    new-instance v10, Lb0/s;

    .line 20
    .line 21
    iget-object v11, p1, LQ/a;->a:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v11, Landroid/content/Context;

    .line 24
    .line 25
    invoke-virtual {v11}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 26
    .line 27
    .line 28
    move-result-object v12

    .line 29
    iget-object v13, p1, LQ/a;->d:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v13, LC0/x;

    .line 32
    .line 33
    invoke-direct {v10, v12, v13}, Lb0/s;-><init>(Landroid/content/res/AssetManager;LC0/x;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {v8, v9, v11, v10}, Lb0/K;-><init>(LU/f;Landroid/content/Context;Lb0/s;)V

    .line 37
    .line 38
    .line 39
    iput-object v8, p0, Lb0/b0;->c:Lb0/K;

    .line 40
    .line 41
    new-instance v9, Lb0/u;

    .line 42
    .line 43
    iget-object v8, v8, Lb0/K;->b:Lb0/d;

    .line 44
    .line 45
    invoke-direct {v9, v8}, Lb0/u;-><init>(Lb0/d;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p1, LQ/a;->c:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, Lio/flutter/plugin/platform/m;

    .line 51
    .line 52
    iget-object p1, p1, Lio/flutter/plugin/platform/m;->a:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p1, Ljava/util/HashMap;

    .line 55
    .line 56
    const-string v8, "plugins.flutter.io/webview"

    .line 57
    .line 58
    invoke-virtual {p1, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v10

    .line 62
    if-eqz v10, :cond_0

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    invoke-virtual {p1, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    :goto_0
    iget-object p1, p0, Lb0/b0;->c:Lb0/K;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    sget-object v8, Lb0/g;->b:Le0/e;

    .line 74
    .line 75
    iget-object v8, p1, Lb0/K;->b:Lb0/d;

    .line 76
    .line 77
    iget-object v9, p1, Lb0/K;->a:LU/f;

    .line 78
    .line 79
    invoke-static {v9, v8}, LE0/a;->t(LU/f;Lb0/d;)V

    .line 80
    .line 81
    .line 82
    new-instance v8, Lb0/m;

    .line 83
    .line 84
    invoke-direct {v8, p1, v7}, Lb0/m;-><init>(Lb0/K;I)V

    .line 85
    .line 86
    .line 87
    invoke-static {v9, v8}, La/a;->t(LU/f;Lb0/m;)V

    .line 88
    .line 89
    .line 90
    new-instance v8, Lb0/m;

    .line 91
    .line 92
    const/16 v10, 0xa

    .line 93
    .line 94
    invoke-direct {v8, p1, v10}, Lb0/m;-><init>(Lb0/K;I)V

    .line 95
    .line 96
    .line 97
    invoke-static {v9, v8}, La/a;->w(LU/f;Lb0/m;)V

    .line 98
    .line 99
    .line 100
    new-instance v8, Lb0/m;

    .line 101
    .line 102
    const/4 v10, 0x7

    .line 103
    invoke-direct {v8, p1, v10}, Lb0/m;-><init>(Lb0/K;I)V

    .line 104
    .line 105
    .line 106
    invoke-static {v9, v8}, LE0/a;->w(LU/f;Lb0/m;)V

    .line 107
    .line 108
    .line 109
    new-instance v8, Lb0/m;

    .line 110
    .line 111
    invoke-direct {v8, p1, v6}, Lb0/m;-><init>(Lb0/K;I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1}, Lb0/K;->a()LU/j;

    .line 115
    .line 116
    .line 117
    move-result-object v10

    .line 118
    new-instance v11, LQ/a;

    .line 119
    .line 120
    const-string v12, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor"

    .line 121
    .line 122
    const/4 v13, 0x0

    .line 123
    invoke-direct {v11, v9, v12, v10, v13}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 124
    .line 125
    .line 126
    new-instance v10, LK/w;

    .line 127
    .line 128
    invoke-direct {v10, v5, v8}, LK/w;-><init>(ILjava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v11, v10}, LQ/a;->e(LU/b;)V

    .line 132
    .line 133
    .line 134
    new-instance v8, Lb0/m;

    .line 135
    .line 136
    const/16 v10, 0x9

    .line 137
    .line 138
    invoke-direct {v8, p1, v10}, Lb0/m;-><init>(Lb0/K;I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p1}, Lb0/K;->a()LU/j;

    .line 142
    .line 143
    .line 144
    move-result-object v10

    .line 145
    new-instance v11, LQ/a;

    .line 146
    .line 147
    const-string v12, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor"

    .line 148
    .line 149
    invoke-direct {v11, v9, v12, v10, v13}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 150
    .line 151
    .line 152
    new-instance v12, Lb0/J;

    .line 153
    .line 154
    invoke-direct {v12, v8, v7}, Lb0/J;-><init>(Lb0/m;I)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v11, v12}, LQ/a;->e(LU/b;)V

    .line 158
    .line 159
    .line 160
    new-instance v7, LQ/a;

    .line 161
    .line 162
    const-string v11, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading"

    .line 163
    .line 164
    invoke-direct {v7, v9, v11, v10, v13}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 165
    .line 166
    .line 167
    new-instance v10, Lb0/J;

    .line 168
    .line 169
    invoke-direct {v10, v8, v4}, Lb0/J;-><init>(Lb0/m;I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v7, v10}, LQ/a;->e(LU/b;)V

    .line 173
    .line 174
    .line 175
    new-instance v7, Lb0/m;

    .line 176
    .line 177
    invoke-direct {v7, p1, v4}, Lb0/m;-><init>(Lb0/K;I)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1}, Lb0/K;->a()LU/j;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    new-instance v8, LQ/a;

    .line 185
    .line 186
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor"

    .line 187
    .line 188
    invoke-direct {v8, v9, v10, v4, v13}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 189
    .line 190
    .line 191
    new-instance v4, LK/w;

    .line 192
    .line 193
    invoke-direct {v4, v6, v7}, LK/w;-><init>(ILjava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v8, v4}, LQ/a;->e(LU/b;)V

    .line 197
    .line 198
    .line 199
    new-instance v4, Lb0/m;

    .line 200
    .line 201
    invoke-direct {v4, p1, v3}, Lb0/m;-><init>(Lb0/K;I)V

    .line 202
    .line 203
    .line 204
    invoke-static {v9, v4}, La/a;->v(LU/f;Lb0/m;)V

    .line 205
    .line 206
    .line 207
    new-instance v4, Lb0/m;

    .line 208
    .line 209
    const/4 v6, 0x2

    .line 210
    invoke-direct {v4, p1, v6}, Lb0/m;-><init>(Lb0/K;I)V

    .line 211
    .line 212
    .line 213
    invoke-static {v9, v4}, LE0/a;->u(LU/f;Lb0/m;)V

    .line 214
    .line 215
    .line 216
    new-instance v4, Lb0/m;

    .line 217
    .line 218
    invoke-direct {v4, p1, v2}, Lb0/m;-><init>(Lb0/K;I)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p1}, Lb0/K;->a()LU/j;

    .line 222
    .line 223
    .line 224
    move-result-object v6

    .line 225
    new-instance v7, LQ/a;

    .line 226
    .line 227
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance"

    .line 228
    .line 229
    invoke-direct {v7, v9, v8, v6, v13}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 230
    .line 231
    .line 232
    new-instance v8, LK/w;

    .line 233
    .line 234
    invoke-direct {v8, v3, v4}, LK/w;-><init>(ILjava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v7, v8}, LQ/a;->e(LU/b;)V

    .line 238
    .line 239
    .line 240
    new-instance v3, LQ/a;

    .line 241
    .line 242
    const-string v7, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData"

    .line 243
    .line 244
    invoke-direct {v3, v9, v7, v6, v13}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 245
    .line 246
    .line 247
    new-instance v6, Lb0/x;

    .line 248
    .line 249
    const/16 v7, 0x1d

    .line 250
    .line 251
    invoke-direct {v6, v7, v4}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v3, v6}, LQ/a;->e(LU/b;)V

    .line 255
    .line 256
    .line 257
    new-instance v3, LH/a;

    .line 258
    .line 259
    const/16 v4, 0xf

    .line 260
    .line 261
    invoke-direct {v3, v4}, LH/a;-><init>(I)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {p1}, Lb0/K;->a()LU/j;

    .line 265
    .line 266
    .line 267
    move-result-object v4

    .line 268
    new-instance v6, LQ/a;

    .line 269
    .line 270
    const-string v7, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant"

    .line 271
    .line 272
    invoke-direct {v6, v9, v7, v4, v13}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 273
    .line 274
    .line 275
    new-instance v7, Lb0/x;

    .line 276
    .line 277
    invoke-direct {v7, v1, v3}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v6, v7}, LQ/a;->e(LU/b;)V

    .line 281
    .line 282
    .line 283
    new-instance v6, LQ/a;

    .line 284
    .line 285
    const-string v7, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny"

    .line 286
    .line 287
    invoke-direct {v6, v9, v7, v4, v13}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 288
    .line 289
    .line 290
    new-instance v4, Lb0/x;

    .line 291
    .line 292
    const/16 v7, 0xd

    .line 293
    .line 294
    invoke-direct {v4, v7, v3}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v6, v4}, LQ/a;->e(LU/b;)V

    .line 298
    .line 299
    .line 300
    new-instance v3, LH/a;

    .line 301
    .line 302
    invoke-direct {v3, v1}, LH/a;-><init>(I)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {p1}, Lb0/K;->a()LU/j;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    new-instance v4, LQ/a;

    .line 310
    .line 311
    const-string v6, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden"

    .line 312
    .line 313
    invoke-direct {v4, v9, v6, v1, v13}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 314
    .line 315
    .line 316
    new-instance v1, Lb0/x;

    .line 317
    .line 318
    invoke-direct {v1, v0, v3}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v4, v1}, LQ/a;->e(LU/b;)V

    .line 322
    .line 323
    .line 324
    new-instance v1, Lb0/m;

    .line 325
    .line 326
    invoke-direct {v1, p1, v5}, Lb0/m;-><init>(Lb0/K;I)V

    .line 327
    .line 328
    .line 329
    invoke-static {v9, v1}, LE0/a;->v(LU/f;Lb0/m;)V

    .line 330
    .line 331
    .line 332
    new-instance v1, LH/a;

    .line 333
    .line 334
    const/16 v3, 0xe

    .line 335
    .line 336
    invoke-direct {v1, v3}, LH/a;-><init>(I)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {p1}, Lb0/K;->a()LU/j;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    new-instance v4, LQ/a;

    .line 344
    .line 345
    const-string v5, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke"

    .line 346
    .line 347
    invoke-direct {v4, v9, v5, v3, v13}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 348
    .line 349
    .line 350
    new-instance v3, Lb0/x;

    .line 351
    .line 352
    invoke-direct {v3, v2, v1}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v4, v3}, LQ/a;->e(LU/b;)V

    .line 356
    .line 357
    .line 358
    new-instance v1, Lb0/m;

    .line 359
    .line 360
    invoke-direct {v1, p1, v0}, Lb0/m;-><init>(Lb0/K;I)V

    .line 361
    .line 362
    .line 363
    invoke-static {v9, v1}, La/a;->u(LU/f;Lb0/m;)V

    .line 364
    .line 365
    .line 366
    return-void
.end method
