package com.yunke.helper.ui.databinding;
public final class FragmentInputAddedBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;

    private FragmentInputAddedBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2)
    {
        this.rootView = p1;
        this.rv = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentInputAddedBinding bind(android.view.View p2)
    {
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131364389));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131364389)));
        } else {
            return new com.yunke.helper.ui.databinding.FragmentInputAddedBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.FragmentInputAddedBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentInputAddedBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentInputAddedBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentInputAddedBinding v2_1 = p2.inflate(2131559199, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentInputAddedBinding.bind(v2_1);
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
