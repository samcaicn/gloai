package com.yunke.helper.ui.databinding;
public final class ItemAddressBookCustomerWechatLabelBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.CheckedTextView rootView;
    public final android.widget.CheckedTextView tvLabel;

    private ItemAddressBookCustomerWechatLabelBinding(android.widget.CheckedTextView p1, android.widget.CheckedTextView p2)
    {
        this.rootView = p1;
        this.tvLabel = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAddressBookCustomerWechatLabelBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.helper.ui.databinding.ItemAddressBookCustomerWechatLabelBinding(((android.widget.CheckedTextView) p1), ((android.widget.CheckedTextView) p1));
        }
    }

    public static com.yunke.helper.ui.databinding.ItemAddressBookCustomerWechatLabelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAddressBookCustomerWechatLabelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAddressBookCustomerWechatLabelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAddressBookCustomerWechatLabelBinding v2_1 = p2.inflate(2131559507, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAddressBookCustomerWechatLabelBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.CheckedTextView getRoot()
    {
        return this.rootView;
    }
}
