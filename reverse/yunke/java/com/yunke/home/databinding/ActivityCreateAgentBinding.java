package com.yunke.home.databinding;
public final class ActivityCreateAgentBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.home.view.AgentConfigView agentView;
    public final androidx.constraintlayout.widget.ConstraintLayout clAddFile;
    public final androidx.constraintlayout.widget.ConstraintLayout clAiModel;
    public final androidx.constraintlayout.widget.ConstraintLayout clFull;
    public final androidx.constraintlayout.widget.ConstraintLayout clInfo;
    public final androidx.constraintlayout.widget.ConstraintLayout clLearning;
    public final androidx.constraintlayout.widget.ConstraintLayout clPhoto;
    public final androidx.constraintlayout.widget.ConstraintLayout clTemplate;
    public final androidx.constraintlayout.widget.ConstraintLayout clTopOther;
    public final android.widget.EditText etCareer;
    public final com.yunke.home.view.NonScrollableEditText etDescribe;
    public final android.widget.EditText etName;
    public final android.widget.EditText etPhone;
    public final android.widget.ImageView ivAi;
    public final android.widget.ImageView ivAiModelLock;
    public final android.widget.ImageView ivFull;
    public final android.widget.ImageView ivLearningLock;
    public final android.widget.ImageView ivNameLock;
    public final android.widget.ImageView ivPhoto;
    public final android.widget.ImageView ivPhotoEdit;
    public final android.widget.ImageView ivTemplateLock;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvLearning;
    public final com.lihang.ShadowLayout slAgent;
    public final com.lihang.ShadowLayout slAiModel;
    public final com.lihang.ShadowLayout slBtn;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAddFileHint;
    public final android.widget.TextView tvAiGenerate;
    public final android.widget.TextView tvAiModelSetting;
    public final android.widget.TextView tvAiModelTitle;
    public final android.widget.TextView tvAiName;
    public final android.widget.TextView tvCareerTitle;
    public final android.widget.TextView tvFull;
    public final android.widget.TextView tvLearningTips;
    public final android.widget.TextView tvLearningTitle;
    public final android.widget.TextView tvNameRight;
    public final android.widget.TextView tvNameTitle;
    public final android.widget.TextView tvPhoneTitle;
    public final android.widget.TextView tvTemplateTitle;
    public final android.view.View viewLine;
    public final android.view.View viewLine2;

    private ActivityCreateAgentBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.home.view.AgentConfigView p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, androidx.constraintlayout.widget.ConstraintLayout p7, androidx.constraintlayout.widget.ConstraintLayout p8, androidx.constraintlayout.widget.ConstraintLayout p9, androidx.constraintlayout.widget.ConstraintLayout p10, android.widget.EditText p11, com.yunke.home.view.NonScrollableEditText p12, android.widget.EditText p13, android.widget.EditText p14, android.widget.ImageView p15, android.widget.ImageView p16, android.widget.ImageView p17, android.widget.ImageView p18, android.widget.ImageView p19, android.widget.ImageView p20, android.widget.ImageView p21, android.widget.ImageView p22, androidx.recyclerview.widget.RecyclerView p23, com.lihang.ShadowLayout p24, com.lihang.ShadowLayout p25, com.lihang.ShadowLayout p26, com.hjq.bar.TitleBar p27, android.widget.TextView p28, android.widget.TextView p29, android.widget.TextView p30, android.widget.TextView p31, android.widget.TextView p32, android.widget.TextView p33, android.widget.TextView p34, android.widget.TextView p35, android.widget.TextView p36, android.widget.TextView p37, android.widget.TextView p38, android.widget.TextView p39, android.widget.TextView p40, android.view.View p41, android.view.View p42)
    {
        this.rootView = p1;
        this.agentView = p2;
        this.clAddFile = p3;
        this.clAiModel = p4;
        this.clFull = p5;
        this.clInfo = p6;
        this.clLearning = p7;
        this.clPhoto = p8;
        this.clTemplate = p9;
        this.clTopOther = p10;
        this.etCareer = p11;
        this.etDescribe = p12;
        this.etName = p13;
        this.etPhone = p14;
        this.ivAi = p15;
        this.ivAiModelLock = p16;
        this.ivFull = p17;
        this.ivLearningLock = p18;
        this.ivNameLock = p19;
        this.ivPhoto = p20;
        this.ivPhotoEdit = p21;
        this.ivTemplateLock = p22;
        this.rvLearning = p23;
        this.slAgent = p24;
        this.slAiModel = p25;
        this.slBtn = p26;
        this.titleBar = p27;
        this.tvAddFileHint = p28;
        this.tvAiGenerate = p29;
        this.tvAiModelSetting = p30;
        this.tvAiModelTitle = p31;
        this.tvAiName = p32;
        this.tvCareerTitle = p33;
        this.tvFull = p34;
        this.tvLearningTips = p35;
        this.tvLearningTitle = p36;
        this.tvNameRight = p37;
        this.tvNameTitle = p38;
        this.tvPhoneTitle = p39;
        this.tvTemplateTitle = p40;
        this.viewLine = p41;
        this.viewLine2 = p42;
        return;
    }

    public static com.yunke.home.databinding.ActivityCreateAgentBinding bind(android.view.View p46)
    {
        int v1_0 = com.yunke.home.R$id.agentView;
        com.yunke.home.view.AgentConfigView v5_1 = ((com.yunke.home.view.AgentConfigView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cl_add_file;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.cl_ai_model;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.cl_full;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.cl_info;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.cl_learning;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.cl_photo;
                                androidx.constraintlayout.widget.ConstraintLayout v11_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.cl_template;
                                    androidx.constraintlayout.widget.ConstraintLayout v12_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.cl_top_other;
                                        androidx.constraintlayout.widget.ConstraintLayout v13_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.et_career;
                                            android.widget.EditText v14_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.et_describe;
                                                com.yunke.home.view.NonScrollableEditText v15_1 = ((com.yunke.home.view.NonScrollableEditText) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.et_name;
                                                    android.widget.EditText v16_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.et_phone;
                                                        android.widget.EditText v17_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.iv_ai;
                                                            android.widget.ImageView v18_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.iv_ai_model_lock;
                                                                android.widget.ImageView v19_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.iv_full;
                                                                    android.widget.ImageView v20_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.iv_learning_lock;
                                                                        android.widget.ImageView v21_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.iv_name_lock;
                                                                            android.widget.ImageView v22_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.iv_photo;
                                                                                android.widget.ImageView v23_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.iv_photo_edit;
                                                                                    android.widget.ImageView v24_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.iv_template_lock;
                                                                                        android.widget.ImageView v25_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.rv_learning;
                                                                                            androidx.recyclerview.widget.RecyclerView v26_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.home.R$id.sl_agent;
                                                                                                com.lihang.ShadowLayout v27_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.home.R$id.sl_ai_model;
                                                                                                    com.lihang.ShadowLayout v28_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.home.R$id.sl_btn;
                                                                                                        com.lihang.ShadowLayout v29_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.home.R$id.title_bar;
                                                                                                            com.hjq.bar.TitleBar v30_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = com.yunke.home.R$id.tv_add_file_hint;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = com.yunke.home.R$id.tv_ai_generate;
                                                                                                                    android.widget.TextView v32_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = com.yunke.home.R$id.tv_ai_model_setting;
                                                                                                                        android.widget.TextView v33_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                                        if (v33_1 != null) {
                                                                                                                            v1_0 = com.yunke.home.R$id.tv_ai_model_title;
                                                                                                                            android.widget.TextView v34_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                                            if (v34_1 != null) {
                                                                                                                                v1_0 = com.yunke.home.R$id.tv_ai_name;
                                                                                                                                android.widget.TextView v35_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                                                if (v35_1 != null) {
                                                                                                                                    v1_0 = com.yunke.home.R$id.tv_career_title;
                                                                                                                                    android.widget.TextView v36_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                                                    if (v36_1 != null) {
                                                                                                                                        v1_0 = com.yunke.home.R$id.tv_full;
                                                                                                                                        android.widget.TextView v37_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                                                        if (v37_1 != null) {
                                                                                                                                            v1_0 = com.yunke.home.R$id.tv_learning_tips;
                                                                                                                                            android.widget.TextView v38_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                                                            if (v38_1 != null) {
                                                                                                                                                v1_0 = com.yunke.home.R$id.tv_learning_title;
                                                                                                                                                android.widget.TextView v39_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                                                                if (v39_1 != null) {
                                                                                                                                                    v1_0 = com.yunke.home.R$id.tv_name_right;
                                                                                                                                                    android.widget.TextView v40_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                                                                    if (v40_1 != null) {
                                                                                                                                                        v1_0 = com.yunke.home.R$id.tv_name_title;
                                                                                                                                                        android.widget.TextView v41_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                                                                        if (v41_1 != null) {
                                                                                                                                                            v1_0 = com.yunke.home.R$id.tv_phone_title;
                                                                                                                                                            android.widget.TextView v42_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                                                                            if (v42_1 != null) {
                                                                                                                                                                v1_0 = com.yunke.home.R$id.tv_template_title;
                                                                                                                                                                android.widget.TextView v43_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0));
                                                                                                                                                                if (v43_1 != null) {
                                                                                                                                                                    v1_0 = com.yunke.home.R$id.view_line;
                                                                                                                                                                    android.view.View v44 = androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0);
                                                                                                                                                                    if (v44 != null) {
                                                                                                                                                                        v1_0 = com.yunke.home.R$id.view_line2;
                                                                                                                                                                        android.view.View v45 = androidx.viewbinding.ViewBindings.findChildViewById(p46, v1_0);
                                                                                                                                                                        if (v45 != null) {
                                                                                                                                                                            return new com.yunke.home.databinding.ActivityCreateAgentBinding(((androidx.constraintlayout.widget.ConstraintLayout) p46), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1, v36_1, v37_1, v38_1, v39_1, v40_1, v41_1, v42_1, v43_1, v44, v45);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p46.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ActivityCreateAgentBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityCreateAgentBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityCreateAgentBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityCreateAgentBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_create_agent, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityCreateAgentBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
