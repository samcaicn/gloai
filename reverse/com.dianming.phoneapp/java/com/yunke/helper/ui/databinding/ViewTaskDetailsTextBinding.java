package com.yunke.helper.ui.databinding;
public final class ViewTaskDetailsTextBinding implements androidx.viewbinding.ViewBinding {
    private final android.view.View rootView;
    public final android.widget.TextView tvContent;

    private ViewTaskDetailsTextBinding(android.view.View p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvContent = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsTextBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131365207));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131365207)));
        } else {
            return new com.yunke.helper.ui.databinding.ViewTaskDetailsTextBinding(p2, v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsTextBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            throw new NullPointerException("parent");
        } else {
            p1.inflate(2131560479, p2);
            return com.yunke.helper.ui.databinding.ViewTaskDetailsTextBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
