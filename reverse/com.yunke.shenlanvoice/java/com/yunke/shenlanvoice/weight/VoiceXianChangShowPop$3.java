package com.yunke.shenlanvoice.weight;
 class VoiceXianChangShowPop$3 implements java.lang.Runnable {
    final synthetic com.yunke.shenlanvoice.weight.VoiceXianChangShowPop this$0;

    VoiceXianChangShowPop$3(com.yunke.shenlanvoice.weight.VoiceXianChangShowPop p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        if (com.yunke.shenlanvoice.weight.VoiceXianChangShowPop.access$100(this.this$0) != null) {
            com.yunke.shenlanvoice.weight.VoiceXianChangShowPop.access$200(this.this$0).setText(com.yunke.shenlanvoice.Utils.DateUtils.millSecond2time(((long) com.yunke.shenlanvoice.weight.VoiceXianChangShowPop.access$100(this.this$0).getCurrentPosition())));
            com.yunke.shenlanvoice.weight.VoiceXianChangShowPop.access$300(this.this$0).setProgress(((float) com.yunke.shenlanvoice.weight.VoiceXianChangShowPop.access$100(this.this$0).getCurrentPosition()));
        }
        com.yunke.shenlanvoice.weight.VoiceXianChangShowPop.access$400(this.this$0).postDelayed(this.this$0.updateThread, 1000);
        return;
    }
}
