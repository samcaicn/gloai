package com.yunke.helper.receiver;
public class PageShowBroadcastReceiver extends android.content.BroadcastReceiver {
    public static final int a;

    static PageShowBroadcastReceiver()
    {
        return;
    }

    public PageShowBroadcastReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        if ((p3 != null) && (p2 != null)) {
            try {
                p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity));
            } catch (kotlin.Unit v2_2) {
                kotlin.Unit v2_3 = v2_2.getMessage();
                String v3_2 = new StringBuilder();
                v3_2.append("解了");
                v3_2.append(v2_3);
                com.yunke.util.j.c("wxz", v3_2.toString());
            }
        }
        return;
    }
}
