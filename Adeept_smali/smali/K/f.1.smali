.class public abstract LK/f;
.super Landroid/app/Activity;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/l;


# static fields
.field public static final e:I


# instance fields
.field public a:Z

.field public b:LK/i;

.field public final c:Landroidx/lifecycle/n;

.field public final d:Landroid/window/OnBackInvokedCallback;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Landroid/view/View;->generateViewId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sput v0, LK/f;->e:I

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LK/f;->a:Z

    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v1, 0x21

    .line 10
    .line 11
    if-ge v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/16 v1, 0x22

    .line 16
    .line 17
    if-lt v0, v1, :cond_1

    .line 18
    .line 19
    new-instance v0, LK/e;

    .line 20
    .line 21
    invoke-direct {v0, p0}, LK/e;-><init>(LK/f;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    new-instance v0, LK/d;

    .line 26
    .line 27
    invoke-direct {v0, p0}, LK/d;-><init>(LK/f;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iput-object v0, p0, LK/f;->d:Landroid/window/OnBackInvokedCallback;

    .line 31
    .line 32
    new-instance v0, Landroidx/lifecycle/n;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Landroidx/lifecycle/n;-><init>(Landroidx/lifecycle/l;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, LK/f;->c:Landroidx/lifecycle/n;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a()Landroidx/lifecycle/n;
    .locals 1

    .line 1
    iget-object v0, p0, LK/f;->c:Landroidx/lifecycle/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "android.intent.action.RUN"

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroid/content/Intent;->getDataString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    return-object v0
.end method

.method public final c()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "background_mode"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    const-string v1, "opaque"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-string v1, "transparent"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    const/4 v0, 0x2

    .line 42
    :goto_0
    return v0

    .line 43
    :cond_1
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    const-string v2, "No enum constant io.flutter.embedding.android.FlutterActivityLaunchConfigs.BackgroundMode."

    .line 46
    .line 47
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v1

    .line 55
    :cond_2
    new-instance v0, Ljava/lang/NullPointerException;

    .line 56
    .line 57
    const-string v1, "Name is null"

    .line 58
    .line 59
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v0

    .line 63
    :cond_3
    const/4 v0, 0x1

    .line 64
    return v0
.end method

.method public final d()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "cached_engine_id"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "main"

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "dart_entrypoint"

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_0
    :try_start_0
    invoke-virtual {p0}, LK/f;->g()Landroid/os/Bundle;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    const-string v2, "io.flutter.Entrypoint"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v1, 0x0

    .line 38
    :goto_0
    if-eqz v1, :cond_2

    .line 39
    .line 40
    move-object v0, v1

    .line 41
    :catch_0
    :cond_2
    return-object v0
.end method

.method public final f()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "route"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :try_start_0
    invoke-virtual {p0}, LK/f;->g()Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    const-string v2, "io.flutter.InitialRoute"

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    :catch_0
    :cond_1
    return-object v0
.end method

.method public final g()Landroid/os/Bundle;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/app/Activity;->getComponentName()Landroid/content/ComponentName;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/16 v2, 0x80

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getActivityInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ActivityInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v0, v0, Landroid/content/pm/ActivityInfo;->metaData:Landroid/os/Bundle;

    .line 16
    .line 17
    return-object v0
.end method

.method public final h(Z)V
    .locals 2

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, LK/f;->a:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    if-lt p1, v0, :cond_1

    .line 12
    .line 13
    invoke-static {p0}, LK/c;->h(LK/f;)Landroid/window/OnBackInvokedDispatcher;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, LK/f;->d:Landroid/window/OnBackInvokedCallback;

    .line 18
    .line 19
    invoke-static {p1, v0}, LK/c;->o(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, LK/f;->a:Z

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    if-nez p1, :cond_1

    .line 27
    .line 28
    iget-boolean p1, p0, LK/f;->a:Z

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    .line 34
    if-lt p1, v0, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, LK/c;->h(LK/f;)Landroid/window/OnBackInvokedDispatcher;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v0, p0, LK/f;->d:Landroid/window/OnBackInvokedCallback;

    .line 41
    .line 42
    invoke-static {p1, v0}, LK/c;->r(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    iput-boolean p1, p0, LK/f;->a:Z

    .line 47
    .line 48
    :cond_1
    :goto_0
    return-void
.end method

.method public final i()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "destroy_engine_with_activity"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0}, LK/f;->d()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, LK/f;->b:LK/i;

    .line 19
    .line 20
    iget-boolean v2, v2, LK/i;->f:Z

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    :cond_1
    :goto_0
    return v0
.end method

.method public final j()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "enable_state_restoration"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0

    .line 23
    :cond_0
    invoke-virtual {p0}, LK/f;->d()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    return v2

    .line 30
    :cond_1
    const/4 v0, 0x1

    .line 31
    return v0
.end method

.method public final k(Ljava/lang/String;)Z
    .locals 5

    .line 1
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, " "

    .line 5
    .line 6
    const-string v3, "FlutterActivity "

    .line 7
    .line 8
    const-string v4, "FlutterActivity"

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p1, " called after release."

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {v4, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    return v1

    .line 43
    :cond_0
    iget-boolean v0, v0, LK/i;->i:Z

    .line 44
    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p1, " called after detach."

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {v4, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    return v1

    .line 78
    :cond_1
    const/4 p1, 0x1

    .line 79
    return p1
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 4

    .line 1
    const-string v0, "onActivityResult"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_5

    .line 8
    .line 9
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 10
    .line 11
    invoke-virtual {v0}, LK/i;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v1, v0, LK/i;->b:LL/c;

    .line 15
    .line 16
    if-eqz v1, :cond_4

    .line 17
    .line 18
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, LK/i;->b:LL/c;

    .line 22
    .line 23
    iget-object v0, v0, LL/c;->d:LL/e;

    .line 24
    .line 25
    invoke-virtual {v0}, LL/e;->e()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    const-string v1, "FlutterEngineConnectionRegistry#onActivityResult"

    .line 32
    .line 33
    invoke-static {v1}, Lc0/a;->b(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    iget-object v0, v0, LL/e;->f:LL/d;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    new-instance v1, Ljava/util/HashSet;

    .line 42
    .line 43
    iget-object v0, v0, LL/d;->d:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Ljava/util/HashSet;

    .line 46
    .line 47
    invoke-direct {v1, v0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const/4 v1, 0x0

    .line 55
    :cond_0
    const/4 v2, 0x0

    .line 56
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_2

    .line 61
    .line 62
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    check-cast v3, LU/m;

    .line 67
    .line 68
    invoke-interface {v3, p1, p2, p3}, LU/m;->c(IILandroid/content/Intent;)Z

    .line 69
    .line 70
    .line 71
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    if-nez v3, :cond_1

    .line 73
    .line 74
    if-eqz v2, :cond_0

    .line 75
    .line 76
    :cond_1
    const/4 v2, 0x1

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :catchall_0
    move-exception p1

    .line 83
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :catchall_1
    move-exception p2

    .line 88
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    :goto_1
    throw p1

    .line 92
    :cond_3
    const-string p1, "FlutterEngineCxnRegstry"

    .line 93
    .line 94
    const-string p2, "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached."

    .line 95
    .line 96
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_4
    const-string p1, "FlutterActivityAndFragmentDelegate"

    .line 101
    .line 102
    const-string p2, "onActivityResult() invoked before FlutterFragment was attached to an Activity."

    .line 103
    .line 104
    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    :cond_5
    :goto_2
    return-void
.end method

.method public final onBackPressed()V
    .locals 3

    .line 1
    const-string v0, "onBackPressed"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 10
    .line 11
    invoke-virtual {v0}, LK/i;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, LK/i;->b:LL/c;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, v0, LL/c;->i:LT/b;

    .line 19
    .line 20
    iget-object v0, v0, LT/b;->a:LE/h;

    .line 21
    .line 22
    const-string v1, "popRoute"

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v0, v1, v2, v2}, LE/h;->g(Ljava/lang/String;Ljava/lang/Object;LT/k;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const-string v0, "FlutterActivityAndFragmentDelegate"

    .line 30
    .line 31
    const-string v1, "Invoked onBackPressed() before FlutterFragment was attached to an Activity."

    .line 32
    .line 33
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 13

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    :try_start_0
    invoke-virtual {p0}, LK/f;->g()Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object v4

    .line 9
    if-eqz v4, :cond_0

    .line 10
    .line 11
    const-string v5, "io.flutter.embedding.android.NormalTheme"

    .line 12
    .line 13
    const/4 v6, -0x1

    .line 14
    invoke-virtual {v4, v5, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-eq v4, v6, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, v4}, Landroid/content/Context;->setTheme(I)V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    const-string v4, "FlutterActivity"

    .line 25
    .line 26
    const-string v5, "Could not read meta-data for FlutterActivity. Using the launch theme as normal theme."

    .line 27
    .line 28
    invoke-static {v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    :cond_0
    :goto_0
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 32
    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    const-string v4, "enableOnBackInvokedCallbackState"

    .line 37
    .line 38
    invoke-virtual {p1, v4}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    invoke-virtual {p0, v4}, LK/f;->h(Z)V

    .line 43
    .line 44
    .line 45
    :cond_1
    new-instance v4, LK/i;

    .line 46
    .line 47
    invoke-direct {v4, p0}, LK/i;-><init>(LK/f;)V

    .line 48
    .line 49
    .line 50
    iput-object v4, p0, LK/f;->b:LK/i;

    .line 51
    .line 52
    invoke-virtual {v4}, LK/i;->c()V

    .line 53
    .line 54
    .line 55
    iget-object v5, v4, LK/i;->b:LL/c;

    .line 56
    .line 57
    if-nez v5, :cond_1f

    .line 58
    .line 59
    iget-object v5, v4, LK/i;->a:LK/f;

    .line 60
    .line 61
    invoke-virtual {v5}, LK/f;->d()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    if-eqz v5, :cond_4

    .line 66
    .line 67
    sget-object v6, LL/i;->c:LL/i;

    .line 68
    .line 69
    if-nez v6, :cond_2

    .line 70
    .line 71
    new-instance v6, LL/i;

    .line 72
    .line 73
    invoke-direct {v6, v3}, LL/i;-><init>(I)V

    .line 74
    .line 75
    .line 76
    sput-object v6, LL/i;->c:LL/i;

    .line 77
    .line 78
    :cond_2
    sget-object v6, LL/i;->c:LL/i;

    .line 79
    .line 80
    iget-object v6, v6, LL/i;->a:Ljava/util/HashMap;

    .line 81
    .line 82
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    check-cast v6, LL/c;

    .line 87
    .line 88
    iput-object v6, v4, LK/i;->b:LL/c;

    .line 89
    .line 90
    iput-boolean v3, v4, LK/i;->f:Z

    .line 91
    .line 92
    if-eqz v6, :cond_3

    .line 93
    .line 94
    goto/16 :goto_6

    .line 95
    .line 96
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 97
    .line 98
    new-instance v0, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string v1, "The requested cached FlutterEngine did not exist in the FlutterEngineCache: \'"

    .line 101
    .line 102
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v1, "\'"

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p1

    .line 121
    :cond_4
    iget-object v5, v4, LK/i;->a:LK/f;

    .line 122
    .line 123
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    iput-object v1, v4, LK/i;->b:LL/c;

    .line 127
    .line 128
    iget-object v5, v4, LK/i;->a:LK/f;

    .line 129
    .line 130
    invoke-virtual {v5}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    const-string v6, "cached_engine_group_id"

    .line 135
    .line 136
    invoke-virtual {v5, v6}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    if-eqz v5, :cond_8

    .line 141
    .line 142
    sget-object v6, LL/i;->b:LL/i;

    .line 143
    .line 144
    if-nez v6, :cond_6

    .line 145
    .line 146
    const-class v6, LL/i;

    .line 147
    .line 148
    monitor-enter v6

    .line 149
    :try_start_1
    sget-object v7, LL/i;->b:LL/i;

    .line 150
    .line 151
    if-nez v7, :cond_5

    .line 152
    .line 153
    new-instance v7, LL/i;

    .line 154
    .line 155
    invoke-direct {v7, v2}, LL/i;-><init>(I)V

    .line 156
    .line 157
    .line 158
    sput-object v7, LL/i;->b:LL/i;

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :catchall_0
    move-exception p1

    .line 162
    goto :goto_2

    .line 163
    :cond_5
    :goto_1
    monitor-exit v6

    .line 164
    goto :goto_3

    .line 165
    :goto_2
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 166
    throw p1

    .line 167
    :cond_6
    :goto_3
    sget-object v6, LL/i;->b:LL/i;

    .line 168
    .line 169
    iget-object v6, v6, LL/i;->a:Ljava/util/HashMap;

    .line 170
    .line 171
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    check-cast v6, LL/h;

    .line 176
    .line 177
    if-eqz v6, :cond_7

    .line 178
    .line 179
    new-instance v5, LL/g;

    .line 180
    .line 181
    iget-object v7, v4, LK/i;->a:LK/f;

    .line 182
    .line 183
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    invoke-direct {v5, v7}, LL/g;-><init>(LK/f;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v4, v5}, LK/i;->a(LL/g;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v6, v5}, LL/h;->a(LL/g;)LL/c;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    iput-object v5, v4, LK/i;->b:LL/c;

    .line 197
    .line 198
    iput-boolean v2, v4, LK/i;->f:Z

    .line 199
    .line 200
    goto/16 :goto_6

    .line 201
    .line 202
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 203
    .line 204
    new-instance v0, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    const-string v1, "The requested cached FlutterEngineGroup did not exist in the FlutterEngineGroupCache: \'"

    .line 207
    .line 208
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    const-string v1, "\'"

    .line 215
    .line 216
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    throw p1

    .line 227
    :cond_8
    new-instance v5, LL/h;

    .line 228
    .line 229
    iget-object v6, v4, LK/i;->a:LK/f;

    .line 230
    .line 231
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 232
    .line 233
    .line 234
    iget-object v7, v4, LK/i;->a:LK/f;

    .line 235
    .line 236
    invoke-virtual {v7}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 237
    .line 238
    .line 239
    move-result-object v7

    .line 240
    new-instance v8, Ljava/util/ArrayList;

    .line 241
    .line 242
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 243
    .line 244
    .line 245
    const-string v9, "trace-startup"

    .line 246
    .line 247
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 248
    .line 249
    .line 250
    move-result v9

    .line 251
    if-eqz v9, :cond_9

    .line 252
    .line 253
    const-string v9, "--trace-startup"

    .line 254
    .line 255
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    :cond_9
    const-string v9, "start-paused"

    .line 259
    .line 260
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 261
    .line 262
    .line 263
    move-result v9

    .line 264
    if-eqz v9, :cond_a

    .line 265
    .line 266
    const-string v9, "--start-paused"

    .line 267
    .line 268
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    :cond_a
    const-string v9, "vm-service-port"

    .line 272
    .line 273
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 274
    .line 275
    .line 276
    move-result v9

    .line 277
    const-string v10, "--vm-service-port="

    .line 278
    .line 279
    if-lez v9, :cond_b

    .line 280
    .line 281
    new-instance v11, Ljava/lang/StringBuilder;

    .line 282
    .line 283
    invoke-direct {v11, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    invoke-static {v9}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v9

    .line 290
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v9

    .line 297
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    goto :goto_4

    .line 301
    :cond_b
    const-string v9, "observatory-port"

    .line 302
    .line 303
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 304
    .line 305
    .line 306
    move-result v9

    .line 307
    if-lez v9, :cond_c

    .line 308
    .line 309
    new-instance v11, Ljava/lang/StringBuilder;

    .line 310
    .line 311
    invoke-direct {v11, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    invoke-static {v9}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v9

    .line 318
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v9

    .line 325
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    :cond_c
    :goto_4
    const-string v9, "disable-service-auth-codes"

    .line 329
    .line 330
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 331
    .line 332
    .line 333
    move-result v9

    .line 334
    if-eqz v9, :cond_d

    .line 335
    .line 336
    const-string v9, "--disable-service-auth-codes"

    .line 337
    .line 338
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    :cond_d
    const-string v9, "endless-trace-buffer"

    .line 342
    .line 343
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 344
    .line 345
    .line 346
    move-result v9

    .line 347
    if-eqz v9, :cond_e

    .line 348
    .line 349
    const-string v9, "--endless-trace-buffer"

    .line 350
    .line 351
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    :cond_e
    const-string v9, "use-test-fonts"

    .line 355
    .line 356
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 357
    .line 358
    .line 359
    move-result v9

    .line 360
    if-eqz v9, :cond_f

    .line 361
    .line 362
    const-string v9, "--use-test-fonts"

    .line 363
    .line 364
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    :cond_f
    const-string v9, "enable-dart-profiling"

    .line 368
    .line 369
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 370
    .line 371
    .line 372
    move-result v9

    .line 373
    if-eqz v9, :cond_10

    .line 374
    .line 375
    const-string v9, "--enable-dart-profiling"

    .line 376
    .line 377
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    :cond_10
    const-string v9, "enable-software-rendering"

    .line 381
    .line 382
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 383
    .line 384
    .line 385
    move-result v9

    .line 386
    if-eqz v9, :cond_11

    .line 387
    .line 388
    const-string v9, "--enable-software-rendering"

    .line 389
    .line 390
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    :cond_11
    const-string v9, "skia-deterministic-rendering"

    .line 394
    .line 395
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 396
    .line 397
    .line 398
    move-result v9

    .line 399
    if-eqz v9, :cond_12

    .line 400
    .line 401
    const-string v9, "--skia-deterministic-rendering"

    .line 402
    .line 403
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    :cond_12
    const-string v9, "trace-skia"

    .line 407
    .line 408
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 409
    .line 410
    .line 411
    move-result v9

    .line 412
    if-eqz v9, :cond_13

    .line 413
    .line 414
    const-string v9, "--trace-skia"

    .line 415
    .line 416
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    :cond_13
    const-string v9, "trace-skia-allowlist"

    .line 420
    .line 421
    invoke-virtual {v7, v9}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v9

    .line 425
    if-eqz v9, :cond_14

    .line 426
    .line 427
    const-string v10, "--trace-skia-allowlist="

    .line 428
    .line 429
    invoke-virtual {v10, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v9

    .line 433
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    :cond_14
    const-string v9, "trace-systrace"

    .line 437
    .line 438
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 439
    .line 440
    .line 441
    move-result v9

    .line 442
    if-eqz v9, :cond_15

    .line 443
    .line 444
    const-string v9, "--trace-systrace"

    .line 445
    .line 446
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 447
    .line 448
    .line 449
    :cond_15
    const-string v9, "trace-to-file"

    .line 450
    .line 451
    invoke-virtual {v7, v9}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 452
    .line 453
    .line 454
    move-result v10

    .line 455
    if-eqz v10, :cond_16

    .line 456
    .line 457
    new-instance v10, Ljava/lang/StringBuilder;

    .line 458
    .line 459
    const-string v11, "--trace-to-file="

    .line 460
    .line 461
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v7, v9}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v9

    .line 468
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 469
    .line 470
    .line 471
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v9

    .line 475
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    :cond_16
    const-string v9, "enable-impeller"

    .line 479
    .line 480
    invoke-virtual {v7, v9}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 481
    .line 482
    .line 483
    move-result v10

    .line 484
    if-eqz v10, :cond_18

    .line 485
    .line 486
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 487
    .line 488
    .line 489
    move-result v9

    .line 490
    if-eqz v9, :cond_17

    .line 491
    .line 492
    const-string v9, "--enable-impeller=true"

    .line 493
    .line 494
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 495
    .line 496
    .line 497
    goto :goto_5

    .line 498
    :cond_17
    const-string v9, "--enable-impeller=false"

    .line 499
    .line 500
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 501
    .line 502
    .line 503
    :cond_18
    :goto_5
    const-string v9, "enable-vulkan-validation"

    .line 504
    .line 505
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 506
    .line 507
    .line 508
    move-result v9

    .line 509
    if-eqz v9, :cond_19

    .line 510
    .line 511
    const-string v9, "--enable-vulkan-validation"

    .line 512
    .line 513
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 514
    .line 515
    .line 516
    :cond_19
    const-string v9, "dump-skp-on-shader-compilation"

    .line 517
    .line 518
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 519
    .line 520
    .line 521
    move-result v9

    .line 522
    if-eqz v9, :cond_1a

    .line 523
    .line 524
    const-string v9, "--dump-skp-on-shader-compilation"

    .line 525
    .line 526
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    :cond_1a
    const-string v9, "cache-sksl"

    .line 530
    .line 531
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 532
    .line 533
    .line 534
    move-result v9

    .line 535
    if-eqz v9, :cond_1b

    .line 536
    .line 537
    const-string v9, "--cache-sksl"

    .line 538
    .line 539
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 540
    .line 541
    .line 542
    :cond_1b
    const-string v9, "purge-persistent-cache"

    .line 543
    .line 544
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 545
    .line 546
    .line 547
    move-result v9

    .line 548
    if-eqz v9, :cond_1c

    .line 549
    .line 550
    const-string v9, "--purge-persistent-cache"

    .line 551
    .line 552
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 553
    .line 554
    .line 555
    :cond_1c
    const-string v9, "verbose-logging"

    .line 556
    .line 557
    invoke-virtual {v7, v9, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 558
    .line 559
    .line 560
    move-result v9

    .line 561
    if-eqz v9, :cond_1d

    .line 562
    .line 563
    const-string v9, "--verbose-logging"

    .line 564
    .line 565
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 566
    .line 567
    .line 568
    :cond_1d
    const-string v9, "dart-flags"

    .line 569
    .line 570
    invoke-virtual {v7, v9}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 571
    .line 572
    .line 573
    move-result v10

    .line 574
    if-eqz v10, :cond_1e

    .line 575
    .line 576
    new-instance v10, Ljava/lang/StringBuilder;

    .line 577
    .line 578
    const-string v11, "--dart-flags="

    .line 579
    .line 580
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 581
    .line 582
    .line 583
    invoke-virtual {v7, v9}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v7

    .line 587
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 588
    .line 589
    .line 590
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v7

    .line 594
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 595
    .line 596
    .line 597
    :cond_1e
    new-instance v7, Ljava/util/HashSet;

    .line 598
    .line 599
    invoke-direct {v7, v8}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 600
    .line 601
    .line 602
    invoke-virtual {v7}, Ljava/util/HashSet;->size()I

    .line 603
    .line 604
    .line 605
    move-result v8

    .line 606
    new-array v8, v8, [Ljava/lang/String;

    .line 607
    .line 608
    invoke-virtual {v7, v8}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object v7

    .line 612
    check-cast v7, [Ljava/lang/String;

    .line 613
    .line 614
    invoke-direct {v5, v6, v7}, LL/h;-><init>(LK/f;[Ljava/lang/String;)V

    .line 615
    .line 616
    .line 617
    new-instance v6, LL/g;

    .line 618
    .line 619
    iget-object v7, v4, LK/i;->a:LK/f;

    .line 620
    .line 621
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 622
    .line 623
    .line 624
    invoke-direct {v6, v7}, LL/g;-><init>(LK/f;)V

    .line 625
    .line 626
    .line 627
    iput-boolean v2, v6, LL/g;->e:Z

    .line 628
    .line 629
    iget-object v7, v4, LK/i;->a:LK/f;

    .line 630
    .line 631
    invoke-virtual {v7}, LK/f;->j()Z

    .line 632
    .line 633
    .line 634
    move-result v7

    .line 635
    iput-boolean v7, v6, LL/g;->f:Z

    .line 636
    .line 637
    invoke-virtual {v4, v6}, LK/i;->a(LL/g;)V

    .line 638
    .line 639
    .line 640
    invoke-virtual {v5, v6}, LL/h;->a(LL/g;)LL/c;

    .line 641
    .line 642
    .line 643
    move-result-object v5

    .line 644
    iput-object v5, v4, LK/i;->b:LL/c;

    .line 645
    .line 646
    iput-boolean v2, v4, LK/i;->f:Z

    .line 647
    .line 648
    :cond_1f
    :goto_6
    iget-object v5, v4, LK/i;->a:LK/f;

    .line 649
    .line 650
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 651
    .line 652
    .line 653
    iget-object v5, v4, LK/i;->b:LL/c;

    .line 654
    .line 655
    iget-object v5, v5, LL/c;->d:LL/e;

    .line 656
    .line 657
    iget-object v6, v4, LK/i;->a:LK/f;

    .line 658
    .line 659
    iget-object v6, v6, LK/f;->c:Landroidx/lifecycle/n;

    .line 660
    .line 661
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 662
    .line 663
    .line 664
    const-string v7, "FlutterEngineConnectionRegistry#attachToActivity"

    .line 665
    .line 666
    invoke-static {v7}, Lc0/a;->b(Ljava/lang/String;)V

    .line 667
    .line 668
    .line 669
    :try_start_2
    iget-object v7, v5, LL/e;->e:LK/i;

    .line 670
    .line 671
    if-eqz v7, :cond_20

    .line 672
    .line 673
    invoke-virtual {v7}, LK/i;->b()V

    .line 674
    .line 675
    .line 676
    goto :goto_7

    .line 677
    :catchall_1
    move-exception p1

    .line 678
    goto/16 :goto_1a

    .line 679
    .line 680
    :cond_20
    :goto_7
    invoke-virtual {v5}, LL/e;->d()V

    .line 681
    .line 682
    .line 683
    iput-object v4, v5, LL/e;->e:LK/i;

    .line 684
    .line 685
    iget-object v7, v4, LK/i;->a:LK/f;

    .line 686
    .line 687
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 688
    .line 689
    .line 690
    invoke-virtual {v5, v7, v6}, LL/e;->b(LK/f;Landroidx/lifecycle/n;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 691
    .line 692
    .line 693
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 694
    .line 695
    .line 696
    iget-object v5, v4, LK/i;->a:LK/f;

    .line 697
    .line 698
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 699
    .line 700
    .line 701
    iget-object v6, v4, LK/i;->b:LL/c;

    .line 702
    .line 703
    new-instance v7, Lio/flutter/plugin/platform/f;

    .line 704
    .line 705
    iget-object v6, v6, LL/c;->l:LA/a;

    .line 706
    .line 707
    invoke-direct {v7, v5, v6, v5}, Lio/flutter/plugin/platform/f;-><init>(LK/f;LA/a;LK/f;)V

    .line 708
    .line 709
    .line 710
    iput-object v7, v4, LK/i;->d:Lio/flutter/plugin/platform/f;

    .line 711
    .line 712
    iget-object v5, v4, LK/i;->a:LK/f;

    .line 713
    .line 714
    iget-object v6, v4, LK/i;->b:LL/c;

    .line 715
    .line 716
    iget-object v5, v5, LK/f;->b:LK/i;

    .line 717
    .line 718
    iget-boolean v5, v5, LK/i;->f:Z

    .line 719
    .line 720
    if-eqz v5, :cond_21

    .line 721
    .line 722
    goto :goto_8

    .line 723
    :cond_21
    invoke-static {v6}, La/a;->q(LL/c;)V

    .line 724
    .line 725
    .line 726
    :goto_8
    iput-boolean v3, v4, LK/i;->i:Z

    .line 727
    .line 728
    iget-object v4, p0, LK/f;->b:LK/i;

    .line 729
    .line 730
    invoke-virtual {v4}, LK/i;->c()V

    .line 731
    .line 732
    .line 733
    if-eqz p1, :cond_22

    .line 734
    .line 735
    const-string v5, "plugins"

    .line 736
    .line 737
    invoke-virtual {p1, v5}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 738
    .line 739
    .line 740
    const-string v5, "framework"

    .line 741
    .line 742
    invoke-virtual {p1, v5}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 743
    .line 744
    .line 745
    move-result-object p1

    .line 746
    goto :goto_9

    .line 747
    :cond_22
    move-object p1, v1

    .line 748
    :goto_9
    iget-object v5, v4, LK/i;->a:LK/f;

    .line 749
    .line 750
    invoke-virtual {v5}, LK/f;->j()Z

    .line 751
    .line 752
    .line 753
    move-result v5

    .line 754
    if-eqz v5, :cond_25

    .line 755
    .line 756
    iget-object v5, v4, LK/i;->b:LL/c;

    .line 757
    .line 758
    iget-object v5, v5, LL/c;->k:LT/l;

    .line 759
    .line 760
    iput-boolean v3, v5, LT/l;->e:Z

    .line 761
    .line 762
    iget-object v6, v5, LT/l;->d:LT/k;

    .line 763
    .line 764
    if-eqz v6, :cond_23

    .line 765
    .line 766
    invoke-static {p1}, LT/l;->a([B)Ljava/util/HashMap;

    .line 767
    .line 768
    .line 769
    move-result-object v7

    .line 770
    invoke-virtual {v6, v7}, LT/k;->c(Ljava/lang/Object;)V

    .line 771
    .line 772
    .line 773
    iput-object v1, v5, LT/l;->d:LT/k;

    .line 774
    .line 775
    iput-object p1, v5, LT/l;->b:[B

    .line 776
    .line 777
    goto :goto_a

    .line 778
    :cond_23
    iget-boolean v6, v5, LT/l;->f:Z

    .line 779
    .line 780
    if-eqz v6, :cond_24

    .line 781
    .line 782
    invoke-static {p1}, LT/l;->a([B)Ljava/util/HashMap;

    .line 783
    .line 784
    .line 785
    move-result-object v6

    .line 786
    new-instance v7, LT/k;

    .line 787
    .line 788
    invoke-direct {v7, v2, v5, p1}, LT/k;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 789
    .line 790
    .line 791
    iget-object p1, v5, LT/l;->c:LE/h;

    .line 792
    .line 793
    const-string v5, "push"

    .line 794
    .line 795
    invoke-virtual {p1, v5, v6, v7}, LE/h;->g(Ljava/lang/String;Ljava/lang/Object;LT/k;)V

    .line 796
    .line 797
    .line 798
    goto :goto_a

    .line 799
    :cond_24
    iput-object p1, v5, LT/l;->b:[B

    .line 800
    .line 801
    :cond_25
    :goto_a
    iget-object p1, v4, LK/i;->a:LK/f;

    .line 802
    .line 803
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 804
    .line 805
    .line 806
    iget-object p1, v4, LK/i;->b:LL/c;

    .line 807
    .line 808
    iget-object p1, p1, LL/c;->d:LL/e;

    .line 809
    .line 810
    invoke-virtual {p1}, LL/e;->e()Z

    .line 811
    .line 812
    .line 813
    move-result v4

    .line 814
    if-eqz v4, :cond_28

    .line 815
    .line 816
    const-string v4, "FlutterEngineConnectionRegistry#onRestoreInstanceState"

    .line 817
    .line 818
    invoke-static {v4}, Lc0/a;->b(Ljava/lang/String;)V

    .line 819
    .line 820
    .line 821
    :try_start_3
    iget-object p1, p1, LL/e;->f:LL/d;

    .line 822
    .line 823
    iget-object p1, p1, LL/d;->g:Ljava/lang/Object;

    .line 824
    .line 825
    check-cast p1, Ljava/util/HashSet;

    .line 826
    .line 827
    invoke-virtual {p1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 828
    .line 829
    .line 830
    move-result-object p1

    .line 831
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 832
    .line 833
    .line 834
    move-result v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 835
    if-nez v4, :cond_26

    .line 836
    .line 837
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 838
    .line 839
    .line 840
    goto :goto_c

    .line 841
    :cond_26
    :try_start_4
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 842
    .line 843
    .line 844
    move-result-object p1

    .line 845
    if-nez p1, :cond_27

    .line 846
    .line 847
    throw v1

    .line 848
    :cond_27
    new-instance p1, Ljava/lang/ClassCastException;

    .line 849
    .line 850
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 851
    .line 852
    .line 853
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 854
    :catchall_2
    move-exception p1

    .line 855
    :try_start_5
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 856
    .line 857
    .line 858
    goto :goto_b

    .line 859
    :catchall_3
    move-exception v0

    .line 860
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 861
    .line 862
    .line 863
    :goto_b
    throw p1

    .line 864
    :cond_28
    const-string p1, "FlutterEngineCxnRegstry"

    .line 865
    .line 866
    const-string v4, "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached."

    .line 867
    .line 868
    invoke-static {p1, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 869
    .line 870
    .line 871
    :goto_c
    iget-object p1, p0, LK/f;->c:Landroidx/lifecycle/n;

    .line 872
    .line 873
    sget-object v4, Landroidx/lifecycle/f;->ON_CREATE:Landroidx/lifecycle/f;

    .line 874
    .line 875
    invoke-virtual {p1, v4}, Landroidx/lifecycle/n;->d(Landroidx/lifecycle/f;)V

    .line 876
    .line 877
    .line 878
    invoke-virtual {p0}, LK/f;->c()I

    .line 879
    .line 880
    .line 881
    move-result p1

    .line 882
    if-ne p1, v0, :cond_29

    .line 883
    .line 884
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 885
    .line 886
    .line 887
    move-result-object p1

    .line 888
    new-instance v4, Landroid/graphics/drawable/ColorDrawable;

    .line 889
    .line 890
    invoke-direct {v4, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 891
    .line 892
    .line 893
    invoke-virtual {p1, v4}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 894
    .line 895
    .line 896
    :cond_29
    iget-object p1, p0, LK/f;->b:LK/i;

    .line 897
    .line 898
    invoke-virtual {p0}, LK/f;->c()I

    .line 899
    .line 900
    .line 901
    move-result v4

    .line 902
    if-ne v4, v3, :cond_2a

    .line 903
    .line 904
    const/4 v4, 0x1

    .line 905
    goto :goto_d

    .line 906
    :cond_2a
    const/4 v4, 0x2

    .line 907
    :goto_d
    if-ne v4, v3, :cond_2b

    .line 908
    .line 909
    const/4 v4, 0x1

    .line 910
    goto :goto_e

    .line 911
    :cond_2b
    const/4 v4, 0x0

    .line 912
    :goto_e
    invoke-virtual {p1}, LK/i;->c()V

    .line 913
    .line 914
    .line 915
    iget-object v5, p1, LK/i;->a:LK/f;

    .line 916
    .line 917
    invoke-virtual {v5}, LK/f;->c()I

    .line 918
    .line 919
    .line 920
    move-result v5

    .line 921
    if-ne v5, v3, :cond_2d

    .line 922
    .line 923
    new-instance v1, LK/m;

    .line 924
    .line 925
    iget-object v5, p1, LK/i;->a:LK/f;

    .line 926
    .line 927
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 928
    .line 929
    .line 930
    iget-object v6, p1, LK/i;->a:LK/f;

    .line 931
    .line 932
    invoke-virtual {v6}, LK/f;->c()I

    .line 933
    .line 934
    .line 935
    move-result v6

    .line 936
    if-ne v6, v3, :cond_2c

    .line 937
    .line 938
    const/4 v6, 0x0

    .line 939
    goto :goto_f

    .line 940
    :cond_2c
    const/4 v6, 0x1

    .line 941
    :goto_f
    invoke-direct {v1, v5, v6}, LK/m;-><init>(LK/f;Z)V

    .line 942
    .line 943
    .line 944
    iget-object v5, p1, LK/i;->a:LK/f;

    .line 945
    .line 946
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 947
    .line 948
    .line 949
    new-instance v5, LK/t;

    .line 950
    .line 951
    iget-object v6, p1, LK/i;->a:LK/f;

    .line 952
    .line 953
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 954
    .line 955
    .line 956
    invoke-direct {v5, v6, v1}, LK/t;-><init>(LK/f;LK/m;)V

    .line 957
    .line 958
    .line 959
    iput-object v5, p1, LK/i;->c:LK/t;

    .line 960
    .line 961
    goto :goto_11

    .line 962
    :cond_2d
    new-instance v5, LK/o;

    .line 963
    .line 964
    iget-object v6, p1, LK/i;->a:LK/f;

    .line 965
    .line 966
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 967
    .line 968
    .line 969
    invoke-direct {v5, v6, v1}, Landroid/view/TextureView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 970
    .line 971
    .line 972
    iput-boolean v2, v5, LK/o;->a:Z

    .line 973
    .line 974
    iput-boolean v2, v5, LK/o;->b:Z

    .line 975
    .line 976
    new-instance v1, LK/n;

    .line 977
    .line 978
    invoke-direct {v1, v5}, LK/n;-><init>(LK/o;)V

    .line 979
    .line 980
    .line 981
    invoke-virtual {v5, v1}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 982
    .line 983
    .line 984
    iget-object v1, p1, LK/i;->a:LK/f;

    .line 985
    .line 986
    invoke-virtual {v1}, LK/f;->c()I

    .line 987
    .line 988
    .line 989
    move-result v1

    .line 990
    if-ne v1, v3, :cond_2e

    .line 991
    .line 992
    const/4 v1, 0x1

    .line 993
    goto :goto_10

    .line 994
    :cond_2e
    const/4 v1, 0x0

    .line 995
    :goto_10
    invoke-virtual {v5, v1}, Landroid/view/TextureView;->setOpaque(Z)V

    .line 996
    .line 997
    .line 998
    iget-object v1, p1, LK/i;->a:LK/f;

    .line 999
    .line 1000
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1001
    .line 1002
    .line 1003
    new-instance v1, LK/t;

    .line 1004
    .line 1005
    iget-object v6, p1, LK/i;->a:LK/f;

    .line 1006
    .line 1007
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1008
    .line 1009
    .line 1010
    invoke-direct {v1, v6, v5}, LK/t;-><init>(LK/f;LK/o;)V

    .line 1011
    .line 1012
    .line 1013
    iput-object v1, p1, LK/i;->c:LK/t;

    .line 1014
    .line 1015
    :goto_11
    iget-object v1, p1, LK/i;->c:LK/t;

    .line 1016
    .line 1017
    iget-object v5, p1, LK/i;->k:LK/g;

    .line 1018
    .line 1019
    iget-object v1, v1, LK/t;->f:Ljava/util/HashSet;

    .line 1020
    .line 1021
    invoke-virtual {v1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 1022
    .line 1023
    .line 1024
    iget-object v1, p1, LK/i;->a:LK/f;

    .line 1025
    .line 1026
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1027
    .line 1028
    .line 1029
    iget-object v1, p1, LK/i;->c:LK/t;

    .line 1030
    .line 1031
    iget-object v11, p1, LK/i;->b:LL/c;

    .line 1032
    .line 1033
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1034
    .line 1035
    .line 1036
    invoke-static {v11}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1037
    .line 1038
    .line 1039
    invoke-virtual {v1}, LK/t;->c()Z

    .line 1040
    .line 1041
    .line 1042
    move-result v5

    .line 1043
    if-eqz v5, :cond_30

    .line 1044
    .line 1045
    iget-object v5, v1, LK/t;->h:LL/c;

    .line 1046
    .line 1047
    if-ne v11, v5, :cond_2f

    .line 1048
    .line 1049
    goto/16 :goto_18

    .line 1050
    .line 1051
    :cond_2f
    invoke-virtual {v1}, LK/t;->a()V

    .line 1052
    .line 1053
    .line 1054
    :cond_30
    iput-object v11, v1, LK/t;->h:LL/c;

    .line 1055
    .line 1056
    iget-object v5, v11, LL/c;->b:Lio/flutter/embedding/engine/renderer/l;

    .line 1057
    .line 1058
    iget-boolean v6, v5, Lio/flutter/embedding/engine/renderer/l;->d:Z

    .line 1059
    .line 1060
    iput-boolean v6, v1, LK/t;->g:Z

    .line 1061
    .line 1062
    iget-object v6, v1, LK/t;->d:Landroid/view/View;

    .line 1063
    .line 1064
    invoke-interface {v6, v5}, Lio/flutter/embedding/engine/renderer/n;->a(Lio/flutter/embedding/engine/renderer/l;)V

    .line 1065
    .line 1066
    .line 1067
    iget-object v12, v1, LK/t;->v:LK/g;

    .line 1068
    .line 1069
    iget-object v6, v5, Lio/flutter/embedding/engine/renderer/l;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 1070
    .line 1071
    invoke-virtual {v6, v12}, Lio/flutter/embedding/engine/FlutterJNI;->addIsDisplayingFlutterUiListener(Lio/flutter/embedding/engine/renderer/m;)V

    .line 1072
    .line 1073
    .line 1074
    iget-boolean v5, v5, Lio/flutter/embedding/engine/renderer/l;->d:Z

    .line 1075
    .line 1076
    if-eqz v5, :cond_31

    .line 1077
    .line 1078
    invoke-virtual {v12}, LK/g;->a()V

    .line 1079
    .line 1080
    .line 1081
    :cond_31
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1082
    .line 1083
    const/16 v6, 0x18

    .line 1084
    .line 1085
    if-lt v5, v6, :cond_32

    .line 1086
    .line 1087
    new-instance v5, LA/a;

    .line 1088
    .line 1089
    iget-object v6, v1, LK/t;->h:LL/c;

    .line 1090
    .line 1091
    iget-object v6, v6, LL/c;->h:LC0/x;

    .line 1092
    .line 1093
    invoke-direct {v5, v1, v6}, LA/a;-><init>(LW/a;LC0/x;)V

    .line 1094
    .line 1095
    .line 1096
    iput-object v5, v1, LK/t;->j:LA/a;

    .line 1097
    .line 1098
    :cond_32
    new-instance v5, Lio/flutter/plugin/editing/k;

    .line 1099
    .line 1100
    iget-object v6, v1, LK/t;->h:LL/c;

    .line 1101
    .line 1102
    iget-object v7, v6, LL/c;->q:LA/a;

    .line 1103
    .line 1104
    iget-object v8, v6, LL/c;->m:LC0/x;

    .line 1105
    .line 1106
    iget-object v6, v6, LL/c;->r:Lio/flutter/plugin/platform/n;

    .line 1107
    .line 1108
    invoke-direct {v5, v1, v7, v8, v6}, Lio/flutter/plugin/editing/k;-><init>(Landroid/view/View;LA/a;LC0/x;Lio/flutter/plugin/platform/n;)V

    .line 1109
    .line 1110
    .line 1111
    iput-object v5, v1, LK/t;->k:Lio/flutter/plugin/editing/k;

    .line 1112
    .line 1113
    :try_start_6
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v5

    .line 1117
    const-string v6, "textservices"

    .line 1118
    .line 1119
    invoke-virtual {v5, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v5

    .line 1123
    check-cast v5, Landroid/view/textservice/TextServicesManager;

    .line 1124
    .line 1125
    iput-object v5, v1, LK/t;->q:Landroid/view/textservice/TextServicesManager;

    .line 1126
    .line 1127
    new-instance v6, Lio/flutter/plugin/editing/g;

    .line 1128
    .line 1129
    iget-object v7, v1, LK/t;->h:LL/c;

    .line 1130
    .line 1131
    iget-object v7, v7, LL/c;->o:LC0/x;

    .line 1132
    .line 1133
    invoke-direct {v6, v5, v7}, Lio/flutter/plugin/editing/g;-><init>(Landroid/view/textservice/TextServicesManager;LC0/x;)V

    .line 1134
    .line 1135
    .line 1136
    iput-object v6, v1, LK/t;->l:Lio/flutter/plugin/editing/g;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    .line 1137
    .line 1138
    goto :goto_12

    .line 1139
    :catch_1
    const-string v5, "FlutterView"

    .line 1140
    .line 1141
    const-string v6, "TextServicesManager not supported by device, spell check disabled."

    .line 1142
    .line 1143
    invoke-static {v5, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1144
    .line 1145
    .line 1146
    :goto_12
    new-instance v5, LA/a;

    .line 1147
    .line 1148
    iget-object v6, v1, LK/t;->k:Lio/flutter/plugin/editing/k;

    .line 1149
    .line 1150
    iget-object v6, v6, Lio/flutter/plugin/editing/k;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 1151
    .line 1152
    iget-object v7, v1, LK/t;->h:LL/c;

    .line 1153
    .line 1154
    iget-object v7, v7, LL/c;->m:LC0/x;

    .line 1155
    .line 1156
    invoke-direct {v5, v1, v6, v7}, LA/a;-><init>(Landroid/view/View;Landroid/view/inputmethod/InputMethodManager;LC0/x;)V

    .line 1157
    .line 1158
    .line 1159
    iget-object v5, v1, LK/t;->h:LL/c;

    .line 1160
    .line 1161
    iget-object v5, v5, LL/c;->e:LV/a;

    .line 1162
    .line 1163
    iput-object v5, v1, LK/t;->m:LV/a;

    .line 1164
    .line 1165
    new-instance v5, LE/h;

    .line 1166
    .line 1167
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 1168
    .line 1169
    .line 1170
    new-instance v6, Ljava/util/HashSet;

    .line 1171
    .line 1172
    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    .line 1173
    .line 1174
    .line 1175
    iput-object v6, v5, LE/h;->b:Ljava/lang/Object;

    .line 1176
    .line 1177
    iput-object v1, v5, LE/h;->c:Ljava/lang/Object;

    .line 1178
    .line 1179
    new-instance v6, LK/B;

    .line 1180
    .line 1181
    invoke-virtual {v1}, LK/t;->getBinaryMessenger()LU/f;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v7

    .line 1185
    invoke-direct {v6, v7}, LK/B;-><init>(LU/f;)V

    .line 1186
    .line 1187
    .line 1188
    new-instance v7, LA/a;

    .line 1189
    .line 1190
    new-instance v8, LT/c;

    .line 1191
    .line 1192
    invoke-virtual {v1}, LK/t;->getBinaryMessenger()LU/f;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v9

    .line 1196
    invoke-direct {v8, v9}, LT/c;-><init>(LU/f;)V

    .line 1197
    .line 1198
    .line 1199
    invoke-direct {v7, v8}, LA/a;-><init>(LT/c;)V

    .line 1200
    .line 1201
    .line 1202
    new-array v0, v0, [LK/E;

    .line 1203
    .line 1204
    aput-object v6, v0, v2

    .line 1205
    .line 1206
    aput-object v7, v0, v3

    .line 1207
    .line 1208
    iput-object v0, v5, LE/h;->a:Ljava/lang/Object;

    .line 1209
    .line 1210
    new-instance v0, LC0/x;

    .line 1211
    .line 1212
    invoke-virtual {v1}, LK/t;->getBinaryMessenger()LU/f;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v6

    .line 1216
    invoke-direct {v0, v6}, LC0/x;-><init>(LU/f;)V

    .line 1217
    .line 1218
    .line 1219
    iput-object v5, v0, LC0/x;->c:Ljava/lang/Object;

    .line 1220
    .line 1221
    iput-object v5, v1, LK/t;->n:LE/h;

    .line 1222
    .line 1223
    new-instance v0, LK/b;

    .line 1224
    .line 1225
    iget-object v5, v1, LK/t;->h:LL/c;

    .line 1226
    .line 1227
    iget-object v5, v5, LL/c;->b:Lio/flutter/embedding/engine/renderer/l;

    .line 1228
    .line 1229
    invoke-direct {v0, v5, v2}, LK/b;-><init>(Lio/flutter/embedding/engine/renderer/l;Z)V

    .line 1230
    .line 1231
    .line 1232
    iput-object v0, v1, LK/t;->o:LK/b;

    .line 1233
    .line 1234
    new-instance v0, Lio/flutter/view/k;

    .line 1235
    .line 1236
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v5

    .line 1240
    const-string v6, "accessibility"

    .line 1241
    .line 1242
    invoke-virtual {v5, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v5

    .line 1246
    move-object v8, v5

    .line 1247
    check-cast v8, Landroid/view/accessibility/AccessibilityManager;

    .line 1248
    .line 1249
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1250
    .line 1251
    .line 1252
    move-result-object v5

    .line 1253
    invoke-virtual {v5}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1254
    .line 1255
    .line 1256
    move-result-object v9

    .line 1257
    iget-object v5, v1, LK/t;->h:LL/c;

    .line 1258
    .line 1259
    iget-object v10, v5, LL/c;->r:Lio/flutter/plugin/platform/n;

    .line 1260
    .line 1261
    iget-object v7, v11, LL/c;->f:LE/h;

    .line 1262
    .line 1263
    move-object v5, v0

    .line 1264
    move-object v6, v1

    .line 1265
    invoke-direct/range {v5 .. v10}, Lio/flutter/view/k;-><init>(Landroid/view/View;LE/h;Landroid/view/accessibility/AccessibilityManager;Landroid/content/ContentResolver;Lio/flutter/plugin/platform/n;)V

    .line 1266
    .line 1267
    .line 1268
    iput-object v0, v1, LK/t;->p:Lio/flutter/view/k;

    .line 1269
    .line 1270
    iget-object v5, v1, LK/t;->t:LC0/x;

    .line 1271
    .line 1272
    iput-object v5, v0, Lio/flutter/view/k;->s:LC0/x;

    .line 1273
    .line 1274
    iget-object v0, v0, Lio/flutter/view/k;->c:Landroid/view/accessibility/AccessibilityManager;

    .line 1275
    .line 1276
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 1277
    .line 1278
    .line 1279
    move-result v0

    .line 1280
    iget-object v5, v1, LK/t;->p:Lio/flutter/view/k;

    .line 1281
    .line 1282
    iget-object v5, v5, Lio/flutter/view/k;->c:Landroid/view/accessibility/AccessibilityManager;

    .line 1283
    .line 1284
    invoke-virtual {v5}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 1285
    .line 1286
    .line 1287
    move-result v5

    .line 1288
    iget-object v6, v1, LK/t;->h:LL/c;

    .line 1289
    .line 1290
    iget-object v6, v6, LL/c;->b:Lio/flutter/embedding/engine/renderer/l;

    .line 1291
    .line 1292
    iget-object v6, v6, Lio/flutter/embedding/engine/renderer/l;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 1293
    .line 1294
    invoke-virtual {v6}, Lio/flutter/embedding/engine/FlutterJNI;->getIsSoftwareRenderingEnabled()Z

    .line 1295
    .line 1296
    .line 1297
    move-result v6

    .line 1298
    if-nez v6, :cond_34

    .line 1299
    .line 1300
    if-nez v0, :cond_33

    .line 1301
    .line 1302
    if-nez v5, :cond_33

    .line 1303
    .line 1304
    const/4 v0, 0x1

    .line 1305
    goto :goto_13

    .line 1306
    :cond_33
    const/4 v0, 0x0

    .line 1307
    :goto_13
    invoke-virtual {v1, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 1308
    .line 1309
    .line 1310
    goto :goto_14

    .line 1311
    :cond_34
    invoke-virtual {v1, v2}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 1312
    .line 1313
    .line 1314
    :goto_14
    iget-object v0, v1, LK/t;->h:LL/c;

    .line 1315
    .line 1316
    iget-object v5, v0, LL/c;->r:Lio/flutter/plugin/platform/n;

    .line 1317
    .line 1318
    iget-object v6, v1, LK/t;->p:Lio/flutter/view/k;

    .line 1319
    .line 1320
    iget-object v7, v5, Lio/flutter/plugin/platform/n;->h:Lio/flutter/plugin/platform/a;

    .line 1321
    .line 1322
    iput-object v6, v7, Lio/flutter/plugin/platform/a;->a:Lio/flutter/view/k;

    .line 1323
    .line 1324
    new-instance v6, LK/b;

    .line 1325
    .line 1326
    iget-object v0, v0, LL/c;->b:Lio/flutter/embedding/engine/renderer/l;

    .line 1327
    .line 1328
    invoke-direct {v6, v0, v3}, LK/b;-><init>(Lio/flutter/embedding/engine/renderer/l;Z)V

    .line 1329
    .line 1330
    .line 1331
    iput-object v6, v5, Lio/flutter/plugin/platform/n;->b:LK/b;

    .line 1332
    .line 1333
    iget-object v0, v1, LK/t;->k:Lio/flutter/plugin/editing/k;

    .line 1334
    .line 1335
    iget-object v0, v0, Lio/flutter/plugin/editing/k;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 1336
    .line 1337
    invoke-virtual {v0, v1}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 1338
    .line 1339
    .line 1340
    invoke-virtual {v1}, LK/t;->d()V

    .line 1341
    .line 1342
    .line 1343
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1344
    .line 1345
    .line 1346
    move-result-object v0

    .line 1347
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v0

    .line 1351
    const-string v5, "show_password"

    .line 1352
    .line 1353
    invoke-static {v5}, Landroid/provider/Settings$System;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 1354
    .line 1355
    .line 1356
    move-result-object v5

    .line 1357
    iget-object v6, v1, LK/t;->u:LK/r;

    .line 1358
    .line 1359
    invoke-virtual {v0, v5, v2, v6}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 1360
    .line 1361
    .line 1362
    invoke-virtual {v1}, LK/t;->e()V

    .line 1363
    .line 1364
    .line 1365
    iget-object v0, v11, LL/c;->r:Lio/flutter/plugin/platform/n;

    .line 1366
    .line 1367
    iput-object v1, v0, Lio/flutter/plugin/platform/n;->d:LK/t;

    .line 1368
    .line 1369
    const/4 v5, 0x0

    .line 1370
    :goto_15
    iget-object v6, v0, Lio/flutter/plugin/platform/n;->n:Landroid/util/SparseArray;

    .line 1371
    .line 1372
    invoke-virtual {v6}, Landroid/util/SparseArray;->size()I

    .line 1373
    .line 1374
    .line 1375
    move-result v7

    .line 1376
    if-ge v5, v7, :cond_35

    .line 1377
    .line 1378
    invoke-virtual {v6, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v6

    .line 1382
    check-cast v6, Lio/flutter/plugin/platform/i;

    .line 1383
    .line 1384
    iget-object v7, v0, Lio/flutter/plugin/platform/n;->d:LK/t;

    .line 1385
    .line 1386
    invoke-virtual {v7, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 1387
    .line 1388
    .line 1389
    add-int/2addr v5, v3

    .line 1390
    goto :goto_15

    .line 1391
    :cond_35
    const/4 v5, 0x0

    .line 1392
    :goto_16
    iget-object v6, v0, Lio/flutter/plugin/platform/n;->l:Landroid/util/SparseArray;

    .line 1393
    .line 1394
    invoke-virtual {v6}, Landroid/util/SparseArray;->size()I

    .line 1395
    .line 1396
    .line 1397
    move-result v7

    .line 1398
    if-ge v5, v7, :cond_36

    .line 1399
    .line 1400
    invoke-virtual {v6, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1401
    .line 1402
    .line 1403
    move-result-object v6

    .line 1404
    check-cast v6, LP/b;

    .line 1405
    .line 1406
    iget-object v7, v0, Lio/flutter/plugin/platform/n;->d:LK/t;

    .line 1407
    .line 1408
    invoke-virtual {v7, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 1409
    .line 1410
    .line 1411
    add-int/2addr v5, v3

    .line 1412
    goto :goto_16

    .line 1413
    :cond_36
    :goto_17
    iget-object v5, v0, Lio/flutter/plugin/platform/n;->k:Landroid/util/SparseArray;

    .line 1414
    .line 1415
    invoke-virtual {v5}, Landroid/util/SparseArray;->size()I

    .line 1416
    .line 1417
    .line 1418
    move-result v6

    .line 1419
    if-ge v2, v6, :cond_37

    .line 1420
    .line 1421
    invoke-virtual {v5, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1422
    .line 1423
    .line 1424
    move-result-object v5

    .line 1425
    check-cast v5, Lio/flutter/plugin/platform/g;

    .line 1426
    .line 1427
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1428
    .line 1429
    .line 1430
    add-int/2addr v2, v3

    .line 1431
    goto :goto_17

    .line 1432
    :cond_37
    iget-object v0, v1, LK/t;->i:Ljava/util/HashSet;

    .line 1433
    .line 1434
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 1435
    .line 1436
    .line 1437
    move-result-object v0

    .line 1438
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1439
    .line 1440
    .line 1441
    move-result v2

    .line 1442
    if-nez v2, :cond_3c

    .line 1443
    .line 1444
    iget-boolean v0, v1, LK/t;->g:Z

    .line 1445
    .line 1446
    if-eqz v0, :cond_38

    .line 1447
    .line 1448
    invoke-virtual {v12}, LK/g;->a()V

    .line 1449
    .line 1450
    .line 1451
    :cond_38
    :goto_18
    iget-object v0, p1, LK/i;->c:LK/t;

    .line 1452
    .line 1453
    sget v1, LK/f;->e:I

    .line 1454
    .line 1455
    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    .line 1456
    .line 1457
    .line 1458
    if-eqz v4, :cond_3b

    .line 1459
    .line 1460
    iget-object v0, p1, LK/i;->c:LK/t;

    .line 1461
    .line 1462
    iget-object v1, p1, LK/i;->a:LK/f;

    .line 1463
    .line 1464
    invoke-virtual {v1}, LK/f;->c()I

    .line 1465
    .line 1466
    .line 1467
    move-result v1

    .line 1468
    if-ne v1, v3, :cond_3a

    .line 1469
    .line 1470
    iget-object v1, p1, LK/i;->e:LK/h;

    .line 1471
    .line 1472
    if-eqz v1, :cond_39

    .line 1473
    .line 1474
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 1475
    .line 1476
    .line 1477
    move-result-object v1

    .line 1478
    iget-object v2, p1, LK/i;->e:LK/h;

    .line 1479
    .line 1480
    invoke-virtual {v1, v2}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 1481
    .line 1482
    .line 1483
    :cond_39
    new-instance v1, LK/h;

    .line 1484
    .line 1485
    invoke-direct {v1, p1, v0}, LK/h;-><init>(LK/i;LK/t;)V

    .line 1486
    .line 1487
    .line 1488
    iput-object v1, p1, LK/i;->e:LK/h;

    .line 1489
    .line 1490
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 1491
    .line 1492
    .line 1493
    move-result-object v0

    .line 1494
    iget-object v1, p1, LK/i;->e:LK/h;

    .line 1495
    .line 1496
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 1497
    .line 1498
    .line 1499
    goto :goto_19

    .line 1500
    :cond_3a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 1501
    .line 1502
    const-string v0, "Cannot delay the first Android view draw when the render mode is not set to `RenderMode.surface`."

    .line 1503
    .line 1504
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1505
    .line 1506
    .line 1507
    throw p1

    .line 1508
    :cond_3b
    :goto_19
    iget-object p1, p1, LK/i;->c:LK/t;

    .line 1509
    .line 1510
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setContentView(Landroid/view/View;)V

    .line 1511
    .line 1512
    .line 1513
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 1514
    .line 1515
    .line 1516
    move-result-object p1

    .line 1517
    const/high16 v0, -0x80000000

    .line 1518
    .line 1519
    invoke-virtual {p1, v0}, Landroid/view/Window;->addFlags(I)V

    .line 1520
    .line 1521
    .line 1522
    const/high16 v0, 0x40000000    # 2.0f

    .line 1523
    .line 1524
    invoke-virtual {p1, v0}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 1525
    .line 1526
    .line 1527
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 1528
    .line 1529
    .line 1530
    move-result-object p1

    .line 1531
    const/16 v0, 0x500

    .line 1532
    .line 1533
    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 1534
    .line 1535
    .line 1536
    return-void

    .line 1537
    :cond_3c
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1538
    .line 1539
    .line 1540
    move-result-object p1

    .line 1541
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1542
    .line 1543
    .line 1544
    new-instance p1, Ljava/lang/ClassCastException;

    .line 1545
    .line 1546
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 1547
    .line 1548
    .line 1549
    throw p1

    .line 1550
    :goto_1a
    :try_start_7
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 1551
    .line 1552
    .line 1553
    goto :goto_1b

    .line 1554
    :catchall_4
    move-exception v0

    .line 1555
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 1556
    .line 1557
    .line 1558
    :goto_1b
    throw p1
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onDestroy"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 13
    .line 14
    invoke-virtual {v0}, LK/i;->e()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 18
    .line 19
    invoke-virtual {v0}, LK/i;->f()V

    .line 20
    .line 21
    .line 22
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/16 v1, 0x21

    .line 25
    .line 26
    if-lt v0, v1, :cond_1

    .line 27
    .line 28
    invoke-static {p0}, LK/c;->h(LK/f;)Landroid/window/OnBackInvokedDispatcher;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, LK/f;->d:Landroid/window/OnBackInvokedCallback;

    .line 33
    .line 34
    invoke-static {v0, v1}, LK/c;->r(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    iput-boolean v0, p0, LK/f;->a:Z

    .line 39
    .line 40
    :cond_1
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    iput-object v1, v0, LK/i;->a:LK/f;

    .line 46
    .line 47
    iput-object v1, v0, LK/i;->b:LL/c;

    .line 48
    .line 49
    iput-object v1, v0, LK/i;->c:LK/t;

    .line 50
    .line 51
    iput-object v1, v0, LK/i;->d:Lio/flutter/plugin/platform/f;

    .line 52
    .line 53
    iput-object v1, p0, LK/f;->b:LK/i;

    .line 54
    .line 55
    :cond_2
    iget-object v0, p0, LK/f;->c:Landroidx/lifecycle/n;

    .line 56
    .line 57
    sget-object v1, Landroidx/lifecycle/f;->ON_DESTROY:Landroidx/lifecycle/f;

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroidx/lifecycle/n;->d(Landroidx/lifecycle/f;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onNewIntent"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 13
    .line 14
    invoke-virtual {v0}, LK/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LK/i;->b:LL/c;

    .line 18
    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    iget-object v1, v1, LL/c;->d:LL/e;

    .line 22
    .line 23
    invoke-virtual {v1}, LL/e;->e()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    const-string v2, "FlutterEngineConnectionRegistry#onNewIntent"

    .line 31
    .line 32
    invoke-static {v2}, Lc0/a;->b(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :try_start_0
    iget-object v1, v1, LL/e;->f:LL/d;

    .line 36
    .line 37
    iget-object v1, v1, LL/d;->e:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, Ljava/util/HashSet;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    if-nez v2, :cond_0

    .line 50
    .line 51
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_0
    :try_start_1
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-nez p1, :cond_1

    .line 60
    .line 61
    throw v3

    .line 62
    :cond_1
    new-instance p1, Ljava/lang/ClassCastException;

    .line 63
    .line 64
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 65
    .line 66
    .line 67
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    :catchall_0
    move-exception p1

    .line 69
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catchall_1
    move-exception v0

    .line 74
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    throw p1

    .line 78
    :cond_2
    const-string v1, "FlutterEngineCxnRegstry"

    .line 79
    .line 80
    const-string v2, "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached."

    .line 81
    .line 82
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    :goto_1
    invoke-virtual {v0, p1}, LK/i;->d(Landroid/content/Intent;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-eqz p1, :cond_4

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-nez v1, :cond_4

    .line 96
    .line 97
    iget-object v0, v0, LK/i;->b:LL/c;

    .line 98
    .line 99
    iget-object v0, v0, LL/c;->i:LT/b;

    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    new-instance v1, Ljava/util/HashMap;

    .line 105
    .line 106
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 107
    .line 108
    .line 109
    const-string v2, "location"

    .line 110
    .line 111
    invoke-virtual {v1, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    iget-object p1, v0, LT/b;->a:LE/h;

    .line 115
    .line 116
    const-string v0, "pushRouteInformation"

    .line 117
    .line 118
    invoke-virtual {p1, v0, v1, v3}, LE/h;->g(Ljava/lang/String;Ljava/lang/Object;LT/k;)V

    .line 119
    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_3
    const-string p1, "FlutterActivityAndFragmentDelegate"

    .line 123
    .line 124
    const-string v0, "onNewIntent() invoked before FlutterFragment was attached to an Activity."

    .line 125
    .line 126
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 127
    .line 128
    .line 129
    :cond_4
    :goto_2
    return-void
.end method

.method public final onPause()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onPause"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 13
    .line 14
    invoke-virtual {v0}, LK/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LK/i;->a:LK/f;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, LK/i;->b:LL/c;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, v0, LL/c;->g:LT/d;

    .line 27
    .line 28
    iget-boolean v1, v0, LT/d;->c:Z

    .line 29
    .line 30
    const/4 v2, 0x3

    .line 31
    invoke-virtual {v0, v2, v1}, LT/d;->a(IZ)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, LK/f;->c:Landroidx/lifecycle/n;

    .line 35
    .line 36
    sget-object v1, Landroidx/lifecycle/f;->ON_PAUSE:Landroidx/lifecycle/f;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroidx/lifecycle/n;->d(Landroidx/lifecycle/f;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final onPostResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPostResume()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onPostResume"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 13
    .line 14
    invoke-virtual {v0}, LK/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LK/i;->b:LL/c;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget-object v1, v0, LK/i;->d:Lio/flutter/plugin/platform/f;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Lio/flutter/plugin/platform/f;->b()V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v0, v0, LK/i;->b:LL/c;

    .line 29
    .line 30
    iget-object v0, v0, LL/c;->r:Lio/flutter/plugin/platform/n;

    .line 31
    .line 32
    invoke-virtual {v0}, Lio/flutter/plugin/platform/n;->j()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const-string v0, "FlutterActivityAndFragmentDelegate"

    .line 37
    .line 38
    const-string v1, "onPostResume() invoked before FlutterFragment was attached to an Activity."

    .line 39
    .line 40
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    :cond_2
    :goto_0
    return-void
.end method

.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 7

    .line 1
    const-string v0, "onRequestPermissionsResult"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_a

    .line 8
    .line 9
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 10
    .line 11
    invoke-virtual {v0}, LK/i;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v1, v0, LK/i;->b:LL/c;

    .line 15
    .line 16
    if-eqz v1, :cond_9

    .line 17
    .line 18
    invoke-static {p2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    invoke-static {p3}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    iget-object p2, v0, LK/i;->b:LL/c;

    .line 25
    .line 26
    iget-object p2, p2, LL/c;->d:LL/e;

    .line 27
    .line 28
    invoke-virtual {p2}, LL/e;->e()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_8

    .line 33
    .line 34
    const-string v0, "FlutterEngineConnectionRegistry#onRequestPermissionsResult"

    .line 35
    .line 36
    invoke-static {v0}, Lc0/a;->b(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :try_start_0
    iget-object p2, p2, LL/e;->f:LL/d;

    .line 40
    .line 41
    iget-object p2, p2, LL/d;->c:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p2, Ljava/util/HashSet;

    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    const/4 v0, 0x0

    .line 50
    :cond_0
    const/4 v1, 0x0

    .line 51
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_7

    .line 56
    .line 57
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, LZ/g;

    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    array-length v3, p3

    .line 67
    const/4 v4, 0x1

    .line 68
    if-lez v3, :cond_1

    .line 69
    .line 70
    aget v3, p3, v0

    .line 71
    .line 72
    if-nez v3, :cond_1

    .line 73
    .line 74
    const/4 v3, 0x1

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    const/4 v3, 0x0

    .line 77
    :goto_1
    const/16 v5, 0x933

    .line 78
    .line 79
    const/16 v6, 0x929

    .line 80
    .line 81
    if-eq p1, v6, :cond_3

    .line 82
    .line 83
    if-eq p1, v5, :cond_2

    .line 84
    .line 85
    if-eqz v1, :cond_0

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_2
    if-eqz v3, :cond_4

    .line 89
    .line 90
    invoke-virtual {v2}, LZ/g;->j()V

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_3
    if-eqz v3, :cond_4

    .line 95
    .line 96
    invoke-virtual {v2}, LZ/g;->i()V

    .line 97
    .line 98
    .line 99
    :cond_4
    :goto_2
    if-nez v3, :cond_6

    .line 100
    .line 101
    if-eq p1, v6, :cond_5

    .line 102
    .line 103
    if-eq p1, v5, :cond_5

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_5
    const-string v1, "camera_access_denied"

    .line 107
    .line 108
    const-string v3, "The user did not allow camera access."

    .line 109
    .line 110
    invoke-virtual {v2, v1, v3}, LZ/g;->b(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 111
    .line 112
    .line 113
    :cond_6
    :goto_3
    const/4 v1, 0x1

    .line 114
    goto :goto_0

    .line 115
    :cond_7
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 116
    .line 117
    .line 118
    goto :goto_5

    .line 119
    :catchall_0
    move-exception p1

    .line 120
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 121
    .line 122
    .line 123
    goto :goto_4

    .line 124
    :catchall_1
    move-exception p2

    .line 125
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 126
    .line 127
    .line 128
    :goto_4
    throw p1

    .line 129
    :cond_8
    const-string p1, "FlutterEngineCxnRegstry"

    .line 130
    .line 131
    const-string p2, "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached."

    .line 132
    .line 133
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_9
    const-string p1, "FlutterActivityAndFragmentDelegate"

    .line 138
    .line 139
    const-string p2, "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity."

    .line 140
    .line 141
    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 142
    .line 143
    .line 144
    :cond_a
    :goto_5
    return-void
.end method

.method public final onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LK/f;->c:Landroidx/lifecycle/n;

    .line 5
    .line 6
    sget-object v1, Landroidx/lifecycle/f;->ON_RESUME:Landroidx/lifecycle/f;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/n;->d(Landroidx/lifecycle/f;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onResume"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 20
    .line 21
    invoke-virtual {v0}, LK/i;->c()V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, LK/i;->a:LK/f;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iget-object v0, v0, LK/i;->b:LL/c;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v0, v0, LL/c;->g:LT/d;

    .line 34
    .line 35
    iget-boolean v1, v0, LT/d;->c:Z

    .line 36
    .line 37
    const/4 v2, 0x2

    .line 38
    invoke-virtual {v0, v2, v1}, LT/d;->a(IZ)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onSaveInstanceState"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 13
    .line 14
    invoke-virtual {v0}, LK/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LK/i;->a:LK/f;

    .line 18
    .line 19
    invoke-virtual {v1}, LK/f;->j()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object v1, v0, LK/i;->b:LL/c;

    .line 26
    .line 27
    iget-object v1, v1, LL/c;->k:LT/l;

    .line 28
    .line 29
    iget-object v1, v1, LT/l;->b:[B

    .line 30
    .line 31
    const-string v2, "framework"

    .line 32
    .line 33
    invoke-virtual {p1, v2, v1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v1, v0, LK/i;->a:LK/f;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    new-instance v1, Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object v2, v0, LK/i;->b:LL/c;

    .line 47
    .line 48
    iget-object v2, v2, LL/c;->d:LL/e;

    .line 49
    .line 50
    invoke-virtual {v2}, LL/e;->e()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_3

    .line 55
    .line 56
    const-string v3, "FlutterEngineConnectionRegistry#onSaveInstanceState"

    .line 57
    .line 58
    invoke-static {v3}, Lc0/a;->b(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :try_start_0
    iget-object v2, v2, LL/e;->f:LL/d;

    .line 62
    .line 63
    iget-object v2, v2, LL/d;->g:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v2, Ljava/util/HashSet;

    .line 66
    .line 67
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    if-nez v3, :cond_1

    .line 76
    .line 77
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_1
    :try_start_1
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-nez p1, :cond_2

    .line 86
    .line 87
    const/4 p1, 0x0

    .line 88
    throw p1

    .line 89
    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    .line 90
    .line 91
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 92
    .line 93
    .line 94
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 95
    :catchall_0
    move-exception p1

    .line 96
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :catchall_1
    move-exception v0

    .line 101
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    :goto_0
    throw p1

    .line 105
    :cond_3
    const-string v2, "FlutterEngineCxnRegstry"

    .line 106
    .line 107
    const-string v3, "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached."

    .line 108
    .line 109
    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    :goto_1
    const-string v2, "plugins"

    .line 113
    .line 114
    invoke-virtual {p1, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 115
    .line 116
    .line 117
    iget-object v1, v0, LK/i;->a:LK/f;

    .line 118
    .line 119
    invoke-virtual {v1}, LK/f;->d()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    if-eqz v1, :cond_4

    .line 124
    .line 125
    iget-object v1, v0, LK/i;->a:LK/f;

    .line 126
    .line 127
    invoke-virtual {v1}, LK/f;->i()Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-nez v1, :cond_4

    .line 132
    .line 133
    iget-object v0, v0, LK/i;->a:LK/f;

    .line 134
    .line 135
    iget-boolean v0, v0, LK/f;->a:Z

    .line 136
    .line 137
    const-string v1, "enableOnBackInvokedCallbackState"

    .line 138
    .line 139
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 140
    .line 141
    .line 142
    :cond_4
    return-void
.end method

.method public final onStart()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LK/f;->c:Landroidx/lifecycle/n;

    .line 5
    .line 6
    sget-object v1, Landroidx/lifecycle/f;->ON_START:Landroidx/lifecycle/f;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/n;->d(Landroidx/lifecycle/f;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onStart"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_7

    .line 18
    .line 19
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 20
    .line 21
    invoke-virtual {v0}, LK/i;->c()V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, LK/i;->a:LK/f;

    .line 25
    .line 26
    invoke-virtual {v1}, LK/f;->d()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    goto/16 :goto_2

    .line 33
    .line 34
    :cond_0
    iget-object v1, v0, LK/i;->b:LL/c;

    .line 35
    .line 36
    iget-object v1, v1, LL/c;->c:LM/b;

    .line 37
    .line 38
    iget-boolean v1, v1, LM/b;->b:Z

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    goto/16 :goto_2

    .line 43
    .line 44
    :cond_1
    iget-object v1, v0, LK/i;->a:LK/f;

    .line 45
    .line 46
    invoke-virtual {v1}, LK/f;->f()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    iget-object v1, v0, LK/i;->a:LK/f;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, LK/i;->d(Landroid/content/Intent;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-nez v1, :cond_2

    .line 66
    .line 67
    const-string v1, "/"

    .line 68
    .line 69
    :cond_2
    iget-object v2, v0, LK/i;->a:LK/f;

    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    :try_start_0
    invoke-virtual {v2}, LK/f;->g()Landroid/os/Bundle;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    if-eqz v2, :cond_3

    .line 80
    .line 81
    const-string v4, "io.flutter.EntrypointUri"

    .line 82
    .line 83
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    goto :goto_0

    .line 88
    :catch_0
    :cond_3
    move-object v2, v3

    .line 89
    :goto_0
    iget-object v4, v0, LK/i;->a:LK/f;

    .line 90
    .line 91
    invoke-virtual {v4}, LK/f;->e()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    iget-object v4, v0, LK/i;->b:LL/c;

    .line 95
    .line 96
    iget-object v4, v4, LL/c;->i:LT/b;

    .line 97
    .line 98
    iget-object v4, v4, LT/b;->a:LE/h;

    .line 99
    .line 100
    const-string v5, "setInitialRoute"

    .line 101
    .line 102
    invoke-virtual {v4, v5, v1, v3}, LE/h;->g(Ljava/lang/String;Ljava/lang/Object;LT/k;)V

    .line 103
    .line 104
    .line 105
    iget-object v1, v0, LK/i;->a:LK/f;

    .line 106
    .line 107
    invoke-virtual {v1}, LK/f;->b()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    if-eqz v1, :cond_4

    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    if-eqz v3, :cond_5

    .line 118
    .line 119
    :cond_4
    invoke-static {}, LE/h;->f()LE/h;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    iget-object v1, v1, LE/h;->a:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v1, LO/e;

    .line 126
    .line 127
    iget-object v1, v1, LO/e;->d:LM/b;

    .line 128
    .line 129
    iget-object v1, v1, LM/b;->d:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v1, Ljava/lang/String;

    .line 132
    .line 133
    :cond_5
    if-nez v2, :cond_6

    .line 134
    .line 135
    new-instance v2, LM/a;

    .line 136
    .line 137
    iget-object v3, v0, LK/i;->a:LK/f;

    .line 138
    .line 139
    invoke-virtual {v3}, LK/f;->e()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    invoke-direct {v2, v1, v3}, LM/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_6
    new-instance v3, LM/a;

    .line 148
    .line 149
    iget-object v4, v0, LK/i;->a:LK/f;

    .line 150
    .line 151
    invoke-virtual {v4}, LK/f;->e()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    invoke-direct {v3, v1, v2, v4}, LM/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    move-object v2, v3

    .line 159
    :goto_1
    iget-object v1, v0, LK/i;->b:LL/c;

    .line 160
    .line 161
    iget-object v1, v1, LL/c;->c:LM/b;

    .line 162
    .line 163
    iget-object v3, v0, LK/i;->a:LK/f;

    .line 164
    .line 165
    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    const-string v4, "dart_entrypoint_args"

    .line 170
    .line 171
    invoke-virtual {v3, v4}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    check-cast v3, Ljava/util/List;

    .line 176
    .line 177
    invoke-virtual {v1, v2, v3}, LM/b;->d(LM/a;Ljava/util/List;)V

    .line 178
    .line 179
    .line 180
    :goto_2
    iget-object v1, v0, LK/i;->j:Ljava/lang/Integer;

    .line 181
    .line 182
    if-eqz v1, :cond_7

    .line 183
    .line 184
    iget-object v0, v0, LK/i;->c:LK/t;

    .line 185
    .line 186
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    invoke-virtual {v0, v1}, LK/t;->setVisibility(I)V

    .line 191
    .line 192
    .line 193
    :cond_7
    return-void
.end method

.method public final onStop()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onStop"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 13
    .line 14
    invoke-virtual {v0}, LK/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LK/i;->a:LK/f;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v1, v0, LK/i;->b:LL/c;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget-object v1, v1, LL/c;->g:LT/d;

    .line 27
    .line 28
    iget-boolean v2, v1, LT/d;->c:Z

    .line 29
    .line 30
    const/4 v3, 0x5

    .line 31
    invoke-virtual {v1, v3, v2}, LT/d;->a(IZ)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v1, v0, LK/i;->c:LK/t;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, v0, LK/i;->j:Ljava/lang/Integer;

    .line 45
    .line 46
    iget-object v1, v0, LK/i;->c:LK/t;

    .line 47
    .line 48
    const/16 v2, 0x8

    .line 49
    .line 50
    invoke-virtual {v1, v2}, LK/t;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    iget-object v0, v0, LK/i;->b:LL/c;

    .line 54
    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    const/16 v1, 0x28

    .line 58
    .line 59
    iget-object v0, v0, LL/c;->b:Lio/flutter/embedding/engine/renderer/l;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lio/flutter/embedding/engine/renderer/l;->e(I)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v0, p0, LK/f;->c:Landroidx/lifecycle/n;

    .line 65
    .line 66
    sget-object v1, Landroidx/lifecycle/f;->ON_STOP:Landroidx/lifecycle/f;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroidx/lifecycle/n;->d(Landroidx/lifecycle/f;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final onTrimMemory(I)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onTrimMemory(I)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onTrimMemory"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 13
    .line 14
    invoke-virtual {v0}, LK/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LK/i;->b:LL/c;

    .line 18
    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    iget-boolean v2, v0, LK/i;->h:Z

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    const/16 v2, 0xa

    .line 27
    .line 28
    if-lt p1, v2, :cond_1

    .line 29
    .line 30
    iget-object v1, v1, LL/c;->c:LM/b;

    .line 31
    .line 32
    iget-object v1, v1, LM/b;->c:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, Lio/flutter/embedding/engine/FlutterJNI;

    .line 35
    .line 36
    invoke-virtual {v1}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    invoke-virtual {v1}, Lio/flutter/embedding/engine/FlutterJNI;->notifyLowMemoryWarning()V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object v1, v0, LK/i;->b:LL/c;

    .line 46
    .line 47
    iget-object v1, v1, LL/c;->p:LT/c;

    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    new-instance v2, Ljava/util/HashMap;

    .line 53
    .line 54
    const/4 v4, 0x1

    .line 55
    invoke-direct {v2, v4}, Ljava/util/HashMap;-><init>(I)V

    .line 56
    .line 57
    .line 58
    const-string v4, "type"

    .line 59
    .line 60
    const-string v5, "memoryPressure"

    .line 61
    .line 62
    invoke-virtual {v2, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    iget-object v1, v1, LT/c;->a:LQ/a;

    .line 66
    .line 67
    invoke-virtual {v1, v2, v3}, LQ/a;->d(Ljava/lang/Object;LU/c;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    iget-object v1, v0, LK/i;->b:LL/c;

    .line 71
    .line 72
    iget-object v1, v1, LL/c;->b:Lio/flutter/embedding/engine/renderer/l;

    .line 73
    .line 74
    invoke-virtual {v1, p1}, Lio/flutter/embedding/engine/renderer/l;->e(I)V

    .line 75
    .line 76
    .line 77
    iget-object v0, v0, LK/i;->b:LL/c;

    .line 78
    .line 79
    iget-object v0, v0, LL/c;->r:Lio/flutter/plugin/platform/n;

    .line 80
    .line 81
    const/16 v1, 0x28

    .line 82
    .line 83
    if-ge p1, v1, :cond_2

    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    iget-object p1, v0, Lio/flutter/plugin/platform/n;->i:Ljava/util/HashMap;

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_3

    .line 104
    .line 105
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Lio/flutter/plugin/platform/y;

    .line 110
    .line 111
    iget-object v0, v0, Lio/flutter/plugin/platform/y;->h:Landroid/hardware/display/VirtualDisplay;

    .line 112
    .line 113
    invoke-virtual {v0, v3}, Landroid/hardware/display/VirtualDisplay;->setSurface(Landroid/view/Surface;)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_3
    :goto_1
    return-void
.end method

.method public final onUserLeaveHint()V
    .locals 2

    .line 1
    const-string v0, "onUserLeaveHint"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 10
    .line 11
    invoke-virtual {v0}, LK/i;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, LK/i;->b:LL/c;

    .line 15
    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    iget-object v0, v0, LL/c;->d:LL/e;

    .line 19
    .line 20
    invoke-virtual {v0}, LL/e;->e()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    const-string v1, "FlutterEngineConnectionRegistry#onUserLeaveHint"

    .line 27
    .line 28
    invoke-static {v1}, Lc0/a;->b(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :try_start_0
    iget-object v0, v0, LL/e;->f:LL/d;

    .line 32
    .line 33
    iget-object v0, v0, LL/d;->f:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Ljava/util/HashSet;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    if-nez v1, :cond_0

    .line 46
    .line 47
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    :try_start_1
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-nez v0, :cond_1

    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    throw v0

    .line 59
    :cond_1
    new-instance v0, Ljava/lang/ClassCastException;

    .line 60
    .line 61
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 62
    .line 63
    .line 64
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catchall_1
    move-exception v1

    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    :goto_0
    throw v0

    .line 75
    :cond_2
    const-string v0, "FlutterEngineCxnRegstry"

    .line 76
    .line 77
    const-string v1, "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached."

    .line 78
    .line 79
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    const-string v0, "FlutterActivityAndFragmentDelegate"

    .line 84
    .line 85
    const-string v1, "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity."

    .line 86
    .line 87
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    :cond_4
    :goto_1
    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onWindowFocusChanged"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LK/f;->k(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, LK/f;->b:LK/i;

    .line 13
    .line 14
    invoke-virtual {v0}, LK/i;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LK/i;->a:LK/f;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, LK/i;->b:LL/c;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, v0, LL/c;->g:LT/d;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget p1, v0, LT/d;->a:I

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {v0, p1, v1}, LT/d;->a(IZ)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget p1, v0, LT/d;->a:I

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {v0, p1, v1}, LT/d;->a(IZ)V

    .line 41
    .line 42
    .line 43
    :cond_1
    :goto_0
    return-void
.end method
