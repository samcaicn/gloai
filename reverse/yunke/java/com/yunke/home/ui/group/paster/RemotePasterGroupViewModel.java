package com.yunke.home.ui.group.paster;
public final class RemotePasterGroupViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;

    public RemotePasterGroupViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$homeApi$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new com.android.lib.base.utils.common.SingleLiveData();
        this.d = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.f a(com.yunke.home.ui.group.paster.RemotePasterGroupViewModel p0)
    {
        return p0.m();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.group.paster.RemotePasterGroupViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.group.paster.RemotePasterGroupViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.group.paster.RemotePasterGroupViewModel p0)
    {
        return p0.b;
    }

    public static synthetic void f(com.yunke.home.ui.group.paster.RemotePasterGroupViewModel p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.e(p1, p2);
        return;
    }

    public static synthetic void l(com.yunke.home.ui.group.paster.RemotePasterGroupViewModel p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 30;
        }
        p0.k(p1, p2);
        return;
    }

    public final void e(String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "groupName");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$addGroup$1(this, p10, p9, 0), 3, 0);
        return;
    }

    public final void g(String p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "groupId");
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$deleteGroup$1(this, p10, p9, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.d;
    }

    public final androidx.lifecycle.LiveData j()
    {
        return this.b;
    }

    public final void k(int p9, int p10)
    {
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$getGroupList$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final com.yunke.home.data.f m()
    {
        return ((com.yunke.home.data.f) this.a.getValue());
    }
}
