package com.yunke.home.databinding;
public final class FragmentShowVoiceDetailBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView baseListLayout;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final com.hjq.bar.TitleBar titleBar;

    private FragmentShowVoiceDetailBinding(androidx.appcompat.widget.LinearLayoutCompat p1, androidx.recyclerview.widget.RecyclerView p2, com.hjq.bar.TitleBar p3)
    {
        this.rootView = p1;
        this.baseListLayout = p2;
        this.titleBar = p3;
        return;
    }

    public static com.yunke.home.databinding.FragmentShowVoiceDetailBinding bind(android.view.View p3)
    {
        com.yunke.home.databinding.FragmentShowVoiceDetailBinding v0_0 = com.yunke.home.R$id.base_list_layout;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.title_bar;
            com.hjq.bar.TitleBar v2_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.home.databinding.FragmentShowVoiceDetailBinding(((androidx.appcompat.widget.LinearLayoutCompat) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentShowVoiceDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentShowVoiceDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentShowVoiceDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentShowVoiceDetailBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_show_voice_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentShowVoiceDetailBinding.bind(v2_1);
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
