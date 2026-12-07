package com.yunke.login.databinding;
public final class ActivityOneKeyCheckBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ActivityOneKeyCheckBinding(androidx.constraintlayout.widget.ConstraintLayout p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.login.databinding.ActivityOneKeyCheckBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.login.databinding.ActivityOneKeyCheckBinding(((androidx.constraintlayout.widget.ConstraintLayout) p1));
        }
    }

    public static com.yunke.login.databinding.ActivityOneKeyCheckBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.ActivityOneKeyCheckBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.ActivityOneKeyCheckBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.ActivityOneKeyCheckBinding v2_1 = p2.inflate(com.yunke.login.R$layout.activity_one_key_check, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.ActivityOneKeyCheckBinding.bind(v2_1);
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
