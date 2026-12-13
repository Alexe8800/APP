.class public final synthetic LZ/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p3, p0, LZ/c;->b:I

    iput-object p1, p0, LZ/c;->c:Ljava/lang/Object;

    iput p2, p0, LZ/c;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    const-string v0, "flutter_image_picker_pending_image_uri"

    .line 2
    .line 3
    const-string v1, "flutter_image_picker_shared_preference"

    .line 4
    .line 5
    const-string v2, ""

    .line 6
    .line 7
    const/4 v3, -0x1

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    iget-object v6, p0, LZ/c;->c:Ljava/lang/Object;

    .line 11
    .line 12
    iget v7, p0, LZ/c;->d:I

    .line 13
    .line 14
    const/4 v8, 0x0

    .line 15
    iget v9, p0, LZ/c;->b:I

    .line 16
    .line 17
    packed-switch v9, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    and-int/lit8 v0, v7, 0x4

    .line 21
    .line 22
    check-cast v6, Lio/flutter/plugin/platform/e;

    .line 23
    .line 24
    iget-object v1, v6, Lio/flutter/plugin/platform/e;->b:Lio/flutter/plugin/platform/f;

    .line 25
    .line 26
    const-string v2, "SystemChrome.systemUIChange"

    .line 27
    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    iget-object v0, v1, Lio/flutter/plugin/platform/f;->b:LA/a;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    new-array v1, v4, [Ljava/lang/Boolean;

    .line 36
    .line 37
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 38
    .line 39
    aput-object v3, v1, v8

    .line 40
    .line 41
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iget-object v0, v0, LA/a;->c:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, LE/h;

    .line 48
    .line 49
    invoke-virtual {v0, v2, v1, v5}, LE/h;->g(Ljava/lang/String;Ljava/lang/Object;LT/k;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-object v0, v1, Lio/flutter/plugin/platform/f;->b:LA/a;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    new-array v1, v4, [Ljava/lang/Boolean;

    .line 59
    .line 60
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 61
    .line 62
    aput-object v3, v1, v8

    .line 63
    .line 64
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iget-object v0, v0, LA/a;->c:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v0, LE/h;

    .line 71
    .line 72
    invoke-virtual {v0, v2, v1, v5}, LE/h;->g(Ljava/lang/String;Ljava/lang/Object;LT/k;)V

    .line 73
    .line 74
    .line 75
    :goto_0
    return-void

    .line 76
    :pswitch_0
    check-cast v6, LZ/g;

    .line 77
    .line 78
    if-ne v7, v3, :cond_3

    .line 79
    .line 80
    iget-object v3, v6, LZ/g;->k:Landroid/net/Uri;

    .line 81
    .line 82
    if-eqz v3, :cond_1

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_1
    iget-object v3, v6, LZ/g;->e:LZ/a;

    .line 86
    .line 87
    iget-object v3, v3, LZ/a;->a:LK/f;

    .line 88
    .line 89
    invoke-virtual {v3, v1, v8}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-interface {v1, v0, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    :goto_1
    new-instance v0, LZ/d;

    .line 102
    .line 103
    invoke-direct {v0, v6, v4}, LZ/d;-><init>(LZ/g;I)V

    .line 104
    .line 105
    .line 106
    iget-object v1, v6, LZ/g;->g:LZ/a;

    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    if-eqz v3, :cond_2

    .line 112
    .line 113
    invoke-virtual {v3}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    :cond_2
    filled-new-array {v2}, [Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    new-instance v3, LZ/e;

    .line 122
    .line 123
    invoke-direct {v3, v0}, LZ/e;-><init>(LZ/d;)V

    .line 124
    .line 125
    .line 126
    iget-object v0, v1, LZ/a;->a:LK/f;

    .line 127
    .line 128
    invoke-static {v0, v2, v5, v3}, Landroid/media/MediaScannerConnection;->scanFile(Landroid/content/Context;[Ljava/lang/String;[Ljava/lang/String;Landroid/media/MediaScannerConnection$OnScanCompletedListener;)V

    .line 129
    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_3
    invoke-virtual {v6, v5}, LZ/g;->e(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :goto_2
    return-void

    .line 136
    :pswitch_1
    check-cast v6, LZ/g;

    .line 137
    .line 138
    if-ne v7, v3, :cond_6

    .line 139
    .line 140
    iget-object v3, v6, LZ/g;->k:Landroid/net/Uri;

    .line 141
    .line 142
    if-eqz v3, :cond_4

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_4
    iget-object v3, v6, LZ/g;->e:LZ/a;

    .line 146
    .line 147
    iget-object v3, v3, LZ/a;->a:LK/f;

    .line 148
    .line 149
    invoke-virtual {v3, v1, v8}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-interface {v1, v0, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    :goto_3
    new-instance v0, LZ/d;

    .line 162
    .line 163
    invoke-direct {v0, v6, v8}, LZ/d;-><init>(LZ/g;I)V

    .line 164
    .line 165
    .line 166
    iget-object v1, v6, LZ/g;->g:LZ/a;

    .line 167
    .line 168
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    if-eqz v3, :cond_5

    .line 172
    .line 173
    invoke-virtual {v3}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    :cond_5
    filled-new-array {v2}, [Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    new-instance v3, LZ/e;

    .line 182
    .line 183
    invoke-direct {v3, v0}, LZ/e;-><init>(LZ/d;)V

    .line 184
    .line 185
    .line 186
    iget-object v0, v1, LZ/a;->a:LK/f;

    .line 187
    .line 188
    invoke-static {v0, v2, v5, v3}, Landroid/media/MediaScannerConnection;->scanFile(Landroid/content/Context;[Ljava/lang/String;[Ljava/lang/String;Landroid/media/MediaScannerConnection$OnScanCompletedListener;)V

    .line 189
    .line 190
    .line 191
    goto :goto_4

    .line 192
    :cond_6
    invoke-virtual {v6, v5}, LZ/g;->e(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    :goto_4
    return-void

    .line 196
    nop

    .line 197
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
