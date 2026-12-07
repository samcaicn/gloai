package com.yunke.helper.ui.databinding;
public final class WindowLookVideoBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.RelativeLayout root;
    private final android.widget.RelativeLayout rootView;

    private WindowLookVideoBinding(android.widget.RelativeLayout p1, android.widget.RelativeLayout p2)
    {
        this.rootView = p1;
        this.root = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowLookVideoBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.helper.ui.databinding.WindowLookVideoBinding(((android.widget.RelativeLayout) p1), ((android.widget.RelativeLayout) p1));
        }
    }

    public static com.yunke.helper.ui.databinding.WindowLookVideoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowLookVideoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowLookVideoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowLookVideoBinding v2_1 = p2.inflate(2131560543, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowLookVideoBinding.bind(v2_1);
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
