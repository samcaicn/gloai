package com.yunke.helper.ui.poster.data;
public final class PosterSquareData {
    public static final int d;
    private final String a;
    private final int b;
    private final int c;

    static PosterSquareData()
    {
        return;
    }

    public PosterSquareData(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public static synthetic com.yunke.helper.ui.poster.data.PosterSquareData e(com.yunke.helper.ui.poster.data.PosterSquareData p0, String p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.c;
        }
        return p0.d(p1, p2, p3);
    }

    public final String a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.b;
    }

    public final int c()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.poster.data.PosterSquareData d(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        return new com.yunke.helper.ui.poster.data.PosterSquareData(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.poster.data.PosterSquareData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.poster.data.PosterSquareData) p5).a)) {
                    if (this.b == ((com.yunke.helper.ui.poster.data.PosterSquareData) p5).b) {
                        if (this.c == ((com.yunke.helper.ui.poster.data.PosterSquareData) p5).c) {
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
            return 1;
        }
    }

    public final int f()
    {
        return this.c;
    }

    public final int g()
    {
        return this.b;
    }

    public final String h()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c));
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        int v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("PosterSquareData(title=");
        v3_1.append(v0_0);
        v3_1.append(", img=");
        v3_1.append(v1);
        v3_1.append(", id=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
