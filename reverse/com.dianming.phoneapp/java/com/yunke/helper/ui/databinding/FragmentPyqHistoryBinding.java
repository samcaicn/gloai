package com.yunke.helper.ui.databinding;
public final class FragmentPyqHistoryBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private FragmentPyqHistoryBinding(androidx.constraintlayout.widget.ConstraintLayout p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentPyqHistoryBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.helper.ui.databinding.FragmentPyqHistoryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p1));
        }
    }

    public static com.yunke.helper.ui.databinding.FragmentPyqHistoryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentPyqHistoryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentPyqHistoryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentPyqHistoryBinding v2_1 = p2.inflate(2131559206, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentPyqHistoryBinding.bind(v2_1);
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
