package com.yunke.helper.ui.databinding;
public final class ViewTaskDetailsVideoBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout group;
    public final android.widget.ImageView ivImg;
    private final android.view.View rootView;
    public final android.widget.TextView tvContent;

    private ViewTaskDetailsVideoBinding(android.view.View p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.group = p2;
        this.ivImg = p3;
        this.tvContent = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsVideoBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ViewTaskDetailsVideoBinding v0_0 = 2131363257;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363257));
        if (v1_2 != null) {
            v0_0 = 2131363594;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363594));
            if (v2_1 != null) {
                v0_0 = 2131365207;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365207));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ViewTaskDetailsVideoBinding(p4, v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsVideoBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            throw new NullPointerException("parent");
        } else {
            p1.inflate(2131560480, p2);
            return com.yunke.helper.ui.databinding.ViewTaskDetailsVideoBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
