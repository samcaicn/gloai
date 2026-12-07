package com.yunke.material.databinding;
public final class InidividualMoreDialogBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout delete;
    public final android.widget.LinearLayout moreChoose;
    private final android.widget.RelativeLayout rootView;

    private InidividualMoreDialogBinding(android.widget.RelativeLayout p1, android.widget.LinearLayout p2, android.widget.LinearLayout p3)
    {
        this.rootView = p1;
        this.delete = p2;
        this.moreChoose = p3;
        return;
    }

    public static com.yunke.material.databinding.InidividualMoreDialogBinding bind(android.view.View p3)
    {
        com.yunke.material.databinding.InidividualMoreDialogBinding v0_0 = com.yunke.material.R$id.delete;
        String v1_2 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.material.R$id.more_choose;
            android.widget.LinearLayout v2_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.material.databinding.InidividualMoreDialogBinding(((android.widget.RelativeLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.InidividualMoreDialogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.InidividualMoreDialogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.InidividualMoreDialogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.InidividualMoreDialogBinding v2_1 = p2.inflate(com.yunke.material.R$layout.inidividual_more_dialog, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.InidividualMoreDialogBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
