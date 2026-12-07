package com.yunke.aioutbound.databinding;
public final class ItemBackchannelClipBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout rootView;
    private final android.widget.LinearLayout rootView_;
    public final android.widget.TextView tvDuration;
    public final android.widget.TextView tvText;

    private ItemBackchannelClipBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView_ = p1;
        this.rootView = p2;
        this.tvDuration = p3;
        this.tvText = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemBackchannelClipBinding bind(android.view.View p4)
    {
        int v1 = jo3.tvDuration;
        android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v1, p4));
        if (v2_1 != null) {
            v1 = jo3.tvText;
            android.widget.TextView v3_0 = ((android.widget.TextView) ww4.a(v1, p4));
            if (v3_0 != null) {
                return new com.yunke.aioutbound.databinding.ItemBackchannelClipBinding(((android.widget.LinearLayout) p4), ((android.widget.LinearLayout) p4), v2_1, v3_0);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v1)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemBackchannelClipBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemBackchannelClipBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemBackchannelClipBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemBackchannelClipBinding v2_1 = p2.inflate(ap3.item_backchannel_clip, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemBackchannelClipBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView_;
    }
}
