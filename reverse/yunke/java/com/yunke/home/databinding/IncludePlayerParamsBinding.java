package com.yunke.home.databinding;
public final class IncludePlayerParamsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivSpeakerDelayTip;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final android.widget.SeekBar seekBarSpeakerDelay;
    public final android.widget.TextView tvSpeakerDelayValue;

    private IncludePlayerParamsBinding(androidx.appcompat.widget.LinearLayoutCompat p1, android.widget.ImageView p2, android.widget.SeekBar p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivSpeakerDelayTip = p2;
        this.seekBarSpeakerDelay = p3;
        this.tvSpeakerDelayValue = p4;
        return;
    }

    public static com.yunke.home.databinding.IncludePlayerParamsBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.IncludePlayerParamsBinding v0_0 = com.yunke.home.R$id.ivSpeakerDelayTip;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.seekBarSpeakerDelay;
            android.widget.SeekBar v2_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.tvSpeakerDelayValue;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.IncludePlayerParamsBinding(((androidx.appcompat.widget.LinearLayoutCompat) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.IncludePlayerParamsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.IncludePlayerParamsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.IncludePlayerParamsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.IncludePlayerParamsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.include_player_params, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.IncludePlayerParamsBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.appcompat.widget.LinearLayoutCompat getRoot()
    {
        return this.rootView;
    }
}
