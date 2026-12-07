package com.yunke.home.ui;
public final class MainActivity$a extends android.content.BroadcastReceiver {
    public final synthetic com.yunke.home.ui.MainActivity a;

    public MainActivity$a(com.yunke.home.ui.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        p2 = 0;
        if (p3 != 0) {
            p2 = p3.getBooleanExtra("token_invalid", 0);
        }
        int v3_1;
        if (p3 == 0) {
            v3_1 = 0;
        } else {
            v3_1 = p3.getStringExtra("message");
        }
        if (!p2) {
            com.yunke.home.ui.MainActivity.s(this.a).I(v3_1);
            return;
        } else {
            com.yunke.home.ui.MainActivity.s(this.a).K(v3_1);
            return;
        }
    }
}
