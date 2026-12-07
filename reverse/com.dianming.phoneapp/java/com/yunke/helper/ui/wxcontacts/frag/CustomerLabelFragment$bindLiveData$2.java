package com.yunke.helper.ui.wxcontacts.frag;
final class CustomerLabelFragment$bindLiveData$2 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment a;

    CustomerLabelFragment$bindLiveData$2(com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(java.util.List p3)
    {
        com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment v0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        com.yunke.helper.ui.wxcontacts.frag.CustomerLabelFragment.m(v0, p3);
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((java.util.List) p1));
        return;
    }
}
