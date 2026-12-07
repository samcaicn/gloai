package com.yunke.helper.ui.wxcontacts;
final class AddressBookImportActivity$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookImportActivity a;

    AddressBookImportActivity$bindLiveData$1(com.yunke.helper.ui.wxcontacts.AddressBookImportActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p9)
    {
        String v3 = 0;
        if ((p9 == null) || (p9.isEmpty())) {
            java.util.List v9_1 = com.yunke.helper.ui.wxcontacts.AddressBookImportActivity.M(this.a);
            if (v9_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
                v9_1 = 0;
            }
            v9_1.rvContacts.setVisibility(8);
            java.util.List v9_4 = com.yunke.helper.ui.wxcontacts.AddressBookImportActivity.M(this.a);
            if (v9_4 != null) {
                v3 = v9_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
            }
            v3.clNot.setVisibility(0);
            return;
        } else {
            String v5_1 = com.yunke.util.GsonUtils.a.d(p9);
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("-----数据   ");
            v6_1.append(v5_1);
            com.yunke.util.LogUtils.a.c(v6_1.toString());
            androidx.recyclerview.widget.RecyclerView v4_2 = com.yunke.helper.ui.wxcontacts.AddressBookImportActivity.M(this.a);
            if (v4_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
                v4_2 = 0;
            }
            v4_2.rvContacts.setVisibility(0);
            androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.wxcontacts.AddressBookImportActivity.M(this.a);
            if (v1_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
                v1_2 = 0;
            }
            v1_2.clNot.setVisibility(8);
            String v0_2 = com.yunke.helper.ui.wxcontacts.AddressBookImportActivity.N(this.a);
            if (v0_2 != null) {
                v3 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
            return;
        }
    }
}
