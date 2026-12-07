package com.yunke.auxiliary.service;
 class CallingService$3 implements com.yunke.phonebridge.sdk.AudioDataListener {
    final synthetic com.yunke.auxiliary.service.CallingService this$0;

    CallingService$3(com.yunke.auxiliary.service.CallingService p1)
    {
        this.this$0 = p1;
        return;
    }

    public String getCallbackId()
    {
        return "CallingService_uplink";
    }

    public int getReceivedSampleRate()
    {
        return 16000;
    }

    public int getReceivedSource()
    {
        return 2;
    }

    public void onAudioDataReceived(byte[] p3)
    {
        if ((p3 != null) && ((com.yunke.auxiliary.service.CallingService.-$$Nest$fgetcallStatus(this.this$0) == com.yunke.auxiliary.bean.CallStatusEnum.CONNECT) && (com.yunke.auxiliary.service.CallingService.-$$Nest$fgetmUplinkAsrClient(this.this$0) != null))) {
            com.yunke.auxiliary.service.CallingService.-$$Nest$fgetmUplinkAsrClient(this.this$0).produceAudio(p3);
        }
        return;
    }
}
