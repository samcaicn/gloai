package com.yunke.helper.ui.home.frag;
final class BrowseMsgFragment$bindLiveData$3 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.home.frag.BrowseMsgFragment a;

    BrowseMsgFragment$bindLiveData$3(com.yunke.helper.ui.home.frag.BrowseMsgFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(Boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "it");
        if (p2.booleanValue()) {
            com.yunke.helper.ui.home.frag.BrowseMsgFragment.q(this.a).b(1);
        }
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((Boolean) p1));
        return;
    }
}
