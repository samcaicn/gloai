package com.yunke.home.databinding;
public final class ViewAgentConfigBinding implements androidx.viewbinding.ViewBinding {
    public final com.kyleduo.switchbutton.SwitchButton btnSwitch;
    public final androidx.constraintlayout.widget.ConstraintLayout constraint1;
    public final androidx.appcompat.widget.AppCompatTextView etEventCount;
    public final androidx.appcompat.widget.AppCompatTextView etTimerCount;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutLanguage;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutReply;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutTimer;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutWarmUp;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvCoolingTimeLabel;
    public final androidx.appcompat.widget.AppCompatTextView tvCoolingTimeValue;
    public final androidx.appcompat.widget.AppCompatTextView tvEdit;
    public final androidx.appcompat.widget.AppCompatTextView tvEnterEdit;
    public final androidx.appcompat.widget.AppCompatTextView tvEventCountLabel;
    public final androidx.appcompat.widget.AppCompatTextView tvLanguageEdit;
    public final androidx.appcompat.widget.AppCompatTextView tvLanguageTitle;
    public final androidx.appcompat.widget.AppCompatTextView tvLanguageValue;
    public final androidx.appcompat.widget.AppCompatTextView tvTimerEdit;
    public final androidx.appcompat.widget.AppCompatTextView tvTimerLabel;
    public final android.widget.TextView tvTitle;

    private ViewAgentConfigBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.kyleduo.switchbutton.SwitchButton p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.appcompat.widget.AppCompatTextView p4, androidx.appcompat.widget.AppCompatTextView p5, androidx.appcompat.widget.LinearLayoutCompat p6, androidx.appcompat.widget.LinearLayoutCompat p7, androidx.appcompat.widget.LinearLayoutCompat p8, androidx.appcompat.widget.LinearLayoutCompat p9, androidx.appcompat.widget.AppCompatTextView p10, androidx.appcompat.widget.AppCompatTextView p11, androidx.appcompat.widget.AppCompatTextView p12, androidx.appcompat.widget.AppCompatTextView p13, androidx.appcompat.widget.AppCompatTextView p14, androidx.appcompat.widget.AppCompatTextView p15, androidx.appcompat.widget.AppCompatTextView p16, androidx.appcompat.widget.AppCompatTextView p17, androidx.appcompat.widget.AppCompatTextView p18, androidx.appcompat.widget.AppCompatTextView p19, android.widget.TextView p20)
    {
        this.rootView = p1;
        this.btnSwitch = p2;
        this.constraint1 = p3;
        this.etEventCount = p4;
        this.etTimerCount = p5;
        this.layoutLanguage = p6;
        this.layoutReply = p7;
        this.layoutTimer = p8;
        this.layoutWarmUp = p9;
        this.tvCoolingTimeLabel = p10;
        this.tvCoolingTimeValue = p11;
        this.tvEdit = p12;
        this.tvEnterEdit = p13;
        this.tvEventCountLabel = p14;
        this.tvLanguageEdit = p15;
        this.tvLanguageTitle = p16;
        this.tvLanguageValue = p17;
        this.tvTimerEdit = p18;
        this.tvTimerLabel = p19;
        this.tvTitle = p20;
        return;
    }

    public static com.yunke.home.databinding.ViewAgentConfigBinding bind(android.view.View p24)
    {
        int v1_0 = com.yunke.home.R$id.btn_switch;
        com.kyleduo.switchbutton.SwitchButton v5_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.et_event_count;
            androidx.appcompat.widget.AppCompatTextView v7_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
            if (v7_1 != null) {
                v1_0 = com.yunke.home.R$id.et_timer_count;
                androidx.appcompat.widget.AppCompatTextView v8_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                if (v8_1 != null) {
                    v1_0 = com.yunke.home.R$id.layoutLanguage;
                    androidx.appcompat.widget.LinearLayoutCompat v9_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                    if (v9_1 != null) {
                        v1_0 = com.yunke.home.R$id.layoutReply;
                        androidx.appcompat.widget.LinearLayoutCompat v10_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                        if (v10_1 != null) {
                            v1_0 = com.yunke.home.R$id.layoutTimer;
                            androidx.appcompat.widget.LinearLayoutCompat v11_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                            if (v11_1 != null) {
                                v1_0 = com.yunke.home.R$id.layoutWarmUp;
                                androidx.appcompat.widget.LinearLayoutCompat v12_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                if (v12_1 != null) {
                                    v1_0 = com.yunke.home.R$id.tv_cooling_time_label;
                                    androidx.appcompat.widget.AppCompatTextView v13_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                    if (v13_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tv_cooling_time_value;
                                        androidx.appcompat.widget.AppCompatTextView v14_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                        if (v14_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tv_edit;
                                            androidx.appcompat.widget.AppCompatTextView v15_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_enter_edit;
                                                androidx.appcompat.widget.AppCompatTextView v16_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                if (v16_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_event_count_label;
                                                    androidx.appcompat.widget.AppCompatTextView v17_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                    if (v17_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_language_edit;
                                                        androidx.appcompat.widget.AppCompatTextView v18_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                        if (v18_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_language_title;
                                                            androidx.appcompat.widget.AppCompatTextView v19_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                            if (v19_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_language_value;
                                                                androidx.appcompat.widget.AppCompatTextView v20_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                if (v20_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tv_timer_edit;
                                                                    androidx.appcompat.widget.AppCompatTextView v21_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                    if (v21_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tv_timer_label;
                                                                        androidx.appcompat.widget.AppCompatTextView v22_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                        if (v22_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tv_title;
                                                                            android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                            if (v23_1 != null) {
                                                                                return new com.yunke.home.databinding.ViewAgentConfigBinding(((androidx.constraintlayout.widget.ConstraintLayout) p24), v5_1, ((androidx.constraintlayout.widget.ConstraintLayout) p24), v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p24.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ViewAgentConfigBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ViewAgentConfigBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ViewAgentConfigBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ViewAgentConfigBinding v2_1 = p2.inflate(com.yunke.home.R$layout.view_agent_config, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ViewAgentConfigBinding.bind(v2_1);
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
