.class public final Lb0/S;
.super Lb0/O;
.source "SourceFile"


# static fields
.field public static final synthetic h:I


# instance fields
.field public final b:Lb0/m;

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:Z


# direct methods
.method public constructor <init>(Lb0/m;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/webkit/WebChromeClient;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lb0/S;->c:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lb0/S;->d:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lb0/S;->e:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lb0/S;->f:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lb0/S;->g:Z

    .line 14
    .line 15
    iput-object p1, p0, Lb0/S;->b:Lb0/m;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final onConsoleMessage(Landroid/webkit/ConsoleMessage;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Lb0/p;

    .line 3
    .line 4
    invoke-direct {v1, v0}, Lb0/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v2, p0, Lb0/S;->b:Lb0/m;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const-string v3, "messageArg"

    .line 13
    .line 14
    invoke-static {p1, v3}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v2, v2, Lb0/m;->a:Lb0/K;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Lb0/K;->a()LU/j;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    new-instance v4, LQ/a;

    .line 27
    .line 28
    const-string v5, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage"

    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    iget-object v2, v2, Lb0/K;->a:LU/f;

    .line 32
    .line 33
    invoke-direct {v4, v2, v5, v3, v6}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 34
    .line 35
    .line 36
    const/4 v2, 0x2

    .line 37
    new-array v2, v2, [Ljava/lang/Object;

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    aput-object p0, v2, v3

    .line 41
    .line 42
    aput-object p1, v2, v0

    .line 43
    .line 44
    invoke-static {v2}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance v0, Lb0/x;

    .line 49
    .line 50
    const/16 v2, 0x15

    .line 51
    .line 52
    invoke-direct {v0, v2, v1}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, p1, v0}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 56
    .line 57
    .line 58
    iget-boolean p1, p0, Lb0/S;->d:Z

    .line 59
    .line 60
    return p1
.end method

.method public final onGeolocationPermissionsHidePrompt()V
    .locals 6

    .line 1
    new-instance v0, Lb0/p;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lb0/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lb0/S;->b:Lb0/m;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v1, v1, Lb0/m;->a:Lb0/K;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Lb0/K;->a()LU/j;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    new-instance v3, LQ/a;

    .line 22
    .line 23
    const-string v4, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt"

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    iget-object v1, v1, Lb0/K;->a:LU/f;

    .line 27
    .line 28
    invoke-direct {v3, v1, v4, v2, v5}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p0}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Lb0/x;

    .line 36
    .line 37
    const/16 v4, 0x10

    .line 38
    .line 39
    invoke-direct {v2, v4, v0}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v1, v2}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final onGeolocationPermissionsShowPrompt(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Lb0/p;

    .line 3
    .line 4
    invoke-direct {v1, v0}, Lb0/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v2, p0, Lb0/S;->b:Lb0/m;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const-string v3, "originArg"

    .line 13
    .line 14
    invoke-static {p1, v3}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v3, "callbackArg"

    .line 18
    .line 19
    invoke-static {p2, v3}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v2, v2, Lb0/m;->a:Lb0/K;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Lb0/K;->a()LU/j;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    new-instance v4, LQ/a;

    .line 32
    .line 33
    const-string v5, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt"

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    iget-object v2, v2, Lb0/K;->a:LU/f;

    .line 37
    .line 38
    invoke-direct {v4, v2, v5, v3, v6}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 39
    .line 40
    .line 41
    const/4 v2, 0x3

    .line 42
    new-array v2, v2, [Ljava/lang/Object;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    aput-object p0, v2, v3

    .line 46
    .line 47
    aput-object p1, v2, v0

    .line 48
    .line 49
    const/4 p1, 0x2

    .line 50
    aput-object p2, v2, p1

    .line 51
    .line 52
    invoke-static {v2}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    new-instance p2, Lb0/x;

    .line 57
    .line 58
    const/16 v0, 0x16

    .line 59
    .line 60
    invoke-direct {p2, v0, v1}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4, p1, p2}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final onHideCustomView()V
    .locals 6

    .line 1
    new-instance v0, Lb0/p;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lb0/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lb0/S;->b:Lb0/m;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v1, v1, Lb0/m;->a:Lb0/K;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Lb0/K;->a()LU/j;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    new-instance v3, LQ/a;

    .line 22
    .line 23
    const-string v4, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView"

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    iget-object v1, v1, Lb0/K;->a:LU/f;

    .line 27
    .line 28
    invoke-direct {v3, v1, v4, v2, v5}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p0}, LE0/a;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Lb0/x;

    .line 36
    .line 37
    const/16 v4, 0x12

    .line 38
    .line 39
    invoke-direct {v2, v4, v0}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v1, v2}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final onJsAlert(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-boolean v2, p0, Lb0/S;->e:Z

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    new-instance v2, Lb0/P;

    .line 8
    .line 9
    invoke-direct {v2, p0, p4, v1}, Lb0/P;-><init>(Lb0/S;Landroid/webkit/JsResult;I)V

    .line 10
    .line 11
    .line 12
    new-instance p4, Lb0/L;

    .line 13
    .line 14
    invoke-direct {p4, v0, v2}, Lb0/L;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Lb0/S;->b:Lb0/m;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    const-string v3, "webViewArg"

    .line 23
    .line 24
    invoke-static {p1, v3}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v3, "urlArg"

    .line 28
    .line 29
    invoke-static {p2, v3}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v3, "messageArg"

    .line 33
    .line 34
    invoke-static {p3, v3}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v2, v2, Lb0/m;->a:Lb0/K;

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Lb0/K;->a()LU/j;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    new-instance v4, LQ/a;

    .line 47
    .line 48
    const-string v5, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert"

    .line 49
    .line 50
    const/4 v6, 0x0

    .line 51
    iget-object v2, v2, Lb0/K;->a:LU/f;

    .line 52
    .line 53
    invoke-direct {v4, v2, v5, v3, v6}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 54
    .line 55
    .line 56
    const/4 v2, 0x4

    .line 57
    new-array v2, v2, [Ljava/lang/Object;

    .line 58
    .line 59
    aput-object p0, v2, v0

    .line 60
    .line 61
    aput-object p1, v2, v1

    .line 62
    .line 63
    const/4 p1, 0x2

    .line 64
    aput-object p2, v2, p1

    .line 65
    .line 66
    const/4 p1, 0x3

    .line 67
    aput-object p3, v2, p1

    .line 68
    .line 69
    invoke-static {v2}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    new-instance p2, Lb0/D;

    .line 74
    .line 75
    invoke-direct {p2, p4, v1}, Lb0/D;-><init>(Lb0/L;I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4, p1, p2}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 79
    .line 80
    .line 81
    return v1

    .line 82
    :cond_0
    return v0
.end method

.method public final onJsConfirm(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z
    .locals 8

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-boolean v3, p0, Lb0/S;->f:Z

    .line 5
    .line 6
    if-eqz v3, :cond_0

    .line 7
    .line 8
    new-instance v3, Lb0/P;

    .line 9
    .line 10
    invoke-direct {v3, p0, p4, v2}, Lb0/P;-><init>(Lb0/S;Landroid/webkit/JsResult;I)V

    .line 11
    .line 12
    .line 13
    new-instance p4, Lb0/L;

    .line 14
    .line 15
    invoke-direct {p4, v2, v3}, Lb0/L;-><init>(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v3, p0, Lb0/S;->b:Lb0/m;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    const-string v4, "webViewArg"

    .line 24
    .line 25
    invoke-static {p1, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v4, "urlArg"

    .line 29
    .line 30
    invoke-static {p2, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v4, "messageArg"

    .line 34
    .line 35
    invoke-static {p3, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v3, v3, Lb0/m;->a:Lb0/K;

    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3}, Lb0/K;->a()LU/j;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    new-instance v5, LQ/a;

    .line 48
    .line 49
    const-string v6, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm"

    .line 50
    .line 51
    const/4 v7, 0x0

    .line 52
    iget-object v3, v3, Lb0/K;->a:LU/f;

    .line 53
    .line 54
    invoke-direct {v5, v3, v6, v4, v7}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 55
    .line 56
    .line 57
    const/4 v3, 0x4

    .line 58
    new-array v3, v3, [Ljava/lang/Object;

    .line 59
    .line 60
    aput-object p0, v3, v2

    .line 61
    .line 62
    aput-object p1, v3, v1

    .line 63
    .line 64
    const/4 p1, 0x2

    .line 65
    aput-object p2, v3, p1

    .line 66
    .line 67
    aput-object p3, v3, v0

    .line 68
    .line 69
    invoke-static {v3}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    new-instance p2, Lb0/D;

    .line 74
    .line 75
    invoke-direct {p2, p4, v0}, Lb0/D;-><init>(Lb0/L;I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v5, p1, p2}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 79
    .line 80
    .line 81
    return v1

    .line 82
    :cond_0
    return v2
.end method

.method public final onJsPrompt(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)Z
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-boolean v3, p0, Lb0/S;->g:Z

    .line 5
    .line 6
    if-eqz v3, :cond_0

    .line 7
    .line 8
    new-instance v3, Lb0/P;

    .line 9
    .line 10
    invoke-direct {v3, p0, p5, v1}, Lb0/P;-><init>(Lb0/S;Landroid/webkit/JsResult;I)V

    .line 11
    .line 12
    .line 13
    new-instance p5, Lb0/L;

    .line 14
    .line 15
    invoke-direct {p5, v2, v3}, Lb0/L;-><init>(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v3, p0, Lb0/S;->b:Lb0/m;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    const-string v4, "webViewArg"

    .line 24
    .line 25
    invoke-static {p1, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v4, "urlArg"

    .line 29
    .line 30
    invoke-static {p2, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v4, "messageArg"

    .line 34
    .line 35
    invoke-static {p3, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v4, "defaultValueArg"

    .line 39
    .line 40
    invoke-static {p4, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object v3, v3, Lb0/m;->a:Lb0/K;

    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Lb0/K;->a()LU/j;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    new-instance v5, LQ/a;

    .line 53
    .line 54
    const-string v6, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt"

    .line 55
    .line 56
    const/4 v7, 0x0

    .line 57
    iget-object v3, v3, Lb0/K;->a:LU/f;

    .line 58
    .line 59
    invoke-direct {v5, v3, v6, v4, v7}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 60
    .line 61
    .line 62
    const/4 v3, 0x5

    .line 63
    new-array v3, v3, [Ljava/lang/Object;

    .line 64
    .line 65
    aput-object p0, v3, v2

    .line 66
    .line 67
    aput-object p1, v3, v0

    .line 68
    .line 69
    aput-object p2, v3, v1

    .line 70
    .line 71
    const/4 p1, 0x3

    .line 72
    aput-object p3, v3, p1

    .line 73
    .line 74
    const/4 p1, 0x4

    .line 75
    aput-object p4, v3, p1

    .line 76
    .line 77
    invoke-static {v3}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    new-instance p2, Lb0/D;

    .line 82
    .line 83
    invoke-direct {p2, p5, v2}, Lb0/D;-><init>(Lb0/L;I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v5, p1, p2}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 87
    .line 88
    .line 89
    return v0

    .line 90
    :cond_0
    return v2
.end method

.method public final onPermissionRequest(Landroid/webkit/PermissionRequest;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Lb0/p;

    .line 3
    .line 4
    invoke-direct {v1, v0}, Lb0/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v2, p0, Lb0/S;->b:Lb0/m;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const-string v3, "requestArg"

    .line 13
    .line 14
    invoke-static {p1, v3}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v2, v2, Lb0/m;->a:Lb0/K;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Lb0/K;->a()LU/j;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    new-instance v4, LQ/a;

    .line 27
    .line 28
    const-string v5, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest"

    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    iget-object v2, v2, Lb0/K;->a:LU/f;

    .line 32
    .line 33
    invoke-direct {v4, v2, v5, v3, v6}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 34
    .line 35
    .line 36
    const/4 v2, 0x2

    .line 37
    new-array v2, v2, [Ljava/lang/Object;

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    aput-object p0, v2, v3

    .line 41
    .line 42
    aput-object p1, v2, v0

    .line 43
    .line 44
    invoke-static {v2}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance v0, Lb0/x;

    .line 49
    .line 50
    const/16 v2, 0x13

    .line 51
    .line 52
    invoke-direct {v0, v2, v1}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, p1, v0}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final onProgressChanged(Landroid/webkit/WebView;I)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    int-to-long v1, p2

    .line 3
    new-instance p2, Lb0/p;

    .line 4
    .line 5
    invoke-direct {p2, v0}, Lb0/p;-><init>(I)V

    .line 6
    .line 7
    .line 8
    iget-object v3, p0, Lb0/S;->b:Lb0/m;

    .line 9
    .line 10
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const-string v4, "webViewArg"

    .line 14
    .line 15
    invoke-static {p1, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v3, v3, Lb0/m;->a:Lb0/K;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3}, Lb0/K;->a()LU/j;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    new-instance v5, LQ/a;

    .line 28
    .line 29
    const-string v6, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged"

    .line 30
    .line 31
    const/4 v7, 0x0

    .line 32
    iget-object v3, v3, Lb0/K;->a:LU/f;

    .line 33
    .line 34
    invoke-direct {v5, v3, v6, v4, v7}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const/4 v2, 0x3

    .line 42
    new-array v2, v2, [Ljava/lang/Object;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    aput-object p0, v2, v3

    .line 46
    .line 47
    aput-object p1, v2, v0

    .line 48
    .line 49
    const/4 p1, 0x2

    .line 50
    aput-object v1, v2, p1

    .line 51
    .line 52
    invoke-static {v2}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    new-instance v0, Lb0/x;

    .line 57
    .line 58
    const/16 v1, 0x11

    .line 59
    .line 60
    invoke-direct {v0, v1, p2}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v5, p1, v0}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final onShowCustomView(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Lb0/p;

    .line 3
    .line 4
    invoke-direct {v1, v0}, Lb0/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v2, p0, Lb0/S;->b:Lb0/m;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const-string v3, "viewArg"

    .line 13
    .line 14
    invoke-static {p1, v3}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v3, "callbackArg"

    .line 18
    .line 19
    invoke-static {p2, v3}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v2, v2, Lb0/m;->a:Lb0/K;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Lb0/K;->a()LU/j;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    new-instance v4, LQ/a;

    .line 32
    .line 33
    const-string v5, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView"

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    iget-object v2, v2, Lb0/K;->a:LU/f;

    .line 37
    .line 38
    invoke-direct {v4, v2, v5, v3, v6}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 39
    .line 40
    .line 41
    const/4 v2, 0x3

    .line 42
    new-array v2, v2, [Ljava/lang/Object;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    aput-object p0, v2, v3

    .line 46
    .line 47
    aput-object p1, v2, v0

    .line 48
    .line 49
    const/4 p1, 0x2

    .line 50
    aput-object p2, v2, p1

    .line 51
    .line 52
    invoke-static {v2}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    new-instance p2, Lb0/x;

    .line 57
    .line 58
    const/16 v0, 0x14

    .line 59
    .line 60
    invoke-direct {p2, v0, v1}, Lb0/x;-><init>(ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4, p1, p2}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final onShowFileChooser(Landroid/webkit/WebView;Landroid/webkit/ValueCallback;Landroid/webkit/WebChromeClient$FileChooserParams;)Z
    .locals 8

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-boolean v2, p0, Lb0/S;->c:Z

    .line 4
    .line 5
    new-instance v3, Lb0/Q;

    .line 6
    .line 7
    invoke-direct {v3, p0, v2, p2}, Lb0/Q;-><init>(Lb0/S;ZLandroid/webkit/ValueCallback;)V

    .line 8
    .line 9
    .line 10
    new-instance p2, Lb0/L;

    .line 11
    .line 12
    invoke-direct {p2, v1, v3}, Lb0/L;-><init>(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, Lb0/S;->b:Lb0/m;

    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    const-string v4, "webViewArg"

    .line 21
    .line 22
    invoke-static {p1, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v4, "paramsArg"

    .line 26
    .line 27
    invoke-static {p3, v4}, Lp0/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v3, v3, Lb0/m;->a:Lb0/K;

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3}, Lb0/K;->a()LU/j;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    new-instance v5, LQ/a;

    .line 40
    .line 41
    const-string v6, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser"

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    iget-object v3, v3, Lb0/K;->a:LU/f;

    .line 45
    .line 46
    invoke-direct {v5, v3, v6, v4, v7}, LQ/a;-><init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V

    .line 47
    .line 48
    .line 49
    const/4 v3, 0x3

    .line 50
    new-array v3, v3, [Ljava/lang/Object;

    .line 51
    .line 52
    aput-object p0, v3, v1

    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    aput-object p1, v3, v1

    .line 56
    .line 57
    aput-object p3, v3, v0

    .line 58
    .line 59
    invoke-static {v3}, Lf0/f;->C([Ljava/lang/Object;)Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    new-instance p3, Lb0/D;

    .line 64
    .line 65
    invoke-direct {p3, p2, v0}, Lb0/D;-><init>(Lb0/L;I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5, p1, p3}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 69
    .line 70
    .line 71
    return v2
.end method
