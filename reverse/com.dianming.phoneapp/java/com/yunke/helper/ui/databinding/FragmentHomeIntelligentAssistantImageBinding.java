package com.yunke.helper.ui.databinding;
public final class FragmentHomeIntelligentAssistantImageBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout clChooseAllTypeBase;
    public final androidx.constraintlayout.widget.ConstraintLayout clZdyBaseView;
    public final android.widget.FrameLayout flTimeSelector;
    public final android.widget.LinearLayout llTimeFilter;
    public final androidx.recyclerview.widget.RecyclerView recyclerViewData;
    private final androidx.core.widget.NestedScrollView rootView;
    public final com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView timeTypeSelector;
    public final android.widget.TextView tvCenterLine;
    public final android.widget.TextView tvChooseTimeAllTitle;
    public final android.widget.TextView tvLogChooseLeftTime;
    public final android.widget.TextView tvLogChooseRightTime;
    public final android.widget.TextView tvTopChooseOne;
    public final android.widget.TextView tvTopChooseTwo;

    private FragmentHomeIntelligentAssistantImageBinding(androidx.core.widget.NestedScrollView p1, android.widget.LinearLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.FrameLayout p4, android.widget.LinearLayout p5, androidx.recyclerview.widget.RecyclerView p6, com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.clChooseAllTypeBase = p2;
        this.clZdyBaseView = p3;
        this.flTimeSelector = p4;
        this.llTimeFilter = p5;
        this.recyclerViewData = p6;
        this.timeTypeSelector = p7;
        this.tvCenterLine = p8;
        this.tvChooseTimeAllTitle = p9;
        this.tvLogChooseLeftTime = p10;
        this.tvLogChooseRightTime = p11;
        this.tvTopChooseOne = p12;
        this.tvTopChooseTwo = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantImageBinding bind(android.view.View p17)
    {
        int v1_0 = 2131362287;
        android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362287));
        if (v5_1 != null) {
            v1_0 = 2131362795;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362795));
            if (v6_1 != null) {
                v1_0 = 2131363205;
                android.widget.FrameLayout v7_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131363205));
                if (v7_1 != null) {
                    v1_0 = 2131364017;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364017));
                    if (v8_1 != null) {
                        v1_0 = 2131364324;
                        androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364324));
                        if (v9_1 != null) {
                            v1_0 = 2131364878;
                            com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView v10_1 = ((com.yunke.helper.ui.logsummary.view.TimeTypeSelectorView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364878));
                            if (v10_1 != null) {
                                v1_0 = 2131365120;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365120));
                                if (v11_1 != null) {
                                    v1_0 = 2131365135;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365135));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365492;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365492));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365493;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365493));
                                            if (v14_1 != null) {
                                                v1_0 = 2131366077;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366077));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366078;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366078));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantImageBinding(((androidx.core.widget.NestedScrollView) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantImageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantImageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantImageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantImageBinding v2_1 = p2.inflate(2131559192, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantImageBinding.bind(v2_1);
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
