package com.yunke.helper.ui.wxcontacts.frag;
final class PersonalInformationFragment$bindLiveDate$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment a;

    PersonalInformationFragment$bindLiveDate$1(com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.db.table.WechatFriendInformationModel p8)
    {
        int v1_3 = com.yunke.util.GsonUtils.a.d(p8);
        String v2_2 = new StringBuilder();
        v2_2.append("--------数据 frag=");
        v2_2.append(v1_3);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        if (p8 != null) {
            android.widget.TextView v0_2 = com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment.m(this.a);
            int v1_2 = 0;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            String v3_3;
            android.widget.TextView v0_3 = v0_2.tvPhone;
            String v5 = "";
            if (com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment.n(this.a).e() != 1) {
                v3_3 = p8.getFriendPhone();
                if (v3_3 == null) {
                    v3_3 = "";
                }
            } else {
                String v3_4 = this.a;
                String v6 = p8.getFriendPhone();
                if (v6 == null) {
                    v6 = "";
                }
                v3_3 = v3_4.q(v6);
            }
            v0_3.setText(v3_3);
            android.widget.TextView v0_5 = com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment.m(this.a);
            if (v0_5 != null) {
                v1_2 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            String v8_2;
            android.widget.TextView v0_6 = v1_2.tvWechat;
            if (com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment.n(this.a).e() != 1) {
                String v8_1 = p8.getFriendWxId();
                if (v8_1 != null) {
                    v5 = v8_1;
                }
                v8_2 = v5;
            } else {
                v8_2 = "******";
            }
            v0_6.setText(v8_2);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.db.table.WechatFriendInformationModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
