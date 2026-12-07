package com.yunke.helper.ui.tiktok;
public final class TiktokTokerVideoCityActivity$bindListener$3$1 implements com.yunke.helper.citypicker.adapter.b {
    final synthetic com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity a;

    TiktokTokerVideoCityActivity$bindListener$3$1(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p3, y2.a p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "data");
        android.widget.TextView v3_6 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        int v0_0 = 0;
        if (v3_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_6 = 0;
        }
        v3_6.tvPostion.setText(p4.b());
        android.widget.TextView v3_3 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v3_3 != null) {
            v0_0 = v3_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_0.tvPostion.setTextColor(androidx.core.content.ContextCompat.getColor(this.a, 2131100632));
        return;
    }

    public void b()
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.i0(this.a);
        return;
    }

    public void onCancel()
    {
        return;
    }
}
