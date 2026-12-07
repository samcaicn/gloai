package com.dianming.phoneapp;
public class MyAccessibilityService extends android.accessibilityservice.AccessibilityService {
    public static final com.dianming.phoneapp.MyAccessibilityService$Companion Companion;
    private static final String TAG;
    private static com.dianming.phoneapp.MyAccessibilityService instance;
    private static final java.util.TreeMap mDelegates;
    private long lastScrolledTime;

    static MyAccessibilityService()
    {
        com.dianming.phoneapp.MyAccessibilityService.Companion = new com.dianming.phoneapp.MyAccessibilityService$Companion(0);
        com.dianming.phoneapp.MyAccessibilityService.TAG = "AccessibilityService";
        com.dianming.phoneapp.MyAccessibilityService.mDelegates = new java.util.TreeMap();
        return;
    }

    public MyAccessibilityService()
    {
        return;
    }

    public static synthetic void a(String p0, String p1)
    {
        com.dianming.phoneapp.MyAccessibilityService.onServiceConnected$lambda$0(p0, p1);
        return;
    }

    public static final synthetic com.dianming.phoneapp.MyAccessibilityService access$getInstance$cp()
    {
        return com.dianming.phoneapp.MyAccessibilityService.instance;
    }

    public static final synthetic java.util.TreeMap access$getMDelegates$cp()
    {
        return com.dianming.phoneapp.MyAccessibilityService.mDelegates;
    }

    public static final void addDelegate(int p1, com.yunke.rpa.accessibilty.AccessibilityDelegate p2)
    {
        com.dianming.phoneapp.MyAccessibilityService.Companion.a(p1, p2);
        return;
    }

    private static final void onServiceConnected$lambda$0(String p1, String p2)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(p1, "AssistProvider")) {
            com.yunke.util.j.a(p1, p2);
        }
        return;
    }

    public void onAccessibilityEvent(android.view.accessibility.AccessibilityEvent p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "event");
        m3.c.a = this;
        com.yunke.dispatcher.manager.AssistProviderManager.get().notifyEvent(p9);
        if ((p9.getEventType() != 2048) && (!com.yunke.common.utils.b0.b("key_usage_permissions", 0))) {
            if (p9.getEventType() == 32) {
                m3.d.a().d(p9);
            }
            if (p9.getEventType() == 1) {
                com.yunke.util.j.a("监听状态", "重置闲置时间");
                com.yunke.common.utils.b0.r("key_play_last_time", System.currentTimeMillis());
            }
            p9.getEventType();
            String v1_6 = android.view.accessibility.AccessibilityEvent.eventTypeToString(p9.getEventType());
            com.yunke.rpa.accessibilty.AccessibilityDelegate v2_0 = p9.getPackageName();
            boolean v3_3 = p9.getClassName();
            String v4_0 = com.dianming.phoneapp.MyAccessibilityService.mDelegates;
            Integer v5_2 = v4_0.size();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("onAccessibilityEvent=");
            v6_1.append(v1_6);
            v6_1.append(" ; ");
            v6_1.append(v2_0);
            v6_1.append(" ; ");
            v6_1.append(v3_3);
            v6_1.append(" ");
            v6_1.append(v5_2);
            v6_1.append(" ");
            com.yunke.util.LogUtils.a.c(v6_1.toString());
            java.util.Iterator v0_11 = v4_0.entrySet().iterator();
            while (v0_11.hasNext()) {
                com.yunke.rpa.accessibilty.AccessibilityDelegate v2_6 = ((com.yunke.rpa.accessibilty.AccessibilityDelegate) ((java.util.Map$Entry) v0_11.next()).getValue());
                String v4_1 = v2_6.b();
                Integer v5_3 = v2_6.getPackageName();
                StringBuilder v6_3 = new StringBuilder();
                v6_3.append("onAccessibilityEvent delegate eventTypes=");
                v6_3.append(v4_1);
                v6_3.append(" packageName= ");
                v6_3.append(v5_3);
                v6_3.append(" ");
                com.yunke.util.LogUtils.a.c(v6_3.toString());
                boolean v3_5 = v2_6.b();
                String v4_4 = v2_6.getPackageName();
                if ((v3_5) || (v4_4 != null)) {
                    if ((v3_5) && ((v3_5.contains(Integer.valueOf(p9.getEventType()))) && (kotlin.jvm.internal.Intrinsics.areEqual(v4_4, p9.getPackageName())))) {
                        v2_6.a(this, p9);
                    }
                } else {
                    v2_6.a(this, p9);
                }
            }
        }
        return;
    }

    public void onDestroy()
    {
        com.dianming.phoneapp.MyAccessibilityService.instance = 0;
        super.onDestroy();
        return;
    }

    public void onInterrupt()
    {
        return;
    }

    protected void onServiceConnected()
    {
        com.dianming.phoneapp.MyAccessibilityService.instance = this;
        org.greenrobot.eventbus.EventBus v0_0 = com.dianming.phoneapp.MyAccessibilityService.TAG;
        com.yunke.util.j.a(v0_0, "AccessibilityService: 获取权限");
        com.yunke.common.event.AccServiceConnectedEvent v1_7 = this.getServiceInfo();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("onServiceConnected: ");
        v2_1.append(v1_7);
        com.yunke.util.j.a(v0_0, v2_1.toString());
        com.yunke.util.j.a(v0_0, "AccessibilityService connected...");
        com.yunke.dispatcher.manager.AssistProviderManager.get().init(this, new com.dianming.phoneapp.a());
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.AccServiceConnectedEvent());
        super.onServiceConnected();
        return;
    }

    public boolean onUnbind(android.content.Intent p3)
    {
        com.yunke.util.j.a(com.dianming.phoneapp.MyAccessibilityService.TAG, "AccessibilityService: 权限丢失");
        com.yunke.util.WorkPhonePermissionsUtil v0_1 = com.yunke.util.WorkPhonePermissionsUtil.a;
        v0_1.c(this);
        v0_1.d(this);
        v0_1.b(this);
        return super.onUnbind(p3);
    }
}
