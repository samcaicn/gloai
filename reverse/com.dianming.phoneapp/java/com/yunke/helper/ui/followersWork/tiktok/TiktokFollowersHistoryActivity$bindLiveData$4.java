package com.yunke.helper.ui.followersWork.tiktok;
final class TiktokFollowersHistoryActivity$bindLiveData$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity a;

    TiktokFollowersHistoryActivity$bindLiveData$4(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokFollowersAllStatusModel p6)
    {
        android.widget.TextView v0_1 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.M(this.a);
        StringBuilder v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        String v3_4;
        android.widget.TextView v0_8 = v0_1.tvTodayTokerCount;
        if (!android.text.TextUtils.isEmpty(String.valueOf(p6.getFollowToday()))) {
            v3_4 = String.valueOf(p6.getFollowToday());
        } else {
            v3_4 = "0";
        }
        v0_8.setText(v3_4);
        android.widget.TextView v0_3 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.M(this.a);
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        String v3_9;
        android.widget.TextView v0_4 = v0_3.tvCumulativeTokerCount;
        if (!android.text.TextUtils.isEmpty(String.valueOf(p6.getFollowCount()))) {
            v3_9 = String.valueOf(p6.getFollowCount());
        } else {
            v3_9 = "0";
        }
        v0_4.setText(v3_9);
        android.widget.TextView v0_6 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.M(this.a);
        if (v0_6 != null) {
            v1_0 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v6_4;
        android.widget.TextView v0_7 = v1_0.tvConsumptionPoints;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p6.getConsumedPoints(), "0")) {
            String v6_2 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.L(this.a, p6.getConsumedPoints());
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("已消耗");
            v1_5.append(v6_2);
            v1_5.append("AI点数");
            v6_4 = v1_5.toString();
        } else {
            v6_4 = "已消耗0AI点数";
        }
        v0_7.setText(v6_4);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TiktokFollowersAllStatusModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
