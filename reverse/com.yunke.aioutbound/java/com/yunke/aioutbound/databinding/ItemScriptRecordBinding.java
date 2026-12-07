package com.yunke.aioutbound.databinding;
public final class ItemScriptRecordBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibPlay;
    public final android.widget.SeekBar progressBarCustom;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvConvertText;
    public final android.widget.TextView tvDelete;
    public final android.widget.TextView tvEndTime;
    public final android.widget.TextView tvRecordingAgain;
    public final android.widget.TextView tvStartTime;
    public final android.widget.TextView tvTextContent;

    private ItemScriptRecordBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.SeekBar p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.ibPlay = p2;
        this.progressBarCustom = p3;
        this.tvConvertText = p4;
        this.tvDelete = p5;
        this.tvEndTime = p6;
        this.tvRecordingAgain = p7;
        this.tvStartTime = p8;
        this.tvTextContent = p9;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemScriptRecordBinding bind(android.view.View p12)
    {
        int v0_0 = jo3.ibPlay;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = jo3.progressBarCustom;
            android.widget.SeekBar v5_0 = ((android.widget.SeekBar) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = jo3.tvConvertText;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                if (v6_1 != null) {
                    v0_0 = jo3.tvDelete;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvEndTime;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvRecordingAgain;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvStartTime;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvTextContent;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                    if (v11_1 != null) {
                                        return new com.yunke.aioutbound.databinding.ItemScriptRecordBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemScriptRecordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemScriptRecordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemScriptRecordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemScriptRecordBinding v2_1 = p2.inflate(ap3.item_script_record, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemScriptRecordBinding.bind(v2_1);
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
