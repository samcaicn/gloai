package com.yunke.home.databinding;
public final class ViewInteractiveStrategyBinding implements androidx.viewbinding.ViewBinding {
    public final com.kyleduo.switchbutton.SwitchButton btnSwitch;
    public final androidx.constraintlayout.widget.ConstraintLayout constraint1;
    public final androidx.appcompat.widget.AppCompatEditText etActionTimeValue;
    public final androidx.appcompat.widget.AppCompatEditText etEventCount;
    public final androidx.appcompat.widget.AppCompatEditText etEventCountMax;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutActionTime;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutCooling;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutEnter;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutMulti;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvActionTimeLabel;
    public final androidx.appcompat.widget.AppCompatTextView tvCoolingTimeLabel;
    public final androidx.appcompat.widget.AppCompatTextView tvCoolingTimeValue;
    public final androidx.appcompat.widget.AppCompatTextView tvCountLink;
    public final androidx.appcompat.widget.AppCompatTextView tvEdit;
    public final androidx.appcompat.widget.AppCompatTextView tvEditActionTime;
    public final androidx.appcompat.widget.AppCompatTextView tvEnterEdit;
    public final androidx.appcompat.widget.AppCompatTextView tvEventCountLabel;
    public final androidx.appcompat.widget.AppCompatTextView tvMultiEdit;
    public final androidx.appcompat.widget.AppCompatTextView tvMultiValue;
    public final android.widget.TextView tvTitle;

    private ViewInteractiveStrategyBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.kyleduo.switchbutton.SwitchButton p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.appcompat.widget.AppCompatEditText p4, androidx.appcompat.widget.AppCompatEditText p5, androidx.appcompat.widget.AppCompatEditText p6, androidx.appcompat.widget.LinearLayoutCompat p7, androidx.appcompat.widget.LinearLayoutCompat p8, androidx.appcompat.widget.LinearLayoutCompat p9, androidx.appcompat.widget.LinearLayoutCompat p10, androidx.appcompat.widget.AppCompatTextView p11, androidx.appcompat.widget.AppCompatTextView p12, androidx.appcompat.widget.AppCompatTextView p13, androidx.appcompat.widget.AppCompatTextView p14, androidx.appcompat.widget.AppCompatTextView p15, androidx.appcompat.widget.AppCompatTextView p16, androidx.appcompat.widget.AppCompatTextView p17, androidx.appcompat.widget.AppCompatTextView p18, androidx.appcompat.widget.AppCompatTextView p19, androidx.appcompat.widget.AppCompatTextView p20, android.widget.TextView p21)
    {
        this.rootView = p1;
        this.btnSwitch = p2;
        this.constraint1 = p3;
        this.etActionTimeValue = p4;
        this.etEventCount = p5;
        this.etEventCountMax = p6;
        this.layoutActionTime = p7;
        this.layoutCooling = p8;
        this.layoutEnter = p9;
        this.layoutMulti = p10;
        this.tvActionTimeLabel = p11;
        this.tvCoolingTimeLabel = p12;
        this.tvCoolingTimeValue = p13;
        this.tvCountLink = p14;
        this.tvEdit = p15;
        this.tvEditActionTime = p16;
        this.tvEnterEdit = p17;
        this.tvEventCountLabel = p18;
        this.tvMultiEdit = p19;
        this.tvMultiValue = p20;
        this.tvTitle = p21;
        return;
    }

    public static com.yunke.home.databinding.ViewInteractiveStrategyBinding bind(android.view.View p25)
    {
        int v1_0 = com.yunke.home.R$id.btn_switch;
        com.kyleduo.switchbutton.SwitchButton v5_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.et_action_time_value;
            androidx.appcompat.widget.AppCompatEditText v7_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
            if (v7_1 != null) {
                v1_0 = com.yunke.home.R$id.et_event_count;
                androidx.appcompat.widget.AppCompatEditText v8_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                if (v8_1 != null) {
                    v1_0 = com.yunke.home.R$id.et_event_count_max;
                    androidx.appcompat.widget.AppCompatEditText v9_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                    if (v9_1 != null) {
                        v1_0 = com.yunke.home.R$id.layoutActionTime;
                        androidx.appcompat.widget.LinearLayoutCompat v10_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                        if (v10_1 != null) {
                            v1_0 = com.yunke.home.R$id.layoutCooling;
                            androidx.appcompat.widget.LinearLayoutCompat v11_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                            if (v11_1 != null) {
                                v1_0 = com.yunke.home.R$id.layoutEnter;
                                androidx.appcompat.widget.LinearLayoutCompat v12_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                if (v12_1 != null) {
                                    v1_0 = com.yunke.home.R$id.layoutMulti;
                                    androidx.appcompat.widget.LinearLayoutCompat v13_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                    if (v13_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tv_action_time_label;
                                        androidx.appcompat.widget.AppCompatTextView v14_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                        if (v14_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tv_cooling_time_label;
                                            androidx.appcompat.widget.AppCompatTextView v15_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_cooling_time_value;
                                                androidx.appcompat.widget.AppCompatTextView v16_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                if (v16_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_count_link;
                                                    androidx.appcompat.widget.AppCompatTextView v17_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                    if (v17_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_edit;
                                                        androidx.appcompat.widget.AppCompatTextView v18_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                        if (v18_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_edit_action_time;
                                                            androidx.appcompat.widget.AppCompatTextView v19_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                            if (v19_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_enter_edit;
                                                                androidx.appcompat.widget.AppCompatTextView v20_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                                if (v20_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tv_event_count_label;
                                                                    androidx.appcompat.widget.AppCompatTextView v21_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                                    if (v21_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tv_multi_edit;
                                                                        androidx.appcompat.widget.AppCompatTextView v22_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                                        if (v22_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tv_multi_value;
                                                                            androidx.appcompat.widget.AppCompatTextView v23_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                                            if (v23_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tv_title;
                                                                                android.widget.TextView v24_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                                                if (v24_1 != null) {
                                                                                    return new com.yunke.home.databinding.ViewInteractiveStrategyBinding(((androidx.constraintlayout.widget.ConstraintLayout) p25), v5_1, ((androidx.constraintlayout.widget.ConstraintLayout) p25), v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p25.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ViewInteractiveStrategyBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ViewInteractiveStrategyBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ViewInteractiveStrategyBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ViewInteractiveStrategyBinding v2_1 = p2.inflate(com.yunke.home.R$layout.view_interactive_strategy, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ViewInteractiveStrategyBinding.bind(v2_1);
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
