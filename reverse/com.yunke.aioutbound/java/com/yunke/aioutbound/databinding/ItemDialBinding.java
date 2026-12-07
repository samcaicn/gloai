package com.yunke.aioutbound.databinding;
public final class ItemDialBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibButton;
    public final android.widget.ImageView ivLetter;
    public final android.widget.LinearLayout llSymbol;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvLetter;
    public final android.widget.TextView tvNumber;
    public final android.widget.TextView tvSymbol;
    public final android.widget.TextView tvSymbolLetter;

    private ItemDialBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.ImageView p3, android.widget.LinearLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.ibButton = p2;
        this.ivLetter = p3;
        this.llSymbol = p4;
        this.tvLetter = p5;
        this.tvNumber = p6;
        this.tvSymbol = p7;
        this.tvSymbolLetter = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemDialBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.ibButton;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.ivLetter;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.llSymbol;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.tvLetter;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvNumber;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvSymbol;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvSymbolLetter;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.ItemDialBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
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

    public static com.yunke.aioutbound.databinding.ItemDialBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemDialBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemDialBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemDialBinding v2_1 = p2.inflate(ap3.item_dial, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemDialBinding.bind(v2_1);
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
