.class public abstract Lw/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lr/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lr/f;

    .line 2
    .line 3
    sget-object v1, Lw/m;->a:Lw/n;

    .line 4
    .line 5
    invoke-interface {v1}, Lw/n;->getWebkitToCompatConverter()Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Lr/f;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lw/l;->a:Lr/f;

    .line 13
    .line 14
    return-void
.end method
