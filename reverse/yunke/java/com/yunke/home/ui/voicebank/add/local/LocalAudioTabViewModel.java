package com.yunke.home.ui.voicebank.add.local;
public final class LocalAudioTabViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final kotlin.c b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final com.android.lib.base.utils.common.SingleLiveData e;

    public LocalAudioTabViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$voiceMaterialRepository$2.INSTANCE);
        this.b = kotlin.d.a(com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$localTaskFileRepository$2.INSTANCE);
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.LocalTaskFileRepository a(com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel p0)
    {
        return p0.l();
    }

    public static final synthetic com.yunke.home.data.VoiceMaterialRepository b(com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel p0)
    {
        return p0.o();
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData c(com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel p0)
    {
        return p0.d;
    }

    public static synthetic void g(com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel p0, com.yunke.home.model.db.table.VoiceMaterialEntity p1, Long p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.f(p1, p2);
        return;
    }

    private final com.yunke.home.data.LocalTaskFileRepository l()
    {
        return ((com.yunke.home.data.LocalTaskFileRepository) this.b.getValue());
    }

    private final com.yunke.home.data.VoiceMaterialRepository o()
    {
        return ((com.yunke.home.data.VoiceMaterialRepository) this.a.getValue());
    }

    public final void f(com.yunke.home.model.db.table.VoiceMaterialEntity p9, Long p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "entity");
        this.e.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.x0.b(), 0, new com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$copyLocalFile$1(p10, p9, this, 0), 2, 0);
        return;
    }

    public final void h(long p9, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "filePath");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$deleteVideoMaterial$1(this, p9, p11, 0), 3, 0);
        return;
    }

    public final void i()
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData j()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData k()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData m()
    {
        return this.d;
    }

    public final void n(long p9)
    {
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$getVideoListByGroupId$1(this, p9, 0), 3, 0);
        return;
    }

    public final void p(long p9, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "newName");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$renameVideo$1(this, p9, p11, 0), 3, 0);
        return;
    }

    public final void q(long p8, int p10)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$updateOrder$1(this, p8, p10, 0), 3, 0);
        return;
    }
}
