package com.yunke.aivoicerecorder.widget;
public abstract class a {

    public static boolean a(android.content.Context p3)
    {
        int v3_2;
        z4.j.f("context", p3);
        int v3_4 = android.appwidget.AppWidgetManager.getInstance(p3).getAppWidgetIds(new android.content.ComponentName(p3, com.yunke.aivoicerecorder.widget.RecorderWidgetProvider));
        z4.j.e("getAppWidgetIds(...)", v3_4);
        if (v3_4.length != 0) {
            v3_2 = 0;
        } else {
            v3_2 = 1;
        }
        return (v3_2 ^ 1);
    }

    public static boolean b(android.content.Context p6)
    {
        z4.j.f("context", p6);
        String v0_3 = android.appwidget.AppWidgetManager.getInstance(p6);
        String v1_4 = new android.content.ComponentName(p6, com.yunke.aivoicerecorder.widget.RecorderWidgetProvider);
        boolean v2_1 = v0_3.isRequestPinAppWidgetSupported();
        int v5 = 0;
        android.app.PendingIntent vtmp3 = android.app.PendingIntent.getBroadcast(p6, 0, new android.content.Intent(p6, com.yunke.aivoicerecorder.widget.RecorderWidgetProvider$PinResultReceiver), 201326592);
        if ((v2_1) && (v0_3.requestPinAppWidget(v1_4, 0, vtmp3))) {
            v5 = 1;
        }
        String v6_4 = java.util.Arrays.toString(v0_3.getAppWidgetIds(v1_4));
        z4.j.e("toString(...)", v6_4);
        String v0_4 = new StringBuilder("requestPin supported=");
        v0_4.append(v2_1);
        v0_4.append(" ok=");
        v0_4.append(v5);
        v0_4.append(" boundIds=");
        v0_4.append(v6_4);
        android.util.Log.w("RecorderWidget", v0_4.toString());
        return v5;
    }
}
