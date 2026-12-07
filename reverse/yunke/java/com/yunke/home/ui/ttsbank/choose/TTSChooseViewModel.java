package com.yunke.home.ui.ttsbank.choose;
public final class TTSChooseViewModel extends androidx.lifecycle.ViewModel {
    public boolean a;
    public java.util.List b;
    public final androidx.lifecycle.MutableLiveData c;

    public TTSChooseViewModel()
    {
        this.a = 1;
        this.b = new java.util.ArrayList();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void a(com.yunke.home.model.response.TTSInfo p2)
    {
        java.util.List v0_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "TTSInfo");
        java.util.List v0_5 = ((com.yunke.home.model.response.TTSInfo) kotlin.collections.CollectionsKt___CollectionsKt.n0(this.b));
        if (v0_5 == null) {
            v0_6 = 0;
        } else {
            v0_6 = v0_5.getOrder();
        }
        p2.setOrder((v0_6 + 1));
        this.b.add(p2);
        this.c.setValue(this.b);
        return;
    }

    public final boolean b()
    {
        return this.a;
    }

    public final java.util.List c()
    {
        return this.b;
    }

    public final void d(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.b.clear();
        this.b.addAll(p2);
        this.c.setValue(this.b);
        return;
    }

    public final void e(com.yunke.home.model.response.TTSInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "TTSInfo");
        this.b.remove(p2);
        this.c.setValue(this.b);
        return;
    }

    public final void f(boolean p1)
    {
        this.a = p1;
        return;
    }

    public final void g(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }
}
