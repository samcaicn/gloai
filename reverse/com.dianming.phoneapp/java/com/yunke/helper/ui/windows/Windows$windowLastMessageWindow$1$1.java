package com.yunke.helper.ui.windows;
public final class Windows$windowLastMessageWindow$1$1 implements com.hjq.window.n$d {
    private android.content.BroadcastReceiver a;
    private kotlinx.coroutines.Job b;

    Windows$windowLastMessageWindow$1$1()
    {
        return;
    }

    public void b(com.hjq.window.n p3)
    {
        super.b(p3);
        com.yunke.util.j.a(com.yunke.helper.ui.windows.Windows.a.t(), "windowTaskExecuteLog onWindowCancel");
        android.content.BroadcastReceiver v3_4 = this.b;
        if (v3_4 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v3_4, 0, 1, 0);
        }
        this.b = 0;
        android.content.BroadcastReceiver v3_2 = this.a;
        if (v3_2 != null) {
            androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(com.yunke.helper.UiApp.mContext).unregisterReceiver(v3_2);
            this.a = 0;
        }
        return;
    }

    public void d(com.hjq.window.n p8)
    {
        super.d(p8);
        if (p8 != null) {
            ((android.widget.TextView) p8.n(2131365575)).setText("正在获取中");
            this.b = kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.ui.windows.Windows$windowLastMessageWindow$1$1$onWindowShow$1(((android.widget.TextView) p8.n(2131365489)), 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public void e(com.hjq.window.n p2)
    {
        super.e(p2);
        com.yunke.util.j.a(com.yunke.helper.ui.windows.Windows.a.t(), "windowTaskExecuteLog onWindowRecycle");
        return;
    }
}
