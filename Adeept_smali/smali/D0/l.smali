.class public final LD0/l;
.super Lx0/p;
.source "SourceFile"


# static fields
.field public static final d:LD0/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LD0/l;

    .line 2
    .line 3
    invoke-direct {v0}, Lx0/p;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LD0/l;->d:LD0/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Lg0/i;Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    sget-object p1, LD0/d;->e:LD0/d;

    .line 2
    .line 3
    sget-object v0, LD0/k;->h:LD0/i;

    .line 4
    .line 5
    iget-object p1, p1, LD0/g;->d:LD0/b;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p1, p2, v0, v1}, LD0/b;->b(Ljava/lang/Runnable;LD0/i;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
