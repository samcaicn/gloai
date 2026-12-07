package com.yunke.aioutbound.databinding;
public final class ViewRecordListBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btAdd;
    public final android.widget.FrameLayout flRecordLayout;
    public final androidx.constraintlayout.widget.ConstraintLayout layout;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvRecord;
    public final android.widget.TextView tvReply;
    public final android.widget.TextView tvTips;

    private ViewRecordListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.FrameLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.recyclerview.widget.RecyclerView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.btAdd = p2;
        this.flRecordLayout = p3;
        this.layout = p4;
        this.recyclerView = p5;
        this.tvRecord = p6;
        this.tvReply = p7;
        this.tvTips = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewRecordListBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.btAdd;
        android.widget.Button v4_1 = ((android.widget.Button) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.flRecordLayout;
            android.widget.FrameLayout v5_0 = ((android.widget.FrameLayout) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.recyclerView;
                androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p11));
                if (v7_1 != null) {
                    v0_0 = jo3.tvRecord;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                    if (v8_1 != null) {
                        v0_0 = jo3.tvReply;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v9_1 != null) {
                            v0_0 = jo3.tvTips;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v10_1 != null) {
                                return new com.yunke.aioutbound.databinding.ViewRecordListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p11), v7_1, v8_1, v9_1, v10_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewRecordListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ViewRecordListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ViewRecordListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ViewRecordListBinding v2_1 = p2.inflate(ap3.view_record_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ViewRecordListBinding.bind(v2_1);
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
