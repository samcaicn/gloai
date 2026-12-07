package com.yunke.module_base.databinding;
public final class ViewToastBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.TextView rootView;
    public final android.widget.TextView toastTv;

    private ViewToastBinding(android.widget.TextView p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.toastTv = p2;
        return;
    }

    public static com.yunke.module_base.databinding.ViewToastBinding bind(android.view.View p1)
    {
        if (p1 == 0) {
            mv4.b("rootView");
            return 0;
        } else {
            return new com.yunke.module_base.databinding.ViewToastBinding(((android.widget.TextView) p1), ((android.widget.TextView) p1));
        }
    }

    public static com.yunke.module_base.databinding.ViewToastBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_base.databinding.ViewToastBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_base.databinding.ViewToastBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_base.databinding.ViewToastBinding v2_1 = p2.inflate(com.yunke.module_base.R$layout.view_toast, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_base.databinding.ViewToastBinding.bind(v2_1);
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
