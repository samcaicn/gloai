package com.yunke.helper.ui.databinding;
public final class WindowFunctionMenuContactInfoNewBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llContainer;
    private final android.widget.LinearLayout rootView;

    private WindowFunctionMenuContactInfoNewBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2)
    {
        this.rootView = p1;
        this.llContainer = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoNewBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoNewBinding(((android.widget.LinearLayout) p1), ((android.widget.LinearLayout) p1));
        }
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoNewBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoNewBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoNewBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoNewBinding v2_1 = p2.inflate(2131560533, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowFunctionMenuContactInfoNewBinding.bind(v2_1);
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
