package com.yunke.aioutbound.databinding;
public final class ActivityCustomerAssistBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etAddress;
    public final android.widget.EditText etLat;
    public final android.widget.EditText etLon;
    public final android.widget.EditText etSearch;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvEmpty;

    private ActivityCustomerAssistBinding(android.widget.LinearLayout p1, android.widget.EditText p2, android.widget.EditText p3, android.widget.EditText p4, android.widget.EditText p5, androidx.recyclerview.widget.RecyclerView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.etAddress = p2;
        this.etLat = p3;
        this.etLon = p4;
        this.etSearch = p5;
        this.recyclerView = p6;
        this.tvEmpty = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.etAddress;
        android.widget.EditText v4_1 = ((android.widget.EditText) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.etLat;
            android.widget.EditText v5_0 = ((android.widget.EditText) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.etLon;
                android.widget.EditText v6_1 = ((android.widget.EditText) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.etSearch;
                    android.widget.EditText v7_1 = ((android.widget.EditText) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.recyclerView;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvEmpty;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding(((android.widget.LinearLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding v2_1 = p2.inflate(ap3.activity_customer_assist, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityCustomerAssistBinding.bind(v2_1);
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
