package com.yunke.home.ui.script;
final class RoomScriptListFragment$provideListImplementation$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.RoomScriptListFragment this$0;

    public RoomScriptListFragment$provideListImplementation$3(com.yunke.home.ui.script.RoomScriptListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.api.home.model.LiveScriptEntity) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.home.model.LiveScriptEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "entity");
        com.yunke.home.ui.script.RoomScriptListFragment.L(this.this$0, p2);
        return;
    }
}
