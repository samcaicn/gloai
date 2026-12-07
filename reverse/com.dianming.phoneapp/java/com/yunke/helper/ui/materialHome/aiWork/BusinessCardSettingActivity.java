package com.yunke.helper.ui.materialHome.aiWork;
public final class BusinessCardSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity$Companion f = None;
    public static final int g = 0;
    private static final int h = 10;
    private static final int i = 1001;
    private static final int j = 1002;
    public static final String k = "extra_setting_model";
    public static final String l = "result_wecoms_data";
    private com.yunke.helper.ui.databinding.ActivityBusinessCardSettingBinding a;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.BusinessCardAdapter b;
    private final java.util.List c;
    private com.yunke.common.net.AutoMaticFriendVerificationModel d;
    private boolean e;

    static BusinessCardSettingActivity()
    {
        com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity.f = new com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity$Companion(0);
        com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity.g = 8;
        return;
    }

    public BusinessCardSettingActivity()
    {
        this.c = new java.util.ArrayList();
        return;
    }

    public static final synthetic void J(com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity p0, int p1, com.yunke.common.net.WecomModel p2)
    {
        p0.P(p1, p2);
        return;
    }

    public static final synthetic void K(com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity p0)
    {
        p0.Q();
        return;
    }

    public static final synthetic void L(com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity p0, int p1, com.yunke.common.net.WecomModel p2)
    {
        p0.W(p1, p2);
        return;
    }

    private final void M()
    {
        String v0_4;
        String v0_0 = this.d;
        if (v0_0 == null) {
            v0_4 = 1;
        } else {
            v0_4 = v0_0.isModify();
        }
        if (v0_4 != null) {
            if (this.c.size() < 10) {
                String v0_2 = new android.content.Intent(this, com.yunke.helper.ui.materialHome.aiWork.AddEditBusinessCardActivity);
                v0_2.putExtra("extra_is_edit_mode", 0);
                this.startActivityForResult(v0_2, 1001);
                com.yunke.util.j.a("BusinessCardSettingActivity", "跳转到添加企微信息页面");
                return;
            } else {
                com.yunke.helper.util.f.a("最多只能添加10个企微信息");
                return;
            }
        } else {
            com.yunke.helper.util.f.a("当前模板不可编辑");
            return;
        }
    }

    private final java.util.List N()
    {
        return kotlin.collections.CollectionsKt.toList(this.c);
    }

    private final void O(int p4, com.yunke.common.net.WecomModel p5)
    {
        if ((p4 >= null) && (p4 < this.c.size())) {
            this.c.remove(p4);
            String v0_1 = this.b;
            com.yunke.helper.ui.materialHome.aiWork.adapter.BusinessCardAdapter v1 = 0;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
                v0_1 = 0;
            }
            v0_1.notifyItemRemoved(p4);
            String v0_2 = this.b;
            if (v0_2 != null) {
                v1 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
            }
            v1.notifyItemRangeChanged(p4, (this.c.size() - p4));
            this.X();
            String v4_1 = p5.getNickname();
            String v5_2 = new StringBuilder();
            v5_2.append("删除企微信息成功: ");
            v5_2.append(v4_1);
            com.yunke.util.j.a("BusinessCardSettingActivity", v5_2.toString());
        }
        return;
    }

    private final void P(int p4, com.yunke.common.net.WecomModel p5)
    {
        StringBuilder v0_3 = new android.content.Intent(this, com.yunke.helper.ui.materialHome.aiWork.AddEditBusinessCardActivity);
        v0_3.putExtra("extra_is_edit_mode", 1);
        v0_3.putExtra("extra_edit_position", p4);
        v0_3.putExtra("extra_business_card", p5);
        this.startActivityForResult(v0_3, 1002);
        String v5_1 = p5.getNickname();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("跳转到编辑企微信息页面: position=");
        v0_2.append(p4);
        v0_2.append(", nickname=");
        v0_2.append(v5_1);
        com.yunke.util.j.a("BusinessCardSettingActivity", v0_2.toString());
        return;
    }

    private final void Q()
    {
        android.content.Intent v0_1 = new android.content.Intent();
        if (!this.e) {
            String v1_0;
            String v1_8 = this.d;
            if (v1_8 == null) {
                v1_0 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                v1_0 = v1_8.getWecoms();
                if (v1_0 == null) {
                }
            }
            v0_1.putExtra("result_wecoms_data", new com.google.gson.Gson().toJson(v1_0));
            String v1_2 = v1_0.size();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("返回原始传入wecoms数据: ");
            v4_1.append(v1_2);
            v4_1.append("个项目");
            com.yunke.util.j.a("BusinessCardSettingActivity", v4_1.toString());
        } else {
            String v1_4 = this.N();
            v0_1.putExtra("result_wecoms_data", new com.google.gson.Gson().toJson(v1_4));
            String v1_5 = v1_4.size();
            StringBuilder v4_3 = new StringBuilder();
            v4_3.append("保存并返回最新wecoms数据: ");
            v4_3.append(v1_5);
            v4_3.append("个项目");
            com.yunke.util.j.a("BusinessCardSettingActivity", v4_3.toString());
        }
        this.setResult(-1, v0_1);
        this.finish();
        return;
    }

    private final void R()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityBusinessCardSettingBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clAdd.setOnClickListener(this);
        android.widget.TextView v0_3 = this.a;
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvSave.setOnClickListener(this);
        return;
    }

    private final void S()
    {
        this.b = new com.yunke.helper.ui.materialHome.aiWork.adapter.BusinessCardAdapter(1, new com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity$initRecyclerView$1(this), new com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity$initRecyclerView$2(this));
        androidx.recyclerview.widget.RecyclerView v0_2 = this.a;
        String v1_2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_3 = v0_2.rvBusinessCards;
        v0_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        String v2_2 = this.b;
        if (v2_2 != null) {
            v1_2 = v2_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
        }
        v0_3.setAdapter(v1_2);
        return;
    }

    private final void T()
    {
        com.hjq.bar.TitleBar v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity$initTitleBar$1(this));
        return;
    }

    private final void U()
    {
        String v0_8 = this.getIntent().getStringExtra("extra_setting_model");
        if ((v0_8 != null) && (v0_8.length() != 0)) {
            String v0_3;
            String v0_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) new com.google.gson.Gson().fromJson(v0_8, com.yunke.common.net.AutoMaticFriendVerificationModel));
            this.d = v0_2;
            if (v0_2 == null) {
                v0_3 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                v0_3 = v0_2.getWecoms();
                if (v0_3 == null) {
                }
            }
            this.c.clear();
            this.c.addAll(v0_3);
            String v0_4 = this.b;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
                v0_4 = 0;
            }
            v0_4.setNewInstance(this.c);
            String v0_11 = this.c.size();
            StringBuilder v2_8 = new StringBuilder();
            v2_8.append("从settingContentModel加载wecoms数据成功，共");
            v2_8.append(v0_11);
            v2_8.append("个项目");
            com.yunke.util.j.a("BusinessCardSettingActivity", v2_8.toString());
            return;
        } else {
            com.yunke.util.j.a("BusinessCardSettingActivity", "未接收到settingContentModel数据，使用空列表");
            return;
        }
    }

    private final void V()
    {
        this.e = 1;
        this.Q();
        return;
    }

    private final void W(int p1, com.yunke.common.net.WecomModel p2)
    {
        this.O(p1, p2);
        return;
    }

    private final void X()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_2;
        v0_0.tvAddCount.setText(String.valueOf(this.c.size()));
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.d;
        int v3_1 = 1;
        if (v0_1 == null) {
            v0_2 = 1;
        } else {
            v0_2 = v0_1.isModify();
        }
        if ((this.c.size() >= 10) || (v0_2 == null)) {
            v3_1 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clAdd.setEnabled(v3_1);
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v1_1;
        if (v3_1 == 0) {
            v1_1 = 1056964608;
        } else {
            v1_1 = 1065353216;
        }
        v1_0.clAdd.setAlpha(v1_1);
        return;
    }

    private final void Y()
    {
        String v0_1;
        String v0_0 = this.d;
        if (v0_0 == null) {
            v0_1 = 1;
        } else {
            v0_1 = v0_0.isModify();
        }
        java.util.List v1_0 = this.a;
        Boolean v3 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v4_0;
        if (v0_1 == null) {
            v4_0 = 8;
        } else {
            v4_0 = 0;
        }
        v1_0.clAdd.setVisibility(v4_0);
        java.util.List v1_2 = this.b;
        if (v1_2 != null) {
            if (v1_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
                v1_2 = 0;
            }
            if (v1_2.isEditable() != v0_1) {
                java.util.List v1_5 = kotlin.collections.CollectionsKt.toMutableList(this.c);
                this.b = new com.yunke.helper.ui.materialHome.aiWork.adapter.BusinessCardAdapter(v0_1, new com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity$updateEditableState$2(this), new com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity$updateEditableState$3(this));
                Boolean v5_2 = this.a;
                if (v5_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_2 = 0;
                }
                Boolean v2_0 = v5_2.rvBusinessCards;
                Boolean v5_3 = this.b;
                if (v5_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
                    v5_3 = 0;
                }
                v2_0.setAdapter(v5_3);
                Boolean v2_1 = this.b;
                if (v2_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
                    v2_1 = 0;
                }
                v2_1.setNewInstance(v1_5);
            }
        }
        java.util.List v1_6 = this.d;
        if (v1_6 != null) {
            v3 = Boolean.valueOf(v1_6.isModify());
        }
        java.util.List v1_9 = new StringBuilder();
        v1_9.append("更新编辑状态: isEditable=");
        v1_9.append(v0_1);
        v1_9.append(" (settingModel.isModify=");
        v1_9.append(v3);
        v1_9.append(")");
        com.yunke.util.j.a("BusinessCardSettingActivity", v1_9.toString());
        return;
    }

    protected void initView()
    {
        this.T();
        this.S();
        this.R();
        this.U();
        this.X();
        this.Y();
        return;
    }

    protected void onActivityResult(int p7, int p8, android.content.Intent p9)
    {
        super.onActivityResult(p7, p8, p9);
        com.yunke.helper.ui.materialHome.aiWork.adapter.BusinessCardAdapter v5 = 0;
        if (p7 == 1001) {
            if ((p8 == -1) && (p9 != null)) {
                String v7_2;
                String v7_1 = p9.getSerializableExtra("result_card_data");
                if (!(v7_1 instanceof com.yunke.common.net.WecomModel)) {
                    v7_2 = 0;
                } else {
                    v7_2 = ((com.yunke.common.net.WecomModel) v7_1);
                }
                if (v7_2 != null) {
                    this.c.add(v7_2);
                    String v8_3 = this.b;
                    if (v8_3 != null) {
                        v5 = v8_3;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
                    }
                    v5.notifyItemInserted((this.c.size() - 1));
                    this.X();
                    String v7_3 = v7_2.getNickname();
                    String v8_8 = new StringBuilder();
                    v8_8.append("添加企微信息成功: ");
                    v8_8.append(v7_3);
                    com.yunke.util.j.a("BusinessCardSettingActivity", v8_8.toString());
                }
            }
        } else {
            if ((p7 == 1002) && ((p8 == -1) && (p9 != null))) {
                String v7_6;
                String v7_5 = p9.getSerializableExtra("result_card_data");
                if (!(v7_5 instanceof com.yunke.common.net.WecomModel)) {
                    v7_6 = 0;
                } else {
                    v7_6 = ((com.yunke.common.net.WecomModel) v7_5);
                }
                String v8_11 = p9.getIntExtra("result_edit_position", -1);
                if ((v7_6 != null) && ((v8_11 >= null) && (v8_11 < this.c.size()))) {
                    this.c.set(v8_11, v7_6);
                    StringBuilder v9_5 = this.b;
                    if (v9_5 != null) {
                        v5 = v9_5;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
                    }
                    v5.notifyItemChanged(v8_11);
                    String v7_7 = v7_6.getNickname();
                    StringBuilder v9_7 = new StringBuilder();
                    v9_7.append("编辑企微信息成功: position=");
                    v9_7.append(v8_11);
                    v9_7.append(", ");
                    v9_7.append(v7_7);
                    com.yunke.util.j.a("BusinessCardSettingActivity", v9_7.toString());
                    return;
                }
            }
        }
        return;
    }

    public void onBackPressed()
    {
        this.Q();
        return;
    }

    public void onClick(android.view.View p3)
    {
        int v3_1;
        if (p3 == 0) {
            v3_1 = 0;
        } else {
            v3_1 = Integer.valueOf(p3.getId());
        }
        if ((v3_1 == 0) || (v3_1.intValue() != 2131362203)) {
            if ((v3_1 != 0) && (v3_1.intValue() == 2131365816)) {
                this.V();
            }
            return;
        } else {
            this.M();
            return;
        }
    }

    protected void refresh()
    {
        this.X();
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityBusinessCardSettingBinding.inflate(android.view.LayoutInflater.from(this));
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
