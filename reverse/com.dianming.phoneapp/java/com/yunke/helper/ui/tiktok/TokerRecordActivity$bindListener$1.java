package com.yunke.helper.ui.tiktok;
public final class TokerRecordActivity$bindListener$1 implements com.hjq.bar.b {
    final synthetic com.yunke.helper.ui.tiktok.TokerRecordActivity a;

    TokerRecordActivity$bindListener$1(com.yunke.helper.ui.tiktok.TokerRecordActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.hjq.bar.TitleBar p5)
    {
        com.yunke.helper.ui.tiktok.TokerRecordActivity v5_2 = com.yunke.helper.ui.tiktok.TokerRecordActivity.L(this.a);
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        if (!v5_2.ivL.isSelected()) {
            com.yunke.helper.ui.tiktok.TokerRecordActivity v5_1 = this.a;
            android.content.Intent v0_1 = new android.content.Intent();
            com.yunke.helper.ui.tiktok.TokerRecordActivity v1 = this.a;
            v0_1.putExtra("url", "https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-video/185.mp4");
            v0_1.setClass(v1, com.yunke.material.PlayVideoActivity);
            v5_1.startActivity(v0_1);
            return;
        } else {
            com.yunke.helper.ui.tiktok.TokerRecordActivity.T(this.a);
            return;
        }
    }

    public void onLeftClick(com.hjq.bar.TitleBar p1)
    {
        this.a.finish();
        return;
    }
}
