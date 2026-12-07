package com.yunke.helper.enums;
public final class HomeIntelligentAssistantFunctionModel {
    public static final int e = 8;
    private com.yunke.helper.enums.HomeIntelligentAssistantFunctionType a;
    private String b;
    private int c;
    private boolean d;

    static HomeIntelligentAssistantFunctionModel()
    {
        return;
    }

    public HomeIntelligentAssistantFunctionModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public HomeIntelligentAssistantFunctionModel(com.yunke.helper.enums.HomeIntelligentAssistantFunctionType p2, String p3, int p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "functionType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "functionName");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public synthetic HomeIntelligentAssistantFunctionModel(com.yunke.helper.enums.HomeIntelligentAssistantFunctionType p1, String p2, int p3, boolean p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p1 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.c;
        }
        if ((p5 & 2) != 0) {
            p2 = "";
        }
        if ((p5 & 4) != 0) {
            p3 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.c.c();
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel f(com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel p0, com.yunke.helper.enums.HomeIntelligentAssistantFunctionType p1, String p2, int p3, boolean p4, int p5, Object p6)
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

    public final com.yunke.helper.enums.HomeIntelligentAssistantFunctionType a()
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

    public final com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel e(com.yunke.helper.enums.HomeIntelligentAssistantFunctionType p2, String p3, int p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "functionType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "functionName");
        return new com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel)) {
                if (this.a == ((com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel) p5).b)) {
                        if (this.c == ((com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel) p5).c) {
                            if (this.d == ((com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel) p5).d) {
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

    public final boolean g()
    {
        return this.d;
    }

    public final int h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int v0_1 = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Integer.hashCode(this.c));
        int v1_1 = this.d;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        return ((v0_1 * 31) + v1_1);
    }

    public final String i()
    {
        return this.b;
    }

    public final com.yunke.helper.enums.HomeIntelligentAssistantFunctionType j()
    {
        return this.a;
    }

    public final void k(boolean p1)
    {
        this.d = p1;
        return;
    }

    public final void l(int p1)
    {
        this.c = p1;
        return;
    }

    public final void m(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void n(com.yunke.helper.enums.HomeIntelligentAssistantFunctionType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        int v2 = this.c;
        boolean v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("HomeIntelligentAssistantFunctionModel(functionType=");
        v4_1.append(v0_0);
        v4_1.append(", functionName=");
        v4_1.append(v1);
        v4_1.append(", functionLogo=");
        v4_1.append(v2);
        v4_1.append(", functionIsOpen=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
