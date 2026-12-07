package com.yunke.helper.ui.automaticHosting;
public final class TaskHostingSettingsActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding a;
    private String b;
    private String c;
    private String d;

    static TaskHostingSettingsActivity()
    {
        return;
    }

    public TaskHostingSettingsActivity()
    {
        this.b = "";
        this.c = "";
        this.d = "0";
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding J(com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity p0)
    {
        return p0.a;
    }

    public static final synthetic String K(com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity p0)
    {
        return p0.d;
    }

    public static final synthetic void L(com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity p0, String p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void M(com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity p0, String p1)
    {
        p0.b = p1;
        return;
    }

    private final com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity O()
    {
        com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v0_3 = com.yunke.common.utils.b0.h("key_custody_time", "");
        com.yunke.util.GsonUtils v1_3 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        if (android.text.TextUtils.isEmpty(v0_3)) {
            return v1_3;
        } else {
            com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v0_1 = com.yunke.util.GsonUtils.a.a(v0_3, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            return ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v0_1);
        }
    }

    private final void R()
    {
        String v0_0 = this.O();
        boolean v1_1 = this.a;
        int v2_0 = 0;
        if (!v1_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        boolean v4_1;
        boolean v1_7 = v1_1.switchStart;
        boolean v4_0 = v0_0.g();
        if (!v4_0) {
            v4_1 = 0;
        } else {
            v4_1 = v4_0.booleanValue();
        }
        v1_7.setChecked(v4_1);
        boolean v1_0 = this.a;
        if (!v1_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        v1_0.notPasswordRadio.setChecked(android.text.TextUtils.isEmpty(v0_0.b()));
        boolean v1_3 = this.a;
        if (v1_3) {
            v2_0 = v1_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_0.havePasswordRadio.setChecked((android.text.TextUtils.isEmpty(v0_0.b()) ^ 1));
        if (!android.text.TextUtils.isEmpty(v0_0.b())) {
            String v0_1 = v0_0.b();
            if (v0_1 == null) {
                v0_1 = "";
            }
            this.b = v0_1;
        }
        return;
    }

    private final void T()
    {
        boolean v0_9 = com.yunke.common.utils.b0.h("key_custody_time", "");
        String v2_1 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            boolean v0_5 = com.yunke.util.GsonUtils.a.a(v0_9, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
            v2_1 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v0_5);
        }
        v2_1.k(this.b);
        v2_1.q(Boolean.FALSE);
        boolean v0_8 = com.yunke.util.GsonUtils.a;
        com.yunke.common.utils.b0.s("key_custody_time", v0_8.d(v2_1));
        com.yunke.util.LogUtils v1_1 = com.yunke.util.LogUtils.a;
        String v4_0 = Boolean.TRUE;
        String v3_3 = kotlin.jvm.internal.Intrinsics.areEqual(v2_1.g(), v4_0);
        String v5_1 = new StringBuilder();
        v5_1.append("entity.start ");
        v5_1.append(v3_3);
        v1_1.c(v5_1.toString());
        if (kotlin.jvm.internal.Intrinsics.areEqual(v2_1.g(), v4_0)) {
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.n(this, 0);
        }
        String v3_8 = v0_8.d(v2_1);
        String v4_3 = new StringBuilder();
        v4_3.append("----putSetting--");
        v4_3.append(v3_8);
        com.yunke.util.j.d(v4_3.toString());
        kotlin.jvm.internal.Intrinsics.areEqual("setting", this.c);
        boolean v0_10 = v0_8.d(v2_1);
        String v2_4 = new StringBuilder();
        v2_4.append("---当前设置的啊啊啊");
        v2_4.append(v0_10);
        v1_1.c(v2_4.toString());
        boolean v0_12 = this.a;
        String v2_5 = 0;
        if (!v0_12) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        boolean v0_15 = v0_12.edit.getText().toString();
        String v4_5 = this.a;
        if (v4_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_5 = 0;
        }
        if ((!v4_5.aiTRadio.isChecked()) || (kotlin.jvm.internal.Intrinsics.areEqual(this.d, v0_15))) {
            if (Integer.parseInt(this.d) >= 0) {
                boolean v0_19 = this.a;
                if (v0_19) {
                    v2_5 = v0_19;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                if (v2_5.aiFRadio.isChecked()) {
                    v1_1.c("--当前有改动，去上传一下");
                    this.S();
                    return;
                }
            }
            v1_1.c("--finish()");
            this.finish();
            return;
        }
        v1_1.c("--当前有改动，去上传一下");
        this.S();
        return;
    }

    private final void U(int p3, android.widget.RadioButton p4)
    {
        android.graphics.drawable.Drawable v3_1 = this.getResources().getDrawable(p3);
        v3_1.setBounds(0, 0, 50, 50);
        p4.setCompoundDrawables(v3_1, 0, 0, 0);
        return;
    }

    public final void N()
    {
        com.yunke.common.net.d.witchNewWxz().T0(new com.yunke.common.net.request.AiPersonaKeysBody().setKeys(kotlin.collections.CollectionsKt.arrayListOf(new String[] {"personal_daily_ai_quota"})))).enqueue(new com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity$getCount$1(this));
        return;
    }

    public final int P()
    {
        int v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v1 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        if (!v0_0.clFive.isSelected()) {
            int v0_1 = this.a;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            if (!v0_1.clTen.isSelected()) {
                int v0_4 = this.a;
                if (v0_4 != 0) {
                    v1 = v0_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                if (!v1.clFifteen.isSelected()) {
                    return 1800000;
                } else {
                    return 900000;
                }
            } else {
                return 600000;
            }
        } else {
            return 300000;
        }
    }

    public final int Q()
    {
        int v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v1 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        if (!v0_0.allRadio.isChecked()) {
            int v0_1 = this.a;
            if (v0_1 != 0) {
                v1 = v0_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if (!v1.dayRadio.isChecked()) {
                return 3;
            } else {
                return 2;
            }
        } else {
            return 1;
        }
    }

    public final void S()
    {
        retrofit2.Call v0_1 = new java.util.ArrayList();
        String v1_4 = this.a;
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v2_0 = 0;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        String v1_7;
        if (!v1_4.aiTRadio.isChecked()) {
            v1_7 = "-1";
        } else {
            String v1_1 = this.a;
            if (v1_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_1 = 0;
            }
            if (android.text.TextUtils.isEmpty(v1_1.edit.getText().toString())) {
            } else {
                String v1_8 = this.a;
                if (v1_8 != null) {
                    v2_0 = v1_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1_7 = v2_0.edit.getText().toString();
            }
        }
        v0_1.add(new com.yunke.common.net.request.KeyValueBody().setKey("personal_daily_ai_quota").setValue(v1_7));
        com.yunke.common.net.d.witchNewWxz().K0(v0_1).enqueue(new com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity$putKey$1(this));
        return;
    }

    public final void V(int p9)
    {
        java.util.ArrayList v0_0 = this.a;
        java.util.ArrayList v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        java.util.ArrayList v0_3 = v0_0.clFive;
        java.util.ArrayList v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        java.util.ArrayList v3_1 = v3_0.clTen;
        int v4_0 = this.a;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        int v4_1 = v4_0.clThirty;
        int v5_0 = this.a;
        if (v5_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        java.util.ArrayList v0_2 = kotlin.collections.CollectionsKt.arrayListOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_3, v3_1, v4_1, v5_0.clFifteen}));
        java.util.ArrayList v3_2 = this.a;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        java.util.ArrayList v3_3 = v3_2.tvFive;
        int v4_2 = this.a;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        int v4_3 = v4_2.tvTen;
        int v5_2 = this.a;
        if (v5_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        int v5_3 = v5_2.tvThirty;
        int v6_0 = this.a;
        if (v6_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        java.util.ArrayList v3_5 = kotlin.collections.CollectionsKt.arrayListOf(new android.widget.TextView[] {v3_3, v4_3, v5_3, v6_0.tvFifteen}));
        int v4_4 = this.a;
        if (v4_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        int v4_5 = v4_4.ivFive;
        int v5_4 = this.a;
        if (v5_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_4 = 0;
        }
        int v5_5 = v5_4.ivTen;
        int v6_2 = this.a;
        if (v6_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        int v6_3 = v6_2.ivThirty;
        android.widget.ImageView v7_0 = this.a;
        if (v7_0 != null) {
            v1_0 = v7_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.ArrayList v1_3 = kotlin.collections.CollectionsKt.arrayListOf(new android.widget.ImageView[] {v4_5, v5_5, v6_3, v1_0.ivFifteen}));
        int v2_1 = v0_2.size();
        int v5_6 = 0;
        while (v5_6 < v2_1) {
            int v6_4;
            if (v5_6 != p9) {
                v6_4 = 0;
            } else {
                v6_4 = 1;
            }
            int v6_5;
            ((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v5_6)).setSelected(v6_4);
            ((android.widget.TextView) v3_5.get(v5_6)).setSelected(v6_4);
            android.widget.ImageView v7_5 = v1_3.get(v5_6);
            if (v6_4 == 0) {
                v6_5 = 8;
            } else {
                v6_5 = 0;
            }
            ((android.widget.ImageView) v7_5).setVisibility(v6_5);
            v5_6++;
        }
        return;
    }

    protected void initView()
    {
        int v0_9;
        int v0_0 = this.getIntent();
        com.lihang.ShadowLayout v1_0 = 0;
        if (v0_0 == 0) {
            v0_9 = 0;
        } else {
            v0_9 = v0_0.getStringExtra("type");
        }
        int v0_27 = String.valueOf(v0_9);
        this.c = v0_27;
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_10 = new StringBuilder();
        v3_10.append("---type---");
        v3_10.append(v0_27);
        com.yunke.util.LogUtils.a.c(v3_10.toString());
        int v0_3 = this.a;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.titleBar.a(this, "数智员工设置");
        int v0_5 = this.a;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.clThirty.setOnClickListener(this);
        int v0_7 = this.a;
        if (v0_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.clFive.setOnClickListener(this);
        int v0_10 = this.a;
        if (v0_10 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.clTen.setOnClickListener(this);
        int v0_12 = this.a;
        if (v0_12 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.clFifteen.setOnClickListener(this);
        int v0_14 = this.a;
        if (v0_14 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.slNotPassword.setOnClickListener(this);
        int v0_16 = this.a;
        if (v0_16 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.slHavePassword.setOnClickListener(this);
        int v0_18 = this.a;
        if (v0_18 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        v0_18.slAllDay.setOnClickListener(this);
        int v0_20 = this.a;
        if (v0_20 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.slDayOne.setOnClickListener(this);
        int v0_22 = this.a;
        if (v0_22 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.slDayTwo.setOnClickListener(this);
        int v0_24 = this.a;
        if (v0_24 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.slBtn.setOnClickListener(this);
        int v0_26 = this.a;
        if (v0_26 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.slAiF.setOnClickListener(this);
        int v0_29 = this.a;
        if (v0_29 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        v0_29.slAiT.setOnClickListener(this);
        int v0_1 = 0;
        this.V(0);
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        v3_0.allRadio.setChecked(0);
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_2 = this.a;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        v3_2.dayRadio.setChecked(0);
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_4 = this.a;
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        v3_4.day2Radio.setChecked(0);
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_7 = this.a;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_7 = 0;
        }
        v3_7.aiFRadio.setChecked(1);
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_9 = this.a;
        if (v3_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_9 = 0;
        }
        v3_9.slEdit.setVisibility(8);
        this.R();
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_12 = this.a;
        if (v3_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_12 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_13 = v3_12.allRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_13, "binding.allRadio");
        this.U(2131232853, v3_13);
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_14 = this.a;
        if (v3_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_14 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_15 = v3_14.day2Radio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_15, "binding.day2Radio");
        this.U(2131232853, v3_15);
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_16 = this.a;
        if (v3_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_16 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_17 = v3_16.dayRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_17, "binding.dayRadio");
        this.U(2131232853, v3_17);
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_18 = this.a;
        if (v3_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_18 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_19 = v3_18.notPasswordRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_19, "binding.notPasswordRadio");
        this.U(2131232853, v3_19);
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_20 = this.a;
        if (v3_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_20 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_21 = v3_20.havePasswordRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_21, "binding.havePasswordRadio");
        this.U(2131232853, v3_21);
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_22 = this.a;
        if (v3_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_22 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_23 = v3_22.aiTRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_23, "binding.aiTRadio");
        this.U(2131232853, v3_23);
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_24 = this.a;
        if (v3_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_24 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_25 = v3_24.aiFRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_25, "binding.aiFRadio");
        this.U(2131232853, v3_25);
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_26 = this.a;
        if (v3_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_26 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_27 = v3_26.editRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_27, "binding.editRadio");
        this.U(2131232853, v3_27);
        this.N();
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v3_28 = this.a;
        if (v3_28 != null) {
            v1_0 = v3_28;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (!android.text.TextUtils.isEmpty(com.yunke.login.l0.C().getCompanyCode())) {
            v0_1 = 8;
        }
        v1_0.slAi.setVisibility(v0_1);
        return;
    }

    public void onClick(android.view.View p8)
    {
        int v1_11;
        com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v0_0 = 0;
        if (p8 == null) {
            v1_11 = 0;
        } else {
            v1_11 = Integer.valueOf(p8.getId());
        }
        int v2_2 = this.a;
        if (v2_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        int v2_7 = v2_2.clFive.getId();
        if ((v1_11 == 0) || (v1_11.intValue() != v2_7)) {
            int v2_23 = this.a;
            if (v2_23 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_23 = 0;
            }
            int v2_26 = v2_23.clTen.getId();
            if ((v1_11 == 0) || (v1_11.intValue() != v2_26)) {
                int v2_27 = this.a;
                if (v2_27 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_27 = 0;
                }
                int v2_29 = v2_27.clThirty.getId();
                if ((v1_11 == 0) || (v1_11.intValue() != v2_29)) {
                    int v2_30 = this.a;
                    if (v2_30 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_30 = 0;
                    }
                    int v2_32 = v2_30.clFifteen.getId();
                    if ((v1_11 == 0) || (v1_11.intValue() != v2_32)) {
                        int v2_33 = this.a;
                        if (v2_33 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_33 = 0;
                        }
                        int v2_35 = v2_33.slNotPassword.getId();
                        if ((v1_11 == 0) || (v1_11.intValue() != v2_35)) {
                            int v2_36 = this.a;
                            if (v2_36 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_36 = 0;
                            }
                            int v2_38 = v2_36.slHavePassword.getId();
                            if ((v1_11 == 0) || (v1_11.intValue() != v2_38)) {
                                int v2_5 = this.a;
                                if (v2_5 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_5 = 0;
                                }
                                int v2_8 = v2_5.slAllDay.getId();
                                if ((v1_11 == 0) || (v1_11.intValue() != v2_8)) {
                                    int v2_9 = this.a;
                                    if (v2_9 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v2_9 = 0;
                                    }
                                    int v2_11 = v2_9.slDayOne.getId();
                                    if ((v1_11 == 0) || (v1_11.intValue() != v2_11)) {
                                        int v2_12 = this.a;
                                        if (v2_12 == 0) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v2_12 = 0;
                                        }
                                        int v2_14 = v2_12.slDayTwo.getId();
                                        if ((v1_11 == 0) || (v1_11.intValue() != v2_14)) {
                                            android.widget.RadioButton v8_7 = this.a;
                                            if (v8_7 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v8_7 = 0;
                                            }
                                            android.widget.RadioButton v8_9 = v8_7.slBtn.getId();
                                            if ((v1_11 == 0) || (v1_11.intValue() != v8_9)) {
                                                android.widget.RadioButton v8_10 = this.a;
                                                if (v8_10 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v8_10 = 0;
                                                }
                                                android.widget.RadioButton v8_12 = v8_10.slAiT.getId();
                                                if ((v1_11 == 0) || (v1_11.intValue() != v8_12)) {
                                                    android.widget.RadioButton v8_19 = this.a;
                                                    if (v8_19 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v8_19 = 0;
                                                    }
                                                    android.widget.RadioButton v8_21 = v8_19.slAiF.getId();
                                                    if ((v1_11 != 0) && (v1_11.intValue() == v8_21)) {
                                                        android.widget.RadioButton v8_22 = this.a;
                                                        if (v8_22 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v8_22 = 0;
                                                        }
                                                        v8_22.aiTRadio.setChecked(0);
                                                        android.widget.RadioButton v8_24 = this.a;
                                                        if (v8_24 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v8_24 = 0;
                                                        }
                                                        v8_24.slEdit.setVisibility(8);
                                                        android.widget.RadioButton v8_26 = this.a;
                                                        if (v8_26 != null) {
                                                            v0_0 = v8_26;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        }
                                                        v0_0.aiFRadio.setChecked(1);
                                                    }
                                                } else {
                                                    android.widget.RadioButton v8_13 = this.a;
                                                    if (v8_13 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v8_13 = 0;
                                                    }
                                                    v8_13.aiTRadio.setChecked(1);
                                                    android.widget.RadioButton v8_15 = this.a;
                                                    if (v8_15 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v8_15 = 0;
                                                    }
                                                    v8_15.slEdit.setVisibility(0);
                                                    android.widget.RadioButton v8_17 = this.a;
                                                    if (v8_17 != null) {
                                                        v0_0 = v8_17;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    }
                                                    v0_0.aiFRadio.setChecked(0);
                                                    return;
                                                }
                                            } else {
                                                this.T();
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                                int v1_5 = this.a;
                                if (v1_5 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_5 = 0;
                                }
                                int v1_6 = v1_5.allRadio;
                                int v2_15 = this.a;
                                if (v2_15 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_15 = 0;
                                }
                                v1_6.setChecked(kotlin.jvm.internal.Intrinsics.areEqual(p8, v2_15.slAllDay));
                                int v1_7 = this.a;
                                if (v1_7 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_7 = 0;
                                }
                                int v1_8 = v1_7.dayRadio;
                                int v2_18 = this.a;
                                if (v2_18 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_18 = 0;
                                }
                                v1_8.setChecked(kotlin.jvm.internal.Intrinsics.areEqual(p8, v2_18.slDayOne));
                                int v1_9 = this.a;
                                if (v1_9 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_9 = 0;
                                }
                                int v1_10 = v1_9.day2Radio;
                                int v2_21 = this.a;
                                if (v2_21 != 0) {
                                    v0_0 = v2_21;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                v1_10.setChecked(kotlin.jvm.internal.Intrinsics.areEqual(p8, v0_0.slDayTwo));
                                return;
                            } else {
                                int v1_15 = this.a;
                                if (v1_15 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_15 = 0;
                                }
                                int v1_16 = v1_15.notPasswordRadio;
                                int v2_39 = this.a;
                                if (v2_39 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_39 = 0;
                                }
                                v1_16.setChecked(kotlin.jvm.internal.Intrinsics.areEqual(p8, v2_39.slNotPassword));
                                int v1_0 = this.a;
                                if (v1_0 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_0 = 0;
                                }
                                int v1_1 = v1_0.havePasswordRadio;
                                int v2_0 = this.a;
                                if (v2_0 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_0 = 0;
                                }
                                v1_1.setChecked(kotlin.jvm.internal.Intrinsics.areEqual(p8, v2_0.slHavePassword));
                                int v1_2 = this.a;
                                if (v1_2 != 0) {
                                    v0_0 = v1_2;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                if (kotlin.jvm.internal.Intrinsics.areEqual(p8, v0_0.slHavePassword)) {
                                    new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.PassWordSettingDialog(this).a0(new com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity$onClick$1(this))).P();
                                    return;
                                }
                            }
                        }
                        return;
                    } else {
                        this.V(3);
                        return;
                    }
                } else {
                    this.V(2);
                    return;
                }
            } else {
                this.V(1);
                return;
            }
        } else {
            this.V(0);
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…HostingSettingsActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
