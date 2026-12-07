package com.yunke.home.ui.main.quick;
public final class MainQuickBroadcastingFragment$f extends android.os.CountDownTimer {
    public final synthetic com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment a;

    public MainQuickBroadcastingFragment$f(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p3, long p4)
    {
        this.a = p3;
        super(p4, 1000);
        return;
    }

    public void onFinish()
    {
        if (this.a.getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle$State.STARTED)) {
            com.lihang.ShadowLayout v0_3 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.a.getVb()).layoutPreLiveTask;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "layoutPreLiveTask");
            x.c.e(v0_3);
            com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment.D(this.a).o();
        }
        return;
    }

    public void onTick(long p8)
    {
        if (this.a.getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle$State.STARTED)) {
            String v8_1 = (p8 / ((long) 1000));
            String v8_2 = (v8_1 % ((long) 3600));
            Object[] v4_0 = (v8_2 / ((long) 60));
            String v8_3 = (v8_2 % ((long) 60));
            java.util.Locale v0_10 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.a.getVb()).tvPreLiveHour;
            String v1_1 = String.format(java.util.Locale.getDefault(), "%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf((v8_1 / ((long) 3600)))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "format(...)");
            v0_10.setText(v1_1);
            java.util.Locale v0_15 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.a.getVb()).tvPreLiveMinute;
            String v1_4 = String.format(java.util.Locale.getDefault(), "%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v4_0)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "format(...)");
            v0_15.setText(v1_4);
            androidx.appcompat.widget.AppCompatTextView v7_4 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.a.getVb()).tvPreLiveSecond;
            String v8_7 = String.format(java.util.Locale.getDefault(), "%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v8_3)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_7, "format(...)");
            v7_4.setText(v8_7);
        }
        return;
    }
}
