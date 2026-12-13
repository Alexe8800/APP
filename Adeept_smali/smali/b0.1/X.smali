.class public final synthetic Lb0/X;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Landroid/webkit/WebViewClient;

.field public final synthetic d:Landroid/webkit/WebView;

.field public final synthetic e:Landroid/webkit/WebResourceRequest;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/webkit/WebViewClient;Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lb0/X;->b:I

    iput-object p1, p0, Lb0/X;->c:Landroid/webkit/WebViewClient;

    iput-object p2, p0, Lb0/X;->d:Landroid/webkit/WebView;

    iput-object p3, p0, Lb0/X;->e:Landroid/webkit/WebResourceRequest;

    iput-object p4, p0, Lb0/X;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    const-string v4, "requestArg"

    .line 7
    .line 8
    iget-object v5, v0, Lb0/X;->e:Landroid/webkit/WebResourceRequest;

    .line 9
    .line 10
    const-string v6, "webViewArg"

    .line 11
    .line 12
    iget-object v7, v0, Lb0/X;->d:Landroid/webkit/WebView;

    .line 13
    .line 14
    const/4 v8, 0x4

    .line 15
    const/4 v9, 0x2

    .line 16
    iget-object v10, v0, Lb0/X;->f:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object v11, v0, Lb0/X;->c:Landroid/webkit/WebViewClient;

    .line 19
    .line 20
    const/4 v12, 0x3

    .line 21
    iget v13, v0, Lb0/X;->b:I

    .line 22
    .line 23
    packed-switch v13, :pswitch_data_0

    .line 24
    .line 25
    .line 26
    new-instance v1, Lb0/p;

    .line 27
    .line 28
    invoke-direct {v1, v12}, Lb0/p;-><init>(I)V

    .line 29
    .line 30
    .line 31
    move-object v15, v11

    .line 32
    check-cast v15, Lb0/a0;

    .line 33
    .line 34
    iget-object v14, v15, Lb0/a0;->a:Lb0/m;

    .line 35
    .line 36
    iget-object v2, v0, Lb0/X;->d:Landroid/webkit/WebView;

    .line 37
    .line 38
    iget-object v3, v0, Lb0/X;->e:Landroid/webkit/WebResourceRequest;

    .line 39
    .line 40
    move-object/from16 v18, v10

    .line 41
    .line 42
    check-cast v18, Landroid/webkit/WebResourceResponse;

    .line 43
    .line 44
    move-object/from16 v16, v2

    .line 45
    .line 46
    move-object/from16 v17, v3

    .line 47
    .line 48
    move-object/from16 v19, v1

    .line 49
    .line 50
    invoke-virtual/range {v14 .. v19}, Lb0/m;->f(Landroid/webkit/WebViewClient;Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;Lo0/l;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_0
    check-cast v10, Landroid/webkit/WebResourceError;

    .line 55
    .line 56
    new-instance v13, Lb0/p;

    .line 57
    .line 58
    invoke-direct {v13, v12}, Lb0/p;-><init>(I)V

    .line 59
    .line 60
    .line 61
    check-cast v11, Lb0/a0;

    .line 62
    .line 63
    iget-object v14, v11, Lb0/a0;->a:Lb0/m;

    .line 64
    .line 65
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    invoke-static {v7, v6}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v5, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const-string v4, "errorArg"

    .line 75
    .line 76
    invoke-static {v10, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v4, v14, Lb0/m;->a:Lb0/K;

    .line 80
    .line 81
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v4}, Lb0/K;->a()LU/j;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    new-instance v14, LQ/a;

    .line 89
    .line 90
    const-string v15, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError"

    .line 91
    .line 92
    iget-object v4, v4, Lb0/K;->a:LU/f;

    .line 93
    .line 94
    invoke-direct {v14, v4, v15, v6, v3}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 95
    .line 96
    .line 97
    new-array v3, v8, [Ljava/lang/Object;

    .line 98
    .line 99
    aput-object v11, v3, v2

    .line 100
    .line 101
    aput-object v7, v3, v1

    .line 102
    .line 103
    aput-object v5, v3, v9

    .line 104
    .line 105
    aput-object v10, v3, v12

    .line 106
    .line 107
    invoke-static {v3}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    new-instance v2, Lb0/G;

    .line 112
    .line 113
    invoke-direct {v2, v8, v13}, Lb0/G;-><init>(ILo0/l;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v14, v1, v2}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :pswitch_1
    new-instance v1, Lb0/p;

    .line 121
    .line 122
    invoke-direct {v1, v9}, Lb0/p;-><init>(I)V

    .line 123
    .line 124
    .line 125
    move-object v2, v11

    .line 126
    check-cast v2, Lb0/Y;

    .line 127
    .line 128
    iget-object v15, v2, Lb0/Y;->b:Lb0/m;

    .line 129
    .line 130
    iget-object v3, v0, Lb0/X;->d:Landroid/webkit/WebView;

    .line 131
    .line 132
    iget-object v4, v0, Lb0/X;->e:Landroid/webkit/WebResourceRequest;

    .line 133
    .line 134
    move-object/from16 v19, v10

    .line 135
    .line 136
    check-cast v19, Landroid/webkit/WebResourceResponse;

    .line 137
    .line 138
    move-object/from16 v16, v2

    .line 139
    .line 140
    move-object/from16 v17, v3

    .line 141
    .line 142
    move-object/from16 v18, v4

    .line 143
    .line 144
    move-object/from16 v20, v1

    .line 145
    .line 146
    invoke-virtual/range {v15 .. v20}, Lb0/m;->f(Landroid/webkit/WebViewClient;Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;Lo0/l;)V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :pswitch_2
    new-instance v13, Lb0/p;

    .line 151
    .line 152
    invoke-direct {v13, v9}, Lb0/p;-><init>(I)V

    .line 153
    .line 154
    .line 155
    check-cast v11, Lb0/Y;

    .line 156
    .line 157
    iget-object v14, v11, Lb0/Y;->b:Lb0/m;

    .line 158
    .line 159
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    invoke-static {v7, v6}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-static {v5, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    check-cast v10, Lw/h;

    .line 169
    .line 170
    iget-object v4, v14, Lb0/m;->a:Lb0/K;

    .line 171
    .line 172
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v4}, Lb0/K;->a()LU/j;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    new-instance v14, LQ/a;

    .line 180
    .line 181
    const-string v15, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestErrorCompat"

    .line 182
    .line 183
    iget-object v4, v4, Lb0/K;->a:LU/f;

    .line 184
    .line 185
    invoke-direct {v14, v4, v15, v6, v3}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 186
    .line 187
    .line 188
    new-array v3, v8, [Ljava/lang/Object;

    .line 189
    .line 190
    aput-object v11, v3, v2

    .line 191
    .line 192
    aput-object v7, v3, v1

    .line 193
    .line 194
    aput-object v5, v3, v9

    .line 195
    .line 196
    aput-object v10, v3, v12

    .line 197
    .line 198
    invoke-static {v3}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    new-instance v2, Lb0/G;

    .line 203
    .line 204
    invoke-direct {v2, v12, v13}, Lb0/G;-><init>(ILo0/l;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v14, v1, v2}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 208
    .line 209
    .line 210
    return-void

    .line 211
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
