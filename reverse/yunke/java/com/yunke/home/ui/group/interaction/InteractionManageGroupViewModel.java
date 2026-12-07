package com.yunke.home.ui.group.interaction;
public final class InteractionManageGroupViewModel extends com.yunke.home.ui.group.ManageGroupViewModel {
    public final com.yunke.home.data.InteractionMaterialRepository c;

    public InteractionManageGroupViewModel()
    {
        this.c = new com.yunke.home.data.InteractionMaterialRepository();
        return;
    }

    public static final synthetic com.yunke.home.data.InteractionMaterialRepository l(com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData m(com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel p0)
    {
        return p0.h();
    }

    public Object a(String p1, kotlin.coroutines.c p2)
    {
        kotlin.l v0_2 = this.c.k(p1, p2);
        if (v0_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v0_2;
        }
    }

    public void c(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "groupId");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel$deleteGroup$1(this, p8, 0), 3, 0);
        return;
    }

    public void f()
    {
        this.h().setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel$getGroupList$1(this, 0), 3, 0);
        return;
    }

    public Object i(String p1, kotlin.coroutines.c p2)
    {
        return this.c.j(p1, p2);
    }

    public void k(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "groupId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "newName");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel$updateGroupName$1(this, p8, p9, 0), 3, 0);
        return;
    }
}
