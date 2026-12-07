package com.yunke.helper.ui.windows;
public final class Windows$windowTaskExecuteLog$1$1 implements com.hjq.window.n$d {
    private android.content.BroadcastReceiver a;
    final synthetic String b;
    final synthetic boolean c;
    final synthetic com.hjq.window.n d;

    Windows$windowTaskExecuteLog$1$1(String p1, boolean p2, com.hjq.window.n p3)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        return;
    }

    public void b(com.hjq.window.n p2)
    {
        super.b(p2);
        com.yunke.util.j.a(com.yunke.helper.ui.windows.Windows.a.t(), "windowTaskExecuteLog onWindowCancel");
        android.content.BroadcastReceiver v2_3 = this.a;
        if (v2_3 != null) {
            androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(com.yunke.helper.UiApp.mContext).unregisterReceiver(v2_3);
        }
        return;
    }

    public void d(com.hjq.window.n p6)
    {
        com.google.android.material.progressindicator.LinearProgressIndicator v2_4;
        super.d(p6);
        android.content.IntentFilter v0_4 = com.yunke.helper.ui.windows.Windows.a.t();
        String v1_0 = 0;
        if (p6 == null) {
            v2_4 = 0;
        } else {
            v2_4 = 1;
        }
        com.yunke.helper.ui.windows.Windows$windowTaskExecuteLog$1$1$onWindowShow$1 v3_8 = new StringBuilder();
        v3_8.append("windowTaskExecuteLog onWindowShow ");
        v3_8.append(v2_4);
        com.yunke.util.j.a(v0_4, v3_8.toString());
        if (p6 != null) {
            android.content.IntentFilter v0_3 = ((android.widget.TextView) p6.n(2131363544));
            com.google.android.material.progressindicator.LinearProgressIndicator v2_3 = ((com.google.android.material.progressindicator.LinearProgressIndicator) p6.n(2131364048));
            v0_3.setText(this.b);
            if (!this.c) {
                v1_0 = 8;
            }
            v2_3.setVisibility(v1_0);
            androidx.localbroadcastmanager.content.LocalBroadcastManager v6_2 = ((androidx.recyclerview.widget.RecyclerView) p6.n(2131364434));
            String v1_3 = new com.yunke.helper.ui.windows.adapter.TaskExecuteLogAdapter();
            v1_3.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.SlideInBottom);
            v6_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.d.p()));
            v6_2.setAdapter(v1_3);
            com.yunke.helper.ui.windows.Windows$windowTaskExecuteLog$1$1$onWindowShow$1 v3_6 = new com.yunke.helper.ui.windows.Windows$windowTaskExecuteLog$1$1$onWindowShow$1(v1_3, v2_3, v0_3, v6_2);
            this.a = v3_6;
            androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(com.yunke.helper.UiApp.mContext).registerReceiver(v3_6, new android.content.IntentFilter("window.console.log.update"));
        }
        return;
    }

    public void e(com.hjq.window.n p2)
    {
        super.e(p2);
        com.yunke.util.j.a(com.yunke.helper.ui.windows.Windows.a.t(), "windowTaskExecuteLog onWindowRecycle");
        return;
    }

    public final android.content.BroadcastReceiver f()
    {
        return this.a;
    }

    public final void g(android.content.BroadcastReceiver p1)
    {
        this.a = p1;
        return;
    }
}
