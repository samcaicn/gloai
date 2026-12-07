package com.yunke.helper.ui.tiktok;
public final class TokerRecordCityActivity$bindListener$1 implements com.hjq.bar.b {
    final synthetic com.yunke.helper.ui.tiktok.TokerRecordCityActivity a;

    TokerRecordCityActivity$bindListener$1(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.hjq.bar.TitleBar p5)
    {
        com.yunke.helper.ui.tiktok.TokerRecordCityActivity v5_2 = com.yunke.helper.ui.tiktok.TokerRecordCityActivity.M(this.a);
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        if (!v5_2.ivL.isSelected()) {
            com.yunke.helper.ui.tiktok.TokerRecordCityActivity v5_1 = this.a;
            android.content.Intent v0_1 = new android.content.Intent();
            com.yunke.helper.ui.tiktok.TokerRecordCityActivity v1 = this.a;
            v0_1.putExtra("url", "https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-video/168.mp4");
            v0_1.setClass(v1, com.yunke.material.PlayVideoActivity);
            v5_1.startActivity(v0_1);
            return;
        } else {
            com.yunke.helper.ui.tiktok.TokerRecordCityActivity.U(this.a);
            return;
        }
    }

    public void onLeftClick(com.hjq.bar.TitleBar p1)
    {
        this.a.finish();
        return;
    }
}
