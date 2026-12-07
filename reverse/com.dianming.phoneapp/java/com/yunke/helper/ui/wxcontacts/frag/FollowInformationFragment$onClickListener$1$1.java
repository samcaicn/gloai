package com.yunke.helper.ui.wxcontacts.frag;
public final class FollowInformationFragment$onClickListener$1$1 implements com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment$OnSelectListener {
    final synthetic com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment a;

    FollowInformationFragment$onClickListener$1$1(com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p14, String p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "name");
        int v1_3 = new StringBuilder();
        v1_3.append("弹窗结果 ");
        v1_3.append(p14);
        v1_3.append("  ");
        v1_3.append(p15);
        v1_3.append(" ");
        v1_3.append(p16);
        com.yunke.util.LogUtils.a.c(v1_3.toString());
        com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel v0_1 = com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.o(this.a);
        com.yunke.repository.db.table.WechatFriendInformationModel v14_6 = com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.n(this.a);
        int v1_0 = 0;
        if (v14_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
            v14_6 = 0;
        }
        String v7 = v14_6.getUserId();
        com.yunke.repository.db.table.WechatFriendInformationModel v14_8 = com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.n(this.a);
        if (v14_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
            v14_8 = 0;
        }
        String v8 = v14_8.getUserWxId();
        com.yunke.repository.db.table.WechatFriendInformationModel v14_10 = com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.n(this.a);
        if (v14_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
            v14_10 = 0;
        }
        String v9 = v14_10.getFriendWxId();
        com.yunke.repository.db.table.WechatFriendInformationModel v14_12 = com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment.n(this.a);
        if (v14_12 != null) {
            v1_0 = v14_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mData");
        }
        com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel.d(v0_1, 1, p15, p16, 0, 0, 0, v7, v8, v9, v1_0.getStar(), 56, 0);
        return;
    }
}
