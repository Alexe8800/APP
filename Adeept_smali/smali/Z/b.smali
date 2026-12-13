.class public final synthetic LZ/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LZ/b;->b:I

    iput-object p1, p0, LZ/b;->c:Ljava/lang/Object;

    iput p2, p0, LZ/b;->d:I

    iput-object p3, p0, LZ/b;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, LZ/b;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LZ/b;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lr/b;

    .line 9
    .line 10
    iget-object v0, v0, Lr/b;->b:Lr/g;

    .line 11
    .line 12
    iget v1, p0, LZ/b;->d:I

    .line 13
    .line 14
    iget-object v2, p0, LZ/b;->e:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Ljava/io/Serializable;

    .line 17
    .line 18
    invoke-interface {v0, v1, v2}, Lr/g;->a(ILjava/io/Serializable;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, LZ/b;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, LZ/g;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    const/4 v1, -0x1

    .line 30
    iget v2, p0, LZ/b;->d:I

    .line 31
    .line 32
    if-ne v2, v1, :cond_2

    .line 33
    .line 34
    iget-object v1, p0, LZ/b;->e:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Landroid/content/Intent;

    .line 37
    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-virtual {v0, v1, v2}, LZ/g;->f(Landroid/content/Intent;Z)Ljava/util/ArrayList;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    const/4 v4, 0x1

    .line 52
    if-ge v3, v4, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, LZ/f;

    .line 60
    .line 61
    iget-object v1, v1, LZ/f;->a:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, LZ/g;->e(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    :goto_0
    const-string v1, "no_valid_video_uri"

    .line 68
    .line 69
    const-string v2, "Cannot find the selected video."

    .line 70
    .line 71
    invoke-virtual {v0, v1, v2}, LZ/g;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    const/4 v1, 0x0

    .line 76
    invoke-virtual {v0, v1}, LZ/g;->e(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :goto_1
    return-void

    .line 80
    :pswitch_1
    iget-object v0, p0, LZ/b;->c:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v0, LZ/g;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    const/4 v1, -0x1

    .line 88
    iget v2, p0, LZ/b;->d:I

    .line 89
    .line 90
    if-ne v2, v1, :cond_4

    .line 91
    .line 92
    iget-object v1, p0, LZ/b;->e:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v1, Landroid/content/Intent;

    .line 95
    .line 96
    if-eqz v1, :cond_4

    .line 97
    .line 98
    const/4 v2, 0x1

    .line 99
    invoke-virtual {v0, v1, v2}, LZ/g;->f(Landroid/content/Intent;Z)Ljava/util/ArrayList;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-nez v1, :cond_3

    .line 104
    .line 105
    const-string v1, "no_valid_media_uri"

    .line 106
    .line 107
    const-string v2, "Cannot find the selected media."

    .line 108
    .line 109
    invoke-virtual {v0, v1, v2}, LZ/g;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_3
    invoke-virtual {v0, v1}, LZ/g;->h(Ljava/util/ArrayList;)V

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_4
    const/4 v1, 0x0

    .line 118
    invoke-virtual {v0, v1}, LZ/g;->e(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    :goto_2
    return-void

    .line 122
    :pswitch_2
    iget-object v0, p0, LZ/b;->c:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v0, LZ/g;

    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    const/4 v1, -0x1

    .line 130
    iget v2, p0, LZ/b;->d:I

    .line 131
    .line 132
    if-ne v2, v1, :cond_6

    .line 133
    .line 134
    iget-object v1, p0, LZ/b;->e:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v1, Landroid/content/Intent;

    .line 137
    .line 138
    if-eqz v1, :cond_6

    .line 139
    .line 140
    const/4 v2, 0x0

    .line 141
    invoke-virtual {v0, v1, v2}, LZ/g;->f(Landroid/content/Intent;Z)Ljava/util/ArrayList;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    if-nez v1, :cond_5

    .line 146
    .line 147
    const-string v1, "missing_valid_image_uri"

    .line 148
    .line 149
    const-string v2, "Cannot find at least one of the selected images."

    .line 150
    .line 151
    invoke-virtual {v0, v1, v2}, LZ/g;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_5
    invoke-virtual {v0, v1}, LZ/g;->h(Ljava/util/ArrayList;)V

    .line 156
    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_6
    const/4 v1, 0x0

    .line 160
    invoke-virtual {v0, v1}, LZ/g;->e(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    :goto_3
    return-void

    .line 164
    :pswitch_3
    iget-object v0, p0, LZ/b;->c:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v0, LZ/g;

    .line 167
    .line 168
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    const/4 v1, -0x1

    .line 172
    iget v2, p0, LZ/b;->d:I

    .line 173
    .line 174
    if-ne v2, v1, :cond_8

    .line 175
    .line 176
    iget-object v1, p0, LZ/b;->e:Ljava/lang/Object;

    .line 177
    .line 178
    check-cast v1, Landroid/content/Intent;

    .line 179
    .line 180
    if-eqz v1, :cond_8

    .line 181
    .line 182
    const/4 v2, 0x0

    .line 183
    invoke-virtual {v0, v1, v2}, LZ/g;->f(Landroid/content/Intent;Z)Ljava/util/ArrayList;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    if-nez v1, :cond_7

    .line 188
    .line 189
    const-string v1, "no_valid_image_uri"

    .line 190
    .line 191
    const-string v2, "Cannot find the selected image."

    .line 192
    .line 193
    invoke-virtual {v0, v1, v2}, LZ/g;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    goto :goto_4

    .line 197
    :cond_7
    invoke-virtual {v0, v1}, LZ/g;->h(Ljava/util/ArrayList;)V

    .line 198
    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_8
    const/4 v1, 0x0

    .line 202
    invoke-virtual {v0, v1}, LZ/g;->e(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    :goto_4
    return-void

    .line 206
    nop

    .line 207
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
