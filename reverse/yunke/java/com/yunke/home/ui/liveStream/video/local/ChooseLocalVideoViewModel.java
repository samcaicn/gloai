package com.yunke.home.ui.liveStream.video.local;
public final class ChooseLocalVideoViewModel extends androidx.lifecycle.AndroidViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final com.android.lib.base.utils.common.SingleLiveData f;

    public ChooseLocalVideoViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.a = kotlin.d.a(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel$videoMaterialRepository$2.INSTANCE);
        super.b = new androidx.lifecycle.MutableLiveData();
        super.c = new androidx.lifecycle.MutableLiveData();
        super.d = new androidx.lifecycle.MutableLiveData();
        super.e = new androidx.lifecycle.MutableLiveData();
        super.f = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.VideoMaterialRepository a(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel p0)
    {
        return p0.q();
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData b(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic java.util.List g(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel p0, java.util.List p1)
    {
        return p0.r(p1);
    }

    public static synthetic void m(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.l(p1);
        return;
    }

    public final void h(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        this.f.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel$addKeyWord$1(p9, this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.f;
    }

    public final void j()
    {
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData k()
    {
        return this.e;
    }

    public final void l(java.util.List p9)
    {
        this.e.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel$getChooseLabelList$1(this, p9, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData n()
    {
        return this.b;
    }

    public final androidx.lifecycle.LiveData o()
    {
        return this.d;
    }

    public final void p(int p9, java.util.List p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "selectedList");
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel$getVideoLibraryList$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final com.yunke.home.data.VideoMaterialRepository q()
    {
        return ((com.yunke.home.data.VideoMaterialRepository) this.a.getValue());
    }

    public final java.util.List r(java.util.List p21)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v1 = p21.iterator();
        while (v1.hasNext()) {
            com.yunke.home.model.db.table.VideoMaterialGroupEntity v2_0 = ((com.yunke.home.model.db.table.VideoMaterialGroupEntity) v1.next());
            long v3_3 = com.yunke.home.model.db.MaterialDatabase.Companion.get(this.getApplication()).videoMaterialDao().getVideoMaterialListByGroup(v2_0.getId());
            java.util.ArrayList v10_1 = new java.util.ArrayList(kotlin.collections.p.t(v3_3, 10));
            long v3_4 = v3_3.iterator();
            while (v3_4.hasNext()) {
                int v4_10;
                int v4_8 = ((com.yunke.home.model.db.table.VideoMaterialEntity) v3_4.next());
                int v12_1 = String.valueOf(v4_8.getId());
                int v13_1 = v4_8.getFileAliasing();
                int v14_1 = v4_8.getFilePath();
                int v15_1 = v4_8.getVideoDuration();
                int v4_9 = v4_8.getCreateTime();
                if (v4_9 == 0) {
                    v4_10 = 0;
                } else {
                    v4_10 = a3.k.e(v4_9);
                }
                v10_1.add(new com.yunke.home.model.response.VideoLibrary(v12_1, v13_1, v14_1, v15_1, 1920, 1080, v4_10));
            }
            v0_1.add(new com.yunke.home.model.vo.ChooseVideoGroupVO(0, 0, v2_0.getGroupName(), v10_1.size(), ((int) (v2_0.getAllVideoDuration() / ((long) 1000))), v10_1, 0, 0, v2_0.getId(), 195, 0));
        }
        return v0_1;
    }
}
