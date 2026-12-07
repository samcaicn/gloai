package com.yunke.helper.ui.databinding;
public final class CardCustomeFieldTextCellphoneBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etValue;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvKey;

    private CardCustomeFieldTextCellphoneBinding(android.widget.LinearLayout p1, android.widget.EditText p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.etValue = p2;
        this.tvKey = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.CardCustomeFieldTextCellphoneBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.CardCustomeFieldTextCellphoneBinding v0_0 = 2131363119;
        String v1_2 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363119));
        if (v1_2 != null) {
            v0_0 = 2131365437;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365437));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.CardCustomeFieldTextCellphoneBinding(((android.widget.LinearLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.CardCustomeFieldTextCellphoneBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.CardCustomeFieldTextCellphoneBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.CardCustomeFieldTextCellphoneBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.CardCustomeFieldTextCellphoneBinding v2_1 = p2.inflate(2131558943, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.CardCustomeFieldTextCellphoneBinding.bind(v2_1);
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
