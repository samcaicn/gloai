package com.yunke.aioutbound.databinding;
public final class PopupContactGroupAddBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etGroupName;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvTitle;

    private PopupContactGroupAddBinding(android.widget.LinearLayout p1, android.widget.EditText p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.etGroupName = p2;
        this.tvCancel = p3;
        this.tvConfirm = p4;
        this.tvTitle = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupContactGroupAddBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.et_group_name;
        android.widget.EditText v4_1 = ((android.widget.EditText) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.tv_cancel;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tv_confirm;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tv_title;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.PopupContactGroupAddBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.PopupContactGroupAddBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupContactGroupAddBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupContactGroupAddBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupContactGroupAddBinding v2_1 = p2.inflate(ap3.popup_contact_group_add, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupContactGroupAddBinding.bind(v2_1);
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
