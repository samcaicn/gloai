package com.yunke.auxiliary.service;
 class CallingService$2 implements com.yunke.phonebridge.sdk.AudioDataListener {
    final synthetic com.yunke.auxiliary.service.CallingService this$0;

    CallingService$2(com.yunke.auxiliary.service.CallingService p1)
    {
        this.this$0 = p1;
        return;
    }

    public String getCallbackId()
    {
        return "CallingService_downlink";
    }

    public int getReceivedSampleRate()
    {
        return 16000;
    }

    public int getReceivedSource()
    {
        return 3;
    }

    public void onAudioDataReceived(byte[] p3)
    {
        com.yunke.auxiliary.bean.CallStatusEnum v1_3;
        com.yunke.auxiliary.speech.SpeechToText v0_4 = new StringBuilder("onAudioDataReceived downlink: ");
        if (p3 == null) {
            v1_3 = 0;
        } else {
            v1_3 = p3.length;
        }
        com.yunke.auxiliary.util.LogUtil.i("CallingService", v0_4.append(v1_3).toString());
        if ((p3 != null) && ((com.yunke.auxiliary.service.CallingService.-$$Nest$fgetcallStatus(this.this$0) == com.yunke.auxiliary.bean.CallStatusEnum.CONNECT) && (com.yunke.auxiliary.service.CallingService.-$$Nest$fgetmDownlinkAsrClient(this.this$0) != null))) {
            com.yunke.auxiliary.service.CallingService.-$$Nest$fgetmDownlinkAsrClient(this.this$0).produceAudio(p3);
        }
        return;
    }
}
