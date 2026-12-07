package com.yunke.home.ui.script.create;
final class CreateRoomScriptFragment$observe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.create.CreateRoomScriptFragment this$0;

    public CreateRoomScriptFragment$observe$1(com.yunke.home.ui.script.create.CreateRoomScriptFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p3)
    {
        if (p3 != null) {
            android.content.Context v2_2 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v2_2, p3);
        }
        return;
    }
}
