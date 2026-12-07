package com.yunke.material.frag;
public final class IndividualMaterialFragment$showDialog$1 implements com.yunke.material.BackMsgDialog$OnClickListener {
    final synthetic com.yunke.material.frag.IndividualMaterialFragment a;

    IndividualMaterialFragment$showDialog$1(com.yunke.material.frag.IndividualMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        android.content.Intent v0_1 = new android.content.Intent("com.yunke.home_to_scriptlibraryhomeactivity");
        v0_1.putExtra("message", "to");
        this.a.requireActivity().sendBroadcast(v0_1);
        return;
    }
}
