package com.yunke.aioutbound.databinding;
public final class ItemTimbreBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View cloneLine;
    public final android.widget.ImageButton ibPlay;
    public final android.widget.ImageView ivHead;
    public final android.widget.SeekBar progressBarCustom;
    public final androidx.constraintlayout.widget.ConstraintLayout recordLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvClone;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvDownload;
    public final android.widget.TextView tvEndTime;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvStartTime;
    public final android.widget.TextView tvTag;
    public final android.widget.TextView tvType;

    private ItemTimbreBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.view.View p2, android.widget.ImageButton p3, android.widget.ImageView p4, android.widget.SeekBar p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14)
    {
        this.rootView = p1;
        this.cloneLine = p2;
        this.ibPlay = p3;
        this.ivHead = p4;
        this.progressBarCustom = p5;
        this.recordLayout = p6;
        this.tvClone = p7;
        this.tvContent = p8;
        this.tvDownload = p9;
        this.tvEndTime = p10;
        this.tvName = p11;
        this.tvStartTime = p12;
        this.tvTag = p13;
        this.tvType = p14;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemTimbreBinding bind(android.view.View p17)
    {
        int v1_0 = jo3.cloneLine;
        android.view.View v4 = ww4.a(v1_0, p17);
        if (v4 != null) {
            v1_0 = jo3.ibPlay;
            android.widget.ImageButton v5_1 = ((android.widget.ImageButton) ww4.a(v1_0, p17));
            if (v5_1 != null) {
                v1_0 = jo3.ivHead;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v1_0, p17));
                if (v6_1 != null) {
                    v1_0 = jo3.progressBarCustom;
                    android.widget.SeekBar v7_1 = ((android.widget.SeekBar) ww4.a(v1_0, p17));
                    if (v7_1 != null) {
                        v1_0 = jo3.recordLayout;
                        androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p17));
                        if (v8_1 != null) {
                            v1_0 = jo3.tvClone;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                            if (v9_1 != null) {
                                v1_0 = jo3.tvContent;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                if (v10_1 != null) {
                                    v1_0 = jo3.tvDownload;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                    if (v11_1 != null) {
                                        v1_0 = jo3.tvEndTime;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                        if (v12_1 != null) {
                                            v1_0 = jo3.tvName;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                            if (v13_1 != null) {
                                                v1_0 = jo3.tvStartTime;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                                if (v14_1 != null) {
                                                    v1_0 = jo3.tvTag;
                                                    android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                                    if (v15_1 != null) {
                                                        v1_0 = jo3.tvType;
                                                        android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                                        if (v16_1 != null) {
                                                            return new com.yunke.aioutbound.databinding.ItemTimbreBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v4, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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
        }
        mv4.b("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemTimbreBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemTimbreBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemTimbreBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemTimbreBinding v2_1 = p2.inflate(ap3.item_timbre, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemTimbreBinding.bind(v2_1);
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
