package com.yunke.helper.ui.databinding;
public final class ViewTiktokAgeChooseItemBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.helper.DoubleSlideSeekBar seekBar;

    private ViewTiktokAgeChooseItemBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.helper.DoubleSlideSeekBar p2)
    {
        this.rootView = p1;
        this.seekBar = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewTiktokAgeChooseItemBinding bind(android.view.View p2)
    {
        String v1_2 = ((com.yunke.helper.DoubleSlideSeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131364523));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131364523)));
        } else {
            return new com.yunke.helper.ui.databinding.ViewTiktokAgeChooseItemBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.ViewTiktokAgeChooseItemBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewTiktokAgeChooseItemBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewTiktokAgeChooseItemBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewTiktokAgeChooseItemBinding v2_1 = p2.inflate(2131560481, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewTiktokAgeChooseItemBinding.bind(v2_1);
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
