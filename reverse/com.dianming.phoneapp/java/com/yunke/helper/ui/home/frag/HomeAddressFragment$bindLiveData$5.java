package com.yunke.helper.ui.home.frag;
final class HomeAddressFragment$bindLiveData$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.home.frag.HomeAddressFragment a;

    HomeAddressFragment$bindLiveData$5(com.yunke.helper.ui.home.frag.HomeAddressFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(java.util.ArrayList p9)
    {
        com.yunke.repository.db.table.WechatFriendLabelCountModel v1_5 = com.yunke.util.GsonUtils.a.d(p9);
        java.util.List v2_5 = new StringBuilder();
        v2_5.append("--------livedata 标签¥");
        v2_5.append(v1_5);
        com.yunke.util.LogUtils.a.c(v2_5.toString());
        if (!p9.isEmpty()) {
            int v0_2 = p9.iterator();
            while (v0_2.hasNext()) {
                com.yunke.repository.db.table.WechatFriendLabelCountModel v1_4 = ((com.yunke.repository.db.table.WechatFriendLabelCountModel) v0_2.next());
                java.util.Iterator v3_1 = this.a.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext()");
                java.util.List v2_3 = com.yunke.repository.db.AppDB.Companion.get(v3_1).getWechatFriendInformationDao().wechatFriendInformationQueryFriendHeadImage(v1_4.getLabelName());
                java.util.Iterator v3_3 = v2_3.iterator();
                while (v3_3.hasNext()) {
                    String v4_3 = ((String) v3_3.next());
                    StringBuilder v6_1 = new StringBuilder();
                    v6_1.append("----head---");
                    v6_1.append(v4_3);
                    com.yunke.util.LogUtils.a.c(v6_1.toString());
                }
                v1_4.setImageHead(v2_3);
            }
        } else {
            p9.add(new com.yunke.repository.db.table.WechatFriendLabelCountModel("", 0, "", 0));
        }
        int v0_6 = com.yunke.helper.ui.home.frag.HomeAddressFragment.v(this.a);
        if (v0_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        v0_6.setDiffNewData(p9);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
