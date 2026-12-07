package com.yunke.auxiliary.service;
 class CallingService$4 implements com.yunke.auxiliary.speech.SpeechTranscriberListener {
    final synthetic com.yunke.auxiliary.service.CallingService this$0;

    CallingService$4(com.yunke.auxiliary.service.CallingService p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onErrorResult(com.yunke.auxiliary.bean.CodeEnum p3, String p4)
    {
        com.yunke.auxiliary.service.CallingService.-$$Nest$mhandleAsrError(this.this$0, "downlink", p3, p4);
        return;
    }

    public void onKeywordResult(String p2, java.util.List p3)
    {
        com.yunke.auxiliary.service.CallingService.-$$Nest$mhandleDownlinkKeyword(this.this$0, p2, p3);
        return;
    }

    public void onTranscriberResult(String p2, boolean p3)
    {
        this.onTranscriberResult(p2, p3, 0);
        return;
    }

    public void onTranscriberResult(String p2, boolean p3, String p4)
    {
        com.yunke.auxiliary.service.CallingService.-$$Nest$mhandleDownlinkResult(this.this$0, p2, p3, p4);
        return;
    }
}
