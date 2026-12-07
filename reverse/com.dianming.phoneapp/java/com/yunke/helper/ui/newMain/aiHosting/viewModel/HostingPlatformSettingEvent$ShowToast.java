package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingPlatformSettingEvent$ShowToast implements com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent {
    public static final int b;
    private final String a;

    static HostingPlatformSettingEvent$ShowToast()
    {
        return;
    }

    public HostingPlatformSettingEvent$ShowToast(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        this.a = p2;
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$ShowToast c(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$ShowToast p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.a;
        }
        return p0.b(p1);
    }

    public final String a()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$ShowToast b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$ShowToast(p2);
    }

    public final String d()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$ShowToast)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$ShowToast) p4).a)) {
                    return 1;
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

    public int hashCode()
    {
        return this.a.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ShowToast(message=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
