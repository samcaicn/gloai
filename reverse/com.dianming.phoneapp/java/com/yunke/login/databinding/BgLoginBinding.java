package com.yunke.login.databinding;
public final class BgLoginBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.ImageView rootView;

    private BgLoginBinding(android.widget.ImageView p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.login.databinding.BgLoginBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.login.databinding.BgLoginBinding(((android.widget.ImageView) p1));
        }
    }

    public static com.yunke.login.databinding.BgLoginBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.BgLoginBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.BgLoginBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.BgLoginBinding v2_1 = p2.inflate(com.yunke.login.R$layout.bg_login, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.BgLoginBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.ImageView getRoot()
    {
        return this.rootView;
    }
}
