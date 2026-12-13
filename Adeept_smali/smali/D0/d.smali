.class public final LD0/d;
.super LD0/g;
.source "SourceFile"


# static fields
.field public static final e:LD0/d;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, LD0/d;

    .line 2
    .line 3
    sget v2, LD0/k;->c:I

    .line 4
    .line 5
    sget v3, LD0/k;->d:I

    .line 6
    .line 7
    sget-wide v4, LD0/k;->e:J

    .line 8
    .line 9
    sget-object v6, LD0/k;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {v0}, Lx0/p;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v7, LD0/b;

    .line 15
    .line 16
    move-object v1, v7

    .line 17
    invoke-direct/range {v1 .. v6}, LD0/b;-><init>(IIJLjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-object v7, v0, LD0/g;->d:LD0/b;

    .line 21
    .line 22
    sput-object v0, LD0/d;->e:LD0/d;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Dispatchers.Default cannot be closed"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Dispatchers.Default"

    .line 2
    .line 3
    return-object v0
.end method
