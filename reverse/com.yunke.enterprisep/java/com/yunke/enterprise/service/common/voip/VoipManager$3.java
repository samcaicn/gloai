package com.yunke.enterprise.service.common.voip;
 class VoipManager$3 extends android.content.BroadcastReceiver {
    final synthetic com.yunke.enterprise.service.common.voip.VoipManager this$0;

    public VoipManager$3(com.yunke.enterprise.service.common.voip.VoipManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public static synthetic void a(com.yunke.enterprise.service.common.voip.VoipManager$3 p0, android.content.Intent p1)
    {
        p0.lambda$onReceive$0(p1);
        return;
    }

    private synthetic void lambda$onReceive$0(android.content.Intent p3)
    {
        if (!android.text.TextUtils.isEmpty(p3.getAction())) {
            com.yunke.enterprise.service.common.voip.VoipManager v3_2;
            if (p3.getData() == null) {
                v3_2 = "";
            } else {
                v3_2 = p3.getData().getSchemeSpecificPart();
                if ((!android.text.TextUtils.isEmpty(v3_2)) && (!com.yunke.enterprise.service.common.voip.VoipManager.h(this.this$0).containsValue(v3_2))) {
                    return;
                }
            }
            String v0_6 = new StringBuilder("onReceive custom package change: ");
            v0_6.append(v3_2);
            com.elvishew.xlog.XLog$Log.i("VoipManager", v0_6.toString());
            com.yunke.enterprise.service.common.voip.VoipManager.j(this.this$0);
            return;
        } else {
            return;
        }
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        com.yunke.enterprise.service.common.voip.VoipManager.g(this.this$0).execute(new com.yunke.enterprise.service.common.voip.e(this, p4, 0));
        return;
    }
}
