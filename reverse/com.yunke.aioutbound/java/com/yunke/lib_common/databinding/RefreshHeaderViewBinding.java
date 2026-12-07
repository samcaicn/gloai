package com.yunke.lib_common.databinding;
public final class RefreshHeaderViewBinding implements androidx.viewbinding.ViewBinding {
    private final com.scwang.smart.refresh.header.ClassicsHeader rootView;

    private RefreshHeaderViewBinding(com.scwang.smart.refresh.header.ClassicsHeader p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.lib_common.databinding.RefreshHeaderViewBinding bind(android.view.View p1)
    {
        if (p1 == 0) {
            mv4.b("rootView");
            return 0;
        } else {
            return new com.yunke.lib_common.databinding.RefreshHeaderViewBinding(((com.scwang.smart.refresh.header.ClassicsHeader) p1));
        }
    }

    public static com.yunke.lib_common.databinding.RefreshHeaderViewBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.lib_common.databinding.RefreshHeaderViewBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.lib_common.databinding.RefreshHeaderViewBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.lib_common.databinding.RefreshHeaderViewBinding v2_1 = p2.inflate(com.yunke.lib_common.R$layout.refresh_header_view, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.lib_common.databinding.RefreshHeaderViewBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.scwang.smart.refresh.header.ClassicsHeader getRoot()
    {
        return this.rootView;
    }
}
