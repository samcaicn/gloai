package com.yunke.home.ui.task;
public final class LiveTaskViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final kotlin.c b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;

    public LiveTaskViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.task.LiveTaskViewModel$homeRepository$2.INSTANCE);
        this.b = kotlin.d.a(com.yunke.home.ui.task.LiveTaskViewModel$homeLiveRepository$2.INSTANCE);
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.HomeLiveRepository a(com.yunke.home.ui.task.LiveTaskViewModel p0)
    {
        return p0.e();
    }

    public static final synthetic com.yunke.home.data.HomeRepository b(com.yunke.home.ui.task.LiveTaskViewModel p0)
    {
        return p0.f();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.task.LiveTaskViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.task.LiveTaskViewModel p0)
    {
        return p0.d;
    }

    private final com.yunke.home.data.HomeRepository f()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public final com.yunke.home.data.HomeLiveRepository e()
    {
        return ((com.yunke.home.data.HomeLiveRepository) this.b.getValue());
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.c;
    }

    public final void h(int p10, int p11, int p12)
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.task.LiveTaskViewModel$getRemoteList$1(this, p12, p10, p11, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.d;
    }

    public final void j(String p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskId");
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.task.LiveTaskViewModel$removeLocalTask$1(this, p9, p10, 0), 3, 0);
        return;
    }
}
