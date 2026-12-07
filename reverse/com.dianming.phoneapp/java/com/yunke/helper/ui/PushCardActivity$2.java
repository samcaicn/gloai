package com.yunke.helper.ui;
 class PushCardActivity$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.PushCardActivity a;

    PushCardActivity$2(com.yunke.helper.ui.PushCardActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        String v5_3 = ((com.yunke.common.net.entity.GuestMyCardEntity) p5.getData());
        if (v5_3 != null) {
            com.yunke.common.utils.f.c(this.a);
            if (!android.text.TextUtils.isEmpty(v5_3.getHeadurl())) {
                com.yunke.helper.ui.PushCardActivity.Y(v5_3.getHeadurl());
                com.yunke.helper.ui.PushCardActivity.X();
                com.yunke.common.h.a().i(this.a, v5_3.getHeadurl(), com.yunke.helper.ui.PushCardActivity.N(this.a));
            }
            if (!android.text.TextUtils.isEmpty(v5_3.getQrcode())) {
                com.yunke.helper.ui.PushCardActivity.Z(v5_3.getQrcode());
                com.yunke.common.h.a().i(this.a, v5_3.getQrcode(), com.yunke.helper.ui.PushCardActivity.T(this.a));
            }
            android.widget.TextView v0_17;
            String v1_3 = "";
            if (android.text.TextUtils.isEmpty(v5_3.getWxcode())) {
                v0_17 = "";
            } else {
                try {
                    v0_17 = com.yunke.common.utils.d.b(v5_3.getWxcode());
                } catch (android.widget.TextView v0_18) {
                    android.util.Log.getStackTraceString(v0_18);
                }
            }
            if (!android.text.TextUtils.isEmpty(v5_3.getPhone())) {
                try {
                    v1_3 = com.yunke.common.utils.d.b(v5_3.getPhone());
                } catch (Exception v2_5) {
                    android.util.Log.getStackTraceString(v2_5);
                }
            }
            com.yunke.helper.ui.PushCardActivity.Q(this.a).setText(v0_17);
            com.yunke.helper.ui.PushCardActivity.O(this.a).setText(v1_3);
            com.yunke.helper.ui.PushCardActivity.P(this.a).setText(v5_3.getIntroduce());
            if ((!android.text.TextUtils.isEmpty(v5_3.getTag())) && (v5_3.getTag() != null)) {
                com.yunke.helper.ui.PushCardActivity.U(this.a).setText(v5_3.getTag());
            }
            if ((!android.text.TextUtils.isEmpty(v5_3.getIndustry())) && (v5_3.getIndustry() != null)) {
                com.yunke.helper.ui.PushCardActivity.V(this.a).setText(v5_3.getIndustry());
            }
            if ((!android.text.TextUtils.isEmpty(v5_3.getLocation())) && (v5_3.getLocation() != null)) {
                com.yunke.helper.ui.PushCardActivity.W(this.a).setText(v5_3.getLocation());
            }
            com.yunke.common.utils.f.a();
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
