package com.yunke.material;
public final class IndividualMaterial2Activity$showDialog$1 implements com.yunke.material.BackMsgDialog$OnClickListener {
    final synthetic com.yunke.material.IndividualMaterial2Activity a;

    IndividualMaterial2Activity$showDialog$1(com.yunke.material.IndividualMaterial2Activity p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        android.content.Intent v0_1 = new android.content.Intent("com.yunke.home_to_scriptlibraryhomeactivity");
        v0_1.putExtra("message", "to");
        this.a.sendBroadcast(v0_1);
        return;
    }
}
