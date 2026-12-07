package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesCreateActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int H = 8;
    private java.util.List A;
    private java.util.List B;
    private String C;
    private boolean D;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener E;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener F;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener G;
    private com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding a;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesFileAdapter b;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter c;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter d;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiAppInstanceAdapter e;
    private final int f;
    private String g;
    private String h;
    private String i;
    private boolean j;
    private int k;
    private boolean l;
    private boolean m;
    private boolean n;
    private int o;
    private final kotlin.Lazy p;
    private com.lxj.xpopup.impl.LoadingPopupView q;
    private java.util.List r;
    private boolean s;
    private String t;
    private String u;
    private boolean v;
    private int w;
    private boolean x;
    private boolean y;
    private com.yunke.common.net.entity.MaterialMsgsEntity z;

    static AiNumericalEmployeesCreateActivity()
    {
        return;
    }

    public AiNumericalEmployeesCreateActivity()
    {
        this.f = 1;
        this.g = "";
        this.h = "";
        this.i = "2";
        this.k = 5;
        this.p = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$special$$inlined$viewModels$default$3(0, this));
        this.r = new java.util.ArrayList();
        this.u = "";
        this.w = 5;
        this.y = 1;
        this.A = new java.util.ArrayList();
        this.B = new java.util.ArrayList();
        this.C = "";
        this.D = 1;
        this.E = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.g0(this);
        this.F = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.h0(this);
        this.G = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.i0(this);
        return;
    }

    private final void A0(com.yunke.repository.model.GetEnterpriseBodyDetailsModel p15)
    {
        android.widget.ImageView v0_0 = p15.getIdleTime();
        if (v0_0 == 5) {
            this.m1(0);
        } else {
            if (v0_0 == 10) {
                this.m1(1);
            } else {
                if (v0_0 == 15) {
                    this.m1(2);
                } else {
                    this.m1(3);
                }
            }
        }
        if (p15.getIntervalTime() > 0) {
            this.w = p15.getIntervalTime();
        }
        this.x = kotlin.jvm.internal.Intrinsics.areEqual(p15.getOcclusionStatus(), "1");
        android.widget.ImageView v0_42 = this.a;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesFileAdapter v5 = 0;
        if (v0_42 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_42 = 0;
        }
        v0_42.tvAiModelSetting.setText("更换");
        if (!android.text.TextUtils.isEmpty(p15.getWorkStart())) {
            android.widget.ImageView v0_95;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p15.getWorkEnd(), "00:00")) {
                v0_95 = p15.getWorkEnd();
            } else {
                v0_95 = "次日00:00";
            }
            String v6_2 = this.a;
            if (v6_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_2 = 0;
            }
            String v6_3 = v6_2.tvChooseTime;
            String v7_14 = p15.getWorkStart();
            com.yunke.common.net.entity.MaterialMsgsEntity v8_3 = new StringBuilder();
            v8_3.append(v7_14);
            v8_3.append(" 至 ");
            v8_3.append(v0_95);
            v6_3.setText(v8_3.toString());
        }
        if (!p15.getHostingFuncs().isEmpty()) {
            this.w0(p15.getHostingFuncs(), p15.getHostingFuncIds());
        }
        if (android.text.TextUtils.isEmpty(p15.getPlatform())) {
            this.R0().f0("");
        } else {
            this.R0().f0(p15.getPlatform());
        }
        if (p15.getRobotInfo() == null) {
            if (p15.getYxzRobotInfo() != null) {
                android.widget.ImageView v0_1 = this.a;
                if (v0_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_1 = 0;
                }
                android.widget.ImageView v0_5;
                v0_1.clTopOther.setVisibility(8);
                android.widget.ImageView v0_3 = p15.getYxzRobotInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                android.widget.ImageView v0_4 = v0_3.getModel();
                if (v0_4 == null) {
                    v0_5 = 0;
                } else {
                    v0_5 = v0_4.getId();
                }
                this.C = String.valueOf(v0_5);
                android.widget.ImageView v0_7 = this.a;
                if (v0_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_7 = 0;
                }
                int v2_2;
                android.widget.ImageView v0_8 = v0_7.tvAiName;
                int v2_0 = p15.getYxzRobotInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
                int v2_1 = v2_0.getModel();
                if (v2_1 == 0) {
                    v2_2 = 0;
                } else {
                    v2_2 = v2_1.getModel_name();
                }
                android.widget.ImageView v0_11;
                v0_8.setText(v2_2);
                android.widget.ImageView v0_9 = p15.getYxzRobotInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
                android.widget.ImageView v0_10 = v0_9.getModel();
                if (v0_10 == null) {
                    v0_11 = 0;
                } else {
                    v0_11 = v0_10.getModel_logo();
                }
                if (android.text.TextUtils.isEmpty(v0_11)) {
                    android.widget.ImageView v0_15 = com.bumptech.glide.b.I(this).M(Integer.valueOf(2131232364));
                    int v2_4 = this.a;
                    if (v2_4 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_4 = 0;
                    }
                    v0_15.p1(v2_4.ivAi);
                } else {
                    android.widget.ImageView v0_18;
                    android.widget.ImageView v0_16 = p15.getYxzRobotInfo();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_16);
                    android.widget.ImageView v0_17 = v0_16.getModel();
                    if (v0_17 == null) {
                        v0_18 = 0;
                    } else {
                        v0_18 = v0_17.getModel_logo();
                    }
                    int v2_8;
                    this.t = v0_18;
                    android.widget.ImageView v0_19 = com.bumptech.glide.b.I(this);
                    int v2_6 = p15.getYxzRobotInfo();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_6);
                    int v2_7 = v2_6.getModel();
                    if (v2_7 == 0) {
                        v2_8 = 0;
                    } else {
                        v2_8 = v2_7.getModel_logo();
                    }
                    android.widget.ImageView v0_21 = v0_19.O(v2_8);
                    int v2_9 = this.a;
                    if (v2_9 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_9 = 0;
                    }
                    v0_21.p1(v2_9.ivAi);
                }
                android.widget.ImageView v0_22 = p15.getYxzRobotInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_22);
                if (!android.text.TextUtils.isEmpty(v0_22.getPrompt())) {
                    android.widget.ImageView v0_25 = this.a;
                    if (v0_25 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_25 = 0;
                    }
                    android.widget.ImageView v0_26 = v0_25.etDescribe;
                    int v2_11 = p15.getYxzRobotInfo();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_11);
                    v0_26.setText(v2_11.getPrompt());
                }
                android.widget.ImageView v0_28 = p15.getYxzRobotInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_28);
                if (!android.text.TextUtils.isEmpty(v0_28.getAvatar())) {
                    android.widget.ImageView v0_31 = p15.getYxzRobotInfo();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_31);
                    this.u = v0_31.getAvatar();
                    android.widget.ImageView v0_33 = com.bumptech.glide.b.I(this);
                    int v2_13 = p15.getYxzRobotInfo();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_13);
                    android.widget.ImageView v0_34 = v0_33.O(v2_13.getAvatar());
                    int v2_15 = this.a;
                    if (v2_15 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_15 = 0;
                    }
                    v0_34.p1(v2_15.ivPhoto);
                }
                androidx.constraintlayout.widget.ConstraintLayout v15_1 = p15.getYxzRobotInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v15_1);
                androidx.constraintlayout.widget.ConstraintLayout v15_2 = v15_1.getDatasets();
                android.widget.ImageView v0_37 = new java.util.ArrayList();
                if (!v15_2.isEmpty()) {
                    int v2_18 = v15_2.size();
                    int v3_0 = 0;
                    while (v3_0 < v2_18) {
                        String v7_1 = ((com.yunke.repository.model.YxzSubAccountInfo) v15_2.get(v3_0));
                        if (v7_1 != null) {
                            com.yunke.common.net.entity.MaterialMsgsEntity v8_1 = new com.yunke.common.net.entity.MaterialMsgsEntity();
                            v8_1.setFileName(v7_1.getName());
                            v8_1.setFileId(v7_1.getId());
                            v0_37.add(v8_1);
                        }
                        v3_0++;
                    }
                    androidx.constraintlayout.widget.ConstraintLayout v15_3 = this.a;
                    if (v15_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v15_3 = 0;
                    }
                    v15_3.clLearning.setVisibility(0);
                }
                androidx.constraintlayout.widget.ConstraintLayout v15_5 = this.b;
                if (v15_5 != null) {
                    v5 = v15_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                }
                v5.setNewInstance(v0_37);
            }
        } else {
            android.widget.ImageView v0_39 = p15.getRobotInfo();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_39);
            this.C = String.valueOf(v0_39.getModel());
            android.widget.ImageView v0_43 = this.a;
            if (v0_43 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_43 = 0;
            }
            android.widget.ImageView v0_44 = v0_43.tvAiName;
            String v9_1 = p15.getRobotInfo();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v9_1);
            v0_44.setText(v9_1.getModel_name());
            android.widget.ImageView v0_45 = p15.getRobotInfo();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_45);
            if (android.text.TextUtils.isEmpty(v0_45.getModel_logo())) {
                android.widget.ImageView v0_49 = com.bumptech.glide.b.I(this).M(Integer.valueOf(2131232364));
                String v7_4 = this.a;
                if (v7_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v7_4 = 0;
                }
                v0_49.p1(v7_4.ivAi);
            } else {
                android.widget.ImageView v0_50 = p15.getRobotInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_50);
                this.t = v0_50.getModel_logo();
                android.widget.ImageView v0_52 = com.bumptech.glide.b.I(this);
                String v7_6 = p15.getRobotInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_6);
                android.widget.ImageView v0_53 = v0_52.O(v7_6.getModel_logo());
                String v7_8 = this.a;
                if (v7_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v7_8 = 0;
                }
                v0_53.p1(v7_8.ivAi);
            }
            android.widget.ImageView v0_54 = p15.getRobotInfo();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_54);
            if (!android.text.TextUtils.isEmpty(v0_54.getAlert())) {
                android.widget.ImageView v0_58 = this.a;
                if (v0_58 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_58 = 0;
                }
                android.widget.ImageView v0_59 = v0_58.etDescribe;
                String v7_10 = p15.getRobotInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_10);
                v0_59.setText(v7_10.getAlert());
            }
            android.widget.ImageView v0_60 = p15.getRobotInfo();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_60);
            android.widget.ImageView v0_61 = v0_60.getFile_relation();
            String v7_13 = new java.util.ArrayList();
            if (v0_61.isEmpty()) {
                if (!this.l) {
                    android.widget.ImageView v0_63 = this.a;
                    if (v0_63 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_63 = 0;
                    }
                    v0_63.clLearning.setVisibility(8);
                }
            } else {
                String v9_4 = v0_61.size();
                int v10 = 0;
                while (v10 < v9_4) {
                    String v11_1 = ((java.util.List) v0_61.get(v10));
                    if ((v11_1 != null) && ((!v11_1.isEmpty()) && (v11_1.size() == 2))) {
                        com.yunke.common.net.entity.MaterialMsgsEntity v12_3 = new com.yunke.common.net.entity.MaterialMsgsEntity();
                        v12_3.setFileName(((String) v11_1.get(1)));
                        v12_3.setFileId(((String) v11_1.get(0)));
                        v7_13.add(v12_3);
                    }
                    v10++;
                }
                android.widget.ImageView v0_65 = this.a;
                if (v0_65 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_65 = 0;
                }
                v0_65.clLearning.setVisibility(0);
            }
            if (this.m) {
                android.widget.ImageView v0_69 = this.a;
                if (v0_69 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_69 = 0;
                }
                v0_69.clLearning.setVisibility(8);
            }
            android.widget.ImageView v0_71 = this.b;
            if (v0_71 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                v0_71 = 0;
            }
            v0_71.setNewInstance(v7_13);
            android.widget.ImageView v0_72 = p15.getRobotInfo();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_72);
            if (!android.text.TextUtils.isEmpty(v0_72.getCustom_form())) {
                int v2_20 = p15.getRobotInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_20);
                android.widget.ImageView v0_78 = ((com.yunke.repository.model.EnterpriseAiContentModel) com.yunke.util.GsonUtils.a.a(v2_20.getCustom_form(), com.yunke.repository.model.EnterpriseAiContentModel));
                if (v0_78 != null) {
                    int v2_22 = this.a;
                    if (v2_22 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_22 = 0;
                    }
                    v2_22.etPhone.setText(v0_78.getPhone());
                    int v2_24 = this.a;
                    if (v2_24 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_24 = 0;
                    }
                    v2_24.etCareer.setText(v0_78.getCareer());
                } else {
                    return;
                }
            }
            android.widget.ImageView v0_80 = p15.getRobotInfo();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_80);
            if (android.text.TextUtils.isEmpty(v0_80.getIcon())) {
                if (this.l) {
                    if ((!this.r.isEmpty()) && (!android.text.TextUtils.isEmpty(((CharSequence) this.r.get(0))))) {
                        this.u = ((String) this.r.get(0));
                        androidx.constraintlayout.widget.ConstraintLayout v15_17 = com.bumptech.glide.b.I(this).O(this.u);
                        android.widget.ImageView v0_85 = this.a;
                        if (v0_85 != null) {
                            v5 = v0_85;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v15_17.p1(v5.ivPhoto);
                        return;
                    }
                } else {
                    androidx.constraintlayout.widget.ConstraintLayout v15_19 = com.bumptech.glide.b.I(this).M(Integer.valueOf(2131232475));
                    android.widget.ImageView v0_90 = this.a;
                    if (v0_90 != null) {
                        v5 = v0_90;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v15_19.p1(v5.ivPhoto);
                    return;
                }
            } else {
                android.widget.ImageView v0_92 = p15.getRobotInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_92);
                this.u = v0_92.getIcon();
                android.widget.ImageView v0_94 = com.bumptech.glide.b.I(this);
                androidx.constraintlayout.widget.ConstraintLayout v15_20 = p15.getRobotInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v15_20);
                androidx.constraintlayout.widget.ConstraintLayout v15_22 = v0_94.O(v15_20.getIcon());
                android.widget.ImageView v0_96 = this.a;
                if (v0_96 != null) {
                    v5 = v0_96;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v15_22.p1(v5.ivPhoto);
                return;
            }
        }
        return;
    }

    private final void B0(com.yunke.repository.model.GetEnterpriseBodyDetailsModel p5)
    {
        String v0_0 = p5.getIdleTime();
        if (v0_0 == 5) {
            this.m1(0);
        } else {
            if (v0_0 == 10) {
                this.m1(1);
            } else {
                if (v0_0 == 15) {
                    this.m1(2);
                } else {
                    this.m1(3);
                }
            }
        }
        if (p5.getIntervalTime() > 0) {
            this.w = p5.getIntervalTime();
        }
        this.x = kotlin.jvm.internal.Intrinsics.areEqual(p5.getOcclusionStatus(), "1");
        if (!android.text.TextUtils.isEmpty(p5.getWorkStart())) {
            String v0_12;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5.getWorkEnd(), "00:00")) {
                v0_12 = p5.getWorkEnd();
            } else {
                v0_12 = "次日00:00";
            }
            android.widget.TextView v1_4 = this.a;
            if (v1_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_4 = 0;
            }
            android.widget.TextView v1_6 = v1_4.tvChooseTime;
            String v2_0 = p5.getWorkStart();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append(v2_0);
            v3_1.append(" 至 ");
            v3_1.append(v0_12);
            v1_6.setText(v3_1.toString());
        }
        if (!p5.getHostingFuncs().isEmpty()) {
            this.w0(p5.getHostingFuncs(), p5.getHostingFuncIds());
        }
        if (android.text.TextUtils.isEmpty(p5.getPlatform())) {
            this.R0().f0("");
            return;
        } else {
            this.R0().f0(p5.getPlatform());
            return;
        }
    }

    private final void C0(boolean p33)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_0 = this.a;
        Integer v3_0 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_1 = v1_0.etName.getText().toString();
        String v4_0 = this.a;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        String v2_9 = v4_0.etDescribe.getText().toString();
        if (!android.text.TextUtils.isEmpty(v1_1)) {
            if (!android.text.TextUtils.isEmpty(v2_9)) {
                if ((!android.text.TextUtils.isEmpty(this.C)) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.C, "null"))) {
                    if (!p33) {
                        StringBuilder v6_2 = this.b;
                        if (v6_2 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                            v6_2 = 0;
                        }
                        if (!v6_2.getData().isEmpty()) {
                            StringBuilder v6_5 = this.D0();
                            if (!v6_5.isEmpty()) {
                                com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_27 = this.q;
                                if (v1_27 != null) {
                                    v3_0 = v1_27;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("loading");
                                }
                                v3_0.P();
                                this.f1(v6_5);
                                return;
                            }
                        }
                    }
                    StringBuilder v6_7 = new java.util.ArrayList();
                    String v7_9 = this.b;
                    if (v7_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                        v7_9 = 0;
                    }
                    boolean v8 = "";
                    if (!v7_9.getData().isEmpty()) {
                        String v7_12 = this.b;
                        if (v7_12 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                            v7_12 = 0;
                        }
                        java.util.Iterator v5_3 = v7_12.getData().iterator();
                        while (v5_3.hasNext()) {
                            String v7_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v5_3.next());
                            if (!android.text.TextUtils.isEmpty(v7_2.getFileId())) {
                                boolean v10_2 = v7_2.getFileName();
                                if (!v10_2) {
                                    v10_2 = "";
                                }
                                String v11_3 = this.L0(v10_2);
                                if (!android.text.TextUtils.isEmpty(v11_3)) {
                                    com.yunke.repository.model.DocumentCreateModel v12_4 = new com.yunke.repository.model.DocumentCreateModel(0, 0, 0, 0, 0, 31, 0);
                                    String v7_3 = v7_2.getFileId();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "fileEntity.fileId");
                                    v12_4.setUrl(v7_3);
                                    v12_4.setTitle(v10_2);
                                    v12_4.setContent_type(v11_3);
                                    v12_4.setTo_vector(1);
                                    v6_7.add(v12_4);
                                } else {
                                    String v7_6 = new StringBuilder();
                                    v7_6.append("无法获取文件类型，跳过文件：");
                                    v7_6.append(v10_2);
                                    com.yunke.util.j.a("createNewAgent", v7_6.toString());
                                }
                            }
                        }
                    }
                    java.util.Iterator v5_5 = com.yunke.common.i.d().getUserId();
                    String v7_15 = com.yunke.common.i.d().getName();
                    if (v7_15 == null) {
                        v7_15 = com.yunke.common.i.d().getPhone();
                    }
                    if (v7_15 != null) {
                        v8 = v7_15;
                    }
                    if (!this.j) {
                        if (this.l) {
                            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_11;
                            String v11_0 = new com.yunke.repository.model.UpdateAgentBodyModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
                            v11_0.setName(v1_1);
                            v11_0.setPrompt(v2_9);
                            v11_0.setModel_id(this.C);
                            v11_0.setUser_id(v5_5);
                            v11_0.setUser_name(v8);
                            v11_0.setType(Integer.valueOf(2));
                            v11_0.setSource(v5_5);
                            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_7 = ((com.yunke.repository.model.AgentDetailEntity) this.R0().i().getValue());
                            if (v1_7 == null) {
                                v1_11 = 0;
                            } else {
                                com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_8 = v1_7.getDatasets();
                                if (v1_8 == null) {
                                } else {
                                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_10 = ((com.yunke.repository.model.AgentDatasetInfo) kotlin.collections.CollectionsKt.firstOrNull(v1_8));
                                    if (v1_10 == null) {
                                    } else {
                                        v1_11 = v1_10.getId();
                                    }
                                }
                            }
                            if (android.text.TextUtils.isEmpty(v1_11)) {
                                com.yunke.util.j.a("createNewAgent", "无法获取知识库ID，跳过设置dataset_documents");
                            } else {
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_11);
                                v11_0.setDataset_documents(kotlin.collections.MapsKt.mutableMapOf(new kotlin.Pair[] {kotlin.TuplesKt.to(v1_11, v6_7)})));
                                String v2_5 = v6_7.size();
                                StringBuilder v6_1 = new StringBuilder();
                                v6_1.append("构建dataset_documents成功，知识库ID=");
                                v6_1.append(v1_11);
                                v6_1.append("，文档数量=");
                                v6_1.append(v2_5);
                                com.yunke.util.j.a("createNewAgent", v6_1.toString());
                            }
                            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_15 = this.q;
                            if (v1_15 != null) {
                                v3_0 = v1_15;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("loading");
                            }
                            v3_0.P();
                            this.R0().q0(this.g, v11_0, Integer.valueOf(2), v5_5);
                            return;
                        } else {
                            this.p1();
                            return;
                        }
                    } else {
                        String v11_2 = new com.yunke.repository.model.CreateAgentBodyModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
                        v11_2.setName(v1_1);
                        v11_2.setPrompt(v2_9);
                        v11_2.setModel_id(this.C);
                        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_18 = Boolean.TRUE;
                        v11_2.setStatus(v1_18);
                        v11_2.setCreate_knowledge_base(v1_18);
                        v11_2.setTemperature(Float.valueOf(1060320051));
                        v11_2.setSource(v5_5);
                        v11_2.setType(Integer.valueOf(2));
                        v11_2.setUser_id(v5_5);
                        v11_2.setUser_name(v8);
                        v11_2.setMax_length(Integer.valueOf(10));
                        if (!v6_7.isEmpty()) {
                            v11_2.setDocuments(v6_7);
                        }
                        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_25 = this.q;
                        if (v1_25 != null) {
                            v3_0 = v1_25;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("loading");
                        }
                        v3_0.P();
                        this.R0().f(v11_2);
                        return;
                    }
                } else {
                    com.yunke.common.util.a.b(this, "请选择AI模型");
                    return;
                }
            } else {
                com.yunke.common.util.a.b(this, "请设置描述");
                return;
            }
        } else {
            com.yunke.common.util.a.b(this, "请设置名称");
            return;
        }
    }

    private final java.util.List D0()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1_1 = this.b;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
            v1_1 = 0;
        }
        int v1_0 = v1_1.getData().size();
        int v5 = 0;
        while (v5 < v1_0) {
            String v6_0 = this.b;
            if (v6_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                v6_0 = 0;
            }
            String v6_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6_0.getData().get(v5));
            if (!android.text.TextUtils.isEmpty(v6_3.getContent())) {
                String v7_2 = v6_3.getContent();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "bean.content");
                if ((!kotlin.text.StringsKt.contains$default(v7_2, "http", 0, 2, 0)) && (android.text.TextUtils.isEmpty(v6_3.getFileId()))) {
                    v0_1.add(v6_3);
                    com.yunke.util.j.a("getUrl===", String.valueOf(v6_3.getContent()));
                }
            }
            v5++;
        }
        v0_1.isEmpty();
        return v0_1;
    }

    private final void E0(com.yunke.common.net.entity.MaterialMsgsEntity p8)
    {
        boolean v0_0 = this.b;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesFileAdapter v1 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
            v0_0 = 0;
        }
        boolean v0_4 = v0_0.getData().size();
        int v3 = 0;
        while (v3 < v0_4) {
            com.yunke.common.net.entity.MaterialMsgsEntity v4_0 = this.b;
            if (v4_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                v4_0 = 0;
            }
            com.yunke.common.net.entity.MaterialMsgsEntity v4_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v4_0.getData().get(v3));
            if ((android.text.TextUtils.isEmpty(v4_3.getContent())) || (!kotlin.jvm.internal.Intrinsics.areEqual(p8.getContent(), v4_3.getContent()))) {
                v3++;
            } else {
                v4_3.setFileId(p8.getFileId());
                v4_3.setError(p8.isError());
                v4_3.setErrorMsg(p8.getErrorMsg());
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesFileAdapter v8_2 = this.b;
                if (v8_2 != null) {
                    v1 = v8_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                }
                v1.notifyItemChanged(v3);
                return;
            }
        }
        return;
    }

    private final java.util.List F0()
    {
        int v0_1 = new java.util.ArrayList();
        int v1_4 = com.yunke.repository.db.AppDB.Companion;
        String v2_13 = v1_4.get(this).getAppInstanceDao().getAccountsByCategorySelect("微信");
        if (v2_13 != null) {
            StringBuilder v5_6 = com.yunke.util.GsonUtils.a.d(v2_13);
            String v6_5 = new StringBuilder();
            v6_5.append("---微信--");
            v6_5.append(v5_6);
            com.yunke.util.LogUtils.a.c(v6_5.toString());
            if (!v2_13.isEmpty()) {
                v0_1.add(new com.yunke.helper.entity.AiAppInstanceEntity("微信", v2_13.size(), v2_13));
            }
        }
        String v2_6 = v1_4.get(this).getAppInstanceDao().getAccountsByCategorySelect("小红书");
        if (v2_6 != null) {
            StringBuilder v5_13 = com.yunke.util.GsonUtils.a.d(v2_6);
            String v6_7 = new StringBuilder();
            v6_7.append("---小红书--");
            v6_7.append(v5_13);
            com.yunke.util.LogUtils.a.c(v6_7.toString());
            if (!v2_6.isEmpty()) {
                v0_1.add(new com.yunke.helper.entity.AiAppInstanceEntity("小红书", v2_6.size(), v2_6));
            }
        }
        String v2_11 = v1_4.get(this).getAppInstanceDao().getAccountsByCategorySelect("抖音");
        if (v2_11 != null) {
            StringBuilder v5_17 = com.yunke.util.GsonUtils.a.d(v2_11);
            String v6_9 = new StringBuilder();
            v6_9.append("---抖音--");
            v6_9.append(v5_17);
            com.yunke.util.LogUtils.a.c(v6_9.toString());
            if (!v2_11.isEmpty()) {
                v0_1.add(new com.yunke.helper.entity.AiAppInstanceEntity("抖音", v2_11.size(), v2_11));
            }
        }
        String v2_15 = v1_4.get(this).getAppInstanceDao().getAccountsByCategorySelect("快手");
        if (v2_15 != null) {
            StringBuilder v5_21 = com.yunke.util.GsonUtils.a.d(v2_15);
            String v6_0 = new StringBuilder();
            v6_0.append("---快手--");
            v6_0.append(v5_21);
            com.yunke.util.LogUtils.a.c(v6_0.toString());
            if (!v2_15.isEmpty()) {
                v0_1.add(new com.yunke.helper.entity.AiAppInstanceEntity("快手", v2_15.size(), v2_15));
            }
        }
        String v2_2 = v1_4.get(this).getAppInstanceDao().getAccountsByCategorySelect("企业微信");
        if (v2_2 != null) {
            StringBuilder v5_4 = com.yunke.util.GsonUtils.a.d(v2_2);
            String v6_2 = new StringBuilder();
            v6_2.append("---企业微信--");
            v6_2.append(v5_4);
            com.yunke.util.LogUtils.a.c(v6_2.toString());
            if (!v2_2.isEmpty()) {
                v0_1.add(new com.yunke.helper.entity.AiAppInstanceEntity("企业微信", v2_2.size(), v2_2));
            }
        }
        int v1_2 = v1_4.get(this).getAppInstanceDao().getAccountsByCategorySelect("TikTok");
        if (v1_2 != 0) {
            int v4_9 = com.yunke.util.GsonUtils.a.d(v1_2);
            StringBuilder v5_9 = new StringBuilder();
            v5_9.append("---TikTok--");
            v5_9.append(v4_9);
            com.yunke.util.LogUtils.a.c(v5_9.toString());
            if (!v1_2.isEmpty()) {
                v0_1.add(new com.yunke.helper.entity.AiAppInstanceEntity("TikTok", v1_2.size(), v1_2));
            }
        }
        if (v0_1.size() <= 0) {
            return 0;
        } else {
            return v0_1;
        }
    }

    private final String G0()
    {
        int v0_0 = this.d;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v0_0 = 0;
        }
        String v3_0 = "";
        if (!v0_0.getData().isEmpty()) {
            int v0_1 = this.d;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                v0_1 = 0;
            }
            int v0_3 = v0_1.getData().size();
            int v4 = 0;
            while (v4 < v0_3) {
                String v5_0 = this.d;
                if (v5_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                    v5_0 = 0;
                }
                if (((com.yunke.repository.model.GetNumberChooseReplyModel) v5_0.getData().get(v4)).isChoose()) {
                    String v5_5 = this.d;
                    if (v5_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                        v5_5 = 0;
                    }
                    String v5_9 = ((com.yunke.repository.model.GetNumberChooseReplyModel) v5_5.getData().get(v4)).getType();
                    StringBuilder v6_1 = new StringBuilder();
                    v6_1.append(v3_0);
                    v6_1.append(v5_9);
                    v6_1.append(",");
                    v3_0 = v6_1.toString();
                }
                v4++;
            }
            return v3_0;
        } else {
            return "";
        }
    }

    private final java.util.List H0()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1_3 = this.d;
        if (v1_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v1_3 = 0;
        }
        if (!v1_3.getData().isEmpty()) {
            int v1_1 = this.d;
            if (v1_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                v1_1 = 0;
            }
            int v1_4 = v1_1.getData().size();
            int v4 = 0;
            while (v4 < v1_4) {
                Object v5_0 = this.d;
                if (v5_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                    v5_0 = 0;
                }
                if (((com.yunke.repository.model.GetNumberChooseReplyModel) v5_0.getData().get(v4)).isChoose()) {
                    Object v5_5 = this.d;
                    if (v5_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                        v5_5 = 0;
                    }
                    v0_1.add(v5_5.getData().get(v4));
                }
                v4++;
            }
        }
        return v0_1;
    }

    private final String I0()
    {
        int v0_0 = this.c;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
            v0_0 = 0;
        }
        String v3_0 = "";
        if (!v0_0.getData().isEmpty()) {
            int v0_1 = this.c;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
                v0_1 = 0;
            }
            int v0_3 = v0_1.getData().size();
            int v4 = 0;
            while (v4 < v0_3) {
                String v5_0 = this.c;
                if (v5_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
                    v5_0 = 0;
                }
                String v5_4 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v5_0.getData().get(v4)).getId();
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append(v3_0);
                v6_1.append(v5_4);
                v6_1.append(",");
                v3_0 = v6_1.toString();
                v4++;
            }
            return v3_0;
        } else {
            return "";
        }
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.c1(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.e1(p0, p1, p2, p3);
        return;
    }

    private final void K0()
    {
        if ((!android.text.TextUtils.isEmpty(this.g)) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", this.g))) {
            int v1_1 = 2;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.i, "5")) {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_2 = this.R0();
                String v2_0 = this.g;
                Integer v3_1 = kotlin.text.StringsKt.toIntOrNull(this.i);
                if (v3_1 != null) {
                    v1_1 = v3_1.intValue();
                }
                v0_2.M(v2_0, v1_1);
            } else {
                String v2_1;
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_4 = this.l;
                if (v0_4 == null) {
                    v2_1 = 1;
                } else {
                    v2_1 = 2;
                }
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_5;
                if (v0_4 == null) {
                    v0_5 = 0;
                } else {
                    v0_5 = com.yunke.common.i.d().getUserId();
                }
                this.R0().j(this.g, Integer.valueOf(v2_1), v0_5);
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_8 = this.R0();
                String v2_3 = this.g;
                Integer v3_4 = kotlin.text.StringsKt.toIntOrNull(this.i);
                if (v3_4 != null) {
                    v1_1 = v3_4.intValue();
                }
                v0_8.M(v2_3, v1_1);
                return;
            }
        }
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.d1(p0, p1, p2, p3);
        return;
    }

    private final String L0(String p9)
    {
        if (!android.text.TextUtils.isEmpty(p9)) {
            String v9_1 = kotlin.text.StringsKt.lastIndexOf$default(p9, 46, 0, 0, 6, 0);
            if ((v9_1 != -1) && (v9_1 != (p9.length() - 1))) {
                String v9_3 = p9.substring((v9_1 + 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "this as java.lang.String).substring(startIndex)");
                String v9_4 = v9_3.toLowerCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                return v9_4;
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public static final synthetic void M(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        p0.y0();
        return;
    }

    private final java.util.List M0()
    {
        java.util.ArrayList v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
            v0_0 = 0;
        }
        java.util.ArrayList v0_5 = v0_0.getData();
        java.util.Iterator v1_2 = new java.util.ArrayList();
        java.util.ArrayList v0_1 = v0_5.iterator();
        while (v0_1.hasNext()) {
            Object v2_5 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_1.next()).getFileId();
            if (v2_5 != null) {
                v1_2.add(v2_5);
            }
        }
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        java.util.Iterator v1_0 = v1_2.iterator();
        while (v1_0.hasNext()) {
            Object v2_2 = v1_0.next();
            if (((String) v2_2).length() != 0) {
                v0_3.add(v2_2);
            }
        }
        return v0_3;
    }

    public static final synthetic void N(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, com.yunke.repository.model.AgentDetailEntity p1)
    {
        p0.z0(p1);
        return;
    }

    public static final synthetic void O(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, com.yunke.repository.model.GetEnterpriseBodyDetailsModel p1)
    {
        p0.A0(p1);
        return;
    }

    public static final synthetic void P(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, com.yunke.repository.model.GetEnterpriseBodyDetailsModel p1)
    {
        p0.B0(p1);
        return;
    }

    public static final synthetic void Q(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, com.yunke.common.net.entity.MaterialMsgsEntity p1)
    {
        p0.E0(p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiAppInstanceAdapter R(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.e;
    }

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel R0()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel) this.p.getValue());
    }

    public static final synthetic java.util.List S(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.F0();
    }

    private final void S0(com.yunke.common.net.entity.MaterialMsgsEntity p5)
    {
        String v1 = 0;
        if (!p5.isError()) {
            this.z = p5;
            int v0_3 = p5.getFileId();
            p5.getFileName();
            if (!android.text.TextUtils.isEmpty(v0_3)) {
                p5.setFileId(v0_3);
                p5.setError(0);
                this.E0(p5);
                this.g1();
                return;
            } else {
                String v5_1 = this.q;
                if (v5_1 != null) {
                    v1 = v5_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("loading");
                }
                v1.t();
                com.yunke.common.util.a.b(this, "文件URL为空，无法创建文档");
                return;
            }
        } else {
            this.E0(p5);
            int v0_2 = this.q;
            if (v0_2 != 0) {
                v1 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("loading");
            }
            v1.t();
            String v5_3 = p5.getErrorMsg();
            if (v5_3 == null) {
                v5_3 = "文件上传失败";
            }
            com.yunke.common.util.a.b(this, v5_3);
            return;
        }
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding T(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.a;
    }

    public static final synthetic String U(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.u;
    }

    public static final synthetic String V(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.common.net.entity.MaterialMsgsEntity W(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.z;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesFileAdapter X(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.b;
    }

    private final void X0()
    {
        if (!this.y) {
            String v0_17 = this.a;
            String v2 = 0;
            if (v0_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_17 = 0;
            }
            v0_17.slBtn.setVisibility(8);
            String v0_5 = this.a;
            if (v0_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_5 = 0;
            }
            v0_5.etCareer.setClickable(0);
            String v0_16 = this.a;
            if (v0_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_16 = 0;
            }
            v0_16.etCareer.setFocusable(0);
            String v0_19 = this.a;
            if (v0_19 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_19 = 0;
            }
            v0_19.etPhone.setClickable(0);
            String v0_21 = this.a;
            if (v0_21 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_21 = 0;
            }
            v0_21.etPhone.setFocusable(0);
            String v0_23 = this.a;
            if (v0_23 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_23 = 0;
            }
            v0_23.etName.setClickable(0);
            String v0_25 = this.a;
            if (v0_25 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_25 = 0;
            }
            v0_25.etName.setFocusable(0);
            String v0_27 = this.a;
            if (v0_27 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_27 = 0;
            }
            v0_27.etDescribe.setClickable(0);
            String v0_29 = this.a;
            if (v0_29 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_29 = 0;
            }
            v0_29.etDescribe.setFocusable(0);
            String v0_31 = this.a;
            if (v0_31 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_31 = 0;
            }
            v0_31.clAddFile.setVisibility(8);
            String v0_33 = this.a;
            if (v0_33 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_33 = 0;
            }
            v0_33.tvAiModelSetting.setVisibility(8);
            String v0_35 = this.a;
            if (v0_35 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_35 = 0;
            }
            v0_35.tvNameRight.setVisibility(0);
            String v0_37 = this.a;
            if (v0_37 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_37 = 0;
            }
            v0_37.ivNameLock.setVisibility(8);
            String v0_40 = this.a;
            if (v0_40 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_40 = 0;
            }
            v0_40.ivTemplateLock.setVisibility(0);
            String v0_42 = this.a;
            if (v0_42 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_42 = 0;
            }
            v0_42.ivLearningLock.setVisibility(0);
            String v0_44 = this.a;
            if (v0_44 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_44 = 0;
            }
            v0_44.ivAiModelLock.setVisibility(0);
            String v0_2 = this.a;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.ivPhotoEdit.setVisibility(8);
            String v0_4 = this.a;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.tvReplySetting.setVisibility(8);
            String v0_7 = this.a;
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            v0_7.clAddQueue.setVisibility(8);
            String v0_9 = this.a;
            if (v0_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_9 = 0;
            }
            v0_9.tvIdSetting.setVisibility(8);
            String v0_11 = this.b;
            if (v0_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                v0_11 = 0;
            }
            v0_11.refreshShowView(0);
            String v0_13 = this.c;
            if (v0_13 != null) {
                v2 = v0_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
            }
            v2.refreshShowView(0);
        }
        return;
    }

    public static final synthetic com.lxj.xpopup.impl.LoadingPopupView Y(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.q;
    }

    private final int Y0()
    {
        int v0_0 = this.b;
        java.util.ArrayList v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
            v0_0 = 0;
        }
        if (!v0_0.getData().isEmpty()) {
            int v0_1 = this.b;
            if (v0_1 != 0) {
                v1_0 = v0_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
            }
            int v0_2 = v1_0.getData();
            java.util.ArrayList v1_2 = new java.util.ArrayList();
            int v0_3 = v0_2.iterator();
            while (v0_3.hasNext()) {
                Object v2_2 = v0_3.next();
                boolean v3_1 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_2);
                if (v3_1.getFileId() != null) {
                    boolean v3_2 = v3_1.getFileId();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "it.fileId");
                    if (!kotlin.text.StringsKt.isBlank(v3_2)) {
                        v1_2.add(v2_2);
                    }
                }
            }
            if (!v1_2.isEmpty()) {
                return 2;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static final synthetic java.util.List Z(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.r;
    }

    private final void Z0()
    {
        int v1 = 0;
        boolean v3_0 = 0;
        if (!this.m) {
            if (this.l) {
                this.R0().E();
            }
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_3 = this.a;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_3 = 0;
            }
            v0_3.etName.setClickable(this.l);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_24 = this.a;
            if (v0_24 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_24 = 0;
            }
            v0_24.etName.setFocusable(this.l);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_31 = this.a;
            if (v0_31 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_31 = 0;
            }
            v0_31.etDescribe.setClickable(this.l);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_33 = this.a;
            if (v0_33 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_33 = 0;
            }
            v0_33.etDescribe.setFocusable(this.l);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_35 = this.a;
            if (v0_35 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_35 = 0;
            }
            int v5_11;
            if (!this.l) {
                v5_11 = 8;
            } else {
                v5_11 = 0;
            }
            v0_35.clTopOther.setVisibility(v5_11);
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, "5")) {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_39 = this.a;
                if (v0_39 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_39 = 0;
                }
                v0_39.clTopOther.setVisibility(8);
            }
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_42 = this.a;
            if (v0_42 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_42 = 0;
            }
            int v5_14;
            if (!this.l) {
                v5_14 = 8;
            } else {
                v5_14 = 0;
            }
            v0_42.clAddFile.setVisibility(v5_14);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_44 = this.a;
            if (v0_44 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_44 = 0;
            }
            int v5_16;
            if (!this.l) {
                v5_16 = 8;
            } else {
                v5_16 = 0;
            }
            v0_44.tvAiModelSetting.setVisibility(v5_16);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_46 = this.a;
            if (v0_46 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_46 = 0;
            }
            int v5_18;
            if (!this.l) {
                v5_18 = 8;
            } else {
                v5_18 = 0;
            }
            v0_46.tvNameRight.setVisibility(v5_18);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_49 = this.a;
            if (v0_49 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_49 = 0;
            }
            int v5_20;
            if (this.l) {
                v5_20 = 8;
            } else {
                v5_20 = 0;
            }
            v0_49.ivNameLock.setVisibility(v5_20);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_1 = this.a;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            int v5_1;
            if (this.l) {
                v5_1 = 8;
            } else {
                v5_1 = 0;
            }
            v0_1.ivTemplateLock.setVisibility(v5_1);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_4 = this.a;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            int v5_3;
            if (this.l) {
                v5_3 = 8;
            } else {
                v5_3 = 0;
            }
            v0_4.ivLearningLock.setVisibility(v5_3);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_6 = this.a;
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_6 = 0;
            }
            int v5_5;
            if (this.l) {
                v5_5 = 8;
            } else {
                v5_5 = 0;
            }
            v0_6.ivAiModelLock.setVisibility(v5_5);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_8 = this.a;
            if (v0_8 != null) {
                v3_0 = v0_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if (!this.l) {
                v1 = 8;
            }
            v3_0.ivPhotoEdit.setVisibility(v1);
            if (this.l) {
                this.R0().c0();
            }
            this.b1();
            return;
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_12 = this.a;
            if (v0_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_12 = 0;
            }
            v0_12.etName.setClickable(0);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_15 = this.a;
            if (v0_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_15 = 0;
            }
            v0_15.etName.setFocusable(0);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_17 = this.a;
            if (v0_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_17 = 0;
            }
            v0_17.clTopOther.setVisibility(8);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_19 = this.a;
            if (v0_19 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_19 = 0;
            }
            v0_19.clTemplate.setVisibility(8);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_21 = this.a;
            if (v0_21 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_21 = 0;
            }
            v0_21.clLearning.setVisibility(8);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_23 = this.a;
            if (v0_23 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_23 = 0;
            }
            v0_23.clAiModel.setVisibility(8);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_26 = this.a;
            if (v0_26 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_26 = 0;
            }
            v0_26.clAiSetting.setVisibility(8);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_28 = this.a;
            if (v0_28 != null) {
                v3_0 = v0_28;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3_0.ivPhotoEdit.setVisibility(8);
            return;
        }
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter a0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.d;
    }

    private final void a1(com.yunke.common.net.entity.MaterialMsgsEntity p5)
    {
        this.E0(p5);
        com.lxj.xpopup.impl.LoadingPopupView v0 = 0;
        if (!p5.isError()) {
            Thread.sleep(500);
            com.lxj.xpopup.impl.LoadingPopupView v5_5 = this.D0();
            if (v5_5.isEmpty()) {
                this.q1(1);
                com.lxj.xpopup.impl.LoadingPopupView v5_2 = this.q;
                if (v5_2 != null) {
                    v0 = v5_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("loading");
                }
                v0.t();
                return;
            } else {
                this.f1(v5_5);
                return;
            }
        } else {
            com.lxj.xpopup.impl.LoadingPopupView v5_4 = this.q;
            if (v5_4 != null) {
                v0 = v5_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("loading");
            }
            v0.t();
            return;
        }
    }

    public static final synthetic String b0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.i;
    }

    private final void b1()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, "5")) {
            android.widget.ImageView v0_1 = this.a;
            com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding v1_1 = 0;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.clTopOther.setVisibility(8);
            if ((!this.j) && (!this.l)) {
                android.widget.ImageView v0_5 = this.a;
                if (v0_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_5 = 0;
                }
                v0_5.clAddFile.setVisibility(8);
                android.widget.ImageView v0_7 = this.a;
                if (v0_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_7 = 0;
                }
                v0_7.tvAiModelSetting.setVisibility(8);
                android.widget.ImageView v0_10 = this.a;
                if (v0_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_10 = 0;
                }
                v0_10.tvNameRight.setVisibility(8);
                android.widget.ImageView v0_12 = this.a;
                if (v0_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_12 = 0;
                }
                v0_12.ivNameLock.setVisibility(0);
                android.widget.ImageView v0_14 = this.a;
                if (v0_14 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_14 = 0;
                }
                v0_14.ivTemplateLock.setVisibility(0);
                android.widget.ImageView v0_16 = this.a;
                if (v0_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_16 = 0;
                }
                v0_16.ivLearningLock.setVisibility(0);
                android.widget.ImageView v0_18 = this.a;
                if (v0_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_18 = 0;
                }
                v0_18.ivAiModelLock.setVisibility(0);
                android.widget.ImageView v0_20 = this.a;
                if (v0_20 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_20 = 0;
                }
                v0_20.ivPhotoEdit.setVisibility(8);
                android.widget.ImageView v0_22 = this.a;
                if (v0_22 != null) {
                    v1_1 = v0_22;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1_1.ivAi.setVisibility(8);
            }
        }
        return;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter c0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.c;
    }

    private static final void c1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        if (p3.getId() == 2131363723) {
            int v1_1 = p1.c;
            if (v1_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
                v1_1 = 0;
            }
            v1_1.removeAt(p4);
        }
        return;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel d0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.R0();
    }

    private static final void d1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p2, com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        if ((p4.getId() == 2131362583) && (p2.y)) {
            com.yunke.repository.model.GetNumberChooseReplyModel v3_2 = p2.d;
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v4_1 = 0;
            if (v3_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                v3_2 = 0;
            }
            com.yunke.repository.model.GetNumberChooseReplyModel v3_4 = ((com.yunke.repository.model.GetNumberChooseReplyModel) v3_2.getItem(p5));
            v3_4.setChoose((v3_4.isChoose() ^ 1));
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v2_1 = p2.d;
            if (v2_1 != null) {
                v4_1 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            }
            v4_1.notifyItemChanged(p5);
        }
        return;
    }

    public static final synthetic void e0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, com.yunke.common.net.entity.MaterialMsgsEntity p1)
    {
        p0.S0(p1);
        return;
    }

    private static final void e1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p5, com.chad.library.adapter.base.BaseQuickAdapter p6, android.view.View p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        com.yunke.repository.model.DocumentEntity v2_0 = 0;
        if (p7.getId() == 2131363534) {
            String v6_5 = p5.b;
            if (v6_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                v6_5 = 0;
            }
            v6_5.removeAt(p8);
        }
        if (p7.getId() == 2131366069) {
            String v6_12 = p5.b;
            if (v6_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                v6_12 = 0;
            }
            String v6_15 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6_12.getItem(p8)).getFileId();
            String v7_3 = p5.b;
            if (v7_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                v7_3 = 0;
            }
            String v7_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_3.getItem(p8)).getFileName();
            String v0_2 = p5.b;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                v0_2 = 0;
            }
            String v0_5 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_2.getItem(p8)).getDocument_id();
            String v3_0 = p5.b;
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                v3_0 = 0;
            }
            String v8_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v3_0.getItem(p8)).getChoose_dataset_id();
            if (!android.text.TextUtils.isEmpty(v6_15)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p5.i, "5")) {
                    if (android.text.TextUtils.isEmpty(v8_3)) {
                        java.util.Iterator v1_8 = ((com.yunke.repository.model.DocumentsListEntity) p5.R0().B().getValue());
                        if (v1_8 != null) {
                            java.util.Iterator v1_9 = v1_8.getDocuments();
                            if (v1_9 != null) {
                                java.util.Iterator v1_10 = v1_9.iterator();
                                while (v1_10.hasNext()) {
                                    com.yunke.repository.model.DocumentEntity v2_2 = ((com.yunke.repository.model.DocumentEntity) v1_10.next());
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v2_2.getId(), v6_15)) {
                                        v8_3 = v2_2.getDataset_id();
                                    }
                                }
                            }
                        }
                        v2_0 = v8_3;
                        if (!android.text.TextUtils.isEmpty(v2_0)) {
                            String v8_5 = new android.content.Intent();
                            v8_5.putExtra("fileId", v6_15);
                            v8_5.putExtra("fileName", v7_6);
                            v8_5.putExtra("robotType", p5.i);
                            if (!android.text.TextUtils.isEmpty(v2_0)) {
                                v8_5.putExtra("datasetId", v2_0);
                            }
                            if ((kotlin.jvm.internal.Intrinsics.areEqual(p5.i, "5")) && (!android.text.TextUtils.isEmpty(v0_5))) {
                                v8_5.putExtra("document_id", v0_5);
                            }
                            v8_5.setClass(p5, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiFileDetailsActivity);
                            p5.startActivity(v8_5);
                            return;
                        } else {
                            String v8_12 = ((com.yunke.repository.model.AgentDetailEntity) p5.R0().i().getValue());
                            if (v8_12 == null) {
                            } else {
                                String v8_13 = v8_12.getDatasets();
                                if (v8_13 == null) {
                                } else {
                                    String v8_2 = ((com.yunke.repository.model.AgentDatasetInfo) kotlin.collections.CollectionsKt.firstOrNull(v8_13));
                                    if (v8_2 == null) {
                                    } else {
                                        v8_3 = v8_2.getId();
                                        if (v8_3 == null) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    v2_0 = v8_3;
                }
            }
        }
        return;
    }

    public static final synthetic boolean f0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.s;
    }

    private final void f1(java.util.List p4)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.i, "5")) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel.i0(this.R0(), p4, 0, 2, 0);
            return;
        } else {
            this.B.clear();
            this.B.addAll(p4);
            this.g1();
            return;
        }
    }

    public static final synthetic boolean g0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.y;
    }

    private final void g1()
    {
        if (!this.B.isEmpty()) {
            this.R0().h0(kotlin.collections.CollectionsKt.listOf(((com.yunke.common.net.entity.MaterialMsgsEntity) this.B.remove(0))), this.i);
            return;
        } else {
            String v0_2 = 0;
            this.z = 0;
            Thread.sleep(500);
            if (!this.l) {
                this.q1(1);
            } else {
                this.C0(1);
            }
            String v1_3 = this.q;
            if (v1_3 != null) {
                v0_2 = v1_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("loading");
            }
            v0_2.t();
            return;
        }
    }

    public static final synthetic void h0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        p0.X0();
        return;
    }

    private final void h1()
    {
        if (this.s) {
            android.content.Intent v0_7 = com.yunke.common.utils.b0.h("key_ai_work_back_save_model", "");
            if (!android.text.TextUtils.isEmpty(v0_7)) {
                android.content.Intent v0_2 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.SaveBackEnterpriseBodyModel) new com.google.gson.Gson().fromJson(v0_7, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$saveDataShowView$model$1().getType()));
                if (v0_2 != null) {
                    this.l = v0_2.O();
                    this.m = v0_2.P();
                    this.i = v0_2.L();
                    String v3 = 0;
                    if ((!android.text.TextUtils.isEmpty(v0_2.B())) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", v0_2.B()))) {
                        com.demon.core.DeMonActivityResult v1_35 = this.a;
                        if (v1_35 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_35 = 0;
                        }
                        v1_35.titleBar.Y(v0_2.B());
                        com.demon.core.DeMonActivityResult v1_37 = v0_2.B();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_37);
                        this.h = v1_37;
                    }
                    this.w = v0_2.K();
                    this.Z0();
                    this.u = v0_2.z();
                    this.C = v0_2.w();
                    this.g = v0_2.A();
                    com.demon.core.DeMonActivityResult v1_42 = this.a;
                    if (v1_42 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_42 = 0;
                    }
                    v1_42.tvAiName.setText(v0_2.y());
                    if (android.text.TextUtils.isEmpty(v0_2.x())) {
                        com.demon.core.DeMonActivityResult v1_48 = com.bumptech.glide.b.I(this).M(Integer.valueOf(2131232364));
                        int v4_16 = this.a;
                        if (v4_16 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v4_16 = 0;
                        }
                        v1_48.p1(v4_16.ivAi);
                    } else {
                        com.demon.core.DeMonActivityResult v1_51 = com.bumptech.glide.b.I(this).O(v0_2.x());
                        int v4_0 = this.a;
                        if (v4_0 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v4_0 = 0;
                        }
                        v1_51.p1(v4_0.ivAi);
                    }
                    if (!android.text.TextUtils.isEmpty(v0_2.z())) {
                        com.demon.core.DeMonActivityResult v1_4 = com.bumptech.glide.b.I(this).O(v0_2.z());
                        int v4_3 = this.a;
                        if (v4_3 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v4_3 = 0;
                        }
                        v1_4.p1(v4_3.ivPhoto);
                    }
                    com.demon.core.DeMonActivityResult v1_5 = this.a;
                    if (v1_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_5 = 0;
                    }
                    v1_5.tvAiModelSetting.setText("更换");
                    com.demon.core.DeMonActivityResult v1_7 = this.a;
                    if (v1_7 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_7 = 0;
                    }
                    v1_7.etName.setText(v0_2.E());
                    com.demon.core.DeMonActivityResult v1_9 = this.a;
                    if (v1_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_9 = 0;
                    }
                    v1_9.etPhone.setText(v0_2.F());
                    com.demon.core.DeMonActivityResult v1_11 = this.a;
                    if (v1_11 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_11 = 0;
                    }
                    v1_11.etDescribe.setText(v0_2.D());
                    com.demon.core.DeMonActivityResult v1_13 = this.a;
                    if (v1_13 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_13 = 0;
                    }
                    v1_13.etCareer.setText(v0_2.C());
                    com.demon.core.DeMonActivityResult v1_15 = this.a;
                    if (v1_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_15 = 0;
                    }
                    v1_15.tvChooseTime.setText(v0_2.N());
                    com.demon.core.DeMonActivityResult v1_17 = v0_2.H();
                    if (v1_17 == 5) {
                        this.m1(0);
                    } else {
                        if (v1_17 == 10) {
                            this.m1(1);
                        } else {
                            if (v1_17 == 15) {
                                this.m1(2);
                            } else {
                                this.m1(3);
                            }
                        }
                    }
                    com.demon.core.DeMonActivityResult v1_19 = this.b;
                    if (v1_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                        v1_19 = 0;
                    }
                    v1_19.setNewInstance(v0_2.G());
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.x0(this, v0_2.M(), 0, 2, 0);
                    com.demon.core.DeMonActivityResult v1_22 = this.d;
                    if (v1_22 != null) {
                        v3 = v1_22;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                    }
                    v3.setNewInstance(v0_2.J());
                    android.content.Intent v0_6 = new android.content.Intent();
                    v0_6.putExtra("isBackGetModel", 1);
                    v0_6.setClass(this, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity);
                    com.demon.core.DeMonActivityResult v1_27 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                    if (v1_27 != null) {
                        v1_27.c(v0_6, 0, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$saveDataShowView$$inlined$forActivityResult$default$1(this));
                        return;
                    }
                }
            }
        }
        return;
    }

    public static final synthetic boolean i0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.l;
    }

    private final void i1()
    {
        String v1_0 = this.a;
        String v3 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_6 = v1_0.etName.getText().toString();
        String v4_0 = this.a;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        String v4_3 = v4_0.etPhone.getText().toString();
        String v5_0 = this.a;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        String v5_3 = v5_0.etCareer.getText().toString();
        String v6_0 = this.a;
        if (v6_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        String v6_3 = v6_0.etDescribe.getText().toString();
        String v7_0 = this.i;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.SaveBackEnterpriseBodyModel v8_1 = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.SaveBackEnterpriseBodyModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1048575, 0);
        v8_1.c0("");
        v8_1.T(this.u);
        v8_1.d0(this.l);
        v8_1.e0(this.m);
        v8_1.h0(v7_0);
        v8_1.V(this.h);
        v8_1.U(this.g);
        v8_1.Q(this.C);
        v8_1.R(this.t);
        String v7_5 = this.a;
        if (v7_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_5 = 0;
        }
        v8_1.S(v7_5.tvAiName.getText().toString());
        v8_1.Y(v1_6);
        v8_1.W(v5_3);
        v8_1.Z(v4_3);
        v8_1.X(v6_3);
        String v1_20 = this.a;
        if (v1_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_20 = 0;
        }
        v8_1.j0(v1_20.tvChooseTime.getText().toString());
        v8_1.b0(this.k);
        v8_1.g0(this.w);
        String v1_5 = this.b;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
            v1_5 = 0;
        }
        v8_1.a0(v1_5.getData());
        String v1_9 = this.c;
        if (v1_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
            v1_9 = 0;
        }
        v8_1.i0(v1_9.getData());
        String v1_12 = this.d;
        if (v1_12 != null) {
            v3 = v1_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
        }
        v8_1.f0(v3.getData());
        com.yunke.common.utils.b0.s("key_ai_work_back_save_model", new com.google.gson.Gson().toJson(v8_1));
        return;
    }

    public static final synthetic boolean j0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        return p0.m;
    }

    private final void j1()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_auto_friend_verification_setting_new", ""))) {
            String v0_1 = new java.text.SimpleDateFormat("MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "sdf.format(currentDate)");
            com.yunke.common.utils.b0.s("key_auto_friend_verification_setting_new", new com.google.gson.Gson().toJson(new com.yunke.common.net.AutoMaticFriendVerificationModel(0, 0, 0, 0, 0, 0, 0, new java.util.ArrayList(), 0, 0, 0, 0, v0_1, "", 0, 0, 0, 115583, 0)));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void k0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, com.yunke.common.net.entity.MaterialMsgsEntity p1)
    {
        p0.a1(p1);
        return;
    }

    public static final synthetic void l0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        p0.openFilePicker();
        return;
    }

    public static final synthetic void m0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        p0.g1();
        return;
    }

    public static final synthetic void n0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        p0.j1();
        return;
    }

    private final void n1()
    {
        com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog v1_2 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).M(v1_2).N(v1_2).r(new com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog(this, this.Y0()).b0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$showChooseFileDialog$1(this))).P();
        return;
    }

    public static final synthetic void o0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, String p1)
    {
        p0.C = p1;
        return;
    }

    private final void o1()
    {
        com.yunke.helper.dialog.ChooseAiPhotoDialog v1_2 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).M(v1_2).N(v1_2).r(new com.yunke.helper.dialog.ChooseAiPhotoDialog(this, this.u, this.r).d0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$showChoosePhotoDialog$1(this))).P();
        return;
    }

    private final void openFilePicker()
    {
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.OPEN_DOCUMENT");
        v0_1.addCategory("android.intent.category.OPENABLE");
        v0_1.setType("*/*");
        int v1_1 = android.provider.DocumentsContract.buildRootUri("com.android.externalstorage.documents", "primary");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "buildRootUri(\n          …y\",\n                    )");
        v0_1.putExtra("android.provider.extra.INITIAL_URI", v1_1);
        this.startActivityForResult(v0_1, this.f);
        return;
    }

    public static final synthetic void p0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, String p1)
    {
        p0.t = p1;
        return;
    }

    private final void p1()
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_9;
        String v4_2;
        java.util.List v3_3 = v1_0.tvChooseTime.getText();
        int v10 = 2;
        if (android.text.TextUtils.isEmpty(v3_3)) {
            v4_2 = "";
            v1_9 = "";
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "text");
            if (!kotlin.text.StringsKt.contains$default(v3_3, "至", 0, 2, 0)) {
            } else {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_8 = kotlin.text.StringsKt.indexOf$default(v3_3, "至", 0, 0, 6, 0);
                if (v1_8 == -1) {
                } else {
                    v4_2 = kotlin.text.StringsKt.trim(v3_3.subSequence(0, v1_8).toString()).toString();
                    v1_9 = kotlin.text.StringsKt.trim(v3_3.subSequence((v1_8 + 1), v3_3.length()).toString()).toString();
                    if (kotlin.text.StringsKt.contains$default(v1_9, "次日", 0, 2, 0)) {
                        v1_9 = "00:00";
                    }
                }
            }
        }
        java.util.List v2_3 = kotlin.text.StringsKt.toIntOrNull(this.i);
        if (v2_3 != null) {
            v10 = v2_3.intValue();
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_2;
        java.util.List v2_4 = this.A;
        com.yunke.repository.model.UpdateEnterpriseSettingBodyModel v11_2 = new com.yunke.repository.model.UpdateEnterpriseSettingBodyModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        v11_2.setRobotId(this.g);
        v11_2.setWorkStart(v4_2);
        v11_2.setWorkEnd(v1_9);
        v11_2.setIdleTime(this.k);
        v11_2.setMultiSwitch(1);
        v11_2.setHostingFuncIds(this.I0());
        v11_2.setPlatform(this.G0());
        v11_2.setIntervalTime(this.w);
        v11_2.getLibraryIds().addAll(this.M0());
        v11_2.setMsgReplyConfigs(v2_4);
        v11_2.setRobotType(v10);
        if (!this.x) {
            v1_2 = "0";
        } else {
            v1_2 = "1";
        }
        v11_2.setOcclusionStatus(v1_2);
        this.R0().t0(v11_2);
        return;
    }

    public static final synthetic void q0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, String p1)
    {
        p0.u = p1;
        return;
    }

    private final void q1(boolean p38)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_11;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_3 = kotlin.text.StringsKt.toIntOrNull(this.i);
        if (v1_3 == null) {
            v1_11 = 2;
        } else {
            v1_11 = v1_3.intValue();
        }
        java.util.List v3_4 = this.a;
        String v5_0 = 0;
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        String v7_2;
        java.util.List v3_16;
        int v6_1 = v3_4.tvChooseTime.getText();
        String v14 = "";
        if (android.text.TextUtils.isEmpty(v6_1)) {
            v3_16 = "";
            v7_2 = "";
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "text");
            if (!kotlin.text.StringsKt.contains$default(v6_1, "至", 0, 2, 0)) {
            } else {
                java.util.List v3_15 = kotlin.text.StringsKt.indexOf$default(v6_1, "至", 0, 0, 6, 0);
                if (v3_15 == -1) {
                } else {
                    v7_2 = kotlin.text.StringsKt.trim(v6_1.subSequence(0, v3_15).toString()).toString();
                    v3_16 = kotlin.text.StringsKt.trim(v6_1.subSequence((v3_15 + 1), v6_1.length()).toString()).toString();
                    if (kotlin.text.StringsKt.contains$default(v3_16, "次日", 0, 2, 0)) {
                        v3_16 = "00:00";
                    }
                }
            }
        }
        int v6_0 = "0";
        if (!this.l) {
            java.util.List v2_24 = this.A;
            com.yunke.repository.model.UpdateEnterpriseSettingBodyModel v15_14 = new com.yunke.repository.model.UpdateEnterpriseSettingBodyModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
            if ((!android.text.TextUtils.isEmpty(this.g)) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", this.g))) {
                v14 = this.g;
            }
            v15_14.setRobotId(v14);
            v15_14.setWorkStart(v7_2);
            v15_14.setWorkEnd(v3_16);
            v15_14.setIdleTime(this.k);
            v15_14.setMultiSwitch(1);
            v15_14.setHostingFuncIds(this.I0());
            v15_14.setPlatform(this.G0());
            v15_14.setIntervalTime(this.w);
            v15_14.setRobotType(v1_11);
            v15_14.setMsgReplyConfigs(v2_24);
            if (this.x) {
                v6_0 = "1";
            }
            v15_14.setOcclusionStatus(v6_0);
            this.R0().t0(v15_14);
            return;
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.i, "5")) {
                java.util.List v2_2 = this.a;
                if (v2_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_2 = 0;
                }
                java.util.List v2_5 = v2_2.etName.getText().toString();
                com.yunke.repository.model.GetEnterpriseDetailsModel v10_1 = this.a;
                if (v10_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v10_1 = 0;
                }
                com.yunke.repository.model.GetEnterpriseDetailsModel v10_4 = v10_1.etPhone.getText().toString();
                String v11_0 = this.a;
                if (v11_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v11_0 = 0;
                }
                String v11_3 = v11_0.etCareer.getText().toString();
                com.yunke.repository.model.UpdateEnterpriseSettingBodyModel v15_0 = this.a;
                if (v15_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v15_0 = 0;
                }
                boolean v4_3 = v15_0.etDescribe.getText().toString();
                if (!android.text.TextUtils.isEmpty(v2_5)) {
                    if (!android.text.TextUtils.isEmpty(v4_3)) {
                        if (!android.text.TextUtils.isEmpty(v11_3)) {
                            String v5_1;
                            if (p38) {
                                v5_1 = 0;
                            } else {
                                com.yunke.repository.model.UpdateEnterpriseSettingBodyModel v15_4 = this.b;
                                if (v15_4 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                                    v15_4 = 0;
                                }
                                if (v15_4.getData().isEmpty()) {
                                } else {
                                    com.yunke.repository.model.UpdateEnterpriseSettingBodyModel v15_8 = this.D0();
                                    if (v15_8.isEmpty()) {
                                        v5_1 = 1;
                                    } else {
                                        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v1_6 = this.q;
                                        if (v1_6 != null) {
                                            v5_0 = v1_6;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("loading");
                                        }
                                        v5_0.P();
                                        this.f1(v15_8);
                                        return;
                                    }
                                }
                            }
                            String v11_8;
                            com.yunke.repository.model.UpdateEnterpriseSettingBodyModel v15_10 = new com.yunke.repository.model.EnterpriseAiContentModel(0, 0, 0, 7, 0);
                            v15_10.setName(v2_5);
                            v15_10.setPhone(v10_4);
                            v15_10.setCareer(v11_3);
                            com.yunke.repository.model.GetEnterpriseDetailsModel v10_5 = new com.yunke.repository.model.GetEnterpriseDetailsModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
                            if ((!android.text.TextUtils.isEmpty(this.g)) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", this.g))) {
                                v11_8 = this.g;
                            } else {
                                v11_8 = "";
                            }
                            int v13_2;
                            v10_5.setRobot_id(v11_8);
                            v10_5.setCreated_type(1);
                            String v11_10 = com.yunke.common.i.d().getUserId();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_10, "getUser().userId");
                            v10_5.setUser_id(v11_10);
                            v10_5.setName(v2_5);
                            v10_5.setRelation_library_type(v5_1);
                            v10_5.setAlert(v4_3);
                            if ((!android.text.TextUtils.isEmpty(this.C)) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.C, "null"))) {
                                v13_2 = Integer.parseInt(this.C);
                            } else {
                                v13_2 = 0;
                            }
                            java.util.List v2_17;
                            v10_5.setModel(v13_2);
                            v10_5.setCustom_form(com.yunke.util.GsonUtils.a.d(v15_10));
                            if (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId())) {
                                v2_17 = com.yunke.common.i.d().getUserCompanyId();
                            } else {
                                v2_17 = "";
                            }
                            v10_5.setCompany_code(v2_17);
                            v10_5.setIcon(this.u);
                            java.util.List v2_19 = this.A;
                            com.yunke.repository.model.UpdateEnterpriseSettingBodyModel v15_12 = new com.yunke.repository.model.UpdateEnterpriseSettingBodyModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
                            if ((!android.text.TextUtils.isEmpty(this.g)) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", this.g))) {
                                v14 = this.g;
                            }
                            v15_12.setRobotId(v14);
                            v15_12.setWorkStart(v7_2);
                            v15_12.setWorkEnd(v3_16);
                            v15_12.setIdleTime(this.k);
                            v15_12.setMultiSwitch(1);
                            v15_12.setHostingFuncIds(this.I0());
                            v15_12.setPlatform(this.G0());
                            v15_12.setIntervalTime(this.w);
                            v15_12.setRobotInfo(v10_5);
                            v15_12.setMsgReplyConfigs(v2_19);
                            v15_12.getLibraryIds().addAll(this.M0());
                            v15_12.setRobotType(v1_11);
                            if (this.x) {
                                v6_0 = "1";
                            }
                            v15_12.setOcclusionStatus(v6_0);
                            this.R0().t0(v15_12);
                            return;
                        } else {
                            com.yunke.common.util.a.b(this, "请设置职业");
                            return;
                        }
                    } else {
                        com.yunke.common.util.a.b(this, "请设置描述");
                        return;
                    }
                } else {
                    com.yunke.common.util.a.b(this, "请设置名称");
                    return;
                }
            } else {
                this.C0(p38);
                return;
            }
        }
    }

    public static final synthetic void r0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, String p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void s0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, boolean p1)
    {
        p0.y = p1;
        return;
    }

    public static final synthetic void t0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, boolean p1)
    {
        p0.x = p1;
        return;
    }

    public static final synthetic void u0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, int p1)
    {
        p0.w = p1;
        return;
    }

    public static final synthetic void v0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0)
    {
        p0.p1();
        return;
    }

    private final void w0(java.util.List p10, String p11)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter v1 = 0;
        if ((p10 != null) && (!p10.isEmpty())) {
            if (!android.text.TextUtils.isEmpty(p11)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p11);
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter v11_1 = kotlin.text.StringsKt.split$default(p11, new String[] {","}), 0, 0, 6, 0);
                java.util.Set v2_2 = new java.util.ArrayList();
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter v11_2 = v11_1.iterator();
                while (v11_2.hasNext()) {
                    com.yunke.repository.model.GetEnterpriseHostingListModel v3_6 = v11_2.next();
                    if (((String) v3_6).length() > 0) {
                        v2_2.add(v3_6);
                    }
                }
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter v11_4 = new java.util.ArrayList();
                com.yunke.repository.model.GetEnterpriseHostingListModel v3_2 = v2_2.iterator();
                while (v3_2.hasNext()) {
                    boolean v4_5 = ((String) v3_2.next());
                    java.util.Iterator v5_1 = p10.iterator();
                    while (v5_1.hasNext()) {
                        com.yunke.repository.model.GetEnterpriseHostingListModel v6_2 = v5_1.next();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v6_2).getId(), v4_5)) {
                        }
                        com.yunke.repository.model.GetEnterpriseHostingListModel v6_3 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v6_2);
                        if (v6_3 != null) {
                            v11_4.add(v6_3);
                        }
                        java.util.Set v2_3 = kotlin.collections.CollectionsKt.toSet(v2_2);
                        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter v10_1 = p10.iterator();
                        while (v10_1.hasNext()) {
                            com.yunke.repository.model.GetEnterpriseHostingListModel v3_5 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v10_1.next());
                            if (!v2_3.contains(v3_5.getId())) {
                                v11_4.add(v3_5);
                            }
                        }
                        p10 = v11_4;
                    }
                    v6_2 = 0;
                }
            }
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter v10_2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.k(p10);
            if ((v10_2 != null) && (!v10_2.isEmpty())) {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter v11_7 = this.c;
                if (v11_7 != null) {
                    v1 = v11_7;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
                }
                v1.setNewInstance(v10_2);
                return;
            } else {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter v10_3 = this.c;
                if (v10_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
                    v10_3 = 0;
                }
                v10_3.setNewInstance(0);
                return;
            }
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter v11_8 = this.c;
            if (v11_8 != null) {
                v1 = v11_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
            }
            v1.setNewInstance(p10);
            return;
        }
    }

    static synthetic void x0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p0, java.util.List p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.w0(p1, p2);
        return;
    }

    private final void y0()
    {
        if (this.s) {
            android.content.Intent v0_2 = new android.content.Intent();
            v0_2.putExtra("isFromGetDetails", 1);
            v0_2.putExtra("isOnlyOne", this.l);
            v0_2.putExtra("isOther", this.m);
            v0_2.putExtra("robotType", this.i);
            v0_2.setClass(this, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity);
            this.startActivity(v0_2);
        }
        this.finish();
        return;
    }

    private final void z0(com.yunke.repository.model.AgentDetailEntity p9)
    {
        android.widget.ImageView v0_26 = com.yunke.util.GsonUtils.a.d(p9);
        android.widget.ImageView v1_8 = new StringBuilder();
        v1_8.append("cacheAgentDetail---");
        v1_8.append(v0_26);
        com.yunke.util.j.a("LogIntercepto---", v1_8.toString());
        boolean v3 = 0;
        if (!android.text.TextUtils.isEmpty(p9.getName())) {
            android.widget.ImageView v0_24 = this.a;
            if (v0_24 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_24 = 0;
            }
            v0_24.etName.setText(p9.getName());
            android.widget.ImageView v0_38 = this.a;
            if (v0_38 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_38 = 0;
            }
            v0_38.titleBar.Y(p9.getName());
            this.h = p9.getName();
        }
        if (!android.text.TextUtils.isEmpty(p9.getPrompt())) {
            android.widget.ImageView v0_43 = this.a;
            if (v0_43 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_43 = 0;
            }
            v0_43.etDescribe.setText(p9.getPrompt());
        }
        if (p9.getModel() == null) {
            if (!android.text.TextUtils.isEmpty(p9.getModel_id())) {
                this.C = p9.getModel_id();
                android.widget.ImageView v0_49 = p9.getModel_id();
                String v6_5 = new StringBuilder();
                v6_5.append("回显AI模型ID：");
                v6_5.append(v0_49);
                com.yunke.util.j.a("LogIntercepto---", v6_5.toString());
                android.widget.ImageView v0_54 = ((java.util.List) this.R0().K().getValue());
                if (v0_54 != null) {
                    android.widget.ImageView v0_55 = v0_54.iterator();
                    while (v0_55.hasNext()) {
                        android.widget.ImageView v1_10 = v0_55.next();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseAiListModel) v1_10).getId(), p9.getModel_id())) {
                        }
                        android.widget.ImageView v1_11 = ((com.yunke.repository.model.GetEnterpriseAiListModel) v1_10);
                        if (v1_11 != null) {
                            android.widget.ImageView v0_1 = this.a;
                            if (v0_1 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_1 = 0;
                            }
                            v0_1.tvAiName.setText(v1_11.getName());
                            android.widget.ImageView v0_3 = this.a;
                            if (v0_3 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_3 = 0;
                            }
                            v0_3.tvAiModelSetting.setText("更换");
                            if (android.text.TextUtils.isEmpty(v1_11.getLogo())) {
                                android.widget.ImageView v0_8 = com.bumptech.glide.b.I(this).M(Integer.valueOf(2131232364));
                                android.widget.ImageView v1_2 = this.a;
                                if (v1_2 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_2 = 0;
                                }
                                v0_8.p1(v1_2.ivAi);
                            } else {
                                this.t = v1_11.getLogo();
                                android.widget.ImageView v0_12 = com.bumptech.glide.b.I(this).O(v1_11.getLogo());
                                android.widget.ImageView v1_5 = this.a;
                                if (v1_5 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_5 = 0;
                                }
                                v0_12.p1(v1_5.ivAi);
                            }
                        }
                    }
                    v1_10 = 0;
                }
            }
        } else {
            android.widget.ImageView v0_13 = p9.getModel();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_13);
            this.C = v0_13.getId();
            android.widget.ImageView v0_16 = this.a;
            if (v0_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_16 = 0;
            }
            android.widget.ImageView v0_17 = v0_16.tvAiName;
            String v6_1 = p9.getModel();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
            v0_17.setText(v6_1.getModel_name());
            android.widget.ImageView v0_18 = this.a;
            if (v0_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_18 = 0;
            }
            v0_18.tvAiModelSetting.setText("更换");
            android.widget.ImageView v0_21 = com.bumptech.glide.b.I(this).M(Integer.valueOf(2131232364));
            String v4_1 = this.a;
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            v0_21.p1(v4_1.ivAi);
            android.widget.ImageView v0_22 = p9.getModel();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_22);
            android.widget.ImageView v0_23 = v0_22.getId();
            String v4_3 = p9.getModel();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_3);
            String v4_4 = v4_3.getModel_name();
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("回显AI模型：id=");
            v5_1.append(v0_23);
            v5_1.append(", name=");
            v5_1.append(v4_4);
            com.yunke.util.j.a("LogIntercepto---", v5_1.toString());
        }
        com.bumptech.glide.l v9_1 = p9.getDatasets();
        if (((v9_1 == null) || (v9_1.isEmpty())) && (!this.l)) {
            com.bumptech.glide.l v9_4 = this.a;
            if (v9_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_4 = 0;
            }
            v9_4.clLearning.setVisibility(8);
        }
        if (this.m) {
            com.bumptech.glide.l v9_7 = this.a;
            if (v9_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_7 = 0;
            }
            v9_7.clLearning.setVisibility(8);
        }
        if (this.l) {
            if ((!this.r.isEmpty()) && (!android.text.TextUtils.isEmpty(((CharSequence) this.r.get(0))))) {
                this.u = ((String) this.r.get(0));
                com.bumptech.glide.l v9_20 = com.bumptech.glide.b.I(this).O(this.u);
                android.widget.ImageView v0_32 = this.a;
                if (v0_32 != null) {
                    v3 = v0_32;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v9_20.p1(v3.ivPhoto);
            }
            return;
        } else {
            com.bumptech.glide.l v9_22 = com.bumptech.glide.b.I(this).M(Integer.valueOf(2131232475));
            android.widget.ImageView v0_36 = this.a;
            if (v0_36 != null) {
                v3 = v0_36;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v9_22.p1(v3.ivPhoto);
            return;
        }
    }

    public final java.util.List J0()
    {
        java.util.ArrayList v0_0 = this.b;
        java.util.Iterator v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
            v0_0 = 0;
        }
        if (v0_0.getData() != null) {
            java.util.ArrayList v0_1 = this.b;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                v0_1 = 0;
            }
            if (!v0_1.getData().isEmpty()) {
                java.util.ArrayList v0_4 = this.b;
                if (v0_4 != null) {
                    v1_0 = v0_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                }
                java.util.ArrayList v0_5 = v1_0.getData();
                java.util.Iterator v1_2 = new java.util.ArrayList();
                java.util.ArrayList v0_6 = v0_5.iterator();
                while (v0_6.hasNext()) {
                    String v2_9 = v0_6.next();
                    if (((com.yunke.common.net.entity.MaterialMsgsEntity) v2_9).getFileId() != null) {
                        v1_2.add(v2_9);
                    }
                }
                java.util.ArrayList v0_8 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_2, 10));
                java.util.Iterator v1_3 = v1_2.iterator();
                while (v1_3.hasNext()) {
                    v0_8.add(((com.yunke.common.net.entity.MaterialMsgsEntity) v1_3.next()).getFileId().toString());
                }
                return v0_8;
            }
        }
        return kotlin.collections.CollectionsKt.emptyList();
    }

    public final java.util.List N0()
    {
        return this.A;
    }

    public final boolean O0()
    {
        return this.D;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener P0()
    {
        return this.E;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener Q0()
    {
        return this.F;
    }

    public final void T0()
    {
        this.e = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiAppInstanceAdapter();
        int v0_5 = this.a;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rvId.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        int v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        String v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        String v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rvId.addItemDecoration(v0_3);
        int v0_4 = this.a;
        if (v0_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        int v0_6 = v0_4.rvId;
        String v1_0 = this.e;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appInstanceAdapter");
            v1_0 = 0;
        }
        int v0_8;
        v0_6.setAdapter(v1_0);
        int v0_7 = this.F0();
        if (v0_7 == 0) {
            v0_8 = 0;
        } else {
            String v4_1 = com.yunke.util.GsonUtils.a.d(v0_7);
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("---listData--");
            v5_1.append(v4_1);
            com.yunke.util.LogUtils.a.c(v5_1.toString());
            String v1_3 = this.e;
            if (v1_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appInstanceAdapter");
                v1_3 = 0;
            }
            v1_3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v0_7));
            v0_8 = kotlin.Unit.INSTANCE;
        }
        if (v0_8 == 0) {
            com.yunke.util.LogUtils.a.c("---listData--1111");
            int v0_11 = this.e;
            if (v0_11 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appInstanceAdapter");
                v0_11 = 0;
            }
            v0_11.setNewInstance(0);
        }
        return;
    }

    public final void U0()
    {
        int[] v0_1 = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesFileAdapter();
        this.b = v0_1;
        v0_1.refreshShowView(this.l);
        int[] v0_2 = this.a;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesFileAdapter v2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.rvLearning.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        int[] v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        int[] v0_6 = v0_5.rvLearning;
        int v1_0 = this.b;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
            v1_0 = 0;
        }
        v0_6.setAdapter(v1_0);
        int[] v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
            v0_7 = 0;
        }
        v0_7.setOnItemChildClickListener(this.G);
        int[] v0_8 = this.b;
        if (v0_8 != null) {
            v2 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
        }
        v2.addChildClickViewIds(new int[] {2131363534, 2131366069}));
        return;
    }

    public final void V0()
    {
        this.d = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter();
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_5 = this.a;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rvChooseReply.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        String v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        String v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rvChooseReply.addItemDecoration(v0_3);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_6 = v0_4.rvChooseReply;
        String v1_0 = this.d;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v1_0 = 0;
        }
        v0_6.setAdapter(v1_0);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_7 = this.d;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v0_7 = 0;
        }
        v0_7.setOnItemChildClickListener(this.F);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_8 = this.d;
        if (v0_8 != null) {
            v2 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
        }
        v2.addChildClickViewIds(new int[] {2131362583}));
        this.R0().f0("tiktok");
        return;
    }

    public final void W0()
    {
        this.c = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter();
        androidx.recyclerview.widget.ItemTouchHelper v0_5 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rvQueue.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.ItemTouchHelper v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rvQueue.addItemDecoration(v0_3);
        androidx.recyclerview.widget.ItemTouchHelper v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        androidx.recyclerview.widget.ItemTouchHelper v0_6 = v0_4.rvQueue;
        com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding v3_7 = this.c;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
            v3_7 = 0;
        }
        v0_6.setAdapter(v3_7);
        androidx.recyclerview.widget.ItemTouchHelper v0_7 = this.c;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
            v0_7 = 0;
        }
        v0_7.setOnItemChildClickListener(this.E);
        androidx.recyclerview.widget.ItemTouchHelper v0_8 = this.c;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
            v0_8 = 0;
        }
        v0_8.addChildClickViewIds(new int[] {2131363723}));
        int v5 = this.c;
        if (v5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
            v5 = 0;
        }
        androidx.recyclerview.widget.ItemTouchHelper v0_10 = new androidx.recyclerview.widget.ItemTouchHelper(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.TaskDragCallback(v5));
        com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding v3_13 = this.a;
        if (v3_13 != null) {
            v2 = v3_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_10.attachToRecyclerView(v2.rvQueue);
        return;
    }

    protected void initView()
    {
        com.lxj.xpopup.impl.LoadingPopupView v0_49;
        this.g = String.valueOf(this.getIntent().getStringExtra("chooseRobotId"));
        this.h = String.valueOf(this.getIntent().getStringExtra("chooseRobotName"));
        com.lxj.xpopup.impl.LoadingPopupView v0_22 = this.getIntent();
        if ((v0_22 == null) || (v0_22.getBooleanExtra("isCreateTwo", 0) != 1)) {
            v0_49 = 0;
        } else {
            v0_49 = 1;
        }
        com.lxj.xpopup.impl.LoadingPopupView v0_75;
        this.j = v0_49;
        com.lxj.xpopup.impl.LoadingPopupView v0_58 = this.getIntent();
        if ((v0_58 == null) || (v0_58.getBooleanExtra("isFromGetDetails", 0) != 1)) {
            v0_75 = 0;
        } else {
            v0_75 = 1;
        }
        com.lxj.xpopup.impl.LoadingPopupView v0_83;
        this.s = v0_75;
        com.lxj.xpopup.impl.LoadingPopupView v0_80 = this.getIntent();
        if ((v0_80 == null) || (v0_80.getBooleanExtra("isOpen", 0) != 1)) {
            v0_83 = 0;
        } else {
            v0_83 = 1;
        }
        this.v = v0_83;
        if (!this.s) {
            com.yunke.common.utils.b0.s("key_auto_ai_task", "");
        }
        com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding v4 = 0;
        if ((!android.text.TextUtils.isEmpty(this.h)) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", this.h))) {
            com.lxj.xpopup.impl.LoadingPopupView v0_91 = this.a;
            if (v0_91 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_91 = 0;
            }
            v0_91.titleBar.Y(this.h);
            com.lxj.xpopup.impl.LoadingPopupView v0_93 = this.a;
            if (v0_93 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_93 = 0;
            }
            v0_93.etName.setText(this.h);
        }
        this.l = this.getIntent().getBooleanExtra("onlyOne", 1);
        this.m = this.getIntent().getBooleanExtra("isOther", 0);
        this.i = String.valueOf(this.getIntent().getStringExtra("robotType"));
        com.lxj.xpopup.impl.LoadingPopupView v0_103 = this.l;
        String v1_1 = new StringBuilder();
        v1_1.append("isOnlyOne==");
        v1_1.append(v0_103);
        com.yunke.util.j.a("LogInterceptor---", v1_1.toString());
        com.lxj.xpopup.impl.LoadingPopupView v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        String v1_4;
        if (!this.l) {
            v1_4 = "查看";
        } else {
            v1_4 = "设置";
        }
        v0_2.tvLearningSetting.setText(v1_4);
        this.Z0();
        com.lxj.xpopup.impl.LoadingPopupView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.titleBar.D(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$initView$1(this));
        this.m1(0);
        com.lxj.xpopup.impl.LoadingPopupView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.clThirty.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.clFive.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.ivPhotoEdit.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.clTen.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.clFifteen.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_18 = this.a;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        v0_18.clAddFile.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_20 = this.a;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.clAddQueue.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_23 = this.a;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.tvAiModelSetting.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_25 = this.a;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.tvIdSetting.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_27 = this.a;
        if (v0_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_27 = 0;
        }
        v0_27.slBtn.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_29 = this.a;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        v0_29.clFull.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_31 = this.a;
        if (v0_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_31 = 0;
        }
        v0_31.tvChooseTime.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_33 = this.a;
        if (v0_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_33 = 0;
        }
        v0_33.tvReplySetting.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_35 = this.a;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.tvLearningSetting.setOnClickListener(this);
        com.lxj.xpopup.impl.LoadingPopupView v0_37 = this.a;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        v0_37.tvReplySettingTitle.setOnClickListener(this);
        this.U0();
        this.W0();
        this.V0();
        this.T0();
        this.K0();
        if ((android.text.TextUtils.isEmpty(this.g)) || (kotlin.jvm.internal.Intrinsics.areEqual("null", this.g))) {
            this.R0().a0(this.g);
        }
        this.R0().Z().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$initView$2(this)));
        this.R0().N().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$initView$3(this)));
        this.R0().i().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$initView$4(this)));
        this.R0().B().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$initView$5(this)));
        this.R0().T().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$initView$6(this)));
        this.R0().x().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$initView$7(this)));
        this.R0().g0().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$initView$8(this)));
        this.R0().j0().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$initView$9(this)));
        this.R0().y().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$initView$10(this)));
        this.R0().b0().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$initView$11(this)));
        this.R0().J().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$initView$12(this)));
        this.R0().e0().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$initView$13(this)));
        com.lxj.xpopup.impl.LoadingPopupView v0_72 = this.a;
        if (v0_72 != null) {
            v4 = v0_72;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        this.o = v4.etDescribe.getLayoutParams().height;
        com.lxj.xpopup.impl.LoadingPopupView v0_79 = new com.lxj.xpopup.XPopup$Builder(this).B("正在上传中");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_79, "Builder(this)\n                .asLoading(\"正在上传中\")");
        this.q = v0_79;
        this.h1();
        return;
    }

    public final void k1(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.A = p2;
        return;
    }

    public final void l1(boolean p1)
    {
        this.D = p1;
        return;
    }

    public final void m1(int p9)
    {
        int v0_0 = this.a;
        java.util.ArrayList v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v0_3 = v0_0.clFive;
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
        int v4_1 = v4_0.clFifteen;
        int v5_1 = this.a;
        if (v5_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        int v0_2 = kotlin.collections.CollectionsKt.arrayListOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_3, v3_1, v4_1, v5_1.clThirty}));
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
        int v5_3 = this.a;
        if (v5_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_3 = 0;
        }
        int v5_4 = v5_3.tvFifteen;
        int v6_1 = this.a;
        if (v6_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_1 = 0;
        }
        java.util.ArrayList v3_5 = kotlin.collections.CollectionsKt.arrayListOf(new android.widget.TextView[] {v3_3, v4_3, v5_4, v6_1.tvThirty}));
        int v4_4 = this.a;
        if (v4_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        int v4_5 = v4_4.ivFive;
        int v5_5 = this.a;
        if (v5_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_5 = 0;
        }
        int v5_6 = v5_5.ivTen;
        int v6_3 = this.a;
        if (v6_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_3 = 0;
        }
        int v6_4 = v6_3.ivFifteen;
        android.widget.ImageView v7_2 = this.a;
        if (v7_2 != null) {
            v1_0 = v7_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.ArrayList v1_3 = kotlin.collections.CollectionsKt.arrayListOf(new android.widget.ImageView[] {v4_5, v5_6, v6_4, v1_0.ivThirty}));
        int v2_1 = v0_2.size();
        int v5_0 = 0;
        while(true) {
            int v6_5 = 1;
            if (v5_0 >= v2_1) {
                break;
            }
            if (v5_0 != p9) {
                v6_5 = 0;
            }
            int v6_0;
            ((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v5_0)).setSelected(v6_5);
            ((android.widget.TextView) v3_5.get(v5_0)).setSelected(v6_5);
            android.widget.ImageView v7_0 = v1_3.get(v5_0);
            if (v6_5 == 0) {
                v6_0 = 8;
            } else {
                v6_0 = 0;
            }
            ((android.widget.ImageView) v7_0).setVisibility(v6_0);
            v5_0++;
        }
        int v9_1;
        if (p9 == 0) {
            v9_1 = 5;
        } else {
            if (p9 == 1) {
                v9_1 = 10;
            } else {
                if (p9 == 2) {
                    v9_1 = 15;
                } else {
                    v9_1 = 30;
                }
            }
        }
        this.k = v9_1;
        return;
    }

    protected void onActivityResult(int p7, int p8, android.content.Intent p9)
    {
        super.onActivityResult(p7, p8, p9);
        if ((p7 == this.f) && ((p8 == -1) && (p9 != null))) {
            int v7_3 = p9.getData();
            if (v7_3 != 0) {
                com.yunke.common.net.entity.MaterialMsgsEntity v8_2 = this.getContentResolver().getType(v7_3);
                String v9_1 = com.yunke.util.LogUtils.a;
                int v0_2 = new StringBuilder();
                v0_2.append("---mimeType--");
                v0_2.append(v8_2);
                v9_1.c(v0_2.toString());
                if (!android.text.TextUtils.isEmpty(v8_2)) {
                    java.io.File v2 = com.blankj.utilcode.util.s1.g(v7_3);
                    int v0_5 = com.yunke.helper.utils.TaskPushFileUtils.a;
                    String v1_1 = v0_5.e(this, v7_3);
                    if (v1_1 == null) {
                        String v1_2 = v2.getName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "file.name");
                        if (v8_2 == null) {
                            v8_2 = "";
                        }
                        v1_1 = v0_5.d(v1_2, v8_2);
                    }
                    String v3_1 = v1_1;
                    int v7_2 = v0_5.a(this, v7_3);
                    com.yunke.common.net.entity.MaterialMsgsEntity v8_4 = new StringBuilder();
                    v8_4.append("fileNameFromUri: ");
                    v8_4.append(v3_1);
                    v9_1.c(v8_4.toString());
                    com.yunke.common.net.entity.MaterialMsgsEntity v8_6 = v2.getAbsolutePath();
                    String v1_5 = new StringBuilder();
                    v1_5.append("Selected file: ");
                    v1_5.append(v8_6);
                    v9_1.c(v1_5.toString());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "file");
                    if (v0_5.g(this, v2, v3_1, 52428800)) {
                        int v0_6 = 0;
                        if (this.D) {
                            com.yunke.common.net.entity.MaterialMsgsEntity v8_11 = this.b;
                            if (v8_11 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                                v8_11 = 0;
                            }
                            v8_11.setNewInstance(0);
                        }
                        com.yunke.common.net.entity.MaterialMsgsEntity v8_12 = this.b;
                        if (v8_12 != null) {
                            v0_6 = v8_12;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                        }
                        com.yunke.common.net.entity.MaterialMsgsEntity v8_14 = new com.yunke.common.net.entity.MaterialMsgsEntity();
                        v8_14.setType("5");
                        v8_14.setFileName(v3_1);
                        v8_14.setDesc(v3_1);
                        v8_14.setContent(v2.getAbsolutePath());
                        v8_14.setFileSize(v7_2);
                        v0_6.addData(v8_14);
                        this.D = 0;
                        return;
                    }
                } else {
                    com.yunke.common.util.a.b(this, "无法识别文件，请重新获取");
                    return;
                }
            }
        }
        return;
    }

    public void onBackPressed()
    {
        if (!this.s) {
            super.onBackPressed();
            return;
        } else {
            this.y0();
            return;
        }
    }

    public void onClick(android.view.View p14)
    {
        android.content.Intent v14_20;
        com.demon.core.DeMonActivityResult v0_0 = 0;
        if (p14 == null) {
            v14_20 = 0;
        } else {
            v14_20 = Integer.valueOf(p14.getId());
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_12 = v1_3.tvChooseTime.getId();
        if ((v14_20 == null) || (v14_20.intValue() != v1_12)) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_77 = this.a;
            if (v1_77 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_77 = 0;
            }
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_79 = v1_77.ivPhotoEdit.getId();
            if ((v14_20 == null) || (v14_20.intValue() != v1_79)) {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_0 = this.a;
                if (v1_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_0 = 0;
                }
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_2 = v1_0.tvReplySetting.getId();
                if ((v14_20 == null) || (v14_20.intValue() != v1_2)) {
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_15 = this.a;
                    if (v1_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_15 = 0;
                    }
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_17 = v1_15.tvLearningSetting.getId();
                    if ((v14_20 == null) || (v14_20.intValue() != v1_17)) {
                        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_21 = this.a;
                        if (v1_21 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_21 = 0;
                        }
                        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_23 = v1_21.tvReplySettingTitle.getId();
                        if ((v14_20 == null) || (v14_20.intValue() != v1_23)) {
                            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_26 = this.a;
                            if (v1_26 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_26 = 0;
                            }
                            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_28 = v1_26.clFive.getId();
                            if ((v14_20 == null) || (v14_20.intValue() != v1_28)) {
                                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_29 = this.a;
                                if (v1_29 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_29 = 0;
                                }
                                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_31 = v1_29.clTen.getId();
                                if ((v14_20 == null) || (v14_20.intValue() != v1_31)) {
                                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_32 = this.a;
                                    if (v1_32 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_32 = 0;
                                    }
                                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_34 = v1_32.clThirty.getId();
                                    if ((v14_20 == null) || (v14_20.intValue() != v1_34)) {
                                        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_35 = this.a;
                                        if (v1_35 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v1_35 = 0;
                                        }
                                        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_37 = v1_35.clFifteen.getId();
                                        if ((v14_20 == null) || (v14_20.intValue() != v1_37)) {
                                            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_38 = this.a;
                                            if (v1_38 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_38 = 0;
                                            }
                                            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_40 = v1_38.clAddFile.getId();
                                            if ((v14_20 == null) || (v14_20.intValue() != v1_40)) {
                                                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_41 = this.a;
                                                if (v1_41 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_41 = 0;
                                                }
                                                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_43 = v1_41.clAddQueue.getId();
                                                if ((v14_20 == null) || (v14_20.intValue() != v1_43)) {
                                                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_50 = this.a;
                                                    if (v1_50 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v1_50 = 0;
                                                    }
                                                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_52 = v1_50.tvAiModelSetting.getId();
                                                    if ((v14_20 == null) || (v14_20.intValue() != v1_52)) {
                                                        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_57 = this.a;
                                                        if (v1_57 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v1_57 = 0;
                                                        }
                                                        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_59 = v1_57.tvIdSetting.getId();
                                                        if ((v14_20 == null) || (v14_20.intValue() != v1_59)) {
                                                            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_62 = this.a;
                                                            if (v1_62 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v1_62 = 0;
                                                            }
                                                            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_64 = v1_62.slBtn.getId();
                                                            if ((v14_20 == null) || (v14_20.intValue() != v1_64)) {
                                                                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_65 = this.a;
                                                                if (v1_65 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v1_65 = 0;
                                                                }
                                                                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_67 = v1_65.clFull.getId();
                                                                if ((v14_20 != null) && (v14_20.intValue() == v1_67)) {
                                                                    android.content.Intent v14_55 = new android.content.Intent();
                                                                    v14_55.putExtra("isOnlyOne", this.l);
                                                                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_69 = this.a;
                                                                    if (v1_69 != null) {
                                                                        v0_0 = v1_69;
                                                                    } else {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    }
                                                                    v14_55.putExtra("text", v0_0.etDescribe.getText().toString());
                                                                    v14_55.setClass(this, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelTemplateSettingActivity);
                                                                    com.demon.core.DeMonActivityResult v0_28 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                                                                    if (v0_28 != null) {
                                                                        v0_28.c(v14_55, 0, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6(this));
                                                                    }
                                                                }
                                                            } else {
                                                                this.q1(0);
                                                                return;
                                                            }
                                                        } else {
                                                            this.i1();
                                                            android.content.Intent v14_52 = new android.content.Intent();
                                                            v14_52.putExtra("isBackGetModel", 0);
                                                            v14_52.setClass(this, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity);
                                                            com.demon.core.DeMonActivityResult v0_22 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                                                            if (v0_22 != null) {
                                                                v0_22.c(v14_52, 0, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$5(this));
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        android.content.Intent v14_49 = new android.content.Intent();
                                                        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_53 = this.a;
                                                        if (v1_53 != null) {
                                                            v0_0 = v1_53;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        }
                                                        v14_49.putExtra("id", v0_0.tvAiName.getText());
                                                        v14_49.putExtra("robotType", this.i);
                                                        v14_49.setClass(this, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity);
                                                        com.demon.core.DeMonActivityResult v0_19 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                                                        if (v0_19 != null) {
                                                            v0_19.c(v14_49, 0, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$4(this));
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    android.content.Intent v14_45 = new android.content.Intent();
                                                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_44 = this.c;
                                                    if (v1_44 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
                                                        v1_44 = 0;
                                                    }
                                                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_45 = v1_44.getData();
                                                    if ((v1_45 != null) && (!v1_45.isEmpty())) {
                                                        int v3_3 = this.c;
                                                        if (v3_3 != 0) {
                                                            v0_0 = v3_3;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
                                                        }
                                                        v14_45.putExtra("data", com.yunke.util.GsonUtils.a.d(v0_0.getData()));
                                                    }
                                                    v14_45.setClass(this, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiTaskQueueListActivity);
                                                    com.demon.core.DeMonActivityResult v0_14 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                                                    if (v0_14 != null) {
                                                        v0_14.c(v14_45, 0, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$3(this));
                                                        return;
                                                    }
                                                }
                                            } else {
                                                this.n1();
                                                return;
                                            }
                                        } else {
                                            if (this.y) {
                                                this.m1(2);
                                                return;
                                            }
                                        }
                                    } else {
                                        if (this.y) {
                                            this.m1(3);
                                            return;
                                        }
                                    }
                                } else {
                                    if (this.y) {
                                        this.m1(1);
                                        return;
                                    }
                                }
                            } else {
                                if (this.y) {
                                    this.m1(0);
                                    return;
                                }
                            }
                        } else {
                            android.content.Intent v14_30 = new com.lxj.xpopup.XPopup$Builder(this);
                            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_24 = this.a;
                            if (v1_24 != null) {
                                v0_0 = v1_24;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v14_30.F(v0_0.tvReplySettingTitle).S(Boolean.FALSE).Z(1).q0(j2.d.d).r(new com.yunke.helper.dialog.MaterialAtViewDialog(this, "回复平台和间隔时间请合理设置，不建议选择3个及以上的平台数量的同时，将间隔时间设置为5分钟，否则会存在消息太多，回复不过来的情况哦")).P();
                            return;
                        }
                    } else {
                        android.content.Intent v14_8 = this.b;
                        if (v14_8 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                            v14_8 = 0;
                        }
                        android.content.Intent v14_10 = v14_8.getData();
                        if (!v14_10.isEmpty()) {
                            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_20 = new android.content.Intent();
                            v1_20.putExtra("data", com.yunke.util.GsonUtils.a.d(v14_10));
                            v1_20.putExtra("isOnlyOne", this.l);
                            v1_20.putExtra("robotType", this.i);
                            if (android.text.TextUtils.isEmpty(0)) {
                                android.content.Intent v14_18 = ((com.yunke.repository.model.AgentDetailEntity) this.R0().i().getValue());
                                if (v14_18 != null) {
                                    android.content.Intent v14_19 = v14_18.getDatasets();
                                    if (v14_19 != null) {
                                        android.content.Intent v14_22 = ((com.yunke.repository.model.AgentDatasetInfo) kotlin.collections.CollectionsKt.firstOrNull(v14_19));
                                        if (v14_22 != null) {
                                            android.content.Intent v14_23 = v14_22.getId();
                                            if (v14_23 != null) {
                                                v0_0 = v14_23;
                                            }
                                        }
                                    }
                                }
                            }
                            v1_20.putExtra("datasetId", v0_0);
                            v1_20.setClass(this, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyLearningSettingActivity);
                            android.content.Intent v14_26 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                            if (v14_26 != null) {
                                v14_26.c(v1_20, 0, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$2(this));
                                return;
                            }
                        } else {
                            com.yunke.common.util.a.b(this, "请先选择知识库");
                            return;
                        }
                    }
                } else {
                    android.content.Intent v14_1 = this.H0();
                    if (!v14_1.isEmpty()) {
                        com.demon.core.DeMonActivityResult v0_3 = new android.content.Intent();
                        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 v1_4 = this.A;
                        if ((v1_4 != null) && (!v1_4.isEmpty())) {
                            v0_3.putExtra("msgReplyConfigs", com.yunke.util.GsonUtils.a.d(this.A));
                        }
                        v0_3.putExtra("data", com.yunke.util.GsonUtils.a.d(v14_1));
                        v0_3.putExtra("time", this.w);
                        v0_3.putExtra("isBlock", this.x);
                        v0_3.setClass(this, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity);
                        android.content.Intent v14_6 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                        if (v14_6 != null) {
                            v14_6.c(v0_3, 0, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$1(this));
                            return;
                        }
                    } else {
                        com.yunke.common.util.a.b(this, "请先选择回复平台");
                        return;
                    }
                }
            } else {
                this.o1();
                return;
            }
        } else {
            if (this.y) {
                android.content.Intent v14_35 = this.a;
                if (v14_35 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v14_35 = 0;
                }
                android.content.Intent v14_57;
                com.demon.core.DeMonActivityResult v0_29;
                String v7_2 = v14_35.tvChooseTime.getText();
                if (android.text.TextUtils.isEmpty(v7_2)) {
                    v0_29 = "";
                    v14_57 = "";
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "text");
                    if (!kotlin.text.StringsKt.contains$default(v7_2, "至", 0, 2, 0)) {
                    } else {
                        android.content.Intent v14_56 = kotlin.text.StringsKt.indexOf$default(v7_2, "至", 0, 0, 6, 0);
                        if (v14_56 == -1) {
                        } else {
                            v0_29 = kotlin.text.StringsKt.trim(v7_2.subSequence(0, v14_56).toString()).toString();
                            v14_57 = kotlin.text.StringsKt.trim(v7_2.subSequence((v14_56 + 1), v7_2.length()).toString()).toString();
                        }
                    }
                }
                String v2_4 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(this).M(v2_4).N(v2_4).r(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseTimeEmployDialog(this, v0_29, v14_57).e0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$1(this))).P();
                return;
            }
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…EmployeesCreateActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.E = p2;
        return;
    }

    public final void setOnItemChildReplyClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.F = p2;
        return;
    }
}
