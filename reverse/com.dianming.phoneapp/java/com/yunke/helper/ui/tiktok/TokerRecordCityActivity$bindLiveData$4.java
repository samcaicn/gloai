package com.yunke.helper.ui.tiktok;
final class TokerRecordCityActivity$bindLiveData$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.tiktok.TokerRecordCityActivity a;

    TokerRecordCityActivity$bindLiveData$4(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokTaskConfigModel p6)
    {
        int v0_0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p6, "it");
        com.yunke.helper.ui.tiktok.TokerRecordCityActivity.S(v0_0, p6);
        int v0_1 = com.yunke.helper.ui.tiktok.TokerRecordCityActivity.M(this.a);
        StringBuilder v1_1 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        String v3_4;
        int v0_2 = v0_1.tvTodayTokerCount;
        if (!android.text.TextUtils.isEmpty(String.valueOf(p6.getTodayCustomerCount()))) {
            v3_4 = String.valueOf(p6.getTodayCustomerCount());
        } else {
            v3_4 = "0";
        }
        v0_2.setText(v3_4);
        int v0_4 = com.yunke.helper.ui.tiktok.TokerRecordCityActivity.M(this.a);
        if (v0_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        String v3_9;
        int v0_5 = v0_4.tvCumulativeTokerCount;
        if (!android.text.TextUtils.isEmpty(p6.getCustomerCount().toString())) {
            v3_9 = p6.getCustomerCount().toString();
        } else {
            v3_9 = "0";
        }
        v0_5.setText(v3_9);
        int v0_8 = com.yunke.helper.ui.tiktok.TokerRecordCityActivity.M(this.a);
        if (v0_8 != 0) {
            v1_1 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.yunke.helper.ui.tiktok.TokerRecordCityActivity v6_3;
        int v0_9 = v1_1.tvConsumptionPoints;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p6.getConsumedPoints(), "0")) {
            com.yunke.helper.ui.tiktok.TokerRecordCityActivity v6_1 = p6.getConsumedPoints();
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("已消耗");
            v1_5.append(v6_1);
            v1_5.append("AI点数");
            v6_3 = v1_5.toString();
        } else {
            v6_3 = "已消耗0AI点数";
        }
        v0_9.setText(v6_3);
        com.yunke.helper.ui.tiktok.TokerRecordCityActivity.T(this.a, 1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TiktokTaskConfigModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
