.class public final LQ/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LU/f;Ljava/lang/String;LU/j;LH/a;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LQ/a;->b:Ljava/lang/Object;

    .line 5
    iput-object p2, p0, LQ/a;->a:Ljava/lang/Object;

    .line 6
    iput-object p3, p0, LQ/a;->c:Ljava/lang/Object;

    .line 7
    iput-object p4, p0, LQ/a;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LU/f;Lio/flutter/plugin/platform/m;LC0/x;)V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, LQ/a;->a:Ljava/lang/Object;

    .line 10
    iput-object p2, p0, LQ/a;->b:Ljava/lang/Object;

    .line 11
    iput-object p3, p0, LQ/a;->c:Ljava/lang/Object;

    .line 12
    iput-object p4, p0, LQ/a;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lg/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LQ/a;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;LT/q;)V
    .locals 0

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, LQ/a;->a:Ljava/lang/Object;

    .line 15
    iput-object p2, p0, LQ/a;->b:Ljava/lang/Object;

    .line 16
    iput-object p3, p0, LQ/a;->d:Ljava/lang/Object;

    .line 17
    iput-object p4, p0, LQ/a;->c:Ljava/lang/Object;

    return-void
.end method

.method public static c(Ljava/util/Set;Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Ljava/util/Set;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    check-cast p1, Ljava/util/Set;

    .line 11
    .line 12
    :try_start_0
    invoke-interface {p0}, Ljava/util/Set;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-ne v1, v3, :cond_1

    .line 21
    .line 22
    invoke-interface {p0, p1}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 23
    .line 24
    .line 25
    move-result p0
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_0
    return v0

    .line 31
    :catch_0
    :cond_2
    return v2
.end method


# virtual methods
.method public a(II)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LQ/a;->d:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg/a;

    .line 4
    .line 5
    iget-object v0, v0, Lg/a;->c:[Ljava/lang/Object;

    .line 6
    .line 7
    shl-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    add-int/2addr p1, p2

    .line 10
    aget-object p1, v0, p1

    .line 11
    .line 12
    return-object p1
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LQ/a;->d:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg/a;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lg/a;->h(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public d(Ljava/lang/Object;LU/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LQ/a;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LU/j;

    .line 4
    .line 5
    invoke-interface {v0, p1}, LU/j;->b(Ljava/lang/Object;)Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, LU/a;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, v1, p0, p2}, LU/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    move-object p2, v0

    .line 20
    :goto_0
    iget-object v0, p0, LQ/a;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, LU/f;

    .line 23
    .line 24
    iget-object v1, p0, LQ/a;->a:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v1, Ljava/lang/String;

    .line 27
    .line 28
    invoke-interface {v0, v1, p1, p2}, LU/f;->a(Ljava/lang/String;Ljava/nio/ByteBuffer;LU/e;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public e(LU/b;)V
    .locals 5

    .line 1
    iget-object v0, p0, LQ/a;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, LQ/a;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LU/f;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iget-object v3, p0, LQ/a;->d:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v3, LH/a;

    .line 13
    .line 14
    if-eqz v3, :cond_1

    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v2, LA/a;

    .line 20
    .line 21
    const/16 v4, 0xc

    .line 22
    .line 23
    invoke-direct {v2, v4, p0, p1}, LA/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    invoke-interface {v1, v0, v2, v3}, LU/f;->b(Ljava/lang/String;LU/d;LH/a;)V

    .line 27
    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_1
    if-nez p1, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    new-instance v2, LA/a;

    .line 34
    .line 35
    const/16 v3, 0xc

    .line 36
    .line 37
    invoke-direct {v2, v3, p0, p1}, LA/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :goto_1
    invoke-interface {v1, v0, v2}, LU/f;->g(Ljava/lang/String;LU/d;)V

    .line 41
    .line 42
    .line 43
    :goto_2
    return-void
.end method

.method public f([Ljava/lang/Object;I)[Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LQ/a;->d:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg/a;

    .line 4
    .line 5
    iget v0, v0, Lg/a;->d:I

    .line 6
    .line 7
    array-length v1, p1

    .line 8
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1, v0}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, [Ljava/lang/Object;

    .line 23
    .line 24
    :cond_0
    const/4 v1, 0x0

    .line 25
    :goto_0
    if-ge v1, v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, v1, p2}, LQ/a;->a(II)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    aput-object v2, p1, v1

    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    array-length p2, p1

    .line 37
    if-le p2, v0, :cond_2

    .line 38
    .line 39
    const/4 p2, 0x0

    .line 40
    aput-object p2, p1, v0

    .line 41
    .line 42
    :cond_2
    return-object p1
.end method
