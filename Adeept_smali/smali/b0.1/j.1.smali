.class public final enum Lb0/j;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final c:LH/a;

.field public static final enum d:Lb0/j;

.field public static final enum e:Lb0/j;

.field public static final enum f:Lb0/j;

.field public static final enum g:Lb0/j;

.field public static final enum h:Lb0/j;

.field public static final enum i:Lb0/j;

.field public static final synthetic j:[Lb0/j;


# instance fields
.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    new-instance v0, Lb0/j;

    .line 2
    .line 3
    const-string v1, "DEBUG"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lb0/j;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lb0/j;->d:Lb0/j;

    .line 10
    .line 11
    new-instance v1, Lb0/j;

    .line 12
    .line 13
    const-string v3, "ERROR"

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    invoke-direct {v1, v3, v4, v4}, Lb0/j;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lb0/j;->e:Lb0/j;

    .line 20
    .line 21
    new-instance v3, Lb0/j;

    .line 22
    .line 23
    const-string v5, "LOG"

    .line 24
    .line 25
    const/4 v6, 0x2

    .line 26
    invoke-direct {v3, v5, v6, v6}, Lb0/j;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v3, Lb0/j;->f:Lb0/j;

    .line 30
    .line 31
    new-instance v5, Lb0/j;

    .line 32
    .line 33
    const-string v7, "TIP"

    .line 34
    .line 35
    const/4 v8, 0x3

    .line 36
    invoke-direct {v5, v7, v8, v8}, Lb0/j;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v5, Lb0/j;->g:Lb0/j;

    .line 40
    .line 41
    new-instance v7, Lb0/j;

    .line 42
    .line 43
    const-string v9, "WARNING"

    .line 44
    .line 45
    const/4 v10, 0x4

    .line 46
    invoke-direct {v7, v9, v10, v10}, Lb0/j;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v7, Lb0/j;->h:Lb0/j;

    .line 50
    .line 51
    new-instance v9, Lb0/j;

    .line 52
    .line 53
    const-string v11, "UNKNOWN"

    .line 54
    .line 55
    const/4 v12, 0x5

    .line 56
    invoke-direct {v9, v11, v12, v12}, Lb0/j;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v9, Lb0/j;->i:Lb0/j;

    .line 60
    .line 61
    const/4 v11, 0x6

    .line 62
    new-array v11, v11, [Lb0/j;

    .line 63
    .line 64
    aput-object v0, v11, v2

    .line 65
    .line 66
    aput-object v1, v11, v4

    .line 67
    .line 68
    aput-object v3, v11, v6

    .line 69
    .line 70
    aput-object v5, v11, v8

    .line 71
    .line 72
    aput-object v7, v11, v10

    .line 73
    .line 74
    aput-object v9, v11, v12

    .line 75
    .line 76
    sput-object v11, Lb0/j;->j:[Lb0/j;

    .line 77
    .line 78
    new-instance v0, LH/a;

    .line 79
    .line 80
    const/16 v1, 0xb

    .line 81
    .line 82
    invoke-direct {v0, v1}, LH/a;-><init>(I)V

    .line 83
    .line 84
    .line 85
    sput-object v0, Lb0/j;->c:LH/a;

    .line 86
    .line 87
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lb0/j;->b:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lb0/j;
    .locals 1

    .line 1
    const-class v0, Lb0/j;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lb0/j;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lb0/j;
    .locals 1

    .line 1
    sget-object v0, Lb0/j;->j:[Lb0/j;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lb0/j;

    .line 8
    .line 9
    return-object v0
.end method
