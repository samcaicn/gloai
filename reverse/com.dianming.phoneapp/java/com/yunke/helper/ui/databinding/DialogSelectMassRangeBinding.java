package com.yunke.helper.ui.databinding;
public final class DialogSelectMassRangeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ListView list;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvTitle;

    private DialogSelectMassRangeBinding(android.widget.RelativeLayout p1, android.widget.ListView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.list = p2;
        this.tvTitle = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogSelectMassRangeBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.DialogSelectMassRangeBinding v0_0 = 2131363921;
        String v1_2 = ((android.widget.ListView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363921));
        if (v1_2 != null) {
            v0_0 = 2131366050;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131366050));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.DialogSelectMassRangeBinding(((android.widget.RelativeLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogSelectMassRangeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogSelectMassRangeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogSelectMassRangeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogSelectMassRangeBinding v2_1 = p2.inflate(2131559132, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogSelectMassRangeBinding.bind(v2_1);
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
