package com.yunke.helper.ui.tiktok.fragment;
final class TiktokRecordHistoryFragment$bindLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.tiktok.fragment.TiktokRecordHistoryFragment a;

    TiktokRecordHistoryFragment$bindLiveData$3(com.yunke.helper.ui.tiktok.fragment.TiktokRecordHistoryFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokTaskConfigModel p6)
    {
        int v0_0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p6, "it");
        com.yunke.helper.ui.tiktok.fragment.TiktokRecordHistoryFragment.s(v0_0, p6);
        int v0_2 = com.yunke.helper.ui.tiktok.fragment.TiktokRecordHistoryFragment.o(this.a);
        StringBuilder v1_1 = 0;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        String v3_4;
        int v0_3 = v0_2.tvTodayTokerCount;
        String v4 = "0";
        if (!android.text.TextUtils.isEmpty(String.valueOf(p6.getTodayCustomerCount()))) {
            v3_4 = String.valueOf(p6.getTodayCustomerCount());
        } else {
            v3_4 = "0";
        }
        v0_3.setText(v3_4);
        int v0_5 = com.yunke.helper.ui.tiktok.fragment.TiktokRecordHistoryFragment.o(this.a);
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        String v3_9;
        int v0_6 = v0_5.tvCumulativeTokerCount;
        if (!android.text.TextUtils.isEmpty(p6.getCustomerCount().toString())) {
            v3_9 = p6.getCustomerCount().toString();
        } else {
            v3_9 = "0";
        }
        v0_6.setText(v3_9);
        int v0_9 = com.yunke.helper.ui.tiktok.fragment.TiktokRecordHistoryFragment.o(this.a);
        if (v0_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        String v3_14;
        int v0_10 = v0_9.tvCumulativeTokerCountLeft;
        if (!android.text.TextUtils.isEmpty(p6.getFollower().toString())) {
            v3_14 = p6.getFollower().toString();
        } else {
            v3_14 = "0";
        }
        v0_10.setText(v3_14);
        if (!android.text.TextUtils.isEmpty(p6.getFollowerDelta().toString())) {
            v4 = p6.getFollowerDelta().toString();
        }
        com.yunke.helper.ui.tiktok.fragment.TiktokRecordHistoryFragment v6_3;
        if (p6.getFollowerDeltaType() != 2) {
            v6_3 = "+";
        } else {
            v6_3 = "-";
        }
        int v0_17 = com.yunke.helper.ui.tiktok.fragment.TiktokRecordHistoryFragment.o(this.a);
        if (v0_17 != 0) {
            v1_1 = v0_17;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v0_18 = v1_1.tvCumulativeTokerCountLeftLast;
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append("较上次");
        v1_3.append(v6_3);
        v1_3.append(v4);
        v0_18.setText(v1_3.toString());
        com.yunke.helper.ui.tiktok.fragment.TiktokRecordHistoryFragment.t(this.a, 1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TiktokTaskConfigModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
