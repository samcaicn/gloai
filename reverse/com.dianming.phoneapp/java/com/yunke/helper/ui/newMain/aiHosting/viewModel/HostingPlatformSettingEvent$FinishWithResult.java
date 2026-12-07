package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingPlatformSettingEvent$FinishWithResult implements com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent {
    public static final int d;
    private final String a;
    private final String b;
    private final String c;

    static HostingPlatformSettingEvent$FinishWithResult()
    {
        return;
    }

    public HostingPlatformSettingEvent$FinishWithResult(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msgReplyConfigs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "occlusionStatus");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult e(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult p0, String p1, String p2, String p3, int p4, Object p5)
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

    public final String b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult d(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msgReplyConfigs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "occlusionStatus");
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult) p5).c)) {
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

    public final String f()
    {
        return this.b;
    }

    public final String g()
    {
        return this.c;
    }

    public final String h()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("FinishWithResult(platform=");
        v3_1.append(v0_0);
        v3_1.append(", msgReplyConfigs=");
        v3_1.append(v1);
        v3_1.append(", occlusionStatus=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
