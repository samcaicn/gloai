package com.yunke.helper.ui.tiktok.fragment;
final class TiktokRecordCityHistoryFragment$bindLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment a;

    TiktokRecordCityHistoryFragment$bindLiveData$3(com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokTaskConfigModel p7)
    {
        int v0_0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p7, "it");
        com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment.s(v0_0, p7);
        int v0_3 = com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment.o(this.a);
        int v1_1 = 0;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        StringBuilder v3_4;
        int v0_6 = v0_3.tvTodayTokerCount;
        String v4 = "0";
        if (!android.text.TextUtils.isEmpty(String.valueOf(p7.getTodayCustomerCount()))) {
            v3_4 = String.valueOf(p7.getTodayCustomerCount());
        } else {
            v3_4 = "0";
        }
        v0_6.setText(v3_4);
        int v0_8 = com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment.o(this.a);
        if (v0_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        StringBuilder v3_9;
        int v0_9 = v0_8.tvCumulativeTokerCount;
        if (!android.text.TextUtils.isEmpty(p7.getCustomerCount().toString())) {
            v3_9 = p7.getCustomerCount().toString();
        } else {
            v3_9 = "0";
        }
        v0_9.setText(v3_9);
        int v0_12 = com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment.o(this.a);
        if (v0_12 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        StringBuilder v3_14;
        int v0_13 = v0_12.tvCumulativeTokerCountLeft;
        if (!android.text.TextUtils.isEmpty(p7.getFollower().toString())) {
            v3_14 = p7.getFollower().toString();
        } else {
            v3_14 = "0";
        }
        v0_13.setText(v3_14);
        if (!android.text.TextUtils.isEmpty(p7.getFollowerDelta().toString())) {
            v4 = p7.getFollowerDelta().toString();
        }
        com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment v7_6;
        if (p7.getFollowerDeltaType() != 2) {
            v7_6 = "+";
        } else {
            v7_6 = "-";
        }
        int v0_20 = com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment.o(this.a);
        if (v0_20 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        int v0_21 = v0_20.tvCumulativeTokerCountLeftLast;
        StringBuilder v3_16 = new StringBuilder();
        v3_16.append("较上次");
        v3_16.append(v7_6);
        v3_16.append(v4);
        v0_21.setText(v3_16.toString());
        com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment v7_2 = com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment.o(this.a);
        if (v7_2 != null) {
            v1_1 = v7_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.tvCumulativeTokerCountLeftLast.setTextColor(androidx.core.content.ContextCompat.getColor(this.a.requireContext(), 2131100643));
        com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment.t(this.a, 1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TiktokTaskConfigModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
