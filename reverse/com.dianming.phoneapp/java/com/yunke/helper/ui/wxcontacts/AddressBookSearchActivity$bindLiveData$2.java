package com.yunke.helper.ui.wxcontacts;
final class AddressBookSearchActivity$bindLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity a;

    AddressBookSearchActivity$bindLiveData$2(com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p6, "it");
        if (!p6.booleanValue()) {
            this.a.b0(0);
            this.a.c0("");
            android.widget.Toast.makeText(this.a, "修改失败", 0).show();
            return;
        } else {
            if (!android.text.TextUtils.isEmpty(this.a.W())) {
                int v6_7 = this.a.U();
                int v1_2 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
                Object v2_0 = 0;
                if (v1_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v1_2 = 0;
                }
                if (v6_7 < v1_2.getData().size()) {
                    int v6_10 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
                    if (v6_10 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v6_10 = 0;
                    }
                    ((com.yunke.repository.db.table.WechatFriendInformationModel) v6_10.getData().get(this.a.U())).setSalesProgressStr(this.a.W());
                    int v6_15 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
                    if (v6_15 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v6_15 = 0;
                    }
                    int v1_10 = this.a.U();
                    com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter v4_1 = com.yunke.helper.ui.wxcontacts.AddressBookSearchActivity.N(this.a);
                    if (v4_1 != null) {
                        v2_0 = v4_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    v6_15.setData(v1_10, v2_0.getData().get(this.a.U()));
                }
            }
            android.widget.Toast.makeText(this.a, "修改成功", 0).show();
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
