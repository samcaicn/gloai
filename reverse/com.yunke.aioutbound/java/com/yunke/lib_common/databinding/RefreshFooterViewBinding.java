package com.yunke.lib_common.databinding;
public final class RefreshFooterViewBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView footerIv;
    private final android.widget.LinearLayout rootView;

    private RefreshFooterViewBinding(android.widget.LinearLayout p1, android.widget.ImageView p2)
    {
        this.rootView = p1;
        this.footerIv = p2;
        return;
    }

    public static com.yunke.lib_common.databinding.RefreshFooterViewBinding bind(android.view.View p2)
    {
        String v0_0 = com.yunke.lib_common.R$id.footer_iv;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p2));
        if (v1_1 == null) {
            mv4.b("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
            return 0;
        } else {
            return new com.yunke.lib_common.databinding.RefreshFooterViewBinding(((android.widget.LinearLayout) p2), v1_1);
        }
    }

    public static com.yunke.lib_common.databinding.RefreshFooterViewBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.lib_common.databinding.RefreshFooterViewBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.lib_common.databinding.RefreshFooterViewBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.lib_common.databinding.RefreshFooterViewBinding v2_1 = p2.inflate(com.yunke.lib_common.R$layout.refresh_footer_view, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.lib_common.databinding.RefreshFooterViewBinding.bind(v2_1);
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
