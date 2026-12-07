package com.yunke.home.ui.script;
final class RoomScriptListFragment$provideListImplementation$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.RoomScriptListFragment this$0;

    public RoomScriptListFragment$provideListImplementation$2(com.yunke.home.ui.script.RoomScriptListFragment p1)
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

    public final void invoke(com.yunke.api.home.model.LiveScriptEntity p10)
    {
        androidx.fragment.app.FragmentTransaction v0_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "entity");
        androidx.fragment.app.FragmentTransaction v0_5 = this.this$0.requireActivity();
        if (!(v0_5 instanceof com.yunke.home.ui.script.b)) {
            v0_6 = 0;
        } else {
            v0_6 = ((com.yunke.home.ui.script.b) v0_5);
        }
        if (v0_6 != null) {
            v0_6.b(p10);
        }
        com.yunke.home.ui.script.ScriptComposeFragment$Companion v9_2 = this.this$0.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "requireActivity(...)");
        androidx.fragment.app.FragmentTransaction v0_3 = v9_2.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "beginTransaction(...)");
        com.yunke.home.ui.script.ScriptComposeFragment$Companion v9_3 = v9_2.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_3, v0_3), 0, com.yunke.home.ui.script.ScriptComposeFragment.Companion.newInstance(p10.getId()), 0, 0, 13, 0);
        v0_3.commit();
        return;
    }
}
