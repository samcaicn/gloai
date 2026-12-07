package com.yunke.helper.compose.components;
public final class PickedMedia {
    public static final int e;
    private final com.yunke.helper.compose.components.MediaKind a;
    private final String b;
    private final String c;
    private final String d;

    static PickedMedia()
    {
        return;
    }

    public PickedMedia(com.yunke.helper.compose.components.MediaKind p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "kind");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "displayName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "sizeText");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public static synthetic com.yunke.helper.compose.components.PickedMedia f(com.yunke.helper.compose.components.PickedMedia p0, com.yunke.helper.compose.components.MediaKind p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.d;
        }
        return p0.e(p1, p2, p3, p4);
    }

    public final com.yunke.helper.compose.components.MediaKind a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public final com.yunke.helper.compose.components.PickedMedia e(com.yunke.helper.compose.components.MediaKind p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "kind");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "displayName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "sizeText");
        return new com.yunke.helper.compose.components.PickedMedia(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.compose.components.PickedMedia)) {
                if (this.a == ((com.yunke.helper.compose.components.PickedMedia) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.compose.components.PickedMedia) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.compose.components.PickedMedia) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.compose.components.PickedMedia) p5).d)) {
                                return 1;
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String g()
    {
        return this.c;
    }

    public final com.yunke.helper.compose.components.MediaKind h()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode());
    }

    public final String i()
    {
        return this.b;
    }

    public final String j()
    {
        return this.d;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("PickedMedia(kind=");
        v4_1.append(v0_0);
        v4_1.append(", path=");
        v4_1.append(v1);
        v4_1.append(", displayName=");
        v4_1.append(v2);
        v4_1.append(", sizeText=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
