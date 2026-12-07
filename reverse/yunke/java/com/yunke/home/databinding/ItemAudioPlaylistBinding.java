package com.yunke.home.databinding;
public final class ItemAudioPlaylistBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivDelete;
    public final android.widget.ImageView ivDrag;
    public final android.widget.LinearLayout llAudioInfo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAudioDuration;
    public final android.widget.TextView tvAudioName;
    public final android.widget.TextView tvIndex;
    public final android.view.View viewPlayingIndicator;

    private ItemAudioPlaylistBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.LinearLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.view.View p8)
    {
        this.rootView = p1;
        this.ivDelete = p2;
        this.ivDrag = p3;
        this.llAudioInfo = p4;
        this.tvAudioDuration = p5;
        this.tvAudioName = p6;
        this.tvIndex = p7;
        this.viewPlayingIndicator = p8;
        return;
    }

    public static com.yunke.home.databinding.ItemAudioPlaylistBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.ivDelete;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivDrag;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.llAudioInfo;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvAudioDuration;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvAudioName;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvIndex;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.viewPlayingIndicator;
                                android.view.View v10 = androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0);
                                if (v10 != null) {
                                    return new com.yunke.home.databinding.ItemAudioPlaylistBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemAudioPlaylistBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemAudioPlaylistBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemAudioPlaylistBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemAudioPlaylistBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_audio_playlist, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemAudioPlaylistBinding.bind(v2_1);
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
