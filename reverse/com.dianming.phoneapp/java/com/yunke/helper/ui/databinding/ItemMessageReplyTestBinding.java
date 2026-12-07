package com.yunke.helper.ui.databinding;
public final class ItemMessageReplyTestBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton btnDelete;
    private final androidx.cardview.widget.CardView rootView;
    public final android.widget.TextView tvMsgContent;
    public final android.widget.TextView tvMsgDelay;
    public final android.widget.TextView tvMsgType;

    private ItemMessageReplyTestBinding(androidx.cardview.widget.CardView p1, android.widget.ImageButton p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.btnDelete = p2;
        this.tvMsgContent = p3;
        this.tvMsgDelay = p4;
        this.tvMsgType = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemMessageReplyTestBinding bind(android.view.View p8)
    {
        int v0_0 = 2131361983;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131361983));
        if (v4_1 != null) {
            v0_0 = 2131365578;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365578));
            if (v5_0 != null) {
                v0_0 = 2131365580;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365580));
                if (v6_1 != null) {
                    v0_0 = 2131365584;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365584));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemMessageReplyTestBinding(((androidx.cardview.widget.CardView) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemMessageReplyTestBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemMessageReplyTestBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemMessageReplyTestBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemMessageReplyTestBinding v2_1 = p2.inflate(2131559679, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemMessageReplyTestBinding.bind(v2_1);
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
