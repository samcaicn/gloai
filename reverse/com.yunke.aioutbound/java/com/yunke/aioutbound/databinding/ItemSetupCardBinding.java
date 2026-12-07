package com.yunke.aioutbound.databinding;
public final class ItemSetupCardBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.cardview.widget.CardView cardView;
    private final androidx.cardview.widget.CardView rootView;
    public final android.widget.TextView tvBadge;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvIcon;
    public final android.widget.TextView tvTitle;

    private ItemSetupCardBinding(androidx.cardview.widget.CardView p1, androidx.cardview.widget.CardView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.cardView = p2;
        this.tvBadge = p3;
        this.tvDesc = p4;
        this.tvIcon = p5;
        this.tvTitle = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemSetupCardBinding bind(android.view.View p7)
    {
        com.yunke.aioutbound.databinding.ItemSetupCardBinding v0_0 = jo3.tvBadge;
        android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p7));
        if (v3_1 != null) {
            v0_0 = jo3.tvDesc;
            android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p7));
            if (v4_1 != null) {
                v0_0 = jo3.tvIcon;
                android.widget.TextView v5_1 = ((android.widget.TextView) ww4.a(v0_0, p7));
                if (v5_1 != null) {
                    v0_0 = jo3.tvTitle;
                    android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p7));
                    if (v6_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemSetupCardBinding(((androidx.cardview.widget.CardView) p7), ((androidx.cardview.widget.CardView) p7), v3_1, v4_1, v5_1, v6_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p7.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemSetupCardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemSetupCardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemSetupCardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemSetupCardBinding v2_1 = p2.inflate(ap3.item_setup_card, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemSetupCardBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.cardview.widget.CardView getRoot()
    {
        return this.rootView;
    }
}
