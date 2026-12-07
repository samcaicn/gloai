package com.yunke.aioutbound.databinding;
public final class ItemSetupNameCardBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.cardview.widget.CardView cardView;
    private final androidx.cardview.widget.CardView rootView;
    public final android.widget.TextView tvName;

    private ItemSetupNameCardBinding(androidx.cardview.widget.CardView p1, androidx.cardview.widget.CardView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.cardView = p2;
        this.tvName = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemSetupNameCardBinding bind(android.view.View p3)
    {
        int v1 = jo3.tvName;
        android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v1, p3));
        if (v2_1 == null) {
            mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v1)));
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.ItemSetupNameCardBinding(((androidx.cardview.widget.CardView) p3), ((androidx.cardview.widget.CardView) p3), v2_1);
        }
    }

    public static com.yunke.aioutbound.databinding.ItemSetupNameCardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemSetupNameCardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemSetupNameCardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemSetupNameCardBinding v2_1 = p2.inflate(ap3.item_setup_name_card, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemSetupNameCardBinding.bind(v2_1);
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
