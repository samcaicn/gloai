package com.yunke.home.ui.timbre;
public final class RecordSoundViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.HomeRepository a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.LiveData c;

    public RecordSoundViewModel()
    {
        this.a = new com.yunke.home.data.HomeRepository();
        androidx.lifecycle.MutableLiveData v0_3 = new androidx.lifecycle.MutableLiveData(com.yunke.home.ui.timbre.RecordSoundViewModel$a$b.a);
        this.b = v0_3;
        this.c = v0_3;
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.timbre.RecordSoundViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.timbre.RecordSoundViewModel p0)
    {
        return p0.b;
    }

    public final androidx.lifecycle.LiveData c()
    {
        return this.c;
    }

    public final void d(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "localFilePath");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.timbre.RecordSoundViewModel$submitVoiceTrain$1(this, p9, p8, 0), 3, 0);
        return;
    }
}
