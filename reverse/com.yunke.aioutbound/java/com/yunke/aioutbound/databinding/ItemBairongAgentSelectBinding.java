package com.yunke.aioutbound.databinding;
public final class ItemBairongAgentSelectBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.RadioButton rbSelect;
    public final android.widget.LinearLayout rootRow;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvName;

    private ItemBairongAgentSelectBinding(android.widget.LinearLayout p1, android.widget.RadioButton p2, android.widget.LinearLayout p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.rbSelect = p2;
        this.rootRow = p3;
        this.tvName = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemBairongAgentSelectBinding bind(android.view.View p4)
    {
        int v0_0 = jo3.rbSelect;
        android.widget.RadioButton v1_1 = ((android.widget.RadioButton) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            int v2 = jo3.tvName;
            android.widget.TextView v3_0 = ((android.widget.TextView) ww4.a(v2, p4));
            if (v3_0 == null) {
                v0_0 = v2;
            } else {
                return new com.yunke.aioutbound.databinding.ItemBairongAgentSelectBinding(((android.widget.LinearLayout) p4), v1_1, ((android.widget.LinearLayout) p4), v3_0);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemBairongAgentSelectBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemBairongAgentSelectBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemBairongAgentSelectBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemBairongAgentSelectBinding v2_1 = p2.inflate(ap3.item_bairong_agent_select, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemBairongAgentSelectBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
