package com.yunke.home.ui.group.video;
public final class VideoManageGroupViewModel extends com.yunke.home.ui.group.ManageGroupViewModel {
    public final kotlin.c c;

    public VideoManageGroupViewModel()
    {
        this.c = kotlin.d.a(com.yunke.home.ui.group.video.VideoManageGroupViewModel$videoMaterialRepository$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.data.VideoMaterialRepository l(com.yunke.home.ui.group.video.VideoManageGroupViewModel p0)
    {
        return p0.n();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData m(com.yunke.home.ui.group.video.VideoManageGroupViewModel p0)
    {
        return p0.h();
    }

    private final com.yunke.home.data.VideoMaterialRepository n()
    {
        return ((com.yunke.home.data.VideoMaterialRepository) this.c.getValue());
    }

    public Object a(String p1, kotlin.coroutines.c p2)
    {
        kotlin.l v0_2 = this.n().g(p1, p2);
        if (v0_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v0_2;
        }
    }

    public void c(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "groupId");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.video.VideoManageGroupViewModel$deleteGroup$1(this, p8, 0), 3, 0);
        return;
    }

    public void f()
    {
        this.h().setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.video.VideoManageGroupViewModel$getGroupList$1(this, 0), 3, 0);
        return;
    }

    public Object i(String p1, kotlin.coroutines.c p2)
    {
        return this.n().f(p1, p2);
    }

    public void k(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "groupId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "newName");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.video.VideoManageGroupViewModel$updateGroupName$1(this, p8, p9, 0), 3, 0);
        return;
    }
}
