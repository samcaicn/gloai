package com.yunke.helper.ui.tiktok;
public final class TiktokTokerVideoCityActivity$initPositionDialog$1 implements com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment$OnClickListener {
    final synthetic com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity a;

    TiktokTokerVideoCityActivity$initPositionDialog$1(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.j0(this.a).clear();
        if (!p2.isEmpty()) {
            com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.j0(this.a).addAll(p2);
            com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.m0(this.a);
            return;
        } else {
            com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.m0(this.a);
            return;
        }
    }
}
