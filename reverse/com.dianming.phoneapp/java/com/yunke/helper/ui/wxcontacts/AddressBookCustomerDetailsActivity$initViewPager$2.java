package com.yunke.helper.ui.wxcontacts;
public final class AddressBookCustomerDetailsActivity$initViewPager$2 extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity a;

    AddressBookCustomerDetailsActivity$initViewPager$2(com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onPageScrollStateChanged(int p2)
    {
        super.onPageScrollStateChanged(p2);
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.magicIndicator.a(p2);
        return;
    }

    public void onPageScrolled(int p2, float p3, int p4)
    {
        super.onPageScrolled(p2, p3, p4);
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.magicIndicator.b(p2, p3, p4);
        return;
    }

    public void onPageSelected(int p2)
    {
        super.onPageSelected(p2);
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.magicIndicator.c(p2);
        return;
    }
}
