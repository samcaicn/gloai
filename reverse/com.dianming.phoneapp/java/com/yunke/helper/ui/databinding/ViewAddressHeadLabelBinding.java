package com.yunke.helper.ui.databinding;
public final class ViewAddressHeadLabelBinding implements androidx.viewbinding.ViewBinding {
    private final android.view.View rootView;
    public final android.widget.TextView tvWechatId;
    public final com.zhy.view.flowlayout.TagFlowLayout wechatLabel;

    private ViewAddressHeadLabelBinding(android.view.View p1, android.widget.TextView p2, com.zhy.view.flowlayout.TagFlowLayout p3)
    {
        this.rootView = p1;
        this.tvWechatId = p2;
        this.wechatLabel = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewAddressHeadLabelBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ViewAddressHeadLabelBinding v0_0 = 2131366145;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131366145));
        if (v1_2 != null) {
            v0_0 = 2131366377;
            com.zhy.view.flowlayout.TagFlowLayout v2_1 = ((com.zhy.view.flowlayout.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131366377));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ViewAddressHeadLabelBinding(p3, v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewAddressHeadLabelBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            throw new NullPointerException("parent");
        } else {
            p1.inflate(2131560456, p2);
            return com.yunke.helper.ui.databinding.ViewAddressHeadLabelBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
