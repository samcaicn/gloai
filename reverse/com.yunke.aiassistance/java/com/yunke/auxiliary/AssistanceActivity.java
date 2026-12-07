package com.yunke.auxiliary;
public final class AssistanceActivity extends androidx.appcompat.app.AppCompatActivity {
    public static final com.yunke.auxiliary.AssistanceActivity$Companion Companion = None;
    private static final String TAG = "AssistanceActivity";
    private boolean isExitConsumePoints;
    private int replyRefineLevel;
    private com.kyleduo.switchbutton.SwitchButton switchState;

    public static synthetic void $r8$lambda$-RTzhhbrQ1GdhEaDhbUNMWfaPng(com.yunke.auxiliary.AssistanceActivity p0, android.widget.TextView p1, int p2)
    {
        com.yunke.auxiliary.AssistanceActivity.initListener$lambda$7$lambda$6(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit $r8$lambda$FWU7jMjOeNRHf80bn9JWcPFLwUw(com.yunke.auxiliary.AssistanceActivity p0, Boolean p1)
    {
        return com.yunke.auxiliary.AssistanceActivity.observeSwitchState$lambda$10(p0, p1);
    }

    public static synthetic void $r8$lambda$OdOwEw_MadUGq_Gj7qno_D17soY(com.yunke.auxiliary.AssistanceActivity p0, android.widget.TextView p1, android.view.View p2)
    {
        com.yunke.auxiliary.AssistanceActivity.initListener$lambda$7(p0, p1, p2);
        return;
    }

    public static synthetic void $r8$lambda$TwLC7soYXyGNQFbVlxqwVW3vGdk(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.auxiliary.AssistanceActivity.initListener$lambda$3(p0, p1);
        return;
    }

    public static synthetic void $r8$lambda$h-WwxN4z8NE4Lgi1u8w9C7J5vhU(com.yunke.auxiliary.AssistanceActivity p0, android.view.View p1)
    {
        com.yunke.auxiliary.AssistanceActivity.initListener$lambda$9(p0, p1);
        return;
    }

    public static synthetic void $r8$lambda$hRcdx_XDEMzwfOmib_BwGesna0A(com.yunke.auxiliary.AssistanceActivity p0, android.widget.TextView p1, android.widget.TextView p2, android.view.View p3)
    {
        com.yunke.auxiliary.AssistanceActivity.initListener$lambda$8(p0, p1, p2, p3);
        return;
    }

    public static synthetic void $r8$lambda$j_nTNnvz0zmJvJ7v734iBucuge8(com.yunke.auxiliary.AssistanceActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.auxiliary.AssistanceActivity.initListener$lambda$1(p0, p1, p2);
        return;
    }

    public static synthetic void $r8$lambda$qQyvLkHBja3uD8UNWC1wME9y4GA(com.yunke.auxiliary.AssistanceActivity p0, android.widget.TextView p1, android.view.View p2)
    {
        com.yunke.auxiliary.AssistanceActivity.initListener$lambda$5(p0, p1, p2);
        return;
    }

    public static synthetic void $r8$lambda$rXvVV-J6RufydLi8o-2lSIkRuwQ(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.auxiliary.AssistanceActivity.initListener$lambda$2(p0, p1);
        return;
    }

    public static synthetic void $r8$lambda$xK5y9lBye01_2mZhCMzQ1IDEKE0(com.yunke.auxiliary.AssistanceActivity p0, android.view.View p1)
    {
        com.yunke.auxiliary.AssistanceActivity.initListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void $r8$lambda$xklHdWEknZIJJsX87xaxmhHCQH4(com.yunke.auxiliary.AssistanceActivity p0, android.widget.TextView p1, boolean p2)
    {
        com.yunke.auxiliary.AssistanceActivity.initListener$lambda$5$lambda$4(p0, p1, p2);
        return;
    }

    static AssistanceActivity()
    {
        com.yunke.auxiliary.AssistanceActivity.Companion = new com.yunke.auxiliary.AssistanceActivity$Companion(0);
        return;
    }

    public AssistanceActivity()
    {
        this.replyRefineLevel = 1;
        return;
    }

    private final void clearAISettingsSP()
    {
        com.yunke.auxiliary.util.SPUtils.remove("keyword_highlight_enabled");
        com.yunke.auxiliary.util.SPUtils.remove("auto_summary_enabled");
        com.yunke.auxiliary.util.SPUtils.remove("exit_consume_points");
        com.yunke.auxiliary.util.SPUtils.remove("reply_refine_level");
        return;
    }

    private final void initListener()
    {
        this.findViewById(com.yunke.auxiliary.R$id.ibBack).setOnClickListener(new com.yunke.auxiliary.AssistanceActivity$$ExternalSyntheticLambda3(this));
        android.view.View v0_1 = this.switchState;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("switchState");
            v0_1 = 0;
        }
        v0_1.setOnCheckedChangeListener(new com.yunke.auxiliary.AssistanceActivity$$ExternalSyntheticLambda4(this));
        ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(com.yunke.auxiliary.R$id.switchKeywordHighlight)).setOnCheckedChangeListener(new com.yunke.auxiliary.AssistanceActivity$$ExternalSyntheticLambda5());
        ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(com.yunke.auxiliary.R$id.switchAutoSummary)).setOnCheckedChangeListener(new com.yunke.auxiliary.AssistanceActivity$$ExternalSyntheticLambda6());
        android.view.View v0_11 = ((android.widget.TextView) this.findViewById(com.yunke.auxiliary.R$id.tvExitPointsDesc));
        this.findViewById(com.yunke.auxiliary.R$id.tvExitPointsEdit).setOnClickListener(new com.yunke.auxiliary.AssistanceActivity$$ExternalSyntheticLambda7(this, v0_11));
        com.yunke.auxiliary.AssistanceActivity$$ExternalSyntheticLambda10 v1_12 = ((android.widget.TextView) this.findViewById(com.yunke.auxiliary.R$id.tvReplyRefineDesc));
        this.findViewById(com.yunke.auxiliary.R$id.tvReplyRefineEdit).setOnClickListener(new com.yunke.auxiliary.AssistanceActivity$$ExternalSyntheticLambda8(this, v1_12));
        this.findViewById(com.yunke.auxiliary.R$id.tvResetDefault).setOnClickListener(new com.yunke.auxiliary.AssistanceActivity$$ExternalSyntheticLambda9(this, v0_11, v1_12));
        this.findViewById(com.yunke.auxiliary.R$id.tvSavePlan).setOnClickListener(new com.yunke.auxiliary.AssistanceActivity$$ExternalSyntheticLambda10(this));
        return;
    }

    private static final void initListener$lambda$0(com.yunke.auxiliary.AssistanceActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private static final void initListener$lambda$1(com.yunke.auxiliary.AssistanceActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.onSwitchChanged(p2);
        return;
    }

    private static final void initListener$lambda$2(android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.auxiliary.util.SPUtils.put("keyword_highlight_enabled", Boolean.valueOf(p2));
        com.yunke.auxiliary.util.LogUtil.w("AssistanceActivity", new StringBuilder("关键词高亮: ").append(p2).toString());
        return;
    }

    private static final void initListener$lambda$3(android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.auxiliary.util.SPUtils.put("auto_summary_enabled", Boolean.valueOf(p2));
        com.yunke.auxiliary.util.LogUtil.w("AssistanceActivity", new StringBuilder("自动填写来电总结: ").append(p2).toString());
        return;
    }

    private static final void initListener$lambda$5(com.yunke.auxiliary.AssistanceActivity p2, android.widget.TextView p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.auxiliary.util.DialogHelper.showExitPointsDialog(((android.content.Context) p2), p2.isExitConsumePoints, new com.yunke.auxiliary.AssistanceActivity$$ExternalSyntheticLambda0(p2, p3));
        return;
    }

    private static final void initListener$lambda$5$lambda$4(com.yunke.auxiliary.AssistanceActivity p1, android.widget.TextView p2, boolean p3)
    {
        int v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.isExitConsumePoints = p3;
        if (!p3) {
            v0_1 = com.yunke.auxiliary.R$string.exit_consume_points_discard;
        } else {
            v0_1 = com.yunke.auxiliary.R$string.exit_consume_points_keep;
        }
        p2.setText(((CharSequence) p1.getString(v0_1)));
        com.yunke.auxiliary.util.SPUtils.put("exit_consume_points", Boolean.valueOf(p3));
        com.yunke.auxiliary.util.LogUtil.w("AssistanceActivity", new StringBuilder("退出消耗点数: ").append(p3).toString());
        return;
    }

    private static final void initListener$lambda$7(com.yunke.auxiliary.AssistanceActivity p2, android.widget.TextView p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.auxiliary.util.DialogHelper.showReplyRefineDialog(((android.content.Context) p2), p2.replyRefineLevel, new com.yunke.auxiliary.AssistanceActivity$$ExternalSyntheticLambda2(p2, p3));
        return;
    }

    private static final void initListener$lambda$7$lambda$6(com.yunke.auxiliary.AssistanceActivity p1, android.widget.TextView p2, int p3)
    {
        String v3_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.replyRefineLevel = p3;
        if (p3 == null) {
            v3_5 = com.yunke.auxiliary.R$string.setting_reply_refine_simple;
        } else {
            if (p3 == 1) {
                v3_5 = com.yunke.auxiliary.R$string.setting_reply_refine_standard;
            } else {
                v3_5 = com.yunke.auxiliary.R$string.setting_reply_refine_rich;
            }
        }
        p2.setText(((CharSequence) p1.getString(v3_5)));
        com.yunke.auxiliary.util.SPUtils.put("reply_refine_level", Integer.valueOf(p1.replyRefineLevel));
        com.yunke.auxiliary.util.LogUtil.w("AssistanceActivity", new StringBuilder("回复话术提炼: ").append(p1.replyRefineLevel).toString());
        return;
    }

    private static final void initListener$lambda$8(com.yunke.auxiliary.AssistanceActivity p2, android.widget.TextView p3, android.widget.TextView p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        ((com.kyleduo.switchbutton.SwitchButton) p2.findViewById(com.yunke.auxiliary.R$id.switchKeywordHighlight)).setChecked(1);
        ((com.kyleduo.switchbutton.SwitchButton) p2.findViewById(com.yunke.auxiliary.R$id.switchAutoSummary)).setChecked(0);
        p2.isExitConsumePoints = 0;
        p3.setText(((CharSequence) p2.getString(com.yunke.auxiliary.R$string.exit_consume_points_discard)));
        p2.replyRefineLevel = 1;
        p4.setText(((CharSequence) p2.getString(com.yunke.auxiliary.R$string.setting_reply_refine_standard)));
        p2.clearAISettingsSP();
        com.yunke.auxiliary.util.LogUtil.w("AssistanceActivity", "恢复默认");
        com.yunke.enterprise.service.common.toast.ToastUtil.showToast(com.yunke.auxiliary.R$string.toast_reset_default);
        return;
    }

    private static final void initListener$lambda$9(com.yunke.auxiliary.AssistanceActivity p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        String v5_11 = ((com.kyleduo.switchbutton.SwitchButton) p4.findViewById(com.yunke.auxiliary.R$id.switchKeywordHighlight)).isChecked();
        String v0_2 = ((com.kyleduo.switchbutton.SwitchButton) p4.findViewById(com.yunke.auxiliary.R$id.switchAutoSummary)).isChecked();
        com.yunke.auxiliary.util.SPUtils.put("keyword_highlight_enabled", Boolean.valueOf(v5_11));
        com.yunke.auxiliary.util.SPUtils.put("auto_summary_enabled", Boolean.valueOf(v0_2));
        com.yunke.auxiliary.util.SPUtils.put("exit_consume_points", Boolean.valueOf(p4.isExitConsumePoints));
        com.yunke.auxiliary.util.SPUtils.put("reply_refine_level", Integer.valueOf(p4.replyRefineLevel));
        com.yunke.auxiliary.util.LogUtil.w("AssistanceActivity", new StringBuilder("保存方案: keyword=").append(v5_11).append(", summary=").append(v0_2).append(", exit=").append(p4.isExitConsumePoints).append(", refine=").append(p4.replyRefineLevel).toString());
        com.yunke.enterprise.service.common.toast.ToastUtil.showToast(com.yunke.auxiliary.R$string.toast_save_success);
        return;
    }

    private final void initView()
    {
        this.switchState = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(com.yunke.auxiliary.R$id.switch_ai_realtime));
        android.widget.TextView v0_11 = com.yunke.auxiliary.AuxiliaryUtil.isPhoneSupport();
        int v2_16 = Boolean.valueOf(0);
        if (v0_11 != null) {
            int v2_11;
            this.updateSwitchUI(com.yunke.auxiliary.AuxiliaryUtil.isOpenAI());
            android.widget.TextView v0_3 = com.yunke.auxiliary.util.SPUtils.get("keyword_highlight_enabled", Boolean.valueOf(1));
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3, "null cannot be cast to non-null type kotlin.Boolean");
            android.widget.TextView v0_6 = ((Boolean) v0_3).booleanValue();
            boolean v4_1 = com.yunke.auxiliary.util.SPUtils.get("auto_summary_enabled", v2_16);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1, "null cannot be cast to non-null type kotlin.Boolean");
            boolean v4_3 = ((Boolean) v4_1).booleanValue();
            int v2_0 = com.yunke.auxiliary.util.SPUtils.get("exit_consume_points", v2_16);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0, "null cannot be cast to non-null type kotlin.Boolean");
            this.isExitConsumePoints = ((Boolean) v2_0).booleanValue();
            int v2_4 = com.yunke.auxiliary.util.SPUtils.get("reply_refine_level", Integer.valueOf(1));
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4, "null cannot be cast to non-null type kotlin.Int");
            this.replyRefineLevel = ((Integer) v2_4).intValue();
            ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(com.yunke.auxiliary.R$id.switchKeywordHighlight)).setChecked(v0_6);
            ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(com.yunke.auxiliary.R$id.switchAutoSummary)).setChecked(v4_3);
            if (!this.isExitConsumePoints) {
                v2_11 = com.yunke.auxiliary.R$string.exit_consume_points_discard;
            } else {
                v2_11 = com.yunke.auxiliary.R$string.exit_consume_points_keep;
            }
            CharSequence v1_2;
            ((android.widget.TextView) this.findViewById(com.yunke.auxiliary.R$id.tvExitPointsDesc)).setText(((CharSequence) this.getString(v2_11)));
            int v2_14 = this.replyRefineLevel;
            if (v2_14 == 0) {
                v1_2 = com.yunke.auxiliary.R$string.setting_reply_refine_simple;
            } else {
                if (v2_14 == 1) {
                    v1_2 = com.yunke.auxiliary.R$string.setting_reply_refine_standard;
                } else {
                    v1_2 = com.yunke.auxiliary.R$string.setting_reply_refine_rich;
                }
            }
            ((android.widget.TextView) this.findViewById(com.yunke.auxiliary.R$id.tvReplyRefineDesc)).setText(((CharSequence) this.getString(v1_2)));
            return;
        } else {
            android.widget.TextView v0_18 = this.switchState;
            int v2_15 = 0;
            if (v0_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("switchState");
                v0_18 = 0;
            }
            v0_18.setEnabled(0);
            android.widget.TextView v0_19 = this.switchState;
            if (v0_19 != null) {
                v2_15 = v0_19;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("switchState");
            }
            v2_15.setChecked(0);
            return;
        }
    }

    private final void observeSwitchState()
    {
        com.yunke.auxiliary.AIAuxiliaryState.INSTANCE.getTotalSwitchLD().observe(((androidx.lifecycle.LifecycleOwner) this), ((androidx.lifecycle.Observer) new com.yunke.auxiliary.AssistanceActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.auxiliary.AssistanceActivity$$ExternalSyntheticLambda1(this))));
        return;
    }

    private static final kotlin.Unit observeSwitchState$lambda$10(com.yunke.auxiliary.AssistanceActivity p1, Boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNull(p2);
        p1.updateSwitchUI(p2.booleanValue());
        return kotlin.Unit.INSTANCE;
    }

    private final void onSwitchChanged(boolean p2)
    {
        com.yunke.auxiliary.AuxiliaryUtil.setUserSwitchEnabled(p2);
        if (com.yunke.auxiliary.broadcast.BroadcastManage.INSTANCE.isOnThePhone()) {
            if (p2 == null) {
                com.yunke.auxiliary.util.WindowManage.hideFloat();
                com.yunke.auxiliary.util.LogUtil.w("AssistanceActivity", "通话中关闭AI辅助，隐藏悬浮球");
                return;
            } else {
                com.yunke.auxiliary.util.WindowManage.showFloat(((android.content.Context) this));
                com.yunke.auxiliary.util.LogUtil.w("AssistanceActivity", "通话中开启AI辅助，显示悬浮球");
                return;
            }
        } else {
            return;
        }
    }

    private final void setupStatusBar()
    {
        android.view.View v0_0 = this.getWindow();
        v0_0.setStatusBarColor(0);
        v0_0.setNavigationBarColor(0);
        v0_0.getDecorView().setSystemUiVisibility(9984);
        return;
    }

    private final void updateSwitchUI(boolean p4)
    {
        com.kyleduo.switchbutton.SwitchButton v0 = 0;
        if (p4) {
            boolean v4_4 = this.switchState;
            if (!v4_4) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("switchState");
                v4_4 = 0;
            }
            v4_4.setEnabled(1);
            boolean v4_5 = this.switchState;
            if (v4_5) {
                v0 = v4_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("switchState");
            }
            v0.setChecked(com.yunke.auxiliary.AuxiliaryUtil.isUserSwitchEnabled());
            return;
        } else {
            boolean v4_2 = this.switchState;
            if (!v4_2) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("switchState");
                v4_2 = 0;
            }
            v4_2.setEnabled(0);
            boolean v4_3 = this.switchState;
            if (v4_3) {
                v0 = v4_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("switchState");
            }
            v0.setChecked(0);
            return;
        }
    }

    protected void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.setContentView(com.yunke.auxiliary.R$layout.activity_assistance_settings);
        this.setupStatusBar();
        this.initView();
        this.initListener();
        this.observeSwitchState();
        return;
    }
}
