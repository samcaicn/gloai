package com.yunke.home.ui.voicebank.add.local.detail;
public final class AddVoiceDetailsViewModel extends androidx.lifecycle.ViewModel {
    public final com.android.lib.base.utils.common.SingleLiveData a;

    public AddVoiceDetailsViewModel()
    {
        this.a = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData a(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel p0)
    {
        return p0.a;
    }

    public final void b(com.luck.picture.lib.entity.LocalMedia p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "localMedia");
        this.a.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel$checkVideo$1(this, p9, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData c()
    {
        return this.a;
    }
}
