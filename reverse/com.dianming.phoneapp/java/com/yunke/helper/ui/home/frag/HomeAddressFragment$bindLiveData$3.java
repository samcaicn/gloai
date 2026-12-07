package com.yunke.helper.ui.home.frag;
final class HomeAddressFragment$bindLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.home.frag.HomeAddressFragment a;

    HomeAddressFragment$bindLiveData$3(com.yunke.helper.ui.home.frag.HomeAddressFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p5)
    {
        String v1_3 = new StringBuilder();
        v1_3.append("--------viewModel.syncPhoneStateLiveData:  ");
        v1_3.append(p5);
        com.yunke.util.LogUtils.a.c(v1_3.toString());
        int v0_1 = new StringBuilder();
        v0_1.append("--------viewModel.syncPhoneStateLiveData:  ");
        v0_1.append(p5);
        com.yunke.util.j.c("wxz", v0_1.toString());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "it");
        if (p5.intValue() > 0) {
            long v2_1 = this.a.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireActivity()");
            int v0_10 = com.yunke.repository.db.AppDB.Companion.get(v2_1).getWechatFriendInformationDao().wechatFriendInformationQueryNewFriendCount();
            com.umeng.analytics.MobclickAgent.onEvent(this.a.requireActivity(), "TASK_ADDRESS_NEW_SYNC");
            int v3_2 = 1;
            if (p5.intValue() != 1) {
                if (p5.intValue() == 2) {
                    com.yunke.util.j.c("wxz", "--------viewModel.syncPhoneStateLiveData:  没有需要同步的数据");
                    if (!com.yunke.helper.utils.k.f()) {
                        k3.c.e("------", "去执行111");
                        androidx.fragment.app.FragmentActivity v5_6 = this.a.requireActivity();
                        if (v0_10 != 0) {
                            v3_2 = 0;
                        }
                        int v0_14;
                        if (com.yunke.helper.ui.home.frag.HomeAddressFragment.x(this.a).size() <= 0) {
                            v0_14 = 0;
                        } else {
                            v0_14 = com.yunke.helper.ui.home.frag.HomeAddressFragment.x(this.a);
                        }
                        com.yunke.helper.task.m4.h4(v5_6, v3_2, v0_14);
                    } else {
                        com.yunke.common.utils.b0.r("key_wechat_contacts_sync_time", new java.util.Date().getTime());
                        com.yunke.helper.util.f.a("当前数据已经是最新的了");
                        com.yunke.util.j.c("wxz", "--------viewModel.syncPhoneStateLiveData:  工作手机提示一下，更新一下本地时间");
                        com.yunke.helper.ui.home.frag.HomeAddressFragment.r(this.a);
                        return;
                    }
                }
            } else {
                com.yunke.util.j.c("wxz", "--------viewModel.syncPhoneStateLiveData:  需要同步数据调接口");
                androidx.fragment.app.FragmentActivity v5_16 = new com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog().s(com.yunke.helper.ui.home.frag.HomeAddressFragment.y(this.a).d());
                v5_16.u(new com.yunke.helper.ui.home.frag.HomeAddressFragment$bindLiveData$3$1(this.a, v0_10));
                v5_16.show(this.a.getChildFragmentManager(), "");
                return;
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
