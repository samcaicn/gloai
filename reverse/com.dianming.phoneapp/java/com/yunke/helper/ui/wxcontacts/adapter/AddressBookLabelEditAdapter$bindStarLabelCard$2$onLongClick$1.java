package com.yunke.helper.ui.wxcontacts.adapter;
public final class AddressBookLabelEditAdapter$bindStarLabelCard$2$onLongClick$1 implements com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener {
    final synthetic com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter a;
    final synthetic com.yunke.repository.db.table.WechatFriendLabelCountModel b;
    final synthetic com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$StarLabelViewHolder c;

    AddressBookLabelEditAdapter$bindStarLabelCard$2$onLongClick$1(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p1, com.yunke.repository.db.table.WechatFriendLabelCountModel p2, com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$StarLabelViewHolder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p0, String p1, com.yunke.repository.db.table.WechatFriendLabelCountModel p2)
    {
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$bindStarLabelCard$2$onLongClick$1.d(p0, p1, p2);
        return;
    }

    private static final void d(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p3, String p4, com.yunke.repository.db.table.WechatFriendLabelCountModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$color");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$item");
        com.yunke.repository.db.dao.WechatFriendLabelDao v3_3 = com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.d(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3);
        com.yunke.repository.db.dao.WechatFriendLabelDao v3_2 = com.yunke.repository.db.AppDB.Companion.get(v3_3).getWechatFriendLabelDao();
        java.util.Date v0_2 = new java.util.Date();
        String v1_1 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getNotNullAPPUser().userId");
        v3_2.wechatFriendLabelUpdateStartColor(p4, v0_2, v1_1, p5.getLabelName());
        return;
    }

    public void a(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "color");
        String v1_3 = com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.d(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
        com.yunke.repository.db.AppDB.Companion.get(v1_3).runInTransaction(new com.yunke.helper.ui.wxcontacts.adapter.c(this.a, p5, this.b));
        this.b.setBackgroundColor(p5);
        this.c.a().setBackgroundResource(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.c(this.a, this.b.getBackgroundColor()));
        return;
    }

    public void b()
    {
        return;
    }
}
