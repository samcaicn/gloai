package com.yunke.common.databinding;
public final class DialogCommonTextBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clOption;
    public final androidx.constraintlayout.widget.Group groupCommonCancel;
    public final androidx.constraintlayout.widget.Group groupCommonConfirm;
    public final android.view.View lineDialogCommonHorizontal;
    public final android.view.View lineDialogCommonVertical;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDialogCommonCancel;
    public final android.widget.TextView tvDialogCommonConfirm;
    public final android.widget.TextView tvDialogCommonContent;
    public final android.widget.TextView tvDialogCommonTitle;

    private DialogCommonTextBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.Group p3, androidx.constraintlayout.widget.Group p4, android.view.View p5, android.view.View p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.clOption = p2;
        this.groupCommonCancel = p3;
        this.groupCommonConfirm = p4;
        this.lineDialogCommonHorizontal = p5;
        this.lineDialogCommonVertical = p6;
        this.tvDialogCommonCancel = p7;
        this.tvDialogCommonConfirm = p8;
        this.tvDialogCommonContent = p9;
        this.tvDialogCommonTitle = p10;
        return;
    }

    public static com.yunke.common.databinding.DialogCommonTextBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.common.R$id.cl_option;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.common.R$id.group_common_cancel;
            androidx.constraintlayout.widget.Group v5_0 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.common.R$id.group_common_confirm;
                androidx.constraintlayout.widget.Group v6_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.common.R$id.line_dialog_common_horizontal;
                    android.view.View v7 = androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0);
                    if (v7 != null) {
                        v0_0 = com.yunke.common.R$id.line_dialog_common_vertical;
                        android.view.View v8 = androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0);
                        if (v8 != null) {
                            v0_0 = com.yunke.common.R$id.tv_dialog_common_cancel;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.common.R$id.tv_dialog_common_confirm;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.common.R$id.tv_dialog_common_content;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.common.R$id.tv_dialog_common_title;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                        if (v12_1 != null) {
                                            return new com.yunke.common.databinding.DialogCommonTextBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7, v8, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.common.databinding.DialogCommonTextBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.common.databinding.DialogCommonTextBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.common.databinding.DialogCommonTextBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.common.databinding.DialogCommonTextBinding v2_1 = p2.inflate(com.yunke.common.R$layout.dialog_common_text, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.common.databinding.DialogCommonTextBinding.bind(v2_1);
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
