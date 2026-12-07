package com.yunke.helper.ui.newMain.aiHosting.model;
public final class HostingIdleDuration$Companion {

    private HostingIdleDuration$Companion()
    {
        return;
    }

    public synthetic HostingIdleDuration$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration a(int p6)
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration[] v0 = com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.values();
        int v2 = 0;
        while (v2 < v0.length) {
            int v3 = v0[v2];
            if (v3.c() != p6) {
                v2++;
            }
            if (v3 != 0) {
                return v3;
            } else {
                return com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.f;
            }
        }
        v3 = 0;
    }
}
