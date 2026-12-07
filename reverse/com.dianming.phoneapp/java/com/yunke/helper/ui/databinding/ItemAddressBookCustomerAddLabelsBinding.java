package com.yunke.helper.ui.databinding;
public final class ItemAddressBookCustomerAddLabelsBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.CheckedTextView rootView;
    public final android.widget.CheckedTextView tvName;

    private ItemAddressBookCustomerAddLabelsBinding(android.widget.CheckedTextView p1, android.widget.CheckedTextView p2)
    {
        this.rootView = p1;
        this.tvName = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAddressBookCustomerAddLabelsBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.helper.ui.databinding.ItemAddressBookCustomerAddLabelsBinding(((android.widget.CheckedTextView) p1), ((android.widget.CheckedTextView) p1));
        }
    }

    public static com.yunke.helper.ui.databinding.ItemAddressBookCustomerAddLabelsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAddressBookCustomerAddLabelsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAddressBookCustomerAddLabelsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAddressBookCustomerAddLabelsBinding v2_1 = p2.inflate(2131559505, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAddressBookCustomerAddLabelsBinding.bind(v2_1);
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
