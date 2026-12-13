.class public final LA0/a;
.super Li0/b;
.source "SourceFile"


# instance fields
.field public e:Lz0/q;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LA0/b;

.field public h:I


# direct methods
.method public constructor <init>(LA0/b;Li0/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA0/a;->g:LA0/b;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Li0/b;-><init>(Lg0/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LA0/a;->f:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LA0/a;->h:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LA0/a;->h:I

    .line 9
    .line 10
    iget-object p1, p0, LA0/a;->g:LA0/b;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LA0/b;->b(Lz0/q;Lg0/d;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
