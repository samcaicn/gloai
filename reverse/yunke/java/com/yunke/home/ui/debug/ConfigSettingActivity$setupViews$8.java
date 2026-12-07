package com.yunke.home.ui.debug;
final class ConfigSettingActivity$setupViews$8 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.debug.ConfigSettingActivity this$0;

    public ConfigSettingActivity$setupViews$8(com.yunke.home.ui.debug.ConfigSettingActivity p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p19)
    {
        com.android.lib.base.utils.l v1_17;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "it");
        com.android.lib.base.utils.l v1_3 = kotlin.text.s.l(String.valueOf(com.yunke.home.ui.debug.ConfigSettingActivity.v(this.this$0).etGoodChangeDelay.getText()));
        com.yunke.home.ui.debug.ConfigSettingActivity v2_0 = 0;
        if (v1_3 == null) {
            v1_17 = 0;
        } else {
            v1_17 = v1_3.intValue();
        }
        if (v1_17 >= 40) {
            String v3_8;
            String v3_7 = kotlin.text.s.l(String.valueOf(com.yunke.home.ui.debug.ConfigSettingActivity.v(this.this$0).etMainChannelVolume.getText()));
            if (v3_7 == null) {
                v3_8 = 0;
            } else {
                v3_8 = v3_7.intValue();
            }
            if ((v3_8 >= null) && (v3_8 <= 100)) {
                String v5_6;
                String v5_5 = kotlin.text.s.l(String.valueOf(com.yunke.home.ui.debug.ConfigSettingActivity.v(this.this$0).etBGMusicVolume.getText()));
                if (v5_5 == null) {
                    v5_6 = 0;
                } else {
                    v5_6 = v5_5.intValue();
                }
                if ((v5_6 >= null) && (v5_6 <= 100)) {
                    String v6_6;
                    String v6_5 = kotlin.text.s.l(String.valueOf(com.yunke.home.ui.debug.ConfigSettingActivity.v(this.this$0).etDYVerifyTimeout.getText()));
                    if (v6_5 == null) {
                        v6_6 = 0;
                    } else {
                        v6_6 = v6_5.intValue();
                    }
                    if (v6_6 > null) {
                        String v7_6;
                        String v7_5 = kotlin.text.s.l(String.valueOf(com.yunke.home.ui.debug.ConfigSettingActivity.v(this.this$0).etGreenMinvALUE.getText()));
                        if (v7_5 == null) {
                            v7_6 = 0;
                        } else {
                            v7_6 = v7_5.intValue();
                        }
                        if ((v7_6 >= null) && (v7_6 <= 150)) {
                            String v9_6;
                            String v9_5 = kotlin.text.s.l(String.valueOf(com.yunke.home.ui.debug.ConfigSettingActivity.v(this.this$0).etGreenMaxValue.getText()));
                            if (v9_5 == null) {
                                v9_6 = 0;
                            } else {
                                v9_6 = v9_5.intValue();
                            }
                            if ((v9_6 >= 150) && (v9_6 <= 250)) {
                                Integer v8_6 = kotlin.text.s.l(String.valueOf(com.yunke.home.ui.debug.ConfigSettingActivity.v(this.this$0).etGreenLevel.getText()));
                                if (v8_6 != null) {
                                    v2_0 = v8_6.intValue();
                                }
                                if ((v2_0 >= null) && (v2_0 <= 100)) {
                                    com.yunke.api.live.LiveConfig v10 = com.yunke.api.live.LiveConfig.a;
                                    v10.P(com.yunke.home.ui.debug.ConfigSettingActivity.v(this.this$0).switchDyTestLive.isChecked());
                                    v10.W(v3_8);
                                    v10.X(v1_17);
                                    v10.O(v5_6);
                                    v10.S(com.yunke.home.ui.debug.ConfigSettingActivity.v(this.this$0).switchEnableEnhance.isChecked());
                                    v10.Q(v6_6);
                                    v10.T(v2_0, v7_6, v9_6);
                                    v10.R(com.yunke.home.ui.debug.ConfigSettingActivity.v(this.this$0).switchEnableResolutionHook.isChecked());
                                    com.yunke.api.live.LiveConfig.V(v10, com.yunke.home.ui.debug.ConfigSettingActivity.v(this.this$0).switchEnableLiveProbe.isChecked(), 0, 0, 6, 0);
                                    v10.F0(com.yunke.home.ui.debug.ConfigSettingActivity.v(this.this$0).switchEnableUsePortraitorFirst.isChecked());
                                    v10.D0(com.yunke.home.ui.debug.ConfigSettingActivity.v(this.this$0).switchEnableDirectPlayMode.isChecked());
                                    com.yunke.api.home.UserConfigSyncManager.a.o();
                                    com.android.lib.base.utils.l.a.d(this.this$0, "保存成功");
                                    this.this$0.finish();
                                    return;
                                } else {
                                    com.android.lib.base.utils.l.a.d(this.this$0, "抠绿强度范围：0-100");
                                    return;
                                }
                            } else {
                                com.android.lib.base.utils.l.a.d(this.this$0, "最大抠绿点范围为：150-250");
                                return;
                            }
                        } else {
                            com.android.lib.base.utils.l.a.d(this.this$0, "最小抠绿点范围为：0-150");
                            return;
                        }
                    } else {
                        com.android.lib.base.utils.l.a.d(this.this$0, "抖音验证超时时间需大于0秒");
                        return;
                    }
                } else {
                    com.android.lib.base.utils.l.a.d(this.this$0, "背景音乐音量范围为：0-100");
                    return;
                }
            } else {
                com.android.lib.base.utils.l.a.d(this.this$0, "音量范围为：0-100");
                return;
            }
        } else {
            com.android.lib.base.utils.l.a.d(this.this$0, "商品切换间隔不能小于40秒");
            return;
        }
    }
}
