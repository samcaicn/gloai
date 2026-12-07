package com.yunke.home.databinding;
public final class DialogAttachPopupTitileRightBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivArrow;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final android.widget.TextView tvTips;

    private DialogAttachPopupTitileRightBinding(androidx.appcompat.widget.LinearLayoutCompat p1, androidx.appcompat.widget.AppCompatImageView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.ivArrow = p2;
        this.tvTips = p3;
        return;
    }

    public static com.yunke.home.databinding.DialogAttachPopupTitileRightBinding bind(android.view.View p3)
    {
        com.yunke.home.databinding.DialogAttachPopupTitileRightBinding v0_0 = com.yunke.home.R$id.ivArrow;
        String v1_2 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tvTips;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.home.databinding.DialogAttachPopupTitileRightBinding(((androidx.appcompat.widget.LinearLayoutCompat) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogAttachPopupTitileRightBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogAttachPopupTitileRightBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogAttachPopupTitileRightBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogAttachPopupTitileRightBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_attach_popup_titile_right, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogAttachPopupTitileRightBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.appcompat.widget.LinearLayoutCompat getRoot()
    {
        return this.rootView;
    }
}
