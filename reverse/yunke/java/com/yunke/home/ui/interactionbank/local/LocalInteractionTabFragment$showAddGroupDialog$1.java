package com.yunke.home.ui.interactionbank.local;
public final class LocalInteractionTabFragment$showAddGroupDialog$1 implements com.yunke.home.ui.dialog.AddGroupDialog$a {
    public final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment a;
    public final synthetic com.yunke.home.ui.dialog.AddGroupDialog b;

    public LocalInteractionTabFragment$showAddGroupDialog$1(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p1, com.yunke.home.ui.dialog.AddGroupDialog p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "name");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$showAddGroupDialog$1$onSave$1(this.a, p8, this.b, 0), 3, 0);
        return;
    }
}
