package com.yunke.material.databinding;
public final class ActivityPlayVideoBinding implements androidx.viewbinding.ViewBinding {
    public final com.google.android.exoplayer2.ui.PlayerView playerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ActivityPlayVideoBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.google.android.exoplayer2.ui.PlayerView p2)
    {
        this.rootView = p1;
        this.playerView = p2;
        return;
    }

    public static com.yunke.material.databinding.ActivityPlayVideoBinding bind(android.view.View p2)
    {
        NullPointerException v0_0 = com.yunke.material.R$id.player_view;
        String v1_2 = ((com.google.android.exoplayer2.ui.PlayerView) androidx.viewbinding.ViewBindings.findChildViewById(p2, v0_0));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
        } else {
            return new com.yunke.material.databinding.ActivityPlayVideoBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_2);
        }
    }

    public static com.yunke.material.databinding.ActivityPlayVideoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ActivityPlayVideoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ActivityPlayVideoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ActivityPlayVideoBinding v2_1 = p2.inflate(com.yunke.material.R$layout.activity_play_video, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ActivityPlayVideoBinding.bind(v2_1);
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
