package com.yunke.home.ui.group.voice;
public final class VoiceManageGroupViewModel extends com.yunke.home.ui.group.ManageGroupViewModel {
    public final kotlin.c c;

    public VoiceManageGroupViewModel()
    {
        this.c = kotlin.d.a(com.yunke.home.ui.group.voice.VoiceManageGroupViewModel$videoMaterialRepository$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.data.VoiceMaterialRepository l(com.yunke.home.ui.group.voice.VoiceManageGroupViewModel p0)
    {
        return p0.n();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData m(com.yunke.home.ui.group.voice.VoiceManageGroupViewModel p0)
    {
        return p0.h();
    }

    public Object a(String p1, kotlin.coroutines.c p2)
    {
        kotlin.l v0_2 = this.n().f(p1, p2);
        if (v0_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v0_2;
        }
    }

    public void c(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "groupId");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.voice.VoiceManageGroupViewModel$deleteGroup$1(this, p8, 0), 3, 0);
        return;
    }

    public void f()
    {
        this.h().setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.voice.VoiceManageGroupViewModel$getGroupList$1(this, 0), 3, 0);
        return;
    }

    public Object i(String p1, kotlin.coroutines.c p2)
    {
        return this.n().e(p1, p2);
    }

    public void k(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "groupId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "newName");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.voice.VoiceManageGroupViewModel$updateGroupName$1(this, p8, p9, 0), 3, 0);
        return;
    }

    public final com.yunke.home.data.VoiceMaterialRepository n()
    {
        return ((com.yunke.home.data.VoiceMaterialRepository) this.c.getValue());
    }
}
