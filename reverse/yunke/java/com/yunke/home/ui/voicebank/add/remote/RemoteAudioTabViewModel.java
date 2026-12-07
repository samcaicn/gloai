package com.yunke.home.ui.voicebank.add.remote;
public final class RemoteAudioTabViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public RemoteAudioTabViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel$homeRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic Object a(com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel p0, com.yunke.home.model.vo.ChooseAudioLibraryVO p1, com.yunke.home.model.response.AudioLibrary p2, kotlin.coroutines.c p3)
    {
        return p0.e(p1, p2, p3);
    }

    public static final synthetic com.yunke.home.data.HomeRepository b(com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel p0)
    {
        return p0.h();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel p0)
    {
        return p0.c;
    }

    private final com.yunke.home.data.HomeRepository h()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    private final Object i(com.yunke.home.model.response.AudioLibrary p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel$getState$2(p3, 0), p4);
    }

    public final Object e(com.yunke.home.model.vo.ChooseAudioLibraryVO p5, com.yunke.home.model.response.AudioLibrary p6, kotlin.coroutines.c p7)
    {
        Object[] v0_2;
        if (!(p7 instanceof com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel$addMaterialPlatformItem$1)) {
            v0_2 = new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel$addMaterialPlatformItem$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel$addMaterialPlatformItem$1) p7);
            Object v1_2 = ((com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel$addMaterialPlatformItem$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel$addMaterialPlatformItem$1) p7).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.home.view.MaterialState v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v7_1);
            v0_2.L$0 = p5;
            v0_2.L$1 = p6;
            v0_2.label = 1;
            v7_1 = this.i(p6, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                p6 = ((com.yunke.home.model.response.AudioLibrary) v0_2.L$1);
                p5 = ((com.yunke.home.model.vo.ChooseAudioLibraryVO) v0_2.L$0);
                kotlin.e.b(v7_1);
            }
        }
        com.yunke.home.view.MaterialState v7_2 = ((com.yunke.home.view.MaterialState) v7_1);
        if (v7_2 != com.yunke.home.view.MaterialState.INIT) {
            String v6_2 = p6.getId();
            Object[] v0_4 = new StringBuilder();
            v0_4.append(v6_2);
            v0_4.append(", state:");
            v0_4.append(v7_2);
            Object[] v0_6 = new Object[0];
            timber.log.Timber.a.a(v0_4.toString(), v0_6);
            p5.addOrUpdateState(v7_2);
        }
        return kotlin.l.a;
    }

    public final void f()
    {
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.b;
    }

    public final androidx.lifecycle.LiveData j()
    {
        return this.c;
    }

    public final void k(String p9, int p10)
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel$getVideoListByGroupId$1(this, p9, p10, 0), 3, 0);
        return;
    }
}
