package com.yunke.aioutbound.databinding;
public final class ViewAiScriptStepBaseBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout cardBasic;
    public final androidx.constraintlayout.widget.ConstraintLayout cardSource;
    public final android.widget.EditText etTemplateName;
    public final android.widget.ImageView ivAddVariable;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutCreateVariable;
    public final android.widget.LinearLayout layoutLeadSource;
    public final android.widget.LinearLayout layoutVariables;
    private final android.view.View rootView;
    public final android.widget.TextView tvAddVariable;
    public final android.widget.TextView tvScriptType;
    public final android.widget.TextView tvSourceDesc;
    public final android.widget.TextView tvSourceTitle;
    public final android.widget.TextView tvTemplateLabel;
    public final android.widget.TextView tvTemplateLabelFlag;
    public final android.widget.TextView tvTypeLabel;
    public final android.widget.TextView tvVariableTitle;

    private ViewAiScriptStepBaseBinding(android.view.View p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, android.widget.ImageView p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.LinearLayout p7, android.widget.LinearLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16)
    {
        this.rootView = p1;
        this.cardBasic = p2;
        this.cardSource = p3;
        this.etTemplateName = p4;
        this.ivAddVariable = p5;
        this.layoutCreateVariable = p6;
        this.layoutLeadSource = p7;
        this.layoutVariables = p8;
        this.tvAddVariable = p9;
        this.tvScriptType = p10;
        this.tvSourceDesc = p11;
        this.tvSourceTitle = p12;
        this.tvTemplateLabel = p13;
        this.tvTemplateLabelFlag = p14;
        this.tvTypeLabel = p15;
        this.tvVariableTitle = p16;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewAiScriptStepBaseBinding bind(android.view.View p17)
    {
        com.yunke.aioutbound.databinding.ViewAiScriptStepBaseBinding v0_0 = jo3.cardBasic;
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p17));
        if (v2_1 != null) {
            v0_0 = jo3.cardSource;
            androidx.constraintlayout.widget.ConstraintLayout v3_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p17));
            if (v3_1 != null) {
                v0_0 = jo3.etTemplateName;
                android.widget.EditText v4_1 = ((android.widget.EditText) ww4.a(v0_0, p17));
                if (v4_1 != null) {
                    v0_0 = jo3.ivAddVariable;
                    android.widget.ImageView v5_1 = ((android.widget.ImageView) ww4.a(v0_0, p17));
                    if (v5_1 != null) {
                        v0_0 = jo3.layoutCreateVariable;
                        androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p17));
                        if (v6_1 != null) {
                            v0_0 = jo3.layoutLeadSource;
                            android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p17));
                            if (v7_1 != null) {
                                v0_0 = jo3.layoutVariables;
                                android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p17));
                                if (v8_1 != null) {
                                    v0_0 = jo3.tvAddVariable;
                                    android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p17));
                                    if (v9_1 != null) {
                                        v0_0 = jo3.tvScriptType;
                                        android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p17));
                                        if (v10_1 != null) {
                                            v0_0 = jo3.tvSourceDesc;
                                            android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p17));
                                            if (v11_1 != null) {
                                                v0_0 = jo3.tvSourceTitle;
                                                android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p17));
                                                if (v12_1 != null) {
                                                    v0_0 = jo3.tvTemplateLabel;
                                                    android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p17));
                                                    if (v13_1 != null) {
                                                        v0_0 = jo3.tvTemplateLabelFlag;
                                                        android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v0_0, p17));
                                                        if (v14_1 != null) {
                                                            v0_0 = jo3.tvTypeLabel;
                                                            android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v0_0, p17));
                                                            if (v15_1 != null) {
                                                                v0_0 = jo3.tvVariableTitle;
                                                                android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v0_0, p17));
                                                                if (v16_1 != null) {
                                                                    return new com.yunke.aioutbound.databinding.ViewAiScriptStepBaseBinding(p17, v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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
        mv4.b("Missing required view with ID: ".concat(p17.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewAiScriptStepBaseBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            mv4.b("parent");
            return 0;
        } else {
            p1.inflate(ap3.view_ai_script_step_base, p2);
            return com.yunke.aioutbound.databinding.ViewAiScriptStepBaseBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
