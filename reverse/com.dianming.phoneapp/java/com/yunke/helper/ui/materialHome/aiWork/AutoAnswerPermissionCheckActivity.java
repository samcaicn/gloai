package com.yunke.helper.ui.materialHome.aiWork;
public final class AutoAnswerPermissionCheckActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.ActivityAutoAnswerPermissionCheckBinding a;
    private boolean b;

    static AutoAnswerPermissionCheckActivity()
    {
        return;
    }

    public AutoAnswerPermissionCheckActivity()
    {
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAutoAnswerPermissionCheckBinding J(com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity p0)
    {
        return p0.a;
    }

    private final boolean gotoNotificationAccessSetting()
    {
        android.content.Intent v2_1 = new android.content.Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
        v2_1.addFlags(268435456);
        this.startActivity(v2_1);
        return 1;
    }

    private final boolean isNotificationListenersEnabled()
    {
        int v0_0 = this.getPackageName();
        try {
            String[] v2_4 = android.provider.Settings$Secure.getString(this.getContentResolver(), "enabled_notification_listeners");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "getString(\n             …_listeners\"\n            )");
            int v4_1 = new StringBuilder();
            v4_1.append("-----flat--------> ");
            v4_1.append(v2_4);
            com.yunke.util.LogUtils.a.c(v4_1.toString());
        } catch (Exception) {
            return 0;
        }
        if (android.text.TextUtils.isEmpty(v2_4)) {
            return 0;
        } else {
            int v3_4 = new String[0];
            String[] v2_2 = ((String[]) new kotlin.text.Regex(":").split(v2_4, 0).toArray(v3_4));
            int v3_5 = v2_2.length;
            int v4_4 = 0;
            while (v4_4 < v3_5) {
                boolean v5_2 = android.content.ComponentName.unflattenFromString(v2_2[v4_4]);
                if ((!v5_2) || (!android.text.TextUtils.equals(v0_0, v5_2.getPackageName()))) {
                    v4_4++;
                } else {
                    return 1;
                }
            }
            return 0;
        }
    }

    public final void K()
    {
        boolean v0_7 = com.yunke.helper.utils.k.b(this, "com.google.android.projection.gearhead");
        android.widget.ImageView v1_21 = this.a;
        com.yunke.helper.ui.databinding.ActivityAutoAnswerPermissionCheckBinding v2 = 0;
        if (v1_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_21 = 0;
        }
        int v6_2;
        int v4 = 0;
        if (!v0_7) {
            v6_2 = 0;
        } else {
            v6_2 = 8;
        }
        v1_21.tvApkOpen.setVisibility(v6_2);
        android.widget.ImageView v1_14 = this.a;
        if (v1_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_14 = 0;
        }
        int v6_5;
        if (!v0_7) {
            v6_5 = 8;
        } else {
            v6_5 = 0;
        }
        v1_14.tvApkRun.setVisibility(v6_5);
        android.widget.ImageView v1_19 = this.a;
        if (v1_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_19 = 0;
        }
        v1_19.ivApk.setSelected(v0_7);
        boolean v0_10 = com.hjq.permissions.g0.j(this, new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"}));
        android.widget.ImageView v1_22 = this.a;
        if (v1_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_22 = 0;
        }
        int v6_6;
        if (!v0_10) {
            v6_6 = 0;
        } else {
            v6_6 = 8;
        }
        v1_22.tvRunOpen.setVisibility(v6_6);
        android.widget.ImageView v1_24 = this.a;
        if (v1_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_24 = 0;
        }
        int v6_7;
        if (!v0_10) {
            v6_7 = 8;
        } else {
            v6_7 = 0;
        }
        v1_24.tvRunRun.setVisibility(v6_7);
        android.widget.ImageView v1_26 = this.a;
        if (v1_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_26 = 0;
        }
        v1_26.ivRun.setSelected(v0_10);
        boolean v0_11 = this.isNotificationListenersEnabled();
        android.widget.ImageView v1_28 = this.a;
        if (v1_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_28 = 0;
        }
        int v6_8;
        if (!v0_11) {
            v6_8 = 0;
        } else {
            v6_8 = 8;
        }
        v1_28.tvNotifyOpen.setVisibility(v6_8);
        android.widget.ImageView v1_30 = this.a;
        if (v1_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_30 = 0;
        }
        int v6_9;
        if (!v0_11) {
            v6_9 = 8;
        } else {
            v6_9 = 0;
        }
        v1_30.tvNotifyRun.setVisibility(v6_9);
        android.widget.ImageView v1_32 = this.a;
        if (v1_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_32 = 0;
        }
        v1_32.ivNotify.setSelected(v0_11);
        boolean v0_13 = com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
        android.widget.ImageView v1_35 = this.a;
        if (v1_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_35 = 0;
        }
        int v6_10;
        if (!v0_13) {
            v6_10 = 0;
        } else {
            v6_10 = 8;
        }
        v1_35.tvWzaOpen.setVisibility(v6_10);
        android.widget.ImageView v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v6_0;
        if (!v0_13) {
            v6_0 = 8;
        } else {
            v6_0 = 0;
        }
        v1_0.tvWzaRun.setVisibility(v6_0);
        android.widget.ImageView v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v1_2.ivWza.setSelected(v0_13);
        boolean v0_3 = com.hjq.permissions.g0.j(this, new String[] {"android.permission.SYSTEM_ALERT_WINDOW"}));
        android.widget.ImageView v1_4 = this.a;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        int v6_1;
        if (!v0_3) {
            v6_1 = 0;
        } else {
            v6_1 = 8;
        }
        v1_4.tvWinOpen.setVisibility(v6_1);
        android.widget.ImageView v1_6 = this.a;
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_6 = 0;
        }
        int v6_3;
        if (!v0_3) {
            v6_3 = 8;
        } else {
            v6_3 = 0;
        }
        v1_6.tvWinRun.setVisibility(v6_3);
        android.widget.ImageView v1_8 = this.a;
        if (v1_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_8 = 0;
        }
        v1_8.ivWin.setSelected(v0_3);
        boolean v0_6 = com.hjq.permissions.g0.j(this, new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}));
        android.widget.ImageView v1_11 = this.a;
        if (v1_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_11 = 0;
        }
        int v6_4;
        if (!v0_6) {
            v6_4 = 0;
        } else {
            v6_4 = 8;
        }
        v1_11.tvSdCardOpen.setVisibility(v6_4);
        android.widget.ImageView v1_13 = this.a;
        if (v1_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_13 = 0;
        }
        if (!v0_6) {
            v4 = 8;
        }
        v1_13.tvSdCardRun.setVisibility(v4);
        android.widget.ImageView v1_16 = this.a;
        if (v1_16 != null) {
            v2 = v1_16;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.ivSdCard.setSelected(v0_6);
        return;
    }

    public final boolean L()
    {
        return this.b;
    }

    public final void M(boolean p1)
    {
        this.b = p1;
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.getIntent();
        com.yunke.helper.ui.databinding.ActivityAutoAnswerPermissionCheckBinding v1 = 0;
        if (v0_0 != null) {
            int v4 = 0;
            android.widget.TextView v0_12 = v0_0.getIntExtra("source", 0);
            androidx.constraintlayout.widget.ConstraintLayout v3_0 = this.a;
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_0 = 0;
            }
            int v6_0;
            if (v0_12 <= null) {
                v6_0 = 0;
            } else {
                v6_0 = 8;
            }
            v3_0.clApk.setVisibility(v6_0);
            androidx.constraintlayout.widget.ConstraintLayout v3_2 = this.a;
            if (v3_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_2 = 0;
            }
            int v6_1;
            if (v0_12 != null) {
                v6_1 = 0;
            } else {
                v6_1 = 8;
            }
            v3_2.clWin.setVisibility(v6_1);
            androidx.constraintlayout.widget.ConstraintLayout v3_4 = this.a;
            if (v3_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_4 = 0;
            }
            int v6_2;
            if (v0_12 != null) {
                v6_2 = 0;
            } else {
                v6_2 = 8;
            }
            v3_4.clWza.setVisibility(v6_2);
            androidx.constraintlayout.widget.ConstraintLayout v3_6 = this.a;
            if (v3_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_6 = 0;
            }
            if (v0_12 == null) {
                v4 = 8;
            }
            v3_6.clSdCard.setVisibility(v4);
        }
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titleBar.a(this, "权限检查");
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvNotifyOpen.setOnClickListener(this);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvApkOpen.setOnClickListener(this);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvRunOpen.setOnClickListener(this);
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvWzaOpen.setOnClickListener(this);
        android.widget.TextView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvWinOpen.setOnClickListener(this);
        android.widget.TextView v0_14 = this.a;
        if (v0_14 != null) {
            v1 = v0_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvSdCardOpen.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p5)
    {
        com.hjq.permissions.g0 v5_7;
        com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity$onClick$3 v0_0 = 0;
        if (p5 == null) {
            v5_7 = 0;
        } else {
            v5_7 = Integer.valueOf(p5.getId());
        }
        android.content.Intent v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        android.content.Intent v1_8 = v1_3.tvWinOpen.getId();
        if ((v5_7 == null) || (v5_7.intValue() != v1_8)) {
            android.content.Intent v1_9 = this.a;
            if (v1_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_9 = 0;
            }
            android.content.Intent v1_11 = v1_9.tvWzaOpen.getId();
            if ((v5_7 == null) || (v5_7.intValue() != v1_11)) {
                android.content.Intent v1_12 = this.a;
                if (v1_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_12 = 0;
                }
                android.content.Intent v1_14 = v1_12.tvSdCardOpen.getId();
                if ((v5_7 == null) || (v5_7.intValue() != v1_14)) {
                    android.content.Intent v1_18 = this.a;
                    if (v1_18 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_18 = 0;
                    }
                    android.content.Intent v1_20 = v1_18.tvNotifyOpen.getId();
                    if ((v5_7 == null) || (v5_7.intValue() != v1_20)) {
                        android.content.Intent v1_0 = this.a;
                        if (v1_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_0 = 0;
                        }
                        android.content.Intent v1_2 = v1_0.tvApkOpen.getId();
                        if ((v5_7 == null) || (v5_7.intValue() != v1_2)) {
                            android.content.Intent v1_7 = this.a;
                            if (v1_7 != null) {
                                v0_0 = v1_7;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity$onClick$3 v0_5 = v0_0.tvRunOpen.getId();
                            if ((v5_7 != null) && (v5_7.intValue() == v0_5)) {
                                com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"})).s(new com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity$onClick$3(this));
                            }
                        } else {
                            android.content.Intent v1_5 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("https://wxz-file.oss.yunkecn.com/apk/szcj.apk"));
                            if (v1_5.resolveActivity(this.getPackageManager()) != null) {
                                this.startActivity(v1_5);
                            }
                            com.blankj.utilcode.util.v.b("https://wxz-file.oss.yunkecn.com/apk/szcj.apk");
                            com.yunke.helper.util.f.a("链接已复制到粘贴板，如遇异常请手动打开浏览器访问");
                            return;
                        }
                    } else {
                        if (!this.isNotificationListenersEnabled()) {
                            this.gotoNotificationAccessSetting();
                            return;
                        }
                    }
                } else {
                    if (!com.hjq.permissions.g0.j(this, new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}))) {
                        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity$onClick$2(this));
                        return;
                    }
                }
            } else {
                if (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                    this.b = 1;
                    com.yunke.helper.accessibility.n.I0(this);
                    this.finish();
                    return;
                }
            }
        } else {
            if (!com.hjq.permissions.g0.j(this, new String[] {"android.permission.SYSTEM_ALERT_WINDOW"}))) {
                com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.SYSTEM_ALERT_WINDOW"})).s(new com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity$onClick$1(this));
                return;
            }
        }
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.K();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAutoAnswerPermissionCheckBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…PermissionCheckActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
