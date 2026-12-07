package com.yunke.helper.ui.wxcontacts.frag;
final class CustomerLabelFragment$bindLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment a;

    CustomerLabelFragment$bindLiveData$1(com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.repository.db.table.WechatFriendInformationModel p11)
    {
        if (p11 != null) {
            if ((p11.getLabelNames() != null) && (!android.text.TextUtils.isEmpty(p11.getLabelNames()))) {
                java.util.ArrayList v0_0 = p11.getLabelNames();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
                if (!kotlin.text.StringsKt.contains$default(v0_0, ",", 0, 2, 0)) {
                    java.util.ArrayList v0_4 = new java.util.ArrayList();
                    com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment v1_1 = p11.getLabelNames();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                    v0_4.add(v1_1);
                    com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment.n(this.a, v0_4);
                } else {
                    String v4_1 = p11.getLabelNames();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
                    com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment.n(this.a, kotlin.text.StringsKt.split$default(v4_1, new String[] {","}), 0, 0, 6, 0));
                }
            }
            this.a.p().b(p11.getUserId(), p11.getUserWxId(), p11.getFriendWxId());
        }
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((com.yunke.repository.db.table.WechatFriendInformationModel) p1));
        return;
    }
}
