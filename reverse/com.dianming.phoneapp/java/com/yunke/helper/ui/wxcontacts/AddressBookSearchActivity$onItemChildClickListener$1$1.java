package com.yunke.helper.ui.wxcontacts;
public final class AddressBookSearchActivity$onItemChildClickListener$1$1 implements com.yunke.helper.ui.wxcontacts.dialog.AddressBookDialogFragment$OnSelectListener {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity a;
    final synthetic com.yunke.repository.db.table.WechatFriendInformationModel b;
    final synthetic int c;

    AddressBookSearchActivity$onItemChildClickListener$1$1(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p1, com.yunke.repository.db.table.WechatFriendInformationModel p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(int p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "name");
        String v1_2 = new StringBuilder();
        v1_2.append("弹窗结果 ");
        v1_2.append(p8);
        v1_2.append("  ");
        v1_2.append(p9);
        v1_2.append(" ");
        v1_2.append(p10);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.O(this.a).g(p9, p10, this.b.getUserId(), this.b.getUserWxId(), this.b.getFriendWxId(), this.b.getStar());
        this.a.b0(this.c);
        this.a.c0(p10);
        return;
    }
}
