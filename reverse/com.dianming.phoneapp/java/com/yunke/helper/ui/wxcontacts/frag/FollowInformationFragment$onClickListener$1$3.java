package com.yunke.helper.ui.wxcontacts.frag;
public final class FollowInformationFragment$onClickListener$1$3 implements com.yunke.helper.ui.wxcontacts.dialog.AddressBookEditDialogFragment$OnContextListener {
    final synthetic com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment a;

    FollowInformationFragment$onClickListener$1$3(com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p15)
    {
        if ((p15 != null) && (!android.text.TextUtils.isEmpty(p15))) {
            com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel v1_3 = new StringBuilder();
            v1_3.append("备注 ");
            v1_3.append(p15);
            v1_3.append("  ");
            com.yunke.util.LogUtils.a.c(v1_3.toString());
            com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel v1_1 = com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.o(this.a);
            com.yunke.repository.db.table.WechatFriendInformationModel v0_3 = com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.n(this.a);
            int v2_1 = 0;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                v0_3 = 0;
            }
            String v8 = v0_3.getUserId();
            com.yunke.repository.db.table.WechatFriendInformationModel v0_5 = com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.n(this.a);
            if (v0_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                v0_5 = 0;
            }
            String v9 = v0_5.getUserWxId();
            com.yunke.repository.db.table.WechatFriendInformationModel v0_7 = com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.n(this.a);
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
                v0_7 = 0;
            }
            String v10 = v0_7.getFriendWxId();
            com.yunke.repository.db.table.WechatFriendInformationModel v0_10 = com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.n(this.a);
            if (v0_10 != null) {
                v2_1 = v0_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
            }
            com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel.d(v1_1, 3, 0, 0, 0, 0, p15, v8, v9, v10, v2_1.getStar(), 30, 0);
        }
        return;
    }
}
