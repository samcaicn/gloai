package com.yunke.helper.ui.home.frag;
final class HomeAddressFragment$bindLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.home.frag.HomeAddressFragment a;

    HomeAddressFragment$bindLiveData$2(com.yunke.helper.ui.home.frag.HomeAddressFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "it");
        if ((p5.booleanValue()) && (com.yunke.helper.ui.home.frag.HomeAddressFragment.t(this.a) <= 0)) {
            com.yunke.helper.ui.home.frag.HomeAddressFragment v5_1 = com.yunke.common.utils.b0.h("key_wechat_contacts_pull_cloud_data", "");
            com.yunke.helper.ui.home.frag.HomeAddressFragment v2_1 = new StringBuilder();
            v2_1.append("------拉去数据");
            v2_1.append(v5_1);
            com.yunke.util.LogUtils.a.c(v2_1.toString());
            if ((v5_1 == null) || ((android.text.TextUtils.isEmpty(v5_1)) || (!android.text.TextUtils.equals(v5_1, com.yunke.common.utils.e.K(new java.util.Date().getTime()))))) {
                com.yunke.helper.ui.home.frag.HomeAddressFragment v5_5 = com.yunke.helper.ui.home.frag.HomeAddressFragment.w(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_5);
                if (!v5_5.booleanValue()) {
                    com.yunke.helper.ui.home.frag.HomeAddressFragment v5_8 = com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog.c.a(com.yunke.helper.ui.home.frag.HomeAddressFragment.t(this.a));
                    v5_8.q(new com.yunke.helper.ui.home.frag.HomeAddressFragment$bindLiveData$2$1(this.a));
                    v5_8.show(this.a.getChildFragmentManager(), "");
                    com.yunke.helper.ui.home.frag.HomeAddressFragment.A(this.a, Boolean.TRUE);
                }
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
