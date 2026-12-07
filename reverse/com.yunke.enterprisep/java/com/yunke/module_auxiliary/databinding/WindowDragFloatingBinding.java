package com.yunke.module_auxiliary.databinding;
public final class WindowDragFloatingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatButton btnLeadDetail;
    public final androidx.constraintlayout.widget.ConstraintLayout clContent;
    public final android.widget.FrameLayout flDragHandle;
    public final android.widget.HorizontalScrollView hsvDragTags;
    public final android.widget.LinearLayout llExpandHint;
    public final android.widget.LinearLayout llTags;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.LinearLayout rowDragActions;
    public final android.widget.LinearLayout rowDragCustomer;
    public final androidx.recyclerview.widget.RecyclerView rvDragFloatingChat;
    public final com.kyleduo.switchbutton.SwitchButton switchCallAssistant;
    public final android.widget.TextView tvCallStatusLabel;
    public final android.widget.TextView tvCallTime;
    public final android.widget.TextView tvCustomerName;
    public final android.widget.ImageView tvExpandChevron;
    public final android.widget.TextView tvTag0;
    public final android.widget.TextView tvTag1;
    public final android.widget.TextView tvTag2;
    public final android.widget.TextView tvTag3;
    public final android.widget.TextView tvTag4;
    public final android.view.View viewTagDetailDivider;

    private WindowDragFloatingBinding(androidx.constraintlayout.widget.ConstraintLayout p3, androidx.appcompat.widget.AppCompatButton p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.FrameLayout p6, android.widget.HorizontalScrollView p7, android.widget.LinearLayout p8, android.widget.LinearLayout p9, android.widget.LinearLayout p10, android.widget.LinearLayout p11, androidx.recyclerview.widget.RecyclerView p12, com.kyleduo.switchbutton.SwitchButton p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.ImageView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.view.View p23)
    {
        this.rootView = p3;
        this.btnLeadDetail = p4;
        this.clContent = p5;
        this.flDragHandle = p6;
        this.hsvDragTags = p7;
        this.llExpandHint = p8;
        this.llTags = p9;
        this.rowDragActions = p10;
        this.rowDragCustomer = p11;
        this.rvDragFloatingChat = p12;
        this.switchCallAssistant = p13;
        this.tvCallStatusLabel = p14;
        this.tvCallTime = p15;
        this.tvCustomerName = p16;
        this.tvExpandChevron = p17;
        this.tvTag0 = p18;
        this.tvTag1 = p19;
        this.tvTag2 = p20;
        this.tvTag3 = p21;
        this.tvTag4 = p22;
        this.viewTagDetailDivider = p23;
        return;
    }

    public static com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding bind(android.view.View p25)
    {
        com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding v1_0 = com.yunke.module_auxiliary.R$id.btnLeadDetail;
        androidx.appcompat.widget.AppCompatButton v5_1 = ((androidx.appcompat.widget.AppCompatButton) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.module_auxiliary.R$id.clContent;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.module_auxiliary.R$id.flDragHandle;
                android.widget.FrameLayout v7_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.module_auxiliary.R$id.hsvDragTags;
                    android.widget.HorizontalScrollView v8_1 = ((android.widget.HorizontalScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.module_auxiliary.R$id.llExpandHint;
                        android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.module_auxiliary.R$id.llTags;
                            android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.module_auxiliary.R$id.rowDragActions;
                                android.widget.LinearLayout v11_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.module_auxiliary.R$id.rowDragCustomer;
                                    android.widget.LinearLayout v12_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.module_auxiliary.R$id.rvDragFloatingChat;
                                        androidx.recyclerview.widget.RecyclerView v13_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.module_auxiliary.R$id.switchCallAssistant;
                                            com.kyleduo.switchbutton.SwitchButton v14_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.module_auxiliary.R$id.tvCallStatusLabel;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.module_auxiliary.R$id.tvCallTime;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.module_auxiliary.R$id.tvCustomerName;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.module_auxiliary.R$id.tvExpandChevron;
                                                            android.widget.ImageView v18_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.module_auxiliary.R$id.tvTag0;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.module_auxiliary.R$id.tvTag1;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.module_auxiliary.R$id.tvTag2;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.module_auxiliary.R$id.tvTag3;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.module_auxiliary.R$id.tvTag4;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.module_auxiliary.R$id.viewTagDetailDivider;
                                                                                    android.view.View v24 = androidx.viewbinding.ViewBindings.findChildViewById(p25, v1_0);
                                                                                    if (v24 != null) {
                                                                                        com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding v1_3 = new com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding;
                                                                                        v1_3(((androidx.constraintlayout.widget.ConstraintLayout) p25), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24);
                                                                                        return v1_3;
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
        throw new NullPointerException("Missing required view with ID: ".concat(p25.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding v2_1 = p2.inflate(com.yunke.module_auxiliary.R$layout.window_drag_floating, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_auxiliary.databinding.WindowDragFloatingBinding.bind(v2_1);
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
