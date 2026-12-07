package com.yunke.helper.ui.materialHome.aiWork;
public final class AddEditBusinessCardActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final com.yunke.helper.ui.materialHome.aiWork.AddEditBusinessCardActivity$Companion e = None;
    public static final int f = 0;
    public static final String g = "extra_is_edit_mode";
    public static final String h = "extra_edit_position";
    public static final String i = "extra_business_card";
    public static final String j = "result_card_data";
    public static final String k = "result_edit_position";
    private com.yunke.helper.ui.databinding.ActivityAddEditBusinessCardBinding a;
    private boolean b;
    private int c;
    private com.yunke.common.net.WecomModel d;

    static AddEditBusinessCardActivity()
    {
        com.yunke.helper.ui.materialHome.aiWork.AddEditBusinessCardActivity.e = new com.yunke.helper.ui.materialHome.aiWork.AddEditBusinessCardActivity$Companion(0);
        com.yunke.helper.ui.materialHome.aiWork.AddEditBusinessCardActivity.f = 8;
        return;
    }

    public AddEditBusinessCardActivity()
    {
        this.c = -1;
        return;
    }

    private final void J()
    {
        android.widget.TextView v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvSave.setOnClickListener(this);
        return;
    }

    private final void K()
    {
        this.b = this.getIntent().getBooleanExtra("extra_is_edit_mode", 0);
        this.c = this.getIntent().getIntExtra("extra_edit_position", -1);
        if (this.b) {
            String v0_5;
            String v0_4 = this.getIntent().getSerializableExtra("extra_business_card");
            if (!(v0_4 instanceof com.yunke.common.net.WecomModel)) {
                v0_5 = 0;
            } else {
                v0_5 = ((com.yunke.common.net.WecomModel) v0_4);
            }
            this.d = v0_5;
            if (v0_5 == null) {
                com.yunke.util.j.c("AddEditBusinessCardActivity", "编辑模式但未接收到有效的WecomModel数据");
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
                String v0_7 = v0_5.getNickname();
                StringBuilder v2_5 = new StringBuilder();
                v2_5.append("接收到WecomModel数据: ");
                v2_5.append(v0_7);
                com.yunke.util.j.a("AddEditBusinessCardActivity", v2_5.toString());
            }
        }
        String v0_9 = this.b;
        StringBuilder v2_6 = this.c;
        String v3_2 = new StringBuilder();
        v3_2.append("初始化数据: isEditMode=");
        v3_2.append(v0_9);
        v3_2.append(", editPosition=");
        v3_2.append(v2_6);
        com.yunke.util.j.a("AddEditBusinessCardActivity", v3_2.toString());
        return;
    }

    private final void L()
    {
        com.hjq.bar.TitleBar v0_0 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.AddEditBusinessCardActivity$initTitleBar$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v3_0;
        if (!this.b) {
            v3_0 = "添加名片";
        } else {
            v3_0 = "编辑名片";
        }
        v0_0.titleBar.Y(v3_0);
        com.hjq.bar.TitleBar v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AddEditBusinessCardActivity$initTitleBar$1(this));
        return;
    }

    private final void M()
    {
        if (this.O()) {
            String v0_9 = this.a;
            String v1_0 = 0;
            if (v0_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_9 = 0;
            }
            String v4 = kotlin.text.StringsKt.trim(v0_9.etWechatName.getText().toString()).toString();
            String v0_4 = this.a;
            if (v0_4 != null) {
                v1_0 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            String v5 = kotlin.text.StringsKt.trim(v1_0.etCompanyName.getText().toString()).toString();
            com.yunke.common.net.WecomModel v3_1 = new com.yunke.common.net.WecomModel(v4, v5, 0, 4, 0);
            String v0_11 = new android.content.Intent();
            v0_11.putExtra("result_card_data", v3_1);
            if (this.b) {
                v0_11.putExtra("result_edit_position", this.c);
            }
            String v0_16;
            this.setResult(-1, v0_11);
            String v0_13 = new StringBuilder();
            v0_13.append("保存企微信息成功: nickname=");
            v0_13.append(v4);
            v0_13.append(", companyName=");
            v0_13.append(v5);
            com.yunke.util.j.a("AddEditBusinessCardActivity", v0_13.toString());
            if (!this.b) {
                v0_16 = "添加企微信息成功";
            } else {
                v0_16 = "编辑企微信息成功";
            }
            com.yunke.helper.util.f.a(v0_16);
            this.finish();
            return;
        } else {
            return;
        }
    }

    private final void N()
    {
        if ((this.b) && (this.d != null)) {
            String v0_8 = this.a;
            String v1_0 = 0;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_8 = 0;
            }
            String v0_1 = v0_8.etWechatName;
            String v3_0 = this.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_0);
            v0_1.setText(v3_0.getNickname());
            String v0_2 = this.a;
            if (v0_2 != null) {
                v1_0 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            String v0_4 = v1_0.etCompanyName;
            String v1_1 = this.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            v0_4.setText(v1_1.getCompanyName());
            String v0_5 = this.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
            String v0_6 = v0_5.getNickname();
            String v1_3 = this.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
            String v1_4 = v1_3.getCompanyName();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("编辑模式，填充企微信息数据: nickname=");
            v2_1.append(v0_6);
            v2_1.append(", companyName=");
            v2_1.append(v1_4);
            com.yunke.util.j.a("AddEditBusinessCardActivity", v2_1.toString());
        }
        return;
    }

    private final boolean O()
    {
        android.widget.EditText v0_0 = this.a;
        android.widget.EditText v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.EditText v0_3 = kotlin.text.StringsKt.trim(v0_0.etWechatName.getText().toString()).toString();
        String v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        String v3_5 = kotlin.text.StringsKt.trim(v3_0.etCompanyName.getText().toString()).toString();
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            if (v0_3.length() <= 20) {
                if (!android.text.TextUtils.isEmpty(v3_5)) {
                    if (v3_5.length() <= 20) {
                        return 1;
                    } else {
                        com.yunke.helper.util.f.a("企业简称不能超过20个字符");
                        android.widget.EditText v0_9 = this.a;
                        if (v0_9 != null) {
                            v1 = v0_9;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v1.etCompanyName.requestFocus();
                        return 0;
                    }
                } else {
                    com.yunke.helper.util.f.a("请输入企业简称");
                    android.widget.EditText v0_12 = this.a;
                    if (v0_12 != null) {
                        v1 = v0_12;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v1.etCompanyName.requestFocus();
                    return 0;
                }
            } else {
                com.yunke.helper.util.f.a("企业微信昵称不能超过20个字符");
                android.widget.EditText v0_16 = this.a;
                if (v0_16 != null) {
                    v1 = v0_16;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1.etWechatName.requestFocus();
                return 0;
            }
        } else {
            com.yunke.helper.util.f.a("请输入企业微信昵称");
            android.widget.EditText v0_19 = this.a;
            if (v0_19 != null) {
                v1 = v0_19;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.etWechatName.requestFocus();
            return 0;
        }
    }

    protected void initView()
    {
        this.K();
        this.L();
        this.J();
        this.N();
        return;
    }

    public void onClick(android.view.View p2)
    {
        int v2_1;
        if (p2 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = Integer.valueOf(p2.getId());
        }
        if ((v2_1 != 0) && (v2_1.intValue() == 2131365816)) {
            this.M();
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAddEditBusinessCardBinding.inflate(android.view.LayoutInflater.from(this));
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
