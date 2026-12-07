package com.yunke.home.ui.script.create;
final class CreateRoomScriptFragment$setupClick$2$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.script.create.CreateRoomScriptFragment this$0;

    public CreateRoomScriptFragment$setupClick$2$1(com.yunke.home.ui.script.create.CreateRoomScriptFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        androidx.fragment.app.FragmentActivity v0_1 = this.this$0.requireActivity();
        android.content.Intent v1_1 = new android.content.Intent();
        v1_1.putExtra("room_script_id", com.yunke.home.ui.script.create.CreateRoomScriptFragment.C(this.this$0));
        v0_1.setResult(-1, v1_1);
        this.this$0.requireActivity().finish();
        return;
    }
}
