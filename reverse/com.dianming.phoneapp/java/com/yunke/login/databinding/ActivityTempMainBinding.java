package com.yunke.login.databinding;
public final class ActivityTempMainBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;

    private ActivityTempMainBinding(android.widget.LinearLayout p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.login.databinding.ActivityTempMainBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.login.databinding.ActivityTempMainBinding(((android.widget.LinearLayout) p1));
        }
    }

    public static com.yunke.login.databinding.ActivityTempMainBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.ActivityTempMainBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.ActivityTempMainBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.ActivityTempMainBinding v2_1 = p2.inflate(com.yunke.login.R$layout.activity_temp_main, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.ActivityTempMainBinding.bind(v2_1);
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
