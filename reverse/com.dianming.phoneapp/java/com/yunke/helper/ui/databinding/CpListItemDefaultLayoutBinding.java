package com.yunke.helper.ui.databinding;
public final class CpListItemDefaultLayoutBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView cpListItemName;
    private final android.widget.TextView rootView;

    private CpListItemDefaultLayoutBinding(android.widget.TextView p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.cpListItemName = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.CpListItemDefaultLayoutBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.helper.ui.databinding.CpListItemDefaultLayoutBinding(((android.widget.TextView) p1), ((android.widget.TextView) p1));
        }
    }

    public static com.yunke.helper.ui.databinding.CpListItemDefaultLayoutBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.CpListItemDefaultLayoutBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.CpListItemDefaultLayoutBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.CpListItemDefaultLayoutBinding v2_1 = p2.inflate(2131559053, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.CpListItemDefaultLayoutBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.TextView getRoot()
    {
        return this.rootView;
    }
}
