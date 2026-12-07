package com.yunke.helper.ui.tiktok.view;
public final class CommentFilterWordView$CommentFileterWordModel {
    public static final int d = 8;
    private String a;
    private boolean b;
    private boolean c;

    static CommentFilterWordView$CommentFileterWordModel()
    {
        return;
    }

    public CommentFilterWordView$CommentFileterWordModel(String p2, boolean p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic CommentFilterWordView$CommentFileterWordModel(String p2, boolean p3, boolean p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.helper.ui.tiktok.view.CommentFilterWordView$CommentFileterWordModel e(com.yunke.helper.ui.tiktok.view.CommentFilterWordView$CommentFileterWordModel p0, String p1, boolean p2, boolean p3, int p4, Object p5)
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

    public final boolean b()
    {
        return this.b;
    }

    public final boolean c()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.tiktok.view.CommentFilterWordView$CommentFileterWordModel d(String p2, boolean p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        return new com.yunke.helper.ui.tiktok.view.CommentFilterWordView$CommentFileterWordModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.tiktok.view.CommentFilterWordView$CommentFileterWordModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.tiktok.view.CommentFilterWordView$CommentFileterWordModel) p5).a)) {
                    if (this.b == ((com.yunke.helper.ui.tiktok.view.CommentFilterWordView$CommentFileterWordModel) p5).b) {
                        if (this.c == ((com.yunke.helper.ui.tiktok.view.CommentFilterWordView$CommentFileterWordModel) p5).c) {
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

    public final boolean f()
    {
        return this.c;
    }

    public final boolean g()
    {
        return this.b;
    }

    public final String h()
    {
        return this.a;
    }

    public int hashCode()
    {
        int vtmp1 = this.a.hashCode();
        boolean v1_1 = this.b;
        boolean v2 = 1;
        if (v1_1) {
            v1_1 = 1;
        }
        boolean v1_0 = this.c;
        if (!v1_0) {
            v2 = v1_0;
        }
        return ((((vtmp1 * 31) + v1_1) * 31) + v2);
    }

    public final void i(boolean p1)
    {
        this.c = p1;
        return;
    }

    public final void j(boolean p1)
    {
        this.b = p1;
        return;
    }

    public final void k(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        boolean v1 = this.b;
        boolean v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("CommentFileterWordModel(title=");
        v3_1.append(v0_0);
        v3_1.append(", selected=");
        v3_1.append(v1);
        v3_1.append(", delete=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
