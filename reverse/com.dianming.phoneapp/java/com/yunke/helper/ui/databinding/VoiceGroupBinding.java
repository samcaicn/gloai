package com.yunke.helper.ui.databinding;
public final class VoiceGroupBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView iv;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvPlay;
    public final android.widget.TextView tvTime;

    private VoiceGroupBinding(android.widget.LinearLayout p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.iv = p2;
        this.tvPlay = p3;
        this.tvTime = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.VoiceGroupBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.VoiceGroupBinding v0_0 = 2131363392;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363392));
        if (v1_2 != null) {
            v0_0 = 2131365697;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365697));
            if (v2_1 != null) {
                v0_0 = 2131366034;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131366034));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.VoiceGroupBinding(((android.widget.LinearLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.VoiceGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.VoiceGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.VoiceGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.VoiceGroupBinding v2_1 = p2.inflate(2131560494, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.VoiceGroupBinding.bind(v2_1);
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
