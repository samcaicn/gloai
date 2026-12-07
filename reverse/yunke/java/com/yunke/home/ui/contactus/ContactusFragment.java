package com.yunke.home.ui.contactus;
public final class ContactusFragment extends com.android.lib.base.fragment.BaseUIFragment {

    public ContactusFragment()
    {
        return;
    }

    public static final void A(com.yunke.home.ui.contactus.ContactusFragment p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p6), 0, 0, new com.yunke.home.ui.contactus.ContactusFragment$onViewCreated$2$1(p6, 0), 3, 0);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.contactus.ContactusFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.contactus.ContactusFragment.A(p0, p1);
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        ((com.yunke.home.databinding.FragmentContactUsBinding) this.getVb()).titleBar.H("联系客服");
        ((com.yunke.home.databinding.FragmentContactUsBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.contactus.ContactusFragment$a(this));
        ((com.yunke.home.databinding.FragmentContactUsBinding) this.getVb()).btnSave.setOnClickListener(new com.yunke.home.ui.contactus.a(this));
        return;
    }
}
