package com.yunke.rpa.activity;
public final class ActivityInfoProvider implements com.yunke.rpa.accessibilty.AccessibilityDelegate {
    private final android.content.Context a;
    private final String b;
    private final android.content.pm.PackageManager c;
    private volatile String d;
    private volatile String e;

    public ActivityInfoProvider(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        this.b = com.yunke.rpa.activity.ActivityInfoProvider.getSimpleName();
        String v2_2 = p2.getPackageManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "context.packageManager");
        this.c = v2_2;
        this.d = "";
        this.e = "";
        return;
    }

    private final boolean f(String p3)
    {
        try {
            this.c.getPackageInfo(p3, 0);
            return 1;
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }

    private final void g(CharSequence p6, CharSequence p7)
    {
        if (p6 != null) {
            com.yunke.util.LogUtils v0_2 = p6.toString();
            if (p7 == null) {
                p7 = "";
            }
            String v7_2 = p7.toString();
            if (this.f(v0_2)) {
                this.d = p6.toString();
                this.e = v7_2;
            }
            String v1 = this.d;
            String v2 = this.e;
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("setLatestComponent: ");
            v3_1.append(p6);
            v3_1.append("/");
            v3_1.append(v7_2);
            v3_1.append(" ");
            v3_1.append(v1);
            v3_1.append("/");
            v3_1.append(v2);
            com.yunke.util.LogUtils.a.c(v3_1.toString());
            return;
        } else {
            return;
        }
    }

    public void a(android.accessibilityservice.AccessibilityService p7, android.view.accessibility.AccessibilityEvent p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "event");
        CharSequence v1_6 = android.view.accessibility.AccessibilityEvent.eventTypeToString(p8.getEventType());
        int v2_0 = p8.getPackageName();
        CharSequence v3 = p8.getClassName();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("onAccessibilityEvent  eventType=");
        v4_1.append(v1_6);
        v4_1.append(";");
        v4_1.append(v2_0);
        v4_1.append(";");
        v4_1.append(v3);
        com.yunke.util.LogUtils.a.c(v4_1.toString());
        if ((p8.getEventType() == 32) || (p8.getEventType() == 32)) {
            java.util.Iterator v7_1 = p7.getWindows();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "service.windows");
            java.util.Iterator v7_2 = v7_1.iterator();
            while (v7_2.hasNext()) {
                CharSequence v0_8 = ((android.view.accessibility.AccessibilityWindowInfo) v7_2.next());
                if ((v0_8.getId() == p8.getWindowId()) && (v0_8.isFocused())) {
                    this.g(p8.getPackageName(), p8.getClassName());
                }
            }
        }
        return;
    }

    public java.util.Set b()
    {
        return 0;
    }

    public final String c()
    {
        return this.e;
    }

    public final String d()
    {
        return this.d;
    }

    public final String e()
    {
        return this.b;
    }

    public String getPackageName()
    {
        return 0;
    }
}
