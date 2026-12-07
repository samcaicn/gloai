package com.yunke.helper.ui.databinding;
public final class FragmentAddressBookBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.LinearLayout ll;
    public final android.widget.LinearLayout llAdd;
    public final android.widget.LinearLayout llDelete;
    public final android.widget.LinearLayout noFriend;
    public final android.widget.RadioGroup radio;
    public final android.widget.RadioButton radioButton;
    public final android.widget.RelativeLayout rlEmptyContainer;
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.view.PTRefresh srl;

    private FragmentAddressBookBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.LinearLayout p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5, android.widget.LinearLayout p6, android.widget.RadioGroup p7, android.widget.RadioButton p8, android.widget.RelativeLayout p9, androidx.recyclerview.widget.RecyclerView p10, com.yunke.view.PTRefresh p11)
    {
        this.rootView = p1;
        this.btn = p2;
        this.ll = p3;
        this.llAdd = p4;
        this.llDelete = p5;
        this.noFriend = p6;
        this.radio = p7;
        this.radioButton = p8;
        this.rlEmptyContainer = p9;
        this.rv = p10;
        this.srl = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookBinding bind(android.view.View p14)
    {
        int v0_0 = 2131361952;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131363925;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363925));
            if (v5_0 != null) {
                v0_0 = 2131363927;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363927));
                if (v6_1 != null) {
                    v0_0 = 2131363958;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131363958));
                    if (v7_1 != null) {
                        v0_0 = 2131364179;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364179));
                        if (v8_1 != null) {
                            v0_0 = 2131364268;
                            android.widget.RadioGroup v9_1 = ((android.widget.RadioGroup) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364268));
                            if (v9_1 != null) {
                                v0_0 = 2131364291;
                                android.widget.RadioButton v10_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364291));
                                if (v10_1 != null) {
                                    v0_0 = 2131364359;
                                    android.widget.RelativeLayout v11_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364359));
                                    if (v11_1 != null) {
                                        v0_0 = 2131364389;
                                        androidx.recyclerview.widget.RecyclerView v12_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364389));
                                        if (v12_1 != null) {
                                            v0_0 = 2131364694;
                                            com.yunke.view.PTRefresh v13_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364694));
                                            if (v13_1 != null) {
                                                return new com.yunke.helper.ui.databinding.FragmentAddressBookBinding(((android.widget.LinearLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentAddressBookBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentAddressBookBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentAddressBookBinding v2_1 = p2.inflate(2131559165, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentAddressBookBinding.bind(v2_1);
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
