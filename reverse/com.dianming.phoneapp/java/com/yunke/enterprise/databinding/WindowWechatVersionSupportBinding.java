package com.yunke.enterprise.databinding;
public final class WindowWechatVersionSupportBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn1;
    public final android.widget.Button btn2;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvDesc;

    private WindowWechatVersionSupportBinding(android.widget.RelativeLayout p1, android.widget.Button p2, android.widget.Button p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.btn1 = p2;
        this.btn2 = p3;
        this.tvDesc = p4;
        return;
    }

    public static com.yunke.enterprise.databinding.WindowWechatVersionSupportBinding bind(android.view.View p4)
    {
        com.yunke.enterprise.databinding.WindowWechatVersionSupportBinding v0_0 = com.yunke.enterprise.R$id.btn1;
        String v1_2 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.enterprise.R$id.btn2;
            android.widget.Button v2_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.enterprise.R$id.tv_desc;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.enterprise.databinding.WindowWechatVersionSupportBinding(((android.widget.RelativeLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.enterprise.databinding.WindowWechatVersionSupportBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.WindowWechatVersionSupportBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.WindowWechatVersionSupportBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.WindowWechatVersionSupportBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.window_wechat_version_support, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.WindowWechatVersionSupportBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
