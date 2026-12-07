package com.yunke.helper.ui.wxcontacts;
public final class AddressBookCustomerDetailsActivity$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity a;

    AddressBookCustomerDetailsActivity$initViewPager$1(com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p2)
    {
        if (p2 == null) {
            return new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment();
        } else {
            if (p2 == 1) {
                return new com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment();
            } else {
                return new com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment();
            }
        }
    }

    public int getItemCount()
    {
        return this.a.R().size();
    }
}
