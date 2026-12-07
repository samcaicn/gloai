package com.yunke.helper.ui.databinding;
public final class ViewTaskDetailsImgBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.material.ui.Image9View ivImgs;
    private final android.view.View rootView;
    public final android.widget.TextView tvContent;

    private ViewTaskDetailsImgBinding(android.view.View p1, com.yunke.material.ui.Image9View p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.ivImgs = p2;
        this.tvContent = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsImgBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ViewTaskDetailsImgBinding v0_0 = 2131363595;
        String v1_2 = ((com.yunke.material.ui.Image9View) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363595));
        if (v1_2 != null) {
            v0_0 = 2131365207;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365207));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ViewTaskDetailsImgBinding(p3, v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsImgBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            throw new NullPointerException("parent");
        } else {
            p1.inflate(2131560476, p2);
            return com.yunke.helper.ui.databinding.ViewTaskDetailsImgBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
