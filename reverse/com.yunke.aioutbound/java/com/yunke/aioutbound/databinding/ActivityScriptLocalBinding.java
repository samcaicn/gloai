package com.yunke.aioutbound.databinding;
public final class ActivityScriptLocalBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View dividerDynamicOpening;
    public final android.widget.LinearLayout dynamicOpeningCard;
    public final android.widget.ImageView ivDynamicOpeningNext;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutSetDynamicOpening;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.core.widget.NestedScrollView rootView;
    public final android.widget.Switch switchDynamicOpening;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvDynamicOpeningStatus;
    public final android.widget.TextView tvEnableDynamicOpening;
    public final android.widget.TextView tvSetDynamicOpening;

    private ActivityScriptLocalBinding(androidx.core.widget.NestedScrollView p1, android.view.View p2, android.widget.LinearLayout p3, android.widget.ImageView p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.recyclerview.widget.RecyclerView p6, android.widget.Switch p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.dividerDynamicOpening = p2;
        this.dynamicOpeningCard = p3;
        this.ivDynamicOpeningNext = p4;
        this.layoutSetDynamicOpening = p5;
        this.recyclerView = p6;
        this.switchDynamicOpening = p7;
        this.tvDesc = p8;
        this.tvDynamicOpeningStatus = p9;
        this.tvEnableDynamicOpening = p10;
        this.tvSetDynamicOpening = p11;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityScriptLocalBinding bind(android.view.View p13)
    {
        int v0_0 = jo3.dividerDynamicOpening;
        android.view.View v3 = ww4.a(v0_0, p13);
        if (v3 != null) {
            v0_0 = jo3.dynamicOpeningCard;
            android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p13));
            if (v4_1 != null) {
                v0_0 = jo3.ivDynamicOpeningNext;
                android.widget.ImageView v5_1 = ((android.widget.ImageView) ww4.a(v0_0, p13));
                if (v5_1 != null) {
                    v0_0 = jo3.layoutSetDynamicOpening;
                    androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p13));
                    if (v6_1 != null) {
                        v0_0 = jo3.recyclerView;
                        androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p13));
                        if (v7_1 != null) {
                            v0_0 = jo3.switchDynamicOpening;
                            android.widget.Switch v8_1 = ((android.widget.Switch) ww4.a(v0_0, p13));
                            if (v8_1 != null) {
                                v0_0 = jo3.tvDesc;
                                android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                if (v9_1 != null) {
                                    v0_0 = jo3.tvDynamicOpeningStatus;
                                    android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                    if (v10_1 != null) {
                                        v0_0 = jo3.tvEnableDynamicOpening;
                                        android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                        if (v11_1 != null) {
                                            v0_0 = jo3.tvSetDynamicOpening;
                                            android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                            if (v12_1 != null) {
                                                return new com.yunke.aioutbound.databinding.ActivityScriptLocalBinding(((androidx.core.widget.NestedScrollView) p13), v3, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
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
        mv4.b("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityScriptLocalBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityScriptLocalBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityScriptLocalBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityScriptLocalBinding v2_1 = p2.inflate(ap3.activity_script_local, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityScriptLocalBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.core.widget.NestedScrollView getRoot()
    {
        return this.rootView;
    }
}
