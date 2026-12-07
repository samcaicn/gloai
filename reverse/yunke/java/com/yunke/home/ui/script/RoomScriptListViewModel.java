package com.yunke.home.ui.script;
public final class RoomScriptListViewModel extends androidx.lifecycle.ViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.LiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.LiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.LiveData f;
    public int g;
    public int h;
    public java.util.List i;

    public RoomScriptListViewModel()
    {
        java.util.ArrayList v0_6 = new androidx.lifecycle.MutableLiveData();
        this.a = v0_6;
        this.b = v0_6;
        java.util.ArrayList v0_8 = new androidx.lifecycle.MutableLiveData();
        this.c = v0_8;
        this.d = v0_8;
        java.util.ArrayList v0_1 = new androidx.lifecycle.MutableLiveData();
        this.e = v0_1;
        this.f = v0_1;
        this.g = 1;
        this.h = 10;
        this.i = new java.util.ArrayList();
        return;
    }

    public static final synthetic java.util.List a(com.yunke.home.ui.script.RoomScriptListViewModel p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.api.home.model.LiveScriptDao b(com.yunke.home.ui.script.RoomScriptListViewModel p0)
    {
        return p0.i();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.script.RoomScriptListViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.script.RoomScriptListViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.script.RoomScriptListViewModel p0)
    {
        return p0.e;
    }

    public final void f(com.yunke.api.home.model.LiveScriptEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "entity");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.RoomScriptListViewModel$deleteScript$1(this, p8, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.d;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.b;
    }

    public final com.yunke.api.home.model.LiveScriptDao i()
    {
        return com.yunke.api.home.model.ScriptDatabase.Companion.getInstance().liveScriptDao();
    }

    public final int j()
    {
        return this.h;
    }

    public final androidx.lifecycle.LiveData k()
    {
        return this.f;
    }

    public final boolean l()
    {
        int v0_5 = ((com.android.lib.base.data.Resource) this.a.getValue());
        if ((v0_5 instanceof p.a)) {
            int v0_2;
            int v0_1 = ((java.util.List) ((p.a) v0_5).c());
            if (v0_1 == 0) {
                v0_2 = 0;
            } else {
                v0_2 = v0_1.size();
            }
            int v3_1 = this.h;
            if ((v0_2 >= v3_1) && ((v0_2 % v3_1) == 0)) {
                return 1;
            }
        }
        return 0;
    }

    public final void m()
    {
        int v0_1 = (this.g + 1);
        this.g = v0_1;
        this.n(v0_1);
        return;
    }

    public final void n(int p9)
    {
        this.a.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.RoomScriptListViewModel$loadPage$1(p9, this, 0), 3, 0);
        return;
    }

    public final void o()
    {
        this.g = 1;
        this.n(1);
        return;
    }
}
