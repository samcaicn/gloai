package com.yunke.helper.accessibility;
public final class WhatsAppAccessibilityService implements com.yunke.rpa.accessibilty.AccessibilityDelegate {
    public static final int a;

    static WhatsAppAccessibilityService()
    {
        return;
    }

    public WhatsAppAccessibilityService()
    {
        return;
    }

    public void a(android.accessibilityservice.AccessibilityService p5, android.view.accessibility.AccessibilityEvent p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "event");
        String v0_3 = android.view.accessibility.AccessibilityEvent.eventTypeToString(p6.getEventType());
        CharSequence v1 = p6.getPackageName();
        String v6_1 = p6.getClassName();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("onAccessibilityEvent  eventType=");
        v2_1.append(v0_3);
        v2_1.append(";");
        v2_1.append(v1);
        v2_1.append(";");
        v2_1.append(v6_1);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        return;
    }

    public java.util.Set b()
    {
        return kotlin.collections.SetsKt.setOf(Integer.valueOf(32));
    }

    public String getPackageName()
    {
        return "com.whatsapp";
    }
}
