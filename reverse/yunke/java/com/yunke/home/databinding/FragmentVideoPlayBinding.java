package com.yunke.home.databinding;
public final class FragmentVideoPlayBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout bottomSheet;
    public final android.widget.ImageView ivClose;
    public final androidx.media3.ui.PlayerView playerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private FragmentVideoPlayBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, androidx.media3.ui.PlayerView p4)
    {
        this.rootView = p1;
        this.bottomSheet = p2;
        this.ivClose = p3;
        this.playerView = p4;
        return;
    }

    public static com.yunke.home.databinding.FragmentVideoPlayBinding bind(android.view.View p4)
    {
        String v1_1 = com.yunke.home.R$id.ivClose;
        android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v1_1));
        if (v2_1 != null) {
            v1_1 = com.yunke.home.R$id.playerView;
            androidx.media3.ui.PlayerView v3_0 = ((androidx.media3.ui.PlayerView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v1_1));
            if (v3_0 != null) {
                return new com.yunke.home.databinding.FragmentVideoPlayBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), ((androidx.constraintlayout.widget.ConstraintLayout) p4), v2_1, v3_0);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v1_1)));
    }

    public static com.yunke.home.databinding.FragmentVideoPlayBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentVideoPlayBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentVideoPlayBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentVideoPlayBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_video_play, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentVideoPlayBinding.bind(v2_1);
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
