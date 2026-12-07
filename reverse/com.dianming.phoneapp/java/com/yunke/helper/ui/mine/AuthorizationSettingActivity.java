package com.yunke.helper.ui.mine;
public final class AuthorizationSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.AvtivityAuthorizationSettingBinding a;
    private int[] b;

    static AuthorizationSettingActivity()
    {
        return;
    }

    public AuthorizationSettingActivity()
    {
        this.b = new int[] {2131233256, 2131233256, 2131233256, 2131233256, 2131233256});
        return;
    }

    private final boolean K(String p1)
    {
        if (androidx.core.content.ContextCompat.checkSelfPermission(this, p1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void L(String p5)
    {
        new java.util.Random(4).nextInt();
        android.net.Uri v1_4 = this.getPackageName();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("package:");
        v2_1.append(v1_4);
        this.startActivity(new android.content.Intent(p5, android.net.Uri.parse(v2_1.toString())));
        return;
    }

    private final void N()
    {
        boolean v0_0 = this.a;
        android.widget.TextView v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvMessage.setOnClickListener(this);
        boolean v0_1 = this.a;
        if (!v0_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvService.setOnClickListener(this);
        boolean v0_3 = this.a;
        if (!v0_3) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvWindow.setOnClickListener(this);
        boolean v0_5 = this.a;
        if (!v0_5) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvScreenRecording.setOnClickListener(this);
        boolean v0_8 = com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
        com.yunke.helper.ui.databinding.AvtivityAuthorizationSettingBinding v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        this.O(v0_8, v3_0.tvService);
        boolean v0_9 = com.yunke.helper.y0.b(this);
        com.yunke.helper.ui.databinding.AvtivityAuthorizationSettingBinding v3_2 = this.a;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        this.O(v0_9, v3_2.tvWindow);
        boolean v0_10 = com.yunke.helper.y0.a(this);
        com.yunke.helper.ui.databinding.AvtivityAuthorizationSettingBinding v3_4 = this.a;
        if (v3_4 != null) {
            v1_0 = v3_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        this.O(v0_10, v1_0.tvMessage);
        return;
    }

    private final void O(boolean p2, android.widget.TextView p3)
    {
        String v0;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
        if (!p2) {
            v0 = "设置权限";
        } else {
            v0 = "已允许";
        }
        p3.setText(v0);
        p3.setSelected(p2);
        return;
    }

    public final int[] J()
    {
        return this.b;
    }

    public final void M(int[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.a(this, "授权管理");
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        android.widget.TextView v0_6 = v0_3.tvBg;
        String v3_8 = com.blankj.utilcode.util.h.l();
        StringBuilder v4_5 = new StringBuilder();
        v4_5.append("为向您提供更好的用户体验，");
        v4_5.append(v3_8);
        v4_5.append("在特定的场景需要向您申请以下系统权限。");
        v0_6.setText(v4_5.toString());
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        android.widget.TextView v0_10 = v0_9.tvAddressBookText;
        String v3_11 = com.blankj.utilcode.util.h.l();
        StringBuilder v4_7 = new StringBuilder();
        v4_7.append(" 允许");
        v4_7.append(v3_11);
        v4_7.append("访问通讯录");
        v0_10.setText(v4_7.toString());
        android.widget.TextView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        android.widget.TextView v0_12 = v0_11.tvPhotoText;
        String v3_14 = com.blankj.utilcode.util.h.l();
        StringBuilder v4_9 = new StringBuilder();
        v4_9.append(" 允许");
        v4_9.append(v3_14);
        v4_9.append("访问手机相机");
        v0_12.setText(v4_9.toString());
        android.widget.TextView v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        android.widget.TextView v0_15 = v0_13.tvVoiceText;
        String v3_17 = com.blankj.utilcode.util.h.l();
        StringBuilder v4_11 = new StringBuilder();
        v4_11.append(" 允许");
        v4_11.append(v3_17);
        v4_11.append("访问录音");
        v0_15.setText(v4_11.toString());
        android.widget.TextView v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        android.widget.TextView v0_17 = v0_16.tvMessageText;
        String v3_21 = com.blankj.utilcode.util.h.l();
        StringBuilder v4_13 = new StringBuilder();
        v4_13.append(" 允许");
        v4_13.append(v3_21);
        v4_13.append("推送消息");
        v0_17.setText(v4_13.toString());
        android.widget.TextView v0_18 = this.a;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        android.widget.TextView v0_19 = v0_18.tvServiceText;
        String v3_24 = com.blankj.utilcode.util.h.l();
        StringBuilder v4_15 = new StringBuilder();
        v4_15.append(" 允许");
        v4_15.append(v3_24);
        v4_15.append("开启无障碍服务");
        v0_19.setText(v4_15.toString());
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        android.widget.TextView v0_2 = v0_1.tvPhoneText;
        String v3_2 = com.blankj.utilcode.util.h.l();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append(" 允许");
        v4_1.append(v3_2);
        v4_1.append("拨打电话和管理通话");
        v0_2.setText(v4_1.toString());
        android.widget.TextView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        android.widget.TextView v0_5 = v0_4.tvWindowText;
        String v3_5 = com.blankj.utilcode.util.h.l();
        StringBuilder v4_3 = new StringBuilder();
        v4_3.append(" 允许");
        v4_3.append(v3_5);
        v4_3.append("拨悬浮窗");
        v0_5.setText(v4_3.toString());
        android.widget.TextView v0_7 = this.a;
        if (v0_7 != null) {
            v1_0 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.TextView v0_8 = v1_0.tvScreenRecordingText;
        String v1_1 = com.blankj.utilcode.util.h.l();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(" 允许");
        v2_1.append(v1_1);
        v2_1.append("录制屏幕");
        v0_8.setText(v2_1.toString());
        return;
    }

    protected void onActivityResult(int p1, int p2, android.content.Intent p3)
    {
        super.onActivityResult(p1, p2, p3);
        return;
    }

    public void onClick(android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        com.yunke.helper.ui.databinding.AvtivityAuthorizationSettingBinding v0_1 = 0;
        switch (p4.getId()) {
            case 2131365517:
            case 2131366169:
                String v4_10 = this.a;
                if (v4_10 != null) {
                    v0_1 = v4_10;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual("设置权限", v0_1.tvWindow.getText().toString())) {
                } else {
                    this.L("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                }
                break;
            case 2131365826:
                String v4_5 = this.a;
                if (v4_5 != null) {
                    v0_1 = v4_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                kotlin.jvm.internal.Intrinsics.areEqual("设置权限", v0_1.tvScreenRecording.getText().toString());
                return;
            case 2131365864:
                String v4_16 = this.a;
                if (v4_16 != null) {
                    v0_1 = v4_16;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual("设置权限", v0_1.tvService.getText().toString())) {
                } else {
                    com.yunke.helper.accessibility.n.I0(this);
                    return;
                }
            default:
        }
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.N();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.AvtivityAuthorizationSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(this))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
