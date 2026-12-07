package com.yunke.helper.ui.window.frag;
public final class WxCustomerInformationFragment$MoneyTestAdapter extends androidx.fragment.app.FragmentPagerAdapter {
    public static final int c = 8;
    private java.util.ArrayList a;
    private java.util.ArrayList b;

    static WxCustomerInformationFragment$MoneyTestAdapter()
    {
        return;
    }

    public WxCustomerInformationFragment$MoneyTestAdapter(androidx.fragment.app.FragmentManager p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fm");
        super(p2);
        super.a = new java.util.ArrayList();
        java.util.ArrayList v2_9 = new java.util.ArrayList();
        super.b = v2_9;
        v2_9.add("11111");
        super.a.add(new com.yunke.helper.ui.window.frag.CustomerLabelFragment());
        super.b.add("22222");
        super.a.add(new com.yunke.helper.ui.window.frag.EnterpriseInformationFragment());
        super.b.add("33333");
        super.a.add(new com.yunke.helper.ui.window.frag.EssentialInformationFragment());
        return;
    }

    public final void a()
    {
        return;
    }

    public int getCount()
    {
        return this.a.size();
    }

    public androidx.fragment.app.Fragment getItem(int p2)
    {
        androidx.fragment.app.Fragment v2_1 = this.a.get(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "list[position]");
        return ((androidx.fragment.app.Fragment) v2_1);
    }

    public CharSequence getPageTitle(int p2)
    {
        CharSequence v2_1 = this.b.get(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "titleList[position]");
        return ((CharSequence) v2_1);
    }
}
