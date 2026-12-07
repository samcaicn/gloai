package com.yunke.aioutbound.databinding;
public final class ActivitiyCreatePhoneBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etInput;
    public final com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding filterEntry;
    public final androidx.recyclerview.widget.RecyclerView phoneRecycler;
    private final android.widget.FrameLayout rootView;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvInput;

    private ActivitiyCreatePhoneBinding(android.widget.FrameLayout p1, android.widget.EditText p2, com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.etInput = p2;
        this.filterEntry = p3;
        this.phoneRecycler = p4;
        this.tvCount = p5;
        this.tvInput = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.etInput;
        android.widget.EditText v4_1 = ((android.widget.EditText) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.filterEntry;
            android.view.View v1_4 = ww4.a(v0_0, p9);
            if (v1_4 != null) {
                com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding v5 = com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding.bind(v1_4);
                v0_0 = jo3.phoneRecycler;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvCount;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvInput;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding(((android.widget.FrameLayout) p9), v4_1, v5, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding v2_1 = p2.inflate(ap3.activitiy_create_phone, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
