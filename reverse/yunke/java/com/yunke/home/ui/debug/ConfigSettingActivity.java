package com.yunke.home.ui.debug;
public final class ConfigSettingActivity extends com.android.lib.base.activity.BaseUIActivity {

    public ConfigSettingActivity()
    {
        return;
    }

    public static final void A(android.widget.CompoundButton p0, boolean p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "view");
        p0.performHapticFeedback(1);
        return;
    }

    public static final void B(android.widget.CompoundButton p0, boolean p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "view");
        p0.performHapticFeedback(1);
        return;
    }

    public static final void C(android.widget.CompoundButton p0, boolean p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "view");
        p0.performHapticFeedback(1);
        return;
    }

    public static synthetic void o(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.debug.ConfigSettingActivity.A(p0, p1);
        return;
    }

    public static synthetic void p(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.debug.ConfigSettingActivity.B(p0, p1);
        return;
    }

    public static synthetic void q(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.debug.ConfigSettingActivity.C(p0, p1);
        return;
    }

    public static synthetic void r(com.yunke.home.ui.debug.ConfigSettingActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.debug.ConfigSettingActivity.w(p0, p1);
        return;
    }

    public static synthetic void s(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.debug.ConfigSettingActivity.z(p0, p1);
        return;
    }

    public static synthetic void t(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.debug.ConfigSettingActivity.x(p0, p1);
        return;
    }

    public static synthetic void u(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.debug.ConfigSettingActivity.y(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.databinding.ActivityConfigSettingBinding v(com.yunke.home.ui.debug.ConfigSettingActivity p0)
    {
        return ((com.yunke.home.databinding.ActivityConfigSettingBinding) p0.n());
    }

    public static final void w(com.yunke.home.ui.debug.ConfigSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    public static final void x(android.widget.CompoundButton p0, boolean p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "view");
        p0.performHapticFeedback(1);
        return;
    }

    public static final void y(android.widget.CompoundButton p0, boolean p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "view");
        p0.performHapticFeedback(1);
        return;
    }

    public static final void z(android.widget.CompoundButton p0, boolean p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "view");
        p0.performHapticFeedback(1);
        return;
    }

    public void setupViews(android.os.Bundle p7)
    {
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).titleBar.setNavigationOnClickListener(new com.yunke.home.ui.debug.a(this));
        String v7_60 = timber.log.Timber.a;
        androidx.constraintlayout.widget.ConstraintLayout v0_29 = com.LanSongSDK.box.LSOColorNative.greenMattingLevelDefault();
        long v1_2 = new StringBuilder();
        v1_2.append("greenMattingLevelDefault = ");
        v1_2.append(v0_29);
        float v2_3 = new Object[0];
        v7_60.a(v1_2.toString(), v2_3);
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.LanSongSDK.box.LSOColorNative.greenMinDefault();
        float v2_5 = new StringBuilder();
        v2_5.append("greenMinDefault = ");
        v2_5.append(v0_2);
        float v2_6 = new Object[0];
        v7_60.a(v2_5.toString(), v2_6);
        androidx.constraintlayout.widget.ConstraintLayout v0_17 = com.LanSongSDK.box.LSOColorNative.greenMaxDefault();
        float v2_8 = new StringBuilder();
        v2_8.append("greenMaxDefault = ");
        v2_8.append(v0_17);
        float v2_9 = new Object[0];
        v7_60.a(v2_8.toString(), v2_9);
        androidx.constraintlayout.widget.ConstraintLayout v0_20 = com.LanSongSDK.box.LSOColorNative.greenMinStart();
        float v2_11 = new StringBuilder();
        v2_11.append("greenMinStart = ");
        v2_11.append(v0_20);
        float v2_12 = new Object[0];
        v7_60.a(v2_11.toString(), v2_12);
        androidx.constraintlayout.widget.ConstraintLayout v0_23 = com.LanSongSDK.box.LSOColorNative.greenMinEnd();
        float v2_14 = new StringBuilder();
        v2_14.append("greenMinEnd = ");
        v2_14.append(v0_23);
        float v2_15 = new Object[0];
        v7_60.a(v2_14.toString(), v2_15);
        androidx.constraintlayout.widget.ConstraintLayout v0_25 = com.LanSongSDK.box.LSOColorNative.greenMaxStart();
        float v2_17 = new StringBuilder();
        v2_17.append("greenMaxStart = ");
        v2_17.append(v0_25);
        float v2_18 = new Object[0];
        v7_60.a(v2_17.toString(), v2_18);
        androidx.constraintlayout.widget.ConstraintLayout v0_27 = com.LanSongSDK.box.LSOColorNative.greenMaxEnd();
        float v2_20 = new StringBuilder();
        v2_20.append("greenMaxEnd = ");
        v2_20.append(v0_27);
        long v1_29 = new Object[0];
        v7_60.a(v2_20.toString(), v1_29);
        androidx.constraintlayout.widget.ConstraintLayout v0_30 = com.yunke.api.live.LiveConfig.a;
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).switchDyTestLive.setChecked(v0_30.k());
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).switchEnableUsePortraitorFirst.setChecked(v0_30.E());
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).switchEnableDirectPlayMode.setChecked(v0_30.H());
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).switchEnableEnhance.setChecked(v0_30.p());
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).etGoodChangeDelay.setText(String.valueOf(com.yunke.api.home.e.a.h()));
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).etBGMusicVolume.setText(String.valueOf(((int) (v0_30.i() * ((float) 100)))));
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).etMainChannelVolume.setText(String.valueOf(((int) (v0_30.w() * ((float) 100)))));
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).etDYVerifyTimeout.setText(String.valueOf(v0_30.l()));
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).etGreenMinvALUE.setText(String.valueOf(v0_30.t()));
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).etGreenMaxValue.setText(String.valueOf(v0_30.s()));
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).etGreenLevel.setText(String.valueOf(v0_30.r()));
        String v7_30 = ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).llEnableResolutionHook;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_30, "llEnableResolutionHook");
        x.c.s(v7_30, com.yunke.base.utils.DeviceBrandUtil.a.k());
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).switchEnableResolutionHook.setChecked(v0_30.o());
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).switchEnableLiveProbe.setChecked(v0_30.q());
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).switchDyTestLive.setOnCheckedChangeListener(new com.yunke.home.ui.debug.b());
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).switchEnableUsePortraitorFirst.setOnCheckedChangeListener(new com.yunke.home.ui.debug.c());
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).switchEnableDirectPlayMode.setOnCheckedChangeListener(new com.yunke.home.ui.debug.d());
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).switchEnableEnhance.setOnCheckedChangeListener(new com.yunke.home.ui.debug.e());
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).switchEnableResolutionHook.setOnCheckedChangeListener(new com.yunke.home.ui.debug.f());
        ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).switchEnableLiveProbe.setOnCheckedChangeListener(new com.yunke.home.ui.debug.g());
        androidx.constraintlayout.widget.ConstraintLayout v0_15 = ((com.yunke.home.databinding.ActivityConfigSettingBinding) this.n()).clBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "clBottom");
        x.c.n(v0_15, 0, new com.yunke.home.ui.debug.ConfigSettingActivity$setupViews$8(this), 1, 0);
        return;
    }
}
