package com.yunke.home.ui.interactionbank.add.remote;
public final class AddRemoteInteractionViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final kotlin.c b;
    public final com.android.lib.base.utils.common.SingleLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final com.android.lib.base.utils.common.SingleLiveData f;
    public final androidx.lifecycle.MutableLiveData g;

    public AddRemoteInteractionViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$interactionRepository$2.INSTANCE);
        this.b = kotlin.d.a(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$localTaskFileRepository$2.INSTANCE);
        this.c = new com.android.lib.base.utils.common.SingleLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new com.android.lib.base.utils.common.SingleLiveData();
        this.g = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.InteractionRepository a(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel p0)
    {
        return p0.o();
    }

    public static final synthetic com.yunke.home.data.LocalTaskFileRepository b(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel p0)
    {
        return p0.p();
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData c(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel p0)
    {
        return p0.g;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData e(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel p0)
    {
        return p0.e;
    }

    public static synthetic void n(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.m(p1);
        return;
    }

    private final com.yunke.home.data.InteractionRepository o()
    {
        return ((com.yunke.home.data.InteractionRepository) this.a.getValue());
    }

    private final com.yunke.home.data.LocalTaskFileRepository p()
    {
        return ((com.yunke.home.data.LocalTaskFileRepository) this.b.getValue());
    }

    public final void g(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        this.f.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$addKeyWord$1(p9, this, 0), 3, 0);
        return;
    }

    public final void h(com.luck.picture.lib.entity.LocalMedia p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "localMedia");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$checkAudio$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.f;
    }

    public final androidx.lifecycle.LiveData j()
    {
        return this.g;
    }

    public final androidx.lifecycle.LiveData k()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData l()
    {
        return this.e;
    }

    public final void m(java.util.List p9)
    {
        this.e.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$getChooseLabelList$1(this, p9, 0), 3, 0);
        return;
    }

    public final void q(com.yunke.api.live.model.InteractionAction p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "interactionAction");
        this.g.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$saveInteraction$1(this, p9, 0), 3, 0);
        return;
    }
}
