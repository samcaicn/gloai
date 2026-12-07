package com.yunke.aioutbound.databinding;
public final class DialogCustomTaskBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etPhone;
    public final android.widget.EditText etPrompt;
    public final android.widget.EditText etTaskGoal;
    public final android.widget.LinearLayout layoutButtons;
    public final android.widget.LinearLayout layoutConclusion;
    public final android.widget.LinearLayout layoutLoading;
    public final android.widget.LinearLayout layoutPhoneInput;
    public final android.widget.LinearLayout layoutPromptPreview;
    public final android.widget.LinearLayout layoutResult;
    public final android.widget.LinearLayout layoutTaskInput;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvAdvanced;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConclusion;
    public final android.widget.TextView tvConclusionLabel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvLoadingText;
    public final android.widget.TextView tvResult;
    public final android.widget.TextView tvTitle;

    private DialogCustomTaskBinding(android.widget.LinearLayout p1, android.widget.EditText p2, android.widget.EditText p3, android.widget.EditText p4, android.widget.LinearLayout p5, android.widget.LinearLayout p6, android.widget.LinearLayout p7, android.widget.LinearLayout p8, android.widget.LinearLayout p9, android.widget.LinearLayout p10, android.widget.LinearLayout p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19)
    {
        this.rootView = p1;
        this.etPhone = p2;
        this.etPrompt = p3;
        this.etTaskGoal = p4;
        this.layoutButtons = p5;
        this.layoutConclusion = p6;
        this.layoutLoading = p7;
        this.layoutPhoneInput = p8;
        this.layoutPromptPreview = p9;
        this.layoutResult = p10;
        this.layoutTaskInput = p11;
        this.tvAdvanced = p12;
        this.tvCancel = p13;
        this.tvConclusion = p14;
        this.tvConclusionLabel = p15;
        this.tvConfirm = p16;
        this.tvLoadingText = p17;
        this.tvResult = p18;
        this.tvTitle = p19;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogCustomTaskBinding bind(android.view.View p23)
    {
        int v1_0 = jo3.etPhone;
        android.widget.EditText v5_1 = ((android.widget.EditText) ww4.a(v1_0, p23));
        if (v5_1 != null) {
            v1_0 = jo3.etPrompt;
            android.widget.EditText v6_1 = ((android.widget.EditText) ww4.a(v1_0, p23));
            if (v6_1 != null) {
                v1_0 = jo3.etTaskGoal;
                android.widget.EditText v7_1 = ((android.widget.EditText) ww4.a(v1_0, p23));
                if (v7_1 != null) {
                    v1_0 = jo3.layoutButtons;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p23));
                    if (v8_1 != null) {
                        v1_0 = jo3.layoutConclusion;
                        android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p23));
                        if (v9_1 != null) {
                            v1_0 = jo3.layoutLoading;
                            android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p23));
                            if (v10_1 != null) {
                                v1_0 = jo3.layoutPhoneInput;
                                android.widget.LinearLayout v11_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p23));
                                if (v11_1 != null) {
                                    v1_0 = jo3.layoutPromptPreview;
                                    android.widget.LinearLayout v12_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p23));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.layoutResult;
                                        android.widget.LinearLayout v13_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p23));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.layoutTaskInput;
                                            android.widget.LinearLayout v14_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p23));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tvAdvanced;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tvCancel;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.tvConclusion;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                        if (v17_1 != null) {
                                                            v1_0 = jo3.tvConclusionLabel;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                            if (v18_1 != null) {
                                                                v1_0 = jo3.tvConfirm;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                                if (v19_1 != null) {
                                                                    v1_0 = jo3.tvLoadingText;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = jo3.tvResult;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = jo3.tvTitle;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) ww4.a(v1_0, p23));
                                                                            if (v22_1 != null) {
                                                                                return new com.yunke.aioutbound.databinding.DialogCustomTaskBinding(((android.widget.LinearLayout) p23), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1);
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
        mv4.b("Missing required view with ID: ".concat(p23.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogCustomTaskBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogCustomTaskBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogCustomTaskBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogCustomTaskBinding v2_1 = p2.inflate(ap3.dialog_custom_task, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogCustomTaskBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
