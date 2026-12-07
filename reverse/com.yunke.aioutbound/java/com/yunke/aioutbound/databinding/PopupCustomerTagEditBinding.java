package com.yunke.aioutbound.databinding;
public final class PopupCustomerTagEditBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnCancel;
    public final android.widget.TextView btnSave;
    public final android.widget.EditText etTagName;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvTitle;

    private PopupCustomerTagEditBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.EditText p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.btnCancel = p2;
        this.btnSave = p3;
        this.etTagName = p4;
        this.tvCount = p5;
        this.tvTitle = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerTagEditBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.btn_cancel;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.btn_save;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.et_tag_name;
                android.widget.EditText v6_1 = ((android.widget.EditText) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tv_count;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tv_title;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.PopupCustomerTagEditBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerTagEditBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupCustomerTagEditBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerTagEditBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupCustomerTagEditBinding v2_1 = p2.inflate(ap3.popup_customer_tag_edit, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupCustomerTagEditBinding.bind(v2_1);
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
