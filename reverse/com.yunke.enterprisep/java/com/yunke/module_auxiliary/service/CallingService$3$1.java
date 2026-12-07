package com.yunke.module_auxiliary.service;
 class CallingService$3$1 extends com.yunke.phonebridge.IAudioDataCallback$Stub {
    final synthetic com.yunke.module_auxiliary.service.CallingService$3 this$1;

    public CallingService$3$1(com.yunke.module_auxiliary.service.CallingService$3 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void onAudioDataReceived(byte[] p4)
    {
        com.yunke.module_auxiliary.bean.CallStatusEnum v1_3;
        com.yunke.module_auxiliary.speech.SpeechToText v0_5 = new StringBuilder("onAudioDataReceived: ");
        if (p4 == null) {
            v1_3 = 0;
        } else {
            v1_3 = ((long) p4.length);
        }
        v0_5.append(v1_3);
        com.yunke.module_auxiliary.util.LogUtil.i("CallingService", v0_5.toString());
        if ((p4 != null) && ((com.yunke.module_auxiliary.service.CallingService.G(this.this$1.this$0) == com.yunke.module_auxiliary.bean.CallStatusEnum.CONNECT) && (com.yunke.module_auxiliary.service.CallingService.J(this.this$1.this$0) != null))) {
            com.yunke.module_auxiliary.service.CallingService.J(this.this$1.this$0).produceAudio(p4);
        }
        return;
    }
}
