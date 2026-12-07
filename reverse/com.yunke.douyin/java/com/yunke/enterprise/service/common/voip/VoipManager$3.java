package com.yunke.enterprise.service.common.voip;
 class VoipManager$3 extends android.content.BroadcastReceiver {
    final synthetic com.yunke.enterprise.service.common.voip.VoipManager this$0;

    VoipManager$3(com.yunke.enterprise.service.common.voip.VoipManager p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic void lambda$onReceive$0$com-yunke-enterprise-service-common-voip-VoipManager$3(android.content.Intent p3)
    {
        if (!android.text.TextUtils.isEmpty(p3.getAction())) {
            com.yunke.enterprise.service.common.voip.VoipManager v3_2;
            if (p3.getData() == null) {
                v3_2 = "";
            } else {
                v3_2 = p3.getData().getSchemeSpecificPart();
                if ((!android.text.TextUtils.isEmpty(v3_2)) && (!com.yunke.enterprise.service.common.voip.VoipManager.-$$Nest$fgetvoipSupportMap(this.this$0).containsValue(v3_2))) {
                    return;
                }
            }
            com.elvishew.xlog.XLog$Log.i("VoipManager", new StringBuilder("onReceive custom package change: ").append(v3_2).toString());
            com.yunke.enterprise.service.common.voip.VoipManager.-$$Nest$mupdateVoipSupportPackages(this.this$0);
            return;
        } else {
            return;
        }
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        com.yunke.enterprise.service.common.voip.VoipManager.-$$Nest$fgetexecutor(this.this$0).execute(new com.yunke.enterprise.service.common.voip.VoipManager$3$$ExternalSyntheticLambda0(this, p3));
        return;
    }
}
