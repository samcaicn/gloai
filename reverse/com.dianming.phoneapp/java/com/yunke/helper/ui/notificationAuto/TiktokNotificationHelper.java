package com.yunke.helper.ui.notificationAuto;
public final class TiktokNotificationHelper {
    public static final com.yunke.helper.ui.notificationAuto.TiktokNotificationHelper a;
    private static java.util.HashMap b;
    private static String c;
    public static final int d;

    static TiktokNotificationHelper()
    {
        com.yunke.helper.ui.notificationAuto.TiktokNotificationHelper.a = new com.yunke.helper.ui.notificationAuto.TiktokNotificationHelper();
        com.yunke.helper.ui.notificationAuto.TiktokNotificationHelper.b = new java.util.HashMap();
        com.yunke.helper.ui.notificationAuto.TiktokNotificationHelper.d = 8;
        return;
    }

    private TiktokNotificationHelper()
    {
        return;
    }

    private final void a()
    {
        try {
            com.hjq.window.n.k();
            String v1_1 = com.yunke.helper.script.Script.a;
            v1_1.z();
            v1_1.b0();
            Thread.sleep(1000);
            com.yunke.util.j.c("closeAll", "---closeWindow3--");
            return;
        } catch (Exception) {
            com.yunke.util.j.c("closeAll", "---closeWindow2--");
            return;
        }
    }

    public final android.service.notification.StatusBarNotification b(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "note");
        java.util.HashMap v0_3 = new StringBuilder();
        v0_3.append("getSbn--:");
        v0_3.append(p3);
        com.yunke.util.j.d(v0_3.toString());
        return ((android.service.notification.StatusBarNotification) com.yunke.helper.ui.notificationAuto.TiktokNotificationHelper.b.get(p3));
    }

    public final void c(android.content.Context p5, android.service.notification.StatusBarNotification p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "sbn");
        String v0_4 = com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.getTiktokMessageType(p6);
        if ((v0_4 != null) && ((!android.text.TextUtils.isEmpty(v0_4.getTitle())) && (!android.text.TextUtils.isEmpty(v0_4.getMessage())))) {
            String v1_4 = com.yunke.util.GsonUtils.a.d(v0_4);
            Integer v2_1 = new StringBuilder();
            v2_1.append("TiktokNotificationHelper--entity--");
            v2_1.append(v1_4);
            com.yunke.util.j.d(v2_1.toString());
            String v1_6 = v0_4.getType();
            if ((v1_6 != null) && (v1_6.intValue() == 1)) {
                Integer v2_3 = v0_4.getTitle();
                if (v2_3 == null) {
                    v2_3 = "";
                }
                com.yunke.helper.ui.notificationAuto.TiktokNotificationHelper.b.put(v2_3, p6);
                android.content.Intent v6_2 = new android.content.Intent(p5, com.yunke.helper.ui.notificationAuto.TiktokNotificationSendAutoService);
                v6_2.putExtra("note", v0_4.getTitle());
                v6_2.putExtra("message", v0_4.getMessage());
                v6_2.putExtra("type", v0_4.getType());
                v6_2.putExtra("time", v0_4.getSendTime());
                v6_2.putExtra("popType", "sendMsg");
                v6_2.putExtra("appType", "tiktokType");
                p5.startService(v6_2);
            }
        }
        return;
    }

    public final void d(android.content.Context p3, String p4, java.util.List p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "noteName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "getMessage");
        try {
            kotlin.jvm.internal.Ref$ObjectRef v0_1 = new StringBuilder();
            v0_1.append("TiktokNotificationSendAutoService:");
            v0_1.append(p4);
            com.yunke.util.LogUtils.a.c(v0_1.toString());
        } catch (com.yunke.helper.script.Script v3_5) {
            com.yunke.helper.script.Script v3_6 = v3_5.getMessage();
            String v5_2 = new StringBuilder();
            v5_2.append("-------");
            v5_2.append(v3_6);
            com.yunke.util.LogUtils.a.c(v5_2.toString());
            return;
        }
        if (com.yunke.helper.task.TaskId.get().mCurrentId != -1) {
            return;
        } else {
            com.yunke.helper.script.Script v3_4 = com.yunke.helper.script.Script.a;
            if ((v3_4.o()) || (p5.isEmpty())) {
                return;
            } else {
                this.a();
                kotlin.jvm.internal.Ref$ObjectRef v0_7 = new kotlin.jvm.internal.Ref$ObjectRef();
                java.util.List v1_2 = new java.util.ArrayList();
                v0_7.element = v1_2;
                ((java.util.List) v1_2).add(p4);
                v3_4.D(new com.yunke.helper.ui.notificationAuto.TiktokNotificationHelper$sendMessage$1(v0_7, p5, p6), "抖音发私信");
                return;
            }
        }
    }
}
