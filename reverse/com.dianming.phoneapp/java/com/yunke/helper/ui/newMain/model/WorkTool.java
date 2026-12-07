package com.yunke.helper.ui.newMain.model;
public final class WorkTool {
    public static final int f;
    private final String a;
    private final String b;
    private final int c;
    private final boolean d;
    private final com.yunke.repository.model.HomeFunctionItem e;

    static WorkTool()
    {
        return;
    }

    public WorkTool(String p2, String p3, int p4, boolean p5, com.yunke.repository.model.HomeFunctionItem p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public synthetic WorkTool(String p7, String p8, int p9, boolean p10, com.yunke.repository.model.HomeFunctionItem p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 8) != 0) {
            p10 = 1;
        }
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        this(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.model.WorkTool g(com.yunke.helper.ui.newMain.model.WorkTool p0, String p1, String p2, int p3, boolean p4, com.yunke.repository.model.HomeFunctionItem p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.e;
        }
        return p0.f(p1, p2, p3, p4, p5);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final int c()
    {
        return this.c;
    }

    public final boolean d()
    {
        return this.d;
    }

    public final com.yunke.repository.model.HomeFunctionItem e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.model.WorkTool)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.model.WorkTool) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.model.WorkTool) p5).b)) {
                        if (this.c == ((com.yunke.helper.ui.newMain.model.WorkTool) p5).c) {
                            if (this.d == ((com.yunke.helper.ui.newMain.model.WorkTool) p5).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.model.WorkTool) p5).e)) {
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
            return 1;
        }
    }

    public final com.yunke.helper.ui.newMain.model.WorkTool f(String p8, String p9, int p10, boolean p11, com.yunke.repository.model.HomeFunctionItem p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        return new com.yunke.helper.ui.newMain.model.WorkTool(p8, p9, p10, p11, p12);
    }

    public final boolean h()
    {
        return this.d;
    }

    public int hashCode()
    {
        int v0_1 = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Integer.hashCode(this.c));
        int v1_1 = this.d;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        int v1_3;
        int v0_4 = (((v0_1 * 31) + v1_1) * 31);
        int v1_2 = this.e;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        return (v0_4 + v1_3);
    }

    public final com.yunke.repository.model.HomeFunctionItem i()
    {
        return this.e;
    }

    public final int j()
    {
        return this.c;
    }

    public final String k()
    {
        return this.a;
    }

    public final String l()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        int v2 = this.c;
        boolean v3 = this.d;
        com.yunke.repository.model.HomeFunctionItem v4 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("WorkTool(id=");
        v5_1.append(v0_0);
        v5_1.append(", name=");
        v5_1.append(v1);
        v5_1.append(", iconRes=");
        v5_1.append(v2);
        v5_1.append(", enabled=");
        v5_1.append(v3);
        v5_1.append(", function=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
