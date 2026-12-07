package com.yunke.helper.ui.wxcontacts;
final class AddressBookGroupActivity$bindLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity a;

    AddressBookGroupActivity$bindLiveData$3(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p0, java.util.ArrayList p1, android.view.View p2)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$bindLiveData$3.b(p0, p1, p2);
        return;
    }

    private static final void b(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p1, java.util.ArrayList p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$list");
        if (com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.R(p1).size() <= 0) {
            com.yunke.helper.util.f.a("请选择");
            return;
        } else {
            new com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment().s(com.yunke.util.GsonUtils.a.d(p2)).u(new com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity$bindLiveData$3$1$1(p1)).show(p1.getSupportFragmentManager(), "");
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        boolean v2_9 = com.yunke.util.GsonUtils.a.d(p6);
        String v3_4 = new StringBuilder();
        v3_4.append("--------livedata 标签¥");
        v3_4.append(v2_9);
        com.yunke.util.LogUtils.a.c(v3_4.toString());
        androidx.constraintlayout.widget.ConstraintLayout v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            String v1_4 = ((com.yunke.repository.db.table.WechatFriendLabelCountModel) v6_1.next());
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_4.getLabelName(), "未分组")) && ((!v0_1.contains(v1_4.getLabelName())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_4.getLabelName(), com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.P(this.a))))) {
                v0_1.add(v1_4.getLabelName());
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v6_3 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.M(this.a);
        if (v6_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_3 = 0;
        }
        v6_3.clMove.setOnClickListener(new com.yunke.helper.ui.wxcontacts.g(this.a, v0_1));
        return;
    }
}
