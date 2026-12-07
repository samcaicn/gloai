package com.yunke.home.ui.dialog;
final class ChooseSinglePlatformDialog$initViews$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.dialog.ChooseSinglePlatformDialog this$0;

    public ChooseSinglePlatformDialog$initViews$2(com.yunke.home.ui.dialog.ChooseSinglePlatformDialog p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.api.live.model.LivePlatform) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.live.model.LivePlatform p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        com.yunke.home.ui.dialog.ChooseSinglePlatformDialog$a v0_2 = com.yunke.home.ui.dialog.ChooseSinglePlatformDialog.O(this.this$0);
        if (v0_2 != null) {
            v0_2.a(p2);
        }
        this.this$0.p();
        return;
    }
}
