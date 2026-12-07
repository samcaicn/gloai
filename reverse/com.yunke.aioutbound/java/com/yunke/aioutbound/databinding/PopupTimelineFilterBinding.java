package com.yunke.aioutbound.databinding;
public final class PopupTimelineFilterBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llCancel;
    public final android.widget.LinearLayout llConfirm;
    private final android.widget.RelativeLayout rootView;
    public final com.google.android.material.chip.ChipGroup rvList;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.LinearLayout tvDibu;
    public final android.widget.TextView tvShijianzhou;

    private PopupTimelineFilterBinding(android.widget.RelativeLayout p1, android.widget.LinearLayout p2, android.widget.LinearLayout p3, com.google.android.material.chip.ChipGroup p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.LinearLayout p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.llCancel = p2;
        this.llConfirm = p3;
        this.rvList = p4;
        this.tvCancel = p5;
        this.tvConfirm = p6;
        this.tvDibu = p7;
        this.tvShijianzhou = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupTimelineFilterBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.ll_cancel;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.ll_confirm;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.rv_list;
                com.google.android.material.chip.ChipGroup v6_1 = ((com.google.android.material.chip.ChipGroup) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.tv_cancel;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tv_confirm;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tv_dibu;
                            android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tv_shijianzhou;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.PopupTimelineFilterBinding(((android.widget.RelativeLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.PopupTimelineFilterBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupTimelineFilterBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupTimelineFilterBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupTimelineFilterBinding v2_1 = p2.inflate(ap3.popup_timeline_filter, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupTimelineFilterBinding.bind(v2_1);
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
