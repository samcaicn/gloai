package com.yunke.helper.ui.tiktok;
public final class TiktokTokerVideoActivity$initDialog$1 implements com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment$OnClickListener {
    final synthetic com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity a;

    TiktokTokerVideoActivity$initDialog$1(com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.g0(this.a).clear();
        if (!p2.isEmpty()) {
            com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.g0(this.a).addAll(p2);
            com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.e0(this.a);
            return;
        } else {
            com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.e0(this.a);
            return;
        }
    }
}
