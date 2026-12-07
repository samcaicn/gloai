package com.yunke.helper.dialog.adapter;
public final class CommentItem {
    public static final int c = 8;
    private String a;
    private String b;

    static CommentItem()
    {
        return;
    }

    public CommentItem(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "inEditContent");
        this.a = p2;
        this.b = p3;
        return;
    }

    public synthetic CommentItem(String p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.helper.dialog.adapter.CommentItem d(com.yunke.helper.dialog.adapter.CommentItem p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final com.yunke.helper.dialog.adapter.CommentItem c(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "inEditContent");
        return new com.yunke.helper.dialog.adapter.CommentItem(p2, p3);
    }

    public final String e()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.dialog.adapter.CommentItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.dialog.adapter.CommentItem) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.dialog.adapter.CommentItem) p5).b)) {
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
            return 1;
        }
    }

    public final String f()
    {
        return this.b;
    }

    public final void g(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void h(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + this.b.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("CommentItem(content=");
        v2_1.append(v0_0);
        v2_1.append(", inEditContent=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
