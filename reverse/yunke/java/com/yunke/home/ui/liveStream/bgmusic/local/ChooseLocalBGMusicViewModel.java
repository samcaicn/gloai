package com.yunke.home.ui.liveStream.bgmusic.local;
public final class ChooseLocalBGMusicViewModel extends androidx.lifecycle.AndroidViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;

    public ChooseLocalBGMusicViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.a = kotlin.d.a(com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$voiceMaterialRepository$2.INSTANCE);
        super.b = new androidx.lifecycle.MutableLiveData();
        super.c = new androidx.lifecycle.MutableLiveData();
        super.d = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.BGMusicMaterialRepository a(com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel p0)
    {
        return p0.j();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic java.util.List e(com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel p0, java.util.List p1)
    {
        return p0.k(p1);
    }

    private final java.util.List k(java.util.List p20)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v1 = p20.iterator();
        while (v1.hasNext()) {
            com.yunke.home.model.db.table.VoiceMaterialGroupEntity v2_0 = ((com.yunke.home.model.db.table.VoiceMaterialGroupEntity) v1.next());
            long v3_3 = com.yunke.home.model.db.MaterialDatabase.Companion.get(this.getApplication()).voiceMaterialDao().getVoiceMaterialByGroupId(v2_0.getId());
            java.util.ArrayList v11_1 = new java.util.ArrayList(kotlin.collections.p.t(v3_3, 10));
            long v3_4 = v3_3.iterator();
            while (v3_4.hasNext()) {
                com.yunke.home.model.vo.ChooseAudioGroupVO v4_10;
                com.yunke.home.model.vo.ChooseAudioGroupVO v4_8 = ((com.yunke.home.model.db.table.VoiceMaterialEntity) v3_4.next());
                int v13_1 = String.valueOf(v4_8.getId());
                int v14_1 = v4_8.getFileName();
                int v15_1 = v4_8.getFilePath();
                long v16 = v4_8.getVoiceDuration();
                com.yunke.home.model.vo.ChooseAudioGroupVO v4_9 = v4_8.getCreateTime();
                if (v4_9 == null) {
                    v4_10 = 0;
                } else {
                    v4_10 = a3.k.e(v4_9);
                }
                v11_1.add(new com.yunke.home.model.response.AudioLibrary(v13_1, v14_1, v15_1, v16, v4_10));
            }
            if (!v11_1.isEmpty()) {
                v0_1.add(new com.yunke.home.model.vo.ChooseAudioGroupVO(0, 0, 0, v2_0.getGroupName(), v11_1.size(), ((int) (v2_0.getVoiceDuration() / ((long) 1000))), v11_1, 0, 0, 391, 0));
            }
        }
        return v0_1;
    }

    public final void f()
    {
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final void g(long p10, java.util.List p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "selectedList");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$getAudioListByGroupId$1(this, p10, p12, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.d;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.c;
    }

    public final com.yunke.home.data.BGMusicMaterialRepository j()
    {
        return ((com.yunke.home.data.BGMusicMaterialRepository) this.a.getValue());
    }
}
