package com.yunke.helper.ui.wxcontacts.frag;
final class FollowInformationFragment$bindLiveDate$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment a;

    FollowInformationFragment$bindLiveDate$1(com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.db.table.WechatFriendInformationModel p7)
    {
        if (p7 != null) {
            String v1_4;
            com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.p(this.a, p7);
            String v1_12 = com.yunke.util.GsonUtils.a.d(p7);
            String v2_4 = new StringBuilder();
            v2_4.append("--------数据 frag=");
            v2_4.append(v1_12);
            com.yunke.util.LogUtils.a.c(v2_4.toString());
            String v0_5 = this.a.s().tvSalesProgress;
            String v2_0 = "选择";
            if ((p7.getSalesProgressStr() == null) || (android.text.TextUtils.isEmpty(p7.getSalesProgressStr()))) {
                v1_4 = "选择";
            } else {
                v1_4 = p7.getSalesProgressStr();
            }
            v0_5.setText(v1_4);
            String v0_9 = this.a.s().tvContactResult;
            if ((p7.getContactResultsStr() != null) && (!android.text.TextUtils.isEmpty(p7.getContactResultsStr()))) {
                v2_0 = p7.getContactResultsStr();
            }
            android.webkit.WebView v7_1;
            v0_9.setText(v2_0);
            String v0_12 = this.a.s().tvRemark;
            if ((p7.getRemark() == null) || (android.text.TextUtils.isEmpty(p7.getRemark()))) {
                v7_1 = "编辑";
            } else {
                v7_1 = p7.getRemark();
            }
            v0_12.setText(v7_1);
            android.webkit.WebView v7_4 = this.a.s().web;
            String v2_3 = com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.n(this.a);
            String v3_0 = 0;
            if (v2_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                v2_3 = 0;
            }
            String v2_5 = v2_3.getUserWxId();
            String v5_1 = com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.n(this.a);
            if (v5_1 != null) {
                v3_0 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
            }
            String v3_2 = v3_0.getFriendWxId();
            StringBuilder v4_2 = new StringBuilder();
            v4_2.append("https://crm.yunkecn.com/sub-customer/timeline?token=");
            v4_2.append(com.yunke.login.m1.a().token);
            v4_2.append("&userId=");
            v4_2.append(com.yunke.login.m1.a().userId);
            v4_2.append("&userWxId=");
            v4_2.append(v2_5);
            v4_2.append("&friendWxId=");
            v4_2.append(v3_2);
            v7_4.loadUrl(v4_2.toString());
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.db.table.WechatFriendInformationModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
