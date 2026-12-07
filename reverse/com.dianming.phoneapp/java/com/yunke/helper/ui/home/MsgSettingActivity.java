package com.yunke.helper.ui.home;
public final class MsgSettingActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.ActivityMsgSettingBinding a;
    private android.view.View$OnClickListener b;

    static MsgSettingActivity()
    {
        return;
    }

    public MsgSettingActivity()
    {
        this.b = new com.yunke.helper.ui.home.m(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.home.MsgSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.home.MsgSettingActivity.N(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityMsgSettingBinding K(com.yunke.helper.ui.home.MsgSettingActivity p0)
    {
        return p0.a;
    }

    private final void L()
    {
        com.yunke.common.net.d.witchNewWxz().C().enqueue(new com.yunke.helper.ui.home.MsgSettingActivity$getPushConfig$1(this));
        return;
    }

    private final void M()
    {
        com.kyleduo.switchbutton.SwitchButton v0_0 = this.a;
        if (v0_0 != null) {
            com.kyleduo.switchbutton.SwitchButton v0_3 = v0_0.switchBrowse;
            if (v0_3 != null) {
                v0_3.setOnClickListener(this.b);
            }
        }
        com.kyleduo.switchbutton.SwitchButton v0_4 = this.a;
        if (v0_4 != null) {
            com.kyleduo.switchbutton.SwitchButton v0_5 = v0_4.switchTaskNew;
            if (v0_5 != null) {
                v0_5.setOnClickListener(this.b);
            }
        }
        com.kyleduo.switchbutton.SwitchButton v0_1 = this.a;
        if (v0_1 != null) {
            com.kyleduo.switchbutton.SwitchButton v0_2 = v0_1.switchTaskReward;
            if (v0_2 != null) {
                v0_2.setOnClickListener(this.b);
            }
        }
        return;
    }

    private static final void N(com.yunke.helper.ui.home.MsgSettingActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.common.net.request.PushConfigBody v4_3 = p4.getId();
        String v0_12 = p3.a;
        int v1 = 2;
        if (v0_12 != null) {
            String v0_24 = v0_12.switchBrowse;
            if ((v0_24 != null) && (v4_3 == v0_24.getId())) {
                com.yunke.common.net.request.PushConfigBody v4_9 = new com.yunke.common.net.request.PushConfigBody();
                String v0_19 = p3.a;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_19);
                if (v0_19.switchBrowse.isChecked()) {
                    v1 = 1;
                }
                com.yunke.common.net.request.PushConfigBody v4_10 = v4_9.setBrowse(Integer.valueOf(v1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "PushConfigBody().setBrow…owse.isChecked) 1 else 2)");
                p3.O(v4_10);
                return;
            }
        }
        String v0_2 = p3.a;
        if (v0_2 != null) {
            String v0_3 = v0_2.switchTaskNew;
            if ((v0_3 != null) && (v4_3 == v0_3.getId())) {
                com.yunke.common.net.request.PushConfigBody v4_6 = new com.yunke.common.net.request.PushConfigBody();
                String v0_14 = p3.a;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_14);
                if (v0_14.switchTaskNew.isChecked()) {
                    v1 = 1;
                }
                com.yunke.common.net.request.PushConfigBody v4_7 = v4_6.setTaskNew(Integer.valueOf(v1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "PushConfigBody().setTask…kNew.isChecked) 1 else 2)");
                p3.O(v4_7);
                return;
            }
        }
        String v0_5 = p3.a;
        if (v0_5 != null) {
            String v0_6 = v0_5.switchTaskReward;
            if ((v0_6 != null) && (v4_3 == v0_6.getId())) {
                com.yunke.common.net.request.PushConfigBody v4_2 = new com.yunke.common.net.request.PushConfigBody();
                String v0_8 = p3.a;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
                if (v0_8.switchTaskReward.isChecked()) {
                    v1 = 1;
                }
                com.yunke.common.net.request.PushConfigBody v4_4 = v4_2.setTaskReward(Integer.valueOf(v1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "PushConfigBody().setTask…ward.isChecked) 1 else 2)");
                p3.O(v4_4);
            }
        }
        return;
    }

    private final void O(com.yunke.common.net.request.PushConfigBody p2)
    {
        com.yunke.common.net.d.witchNewWxz().O2(p2).enqueue(new com.yunke.helper.ui.home.MsgSettingActivity$updatePushConfig$1());
        return;
    }

    protected void initView()
    {
        com.yunke.helper.ui.databinding.ActivityMsgSettingBinding v0_0 = this.a;
        if (v0_0 != null) {
            com.yunke.helper.ui.databinding.ActivityMsgSettingBinding v0_4 = v0_0.titlebar;
            if (v0_4 != null) {
                v0_4.a(this, "提示设置");
            }
        }
        if (com.yunke.login.l0.A().x()) {
            com.yunke.helper.ui.databinding.ActivityMsgSettingBinding v0_2;
            com.yunke.helper.ui.databinding.ActivityMsgSettingBinding v0_1 = this.a;
            androidx.constraintlayout.widget.Group v1_0 = 0;
            if (v0_1 == null) {
                v0_2 = 0;
            } else {
                v0_2 = v0_1.groupTaskNew;
            }
            if (v0_2 != null) {
                v0_2.setVisibility(0);
            }
            com.yunke.helper.ui.databinding.ActivityMsgSettingBinding v0_3 = this.a;
            if (v0_3 != null) {
                v1_0 = v0_3.groupTaskReward;
            }
            if (v1_0 != null) {
                v1_0.setVisibility(0);
            }
        }
        this.M();
        this.L();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_3;
        int v0_2 = com.yunke.helper.ui.databinding.ActivityMsgSettingBinding.inflate(android.view.LayoutInflater.from(this));
        this.a = v0_2;
        if (v0_2 == 0) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.getRoot();
        }
        this.setRootView(v0_3);
        return 0;
    }
}
