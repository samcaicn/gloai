package com.yunke.helper.ui.contactAddress;
public final class ContactAddressHomeActivity$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    final synthetic com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity a;
    final synthetic java.util.List b;

    ContactAddressHomeActivity$initViewPager$1(com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p5)
    {
        android.widget.TextView v0_4 = com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity.J(this.a);
        String v1_0 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.checkbox.setChecked(0);
        android.widget.TextView v0_2 = com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity.J(this.a);
        if (v0_2 != null) {
            v1_0 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvAllText.setText("全选");
        if (p5 != null) {
            return new com.yunke.helper.ui.contactAddress.fragment.ContactAddressAddedFragment();
        } else {
            return new com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment();
        }
    }

    public int getItemCount()
    {
        return this.b.size();
    }
}
