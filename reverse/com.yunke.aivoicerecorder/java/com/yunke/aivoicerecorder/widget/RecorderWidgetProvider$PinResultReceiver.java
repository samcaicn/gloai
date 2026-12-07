package com.yunke.aivoicerecorder.widget;
public final class RecorderWidgetProvider$PinResultReceiver extends android.content.BroadcastReceiver {

    public RecorderWidgetProvider$PinResultReceiver()
    {
        return;
    }

    public final void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        android.widget.Toast v2_1;
        z4.j.f("context", p3);
        z4.j.f("intent", p4);
        if (this.getResultCode() != -1) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        android.widget.Toast v2_2;
        String v4_2 = new StringBuilder("pin result ok=");
        v4_2.append(v2_1);
        android.util.Log.w("RecorderWidget", v4_2.toString());
        if (v2_1 == null) {
            v2_2 = "未完成添加，可长按桌面空白处手动添加";
        } else {
            v2_2 = "已添加到桌面";
        }
        android.widget.Toast.makeText(p3, v2_2, 0).show();
        return;
    }
}
