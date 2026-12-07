package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingEmployeeChooseEvent$FinishWithResult implements com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent {
    public static final int e;
    private final String a;
    private final String b;
    private final String c;
    private final String d;

    static HostingEmployeeChooseEvent$FinishWithResult()
    {
        return;
    }

    public HostingEmployeeChooseEvent$FinishWithResult(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "robotName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "robotType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "robotDesc");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult f(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult p0, String p1, String p2, String p3, String p4, int p5, Object p6)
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

    public final String a()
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

    public final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult e(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "robotName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "robotType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "robotDesc");
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult) p5).d)) {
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
        return this.d;
    }

    public final String h()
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
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("FinishWithResult(robotId=");
        v4_1.append(v0_0);
        v4_1.append(", robotName=");
        v4_1.append(v1);
        v4_1.append(", robotType=");
        v4_1.append(v2);
        v4_1.append(", robotDesc=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
