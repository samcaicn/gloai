package com.yunke.helper.ui.databinding;
public final class ActivityTackingPicturesAddBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView addressBook;
    public final android.widget.Button btn1;
    public final android.widget.Button btn2;
    public final android.widget.ImageView image;
    private final android.widget.LinearLayout rootView;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvNotifyTitle;
    public final android.widget.TextView tvv;

    private ActivityTackingPicturesAddBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.Button p3, android.widget.Button p4, android.widget.ImageView p5, com.yunke.view.TitlebarUI p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.addressBook = p2;
        this.btn1 = p3;
        this.btn2 = p4;
        this.image = p5;
        this.titlebar = p6;
        this.tvNotifyTitle = p7;
        this.tvv = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityTackingPicturesAddBinding bind(android.view.View p11)
    {
        int v0_0 = 2131361891;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131361891));
        if (v4_1 != null) {
            v0_0 = 2131361953;
            android.widget.Button v5_0 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131361953));
            if (v5_0 != null) {
                v0_0 = 2131361954;
                android.widget.Button v6_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131361954));
                if (v6_1 != null) {
                    v0_0 = 2131363351;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363351));
                    if (v7_1 != null) {
                        v0_0 = 2131364893;
                        com.yunke.view.TitlebarUI v8_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364893));
                        if (v8_1 != null) {
                            v0_0 = 2131365639;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365639));
                            if (v9_1 != null) {
                                v0_0 = 2131366220;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366220));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ActivityTackingPicturesAddBinding(((android.widget.LinearLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityTackingPicturesAddBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityTackingPicturesAddBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityTackingPicturesAddBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityTackingPicturesAddBinding v2_1 = p2.inflate(2131558670, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityTackingPicturesAddBinding.bind(v2_1);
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
