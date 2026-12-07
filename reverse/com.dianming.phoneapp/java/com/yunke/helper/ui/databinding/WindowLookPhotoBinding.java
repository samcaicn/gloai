package com.yunke.helper.ui.databinding;
public final class WindowLookPhotoBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.RelativeLayout activityLookPhoto;
    public final android.widget.ImageView iv;
    public final android.widget.ImageView ivReal;
    private final android.widget.RelativeLayout rootView;
    public final android.view.View viewOverlay;

    private WindowLookPhotoBinding(android.widget.RelativeLayout p1, android.widget.RelativeLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.view.View p5)
    {
        this.rootView = p1;
        this.activityLookPhoto = p2;
        this.iv = p3;
        this.ivReal = p4;
        this.viewOverlay = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowLookPhotoBinding bind(android.view.View p6)
    {
        com.yunke.helper.ui.databinding.WindowLookPhotoBinding v0_0 = 2131363392;
        android.widget.ImageView v3_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p6, 2131363392));
        if (v3_1 != null) {
            v0_0 = 2131363708;
            android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p6, 2131363708));
            if (v4_1 != null) {
                v0_0 = 2131366344;
                android.view.View v5 = androidx.viewbinding.ViewBindings.findChildViewById(p6, 2131366344);
                if (v5 != null) {
                    return new com.yunke.helper.ui.databinding.WindowLookPhotoBinding(((android.widget.RelativeLayout) p6), ((android.widget.RelativeLayout) p6), v3_1, v4_1, v5);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p6.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowLookPhotoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowLookPhotoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowLookPhotoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowLookPhotoBinding v2_1 = p2.inflate(2131560542, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowLookPhotoBinding.bind(v2_1);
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
