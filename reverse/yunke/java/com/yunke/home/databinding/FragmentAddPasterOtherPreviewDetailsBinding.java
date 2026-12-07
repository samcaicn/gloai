package com.yunke.home.databinding;
public final class FragmentAddPasterOtherPreviewDetailsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAllContent;
    public final androidx.camera.view.PreviewView ivBgReal;
    public final android.widget.ImageView ivClose;
    public final android.widget.ImageView ivShowImg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvPreview;

    private FragmentAddPasterOtherPreviewDetailsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.camera.view.PreviewView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.clAllContent = p2;
        this.ivBgReal = p3;
        this.ivClose = p4;
        this.ivShowImg = p5;
        this.tvPreview = p6;
        return;
    }

    public static com.yunke.home.databinding.FragmentAddPasterOtherPreviewDetailsBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.home.R$id.cl_all_content;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_bg_real;
            androidx.camera.view.PreviewView v5_0 = ((androidx.camera.view.PreviewView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_close;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.iv_show_img;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_preview;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.home.databinding.FragmentAddPasterOtherPreviewDetailsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentAddPasterOtherPreviewDetailsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentAddPasterOtherPreviewDetailsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentAddPasterOtherPreviewDetailsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentAddPasterOtherPreviewDetailsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_add_paster_other_preview_details, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentAddPasterOtherPreviewDetailsBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
