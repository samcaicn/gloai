package com.yunke.home.ui.group;
public abstract class ManageGroupViewModel extends androidx.lifecycle.ViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;

    public ManageGroupViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public abstract Object a(String p0, kotlin.coroutines.c p1);

    public final void b(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "groupName");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.ManageGroupViewModel$createNewGroup$1(this, p8, 0), 3, 0);
        return;
    }

    public abstract void c(String p0);

    public final androidx.lifecycle.LiveData d()
    {
        return this.b;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.a;
    }

    public abstract void f();

    public final androidx.lifecycle.MutableLiveData g()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.a;
    }

    public abstract Object i(String p0, kotlin.coroutines.c p1);

    public final void j(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "groupId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "newName");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.ManageGroupViewModel$renameGroup$1(this, p9, p8, 0), 3, 0);
        return;
    }

    public abstract void k(String p0, String p1);
}
