package com.yunke.home.databinding;
public final class DialogInstallingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivClose;
    public final com.yunke.home.view.CountDownLoadingAnimImageView ivLoading;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutMain;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvMsg;

    private DialogInstallingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, com.yunke.home.view.CountDownLoadingAnimImageView p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.appcompat.widget.AppCompatTextView p5)
    {
        this.rootView = p1;
        this.ivClose = p2;
        this.ivLoading = p3;
        this.layoutMain = p4;
        this.tvMsg = p5;
        return;
    }

    public static com.yunke.home.databinding.DialogInstallingBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.iv_close;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivLoading;
            com.yunke.home.view.CountDownLoadingAnimImageView v5_0 = ((com.yunke.home.view.CountDownLoadingAnimImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tvMsg;
                androidx.appcompat.widget.AppCompatTextView v7_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v7_1 != null) {
                    return new com.yunke.home.databinding.DialogInstallingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p8), v7_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogInstallingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogInstallingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogInstallingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogInstallingBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_installing, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogInstallingBinding.bind(v2_1);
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
