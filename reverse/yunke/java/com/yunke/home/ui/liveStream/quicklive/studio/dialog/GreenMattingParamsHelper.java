package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class GreenMattingParamsHelper {
    public static final com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper a;

    static GreenMattingParamsHelper()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper.a = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper();
        return;
    }

    private GreenMattingParamsHelper()
    {
        return;
    }

    public static synthetic void a(com.yunke.api.studio.model.BaseComponent p0, j4.a p1, j4.a p2, android.widget.SeekBar p3, android.widget.TextView p4, int p5, int p6, android.widget.SeekBar p7, android.widget.TextView p8, int p9, int p10, android.widget.SeekBar p11, android.widget.TextView p12, android.view.View p13)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper.d(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic void b(android.widget.ImageView p0, String p1, String p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper.g(p0, p1, p2, p3);
        return;
    }

    public static final void d(com.yunke.api.studio.model.BaseComponent p11, j4.a p12, j4.a p13, android.widget.SeekBar p14, android.widget.TextView p15, int p16, int p17, android.widget.SeekBar p18, android.widget.TextView p19, int p20, int p21, android.widget.SeekBar p22, android.widget.TextView p23, android.view.View p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$component");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "$seekLevel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "$tvLevel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "$seekMin");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "$tvMin");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "$seekMax");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "$tvMax");
        android.widget.SeekBar v0_3 = com.yunke.api.studio.model.BaseComponent.Companion;
        p11.setGreenMattingLevel(v0_3.defaultGreenMattingLevel());
        p11.setMattingGreenMinThreshold(v0_3.defaultMattingGreenMinThreshold());
        p11.setMattingGreenMaxThreshold(v0_3.defaultMattingGreenMaxThreshold());
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper.e(p14, p11, p15, p16, p17, p18, p19, p20, p21, p22, p23);
        if (p12 != null) {
            p12.invoke();
        }
        if (p13 != null) {
            p13.invoke();
        }
        return;
    }

    public static final void e(android.widget.SeekBar p3, com.yunke.api.studio.model.BaseComponent p4, android.widget.TextView p5, int p6, int p7, android.widget.SeekBar p8, android.widget.TextView p9, int p10, int p11, android.widget.SeekBar p12, android.widget.TextView p13)
    {
        p3.setProgress(kotlin.ranges.a.l(p4.getGreenMattingLevel(), 0, 100));
        p5.setText(String.valueOf(p3.getProgress()));
        String v3_3 = kotlin.ranges.a.l(p4.getMattingGreenMinThreshold(), p6, p7);
        p8.setProgress(v3_3);
        p9.setText(String.valueOf(v3_3));
        String v3_6 = kotlin.ranges.a.l(p4.getMattingGreenMaxThreshold(), p10, p11);
        p12.setProgress(v3_6);
        p13.setText(String.valueOf(v3_6));
        return;
    }

    public static final void g(android.widget.ImageView p8, String p9, String p10, android.view.View p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$content");
        new y1.a$a(p8.getContext()).b(p9, p10, "", "知道了", 0, 0, 1).J();
        return;
    }

    public final void c(android.view.View p17, com.yunke.api.studio.model.BaseComponent p18, j4.a p19, j4.a p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "rootView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "component");
        j4.a v3_24 = timber.log.Timber.a;
        j4.a v4_8 = com.LanSongSDK.box.LSOColorNative.greenMattingLevelDefault();
        com.yunke.api.studio.model.BaseComponent v5_1 = new StringBuilder();
        v5_1.append(" LSOColorNative.greenMattingLevelDefault() = ");
        v5_1.append(v4_8);
        j4.a v6_2 = new Object[0];
        v3_24.a(v5_1.toString(), v6_2);
        j4.a v4_2 = com.LanSongSDK.box.LSOColorNative.greenMinDefault();
        j4.a v6_4 = new StringBuilder();
        v6_4.append(" LSOColorNative.greenMinDefault() = ");
        v6_4.append(v4_2);
        j4.a v6_5 = new Object[0];
        v3_24.a(v6_4.toString(), v6_5);
        j4.a v4_4 = com.LanSongSDK.box.LSOColorNative.greenMaxDefault();
        j4.a v6_7 = new StringBuilder();
        v6_7.append(" LSOColorNative.greenMaxDefault() = ");
        v6_7.append(v4_4);
        com.yunke.api.studio.model.BaseComponent v5_4 = new Object[0];
        v3_24.a(v6_7.toString(), v5_4);
        android.widget.SeekBar v13_8 = p17.findViewById(com.yunke.home.R$id.layoutGreenMattingParams);
        if (v13_8 != null) {
            com.yunke.api.studio.model.BaseComponent v5_6 = ((android.widget.SeekBar) p17.findViewById(com.yunke.home.R$id.seekBarGreenMattingLevel));
            if (v5_6 != null) {
                j4.a v4_7 = ((android.widget.TextView) p17.findViewById(com.yunke.home.R$id.tvGreenMattingLevelValue));
                if (v4_7 != null) {
                    android.widget.SeekBar v7_1 = ((android.widget.SeekBar) p17.findViewById(com.yunke.home.R$id.seekBarGreenMinThreshold));
                    if (v7_1 != null) {
                        android.widget.TextView v8_1 = ((android.widget.TextView) p17.findViewById(com.yunke.home.R$id.tvGreenMinThresholdValue));
                        if (v8_1 != null) {
                            android.widget.SeekBar v11_1 = ((android.widget.SeekBar) p17.findViewById(com.yunke.home.R$id.seekBarGreenMaxThreshold));
                            if (v11_1 != null) {
                                android.widget.TextView v12_1 = ((android.widget.TextView) p17.findViewById(com.yunke.home.R$id.tvGreenMaxThresholdValue));
                                if (v12_1 != null) {
                                    j4.a v4_0;
                                    j4.a v6_1;
                                    com.yunke.api.studio.model.BaseComponent v5_2;
                                    j4.a v3_12;
                                    com.yunke.api.studio.model.BaseComponent v2_0;
                                    j4.a v3_29 = com.yunke.api.studio.model.BaseComponent.Companion;
                                    com.yunke.api.studio.model.BaseComponent v2_2 = v5_6;
                                    com.yunke.api.studio.model.BaseComponent v5_7 = v3_29.mattingGreenMinStart();
                                    j4.a v6_9 = kotlin.ranges.a.d(v3_29.mattingGreenMinEnd(), v5_7);
                                    android.widget.SeekBar v9_1 = v3_29.mattingGreenMaxStart();
                                    android.widget.TextView v10_1 = kotlin.ranges.a.d(v3_29.mattingGreenMaxEnd(), v9_1);
                                    v7_1.setMin(v5_7);
                                    v7_1.setMax(v6_9);
                                    v11_1.setMin(v9_1);
                                    v11_1.setMax(v10_1);
                                    com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper.e(v2_2, p18, v4_7, v5_7, v6_9, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                    this.i(v13_8, p18.isGreenMattingEnabled());
                                    this.f(((android.widget.ImageView) p17.findViewById(com.yunke.home.R$id.ivGreenMattingLevelTip)), "抠绿强度", "抠绿强度控制抠除绿色的厉害程度，越大抠得越多。\n范围 0–100。\n灯光偏弱时可调大；灯光很强时建议调低。\n值过大时，若摄像头成像一般，边缘可能闪烁，降低强度可改善。");
                                    j4.a v3_7 = ((android.widget.ImageView) p17.findViewById(com.yunke.home.R$id.ivGreenMinThresholdTip));
                                    android.widget.SeekBar v13_2 = new StringBuilder();
                                    v13_2.append("黄色保护值对应最小抠绿点，范围 ");
                                    v13_2.append(v5_7);
                                    v13_2.append("–");
                                    v13_2.append(v6_9);
                                    v13_2.append("。\n数值越大，越能保护画面中的黄色，减少被误抠。");
                                    this.f(v3_7, "黄色保护值", v13_2.toString());
                                    j4.a v3_10 = ((android.widget.ImageView) p17.findViewById(com.yunke.home.R$id.ivGreenMaxThresholdTip));
                                    android.widget.SeekBar v13_5 = new StringBuilder();
                                    v13_5.append("蓝色保护值对应最大抠绿点，范围 ");
                                    v13_5.append(v9_1);
                                    v13_5.append("–");
                                    v13_5.append(v10_1);
                                    v13_5.append("。\n数值越大，越能保护画面中的蓝色，减少被误抠。");
                                    this.f(v3_10, "蓝色保护值", v13_5.toString());
                                    android.widget.TextView v15_4 = ((android.widget.TextView) p17.findViewById(com.yunke.home.R$id.tvResetGreenMattingParams));
                                    if (v15_4 == null) {
                                        v3_12 = p19;
                                        v5_2 = v2_2;
                                        v6_1 = v4_7;
                                        v2_0 = p18;
                                        v4_0 = p20;
                                    } else {
                                        v3_12 = p19;
                                        android.widget.SeekBar v13_7 = v11_1;
                                        android.widget.TextView v14_5 = v12_1;
                                        android.widget.SeekBar v9_0 = v7_1;
                                        android.widget.TextView v10_0 = v8_1;
                                        v5_2 = v2_2;
                                        v6_1 = v4_7;
                                        v2_0 = p18;
                                        v4_0 = p20;
                                        v7_1 = v9_0;
                                        v8_1 = v10_0;
                                        v11_1 = v13_7;
                                        v12_1 = v14_5;
                                        v15_4.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.j0(p18, p19, p20, v5_2, v6_1, v5_7, v6_9, v9_0, v10_0, v9_1, v10_1, v13_7, v14_5));
                                    }
                                    v5_2.setOnSeekBarChangeListener(this.h(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper$bind$2(v6_1, v2_0, v3_12), v4_0));
                                    v7_1.setOnSeekBarChangeListener(this.h(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper$bind$3(v8_1, v2_0, v3_12), v4_0));
                                    v11_1.setOnSeekBarChangeListener(this.h(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper$bind$4(v12_1, v2_0, v3_12), v4_0));
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public final void f(android.widget.ImageView p1, String p2, String p3)
    {
        if (p1 != null) {
            this = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.k0;
            this(p1, p2, p3);
            p1.setOnClickListener(this);
            return;
        } else {
            return;
        }
    }

    public final android.widget.SeekBar$OnSeekBarChangeListener h(j4.l p1, j4.a p2)
    {
        this = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.GreenMattingParamsHelper$a;
        this(p1, p2);
        return this;
    }

    public final void i(android.view.View p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "rootView");
        android.view.View v0_2 = p1.findViewById(com.yunke.home.R$id.layoutGreenMattingParams);
        if (v0_2 != null) {
            int v1_1;
            if (!p2) {
                v1_1 = 8;
            } else {
                v1_1 = 0;
            }
            v0_2.setVisibility(v1_1);
            return;
        } else {
            return;
        }
    }
}
