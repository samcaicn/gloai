package com.yunke.aivoicerecorder.widget;
public final class RecorderWidgetProvider extends android.appwidget.AppWidgetProvider {
    public static final synthetic int a;

    public RecorderWidgetProvider()
    {
        return;
    }

    public final void onDeleted(android.content.Context p1, int[] p2)
    {
        z4.j.f("context", p1);
        z4.j.f("ids", p2);
        return;
    }

    public final void onUpdate(android.content.Context p10, android.appwidget.AppWidgetManager p11, int[] p12)
    {
        z4.j.f("context", p10);
        z4.j.f("manager", p11);
        z4.j.f("ids", p12);
        int v9_3 = p12.length;
        int v1 = 0;
        while (v1 < v9_3) {
            int v2 = p12[v1];
            android.widget.RemoteViews v3_1 = new android.widget.RemoteViews(p10.getPackageName(), 2131427433);
            android.app.PendingIntent v4_2 = new android.content.Intent(p10, com.yunke.aivoicerecorder.MainActivity);
            v4_2.putExtra("extra_open_record_entry", 1);
            v4_2.addFlags(805306368);
            int v5_4 = System.currentTimeMillis();
            StringBuilder v7_1 = new StringBuilder("record://");
            v7_1.append(v5_4);
            v4_2.setData(android.net.Uri.parse(v7_1.toString()));
            android.app.PendingIntent v4_3 = android.app.PendingIntent.getActivity(p10, 0, v4_2, 201326592);
            z4.j.e("getActivity(...)", v4_3);
            v3_1.setOnClickPendingIntent(2131231237, v4_3);
            p11.updateAppWidget(v2, v3_1);
            v1++;
        }
        return;
    }
}
