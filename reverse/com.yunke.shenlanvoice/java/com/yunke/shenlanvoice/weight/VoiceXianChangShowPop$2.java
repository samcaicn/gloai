package com.yunke.shenlanvoice.weight;
 class VoiceXianChangShowPop$2 implements com.warkiz.widget.OnSeekChangeListener {
    final synthetic com.yunke.shenlanvoice.weight.VoiceXianChangShowPop this$0;

    VoiceXianChangShowPop$2(com.yunke.shenlanvoice.weight.VoiceXianChangShowPop p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onSeeking(com.warkiz.widget.SeekParams p1)
    {
        return;
    }

    public void onStartTrackingTouch(com.warkiz.widget.IndicatorSeekBar p1)
    {
        return;
    }

    public void onStopTrackingTouch(com.warkiz.widget.IndicatorSeekBar p2)
    {
        if ((com.yunke.shenlanvoice.weight.VoiceXianChangShowPop.access$100(this.this$0) != null) && (com.yunke.shenlanvoice.weight.VoiceXianChangShowPop.access$100(this.this$0).isPlaying())) {
            com.yunke.shenlanvoice.weight.VoiceXianChangShowPop.access$100(this.this$0).seekTo(p2.getProgress());
        }
        return;
    }
}
