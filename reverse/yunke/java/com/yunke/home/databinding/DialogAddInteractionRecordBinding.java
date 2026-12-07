package com.yunke.home.databinding;
public final class DialogAddInteractionRecordBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivClosed;
    public final com.yunke.home.view.RecordLayout llAddInteractionRecord;
    public final androidx.appcompat.widget.LinearLayoutCompat llAddInteractionSelect;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private DialogAddInteractionRecordBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.yunke.home.view.RecordLayout p3, androidx.appcompat.widget.LinearLayoutCompat p4)
    {
        this.rootView = p1;
        this.ivClosed = p2;
        this.llAddInteractionRecord = p3;
        this.llAddInteractionSelect = p4;
        return;
    }

    public static com.yunke.home.databinding.DialogAddInteractionRecordBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.DialogAddInteractionRecordBinding v0_0 = com.yunke.home.R$id.iv_closed;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.ll_add_interaction_record;
            com.yunke.home.view.RecordLayout v2_1 = ((com.yunke.home.view.RecordLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.ll_add_interaction_select;
                androidx.appcompat.widget.LinearLayoutCompat v3_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.DialogAddInteractionRecordBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogAddInteractionRecordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogAddInteractionRecordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogAddInteractionRecordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogAddInteractionRecordBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_add_interaction_record, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogAddInteractionRecordBinding.bind(v2_1);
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
