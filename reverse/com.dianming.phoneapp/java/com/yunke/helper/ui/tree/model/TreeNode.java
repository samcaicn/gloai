package com.yunke.helper.ui.tree.model;
public final class TreeNode {
    public static final int g = 8;
    private final com.yunke.common.net.entity.WxzTreeEntity a;
    private final int b;
    private boolean c;
    private boolean d;
    private final java.util.List e;
    private com.yunke.helper.ui.tree.model.TreeNode f;

    static TreeNode()
    {
        return;
    }

    public TreeNode(com.yunke.common.net.entity.WxzTreeEntity p2, int p3, boolean p4, boolean p5, java.util.List p6, com.yunke.helper.ui.tree.model.TreeNode p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "entity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "children");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        return;
    }

    public synthetic TreeNode(com.yunke.common.net.entity.WxzTreeEntity p2, int p3, boolean p4, boolean p5, java.util.List p6, com.yunke.helper.ui.tree.model.TreeNode p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 1;
        }
        if ((p8 & 16) != 0) {
            p6 = new java.util.ArrayList();
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.helper.ui.tree.model.TreeNode j(com.yunke.helper.ui.tree.model.TreeNode p0, com.yunke.common.net.entity.WxzTreeEntity p1, int p2, boolean p3, boolean p4, java.util.List p5, com.yunke.helper.ui.tree.model.TreeNode p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.f;
        }
        return p0.i(p1, p2, p3, p4, p5, p6);
    }

    public static synthetic int p(com.yunke.helper.ui.tree.model.TreeNode p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 20;
        }
        return p0.o(p1);
    }

    private final void u()
    {
        java.util.Iterator v0_1 = this.e.iterator();
        while (v0_1.hasNext()) {
            void v1_2 = ((com.yunke.helper.ui.tree.model.TreeNode) v0_1.next());
            v1_2.d = 0;
            v1_2.c = 0;
            v1_2.u();
        }
        return;
    }

    public final void A(boolean p1)
    {
        this.c = p1;
        return;
    }

    public final void B(com.yunke.helper.ui.tree.model.TreeNode p1)
    {
        this.f = p1;
        return;
    }

    public final void C(boolean p1)
    {
        this.d = p1;
        return;
    }

    public final void D()
    {
        if (!this.c) {
            this.k();
            return;
        } else {
            this.b();
            return;
        }
    }

    public final void a(com.yunke.helper.ui.tree.model.TreeNode p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "child");
        p2.f = this;
        this.e.add(p2);
        return;
    }

    public final void b()
    {
        if (this.v()) {
            this.c = 0;
            this.u();
        }
        return;
    }

    public final com.yunke.common.net.entity.WxzTreeEntity c()
    {
        return this.a;
    }

    public final int d()
    {
        return this.b;
    }

    public final boolean e()
    {
        return this.c;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.tree.model.TreeNode)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.tree.model.TreeNode) p5).a)) {
                    if (this.b == ((com.yunke.helper.ui.tree.model.TreeNode) p5).b) {
                        if (this.c == ((com.yunke.helper.ui.tree.model.TreeNode) p5).c) {
                            if (this.d == ((com.yunke.helper.ui.tree.model.TreeNode) p5).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.tree.model.TreeNode) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.tree.model.TreeNode) p5).f)) {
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
        return this.d;
    }

    public final java.util.List g()
    {
        return this.e;
    }

    public final com.yunke.helper.ui.tree.model.TreeNode h()
    {
        return this.f;
    }

    public int hashCode()
    {
        int v0_10 = ((this.a.hashCode() * 31) + Integer.hashCode(this.b));
        int v1_0 = this.c;
        boolean v2 = 1;
        if (v1_0 != 0) {
            v1_0 = 1;
        }
        int v1_1 = this.d;
        if (v1_1 == 0) {
            v2 = v1_1;
        }
        int v1_5;
        int v0_7 = (((((((v0_10 * 31) + v1_0) * 31) + v2) * 31) + this.e.hashCode()) * 31);
        int v1_4 = this.f;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        return (v0_7 + v1_5);
    }

    public final com.yunke.helper.ui.tree.model.TreeNode i(com.yunke.common.net.entity.WxzTreeEntity p9, int p10, boolean p11, boolean p12, java.util.List p13, com.yunke.helper.ui.tree.model.TreeNode p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "entity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "children");
        return new com.yunke.helper.ui.tree.model.TreeNode(p9, p10, p11, p12, p13, p14);
    }

    public final void k()
    {
        if (this.v()) {
            this.c = 1;
            java.util.Iterator v1_1 = this.e.iterator();
            while (v1_1.hasNext()) {
                ((com.yunke.helper.ui.tree.model.TreeNode) v1_1.next()).d = 1;
            }
        }
        return;
    }

    public final java.util.List l()
    {
        return this.e;
    }

    public final com.yunke.common.net.entity.WxzTreeEntity m()
    {
        return this.a;
    }

    public final boolean n()
    {
        return (this.e.isEmpty() ^ 1);
    }

    public final int o(int p2)
    {
        return (this.b * p2);
    }

    public final int q()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.tree.model.TreeNode r()
    {
        return this.f;
    }

    public final java.util.List s()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.helper.ui.tree.model.TreeNode v1 = this;
        while (v1 != null) {
            v0_1.add(0, v1);
            v1 = v1.f;
        }
        return v0_1;
    }

    public final java.util.List t()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (this.c) {
            java.util.Iterator v1_2 = this.e.iterator();
            while (v1_2.hasNext()) {
                java.util.List v2_1 = ((com.yunke.helper.ui.tree.model.TreeNode) v1_2.next());
                if (v2_1.d) {
                    v0_1.add(v2_1);
                    v0_1.addAll(v2_1.t());
                }
            }
        }
        return v0_1;
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        boolean v2 = this.c;
        boolean v3 = this.d;
        java.util.List v4 = this.e;
        com.yunke.helper.ui.tree.model.TreeNode v5 = this.f;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("TreeNode(entity=");
        v6_1.append(v0_0);
        v6_1.append(", level=");
        v6_1.append(v1);
        v6_1.append(", isExpanded=");
        v6_1.append(v2);
        v6_1.append(", isVisible=");
        v6_1.append(v3);
        v6_1.append(", children=");
        v6_1.append(v4);
        v6_1.append(", parent=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }

    public final boolean v()
    {
        return this.a.isDept();
    }

    public final boolean w()
    {
        return this.c;
    }

    public final boolean x()
    {
        return (this.a.isDept() ^ 1);
    }

    public final boolean y()
    {
        return this.d;
    }

    public final void z(com.yunke.helper.ui.tree.model.TreeNode p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "child");
        p2.f = 0;
        this.e.remove(p2);
        return;
    }
}
