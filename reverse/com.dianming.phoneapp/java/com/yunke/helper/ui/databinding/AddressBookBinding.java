package com.yunke.helper.ui.databinding;
public final class AddressBookBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView date;
    public final android.widget.RelativeLayout itemRl;
    public final android.widget.TextView phone;
    public final android.widget.RadioButton radioButton;
    private final android.widget.RelativeLayout rootView;

    private AddressBookBinding(android.widget.RelativeLayout p1, android.widget.TextView p2, android.widget.RelativeLayout p3, android.widget.TextView p4, android.widget.RadioButton p5)
    {
        this.rootView = p1;
        this.date = p2;
        this.itemRl = p3;
        this.phone = p4;
        this.radioButton = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.AddressBookBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362879;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362879));
        if (v4_1 != null) {
            v0_0 = 2131363390;
            android.widget.RelativeLayout v5_0 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363390));
            if (v5_0 != null) {
                v0_0 = 2131364234;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364234));
                if (v6_1 != null) {
                    v0_0 = 2131364291;
                    android.widget.RadioButton v7_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364291));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.AddressBookBinding(((android.widget.RelativeLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.AddressBookBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.AddressBookBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.AddressBookBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.AddressBookBinding v2_1 = p2.inflate(2131558720, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.AddressBookBinding.bind(v2_1);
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
