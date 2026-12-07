package com.yunke.auxiliary.service;
 class CallingService$5 implements com.yunke.auxiliary.speech.SpeechTranscriberListener {
    final synthetic com.yunke.auxiliary.service.CallingService this$0;

    CallingService$5(com.yunke.auxiliary.service.CallingService p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onErrorResult(com.yunke.auxiliary.bean.CodeEnum p3, String p4)
    {
        com.yunke.auxiliary.service.CallingService.-$$Nest$mhandleAsrError(this.this$0, "uplink", p3, p4);
        return;
    }

    public void onKeywordResult(String p1, java.util.List p2)
    {
        return;
    }

    public void onTranscriberResult(String p2, boolean p3)
    {
        com.yunke.auxiliary.service.CallingService.-$$Nest$monUplinkResult(this.this$0, p2, p3);
        return;
    }

    public void onTranscriberResult(String p1, boolean p2, String p3)
    {
        this.onTranscriberResult(p1, p2);
        return;
    }
}
