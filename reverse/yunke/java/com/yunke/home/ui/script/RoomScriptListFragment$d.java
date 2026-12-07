package com.yunke.home.ui.script;
public final class RoomScriptListFragment$d implements com.yunke.home.ui.dialog.EditTwoItemDialog$a {
    public final synthetic com.yunke.home.ui.script.RoomScriptListFragment a;
    public final synthetic com.yunke.api.home.model.LiveScriptEntity b;

    public RoomScriptListFragment$d(com.yunke.home.ui.script.RoomScriptListFragment p1, com.yunke.api.home.model.LiveScriptEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(int p4)
    {
        if (p4 == null) {
            android.content.Context v0_2 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
            com.yunke.home.ui.script.create.CreateRoomScriptActivity.Companion.startForEdit(v0_2, this.b.getId());
            return;
        } else {
            if (p4 == 1) {
                com.yunke.home.ui.script.RoomScriptListFragment.K(this.a, this.b);
                return;
            } else {
                return;
            }
        }
    }
}
