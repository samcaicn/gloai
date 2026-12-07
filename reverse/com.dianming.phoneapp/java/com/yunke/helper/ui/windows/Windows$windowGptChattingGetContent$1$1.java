package com.yunke.helper.ui.windows;
public final class Windows$windowGptChattingGetContent$1$1 implements com.hjq.window.n$d {
    private android.graphics.drawable.AnimationDrawable a;
    private android.content.BroadcastReceiver b;
    final synthetic com.hjq.window.n c;

    Windows$windowGptChattingGetContent$1$1(com.hjq.window.n p1)
    {
        this.c = p1;
        return;
    }

    public void b(com.hjq.window.n p2)
    {
        super.b(p2);
        android.content.BroadcastReceiver v2_1 = this.a;
        if (v2_1 != null) {
            v2_1.stop();
        }
        android.content.BroadcastReceiver v2_2 = this.b;
        if (v2_2 != null) {
            androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(com.yunke.helper.UiApp.mContext).unregisterReceiver(v2_2);
        }
        return;
    }

    public void d(com.hjq.window.n p12)
    {
        super.d(p12);
        if (p12 != null) {
            androidx.localbroadcastmanager.content.LocalBroadcastManager v0_16 = ((android.widget.ImageView) p12.n(2131363351));
            String v2_4 = this.c.p();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "imageView");
            com.yunke.common.util.GlideUtils.a.j(v2_4, 2131232214, v0_16);
            this.b = new com.yunke.helper.ui.windows.Windows$windowGptChattingGetContent$1$1$onWindowShow$1(((androidx.constraintlayout.widget.Group) p12.n(2131362072)), ((androidx.constraintlayout.widget.Group) p12.n(2131363301)), p12, ((android.widget.TextView) p12.n(2131365517)), ((android.widget.TextView) p12.n(2131365721)), ((com.google.android.material.progressindicator.LinearProgressIndicator) p12.n(2131363920)), ((androidx.constraintlayout.widget.ConstraintLayout) p12.n(2131362294)), ((com.lihang.ShadowLayout) p12.n(2131361977)), ((android.widget.TextView) p12.n(2131366050)));
        }
        android.content.BroadcastReceiver v12_1 = this.b;
        if (v12_1 != null) {
            androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(com.yunke.helper.UiApp.mContext).registerReceiver(v12_1, new android.content.IntentFilter("window.console.gpt.chatting"));
        }
        return;
    }

    public void e(com.hjq.window.n p1)
    {
        super.e(p1);
        android.graphics.drawable.AnimationDrawable v1_1 = this.a;
        if (v1_1 != null) {
            v1_1.stop();
        }
        return;
    }

    public final android.content.BroadcastReceiver f()
    {
        return this.b;
    }

    public final void g(android.content.BroadcastReceiver p1)
    {
        this.b = p1;
        return;
    }
}
