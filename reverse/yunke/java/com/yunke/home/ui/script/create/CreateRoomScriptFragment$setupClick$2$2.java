package com.yunke.home.ui.script.create;
final class CreateRoomScriptFragment$setupClick$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.create.CreateRoomScriptFragment this$0;

    public CreateRoomScriptFragment$setupClick$2$2(com.yunke.home.ui.script.create.CreateRoomScriptFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p3)
    {
        this.invoke(((Number) p3).longValue());
        return kotlin.l.a;
    }

    public final void invoke(long p4)
    {
        androidx.fragment.app.FragmentActivity v0_1 = this.this$0.requireActivity();
        android.content.Intent v1_1 = new android.content.Intent();
        v1_1.putExtra("room_script_id", p4);
        v0_1.setResult(-1, v1_1);
        this.this$0.requireActivity().finish();
        return;
    }
}
