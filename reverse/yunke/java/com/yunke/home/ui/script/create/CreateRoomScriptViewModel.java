package com.yunke.home.ui.script.create;
public final class CreateRoomScriptViewModel extends androidx.lifecycle.ViewModel {
    public com.yunke.api.home.model.SpeakInfo a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.LiveData d;

    public CreateRoomScriptViewModel()
    {
        this.b = new androidx.lifecycle.MutableLiveData(0);
        androidx.lifecycle.MutableLiveData v0_3 = new androidx.lifecycle.MutableLiveData(0);
        this.c = v0_3;
        this.d = v0_3;
        return;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData a(com.yunke.home.ui.script.create.CreateRoomScriptViewModel p0)
    {
        return p0.c;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.b;
    }

    public final androidx.lifecycle.LiveData c()
    {
        return this.d;
    }

    public final com.yunke.api.home.model.SpeakInfo d()
    {
        return this.a;
    }

    public final void e(long p7)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.create.CreateRoomScriptViewModel$loadForEdit$1(p7, this, 0), 3, 0);
        return;
    }

    public final void f(String p9, com.yunke.api.home.model.SpeakInfo p10, j4.l p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "speakInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onSaved");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.create.CreateRoomScriptViewModel$save$1(p9, p10, this, p11, 0), 3, 0);
        return;
    }

    public final void g(com.yunke.api.home.model.SpeakInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "speakInfo");
        this.a = p2;
        return;
    }

    public final void h(long p9, String p11, com.yunke.api.home.model.SpeakInfo p12, j4.a p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "speakInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "onUpdated");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.script.create.CreateRoomScriptViewModel$update$1(this, p13, p9, p11, p12, 0), 3, 0);
        return;
    }
}
