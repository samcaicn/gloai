package com.yunke.oppo.voip;
 class VoipActionState$1 implements java.lang.Runnable {
    final synthetic com.yunke.oppo.voip.VoipActionState this$0;

    VoipActionState$1(com.yunke.oppo.voip.VoipActionState p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        java.util.concurrent.atomic.AtomicInteger v0_0 = System.currentTimeMillis();
        long v2_3 = com.yunke.oppo.voip.VoipActionState.access$000(this.this$0).get();
        com.elvishew.xlog.XLog$Log.d("VoIP广播接收器:VoipActionStack", new StringBuilder("停止: ").append(v0_0).append(" 当前录音状态: ").append(v2_3).toString());
        if (v2_3 != 0) {
            com.yunke.oppo.voip.VoipActionState.access$200(this.this$0).onStop(com.yunke.oppo.voip.VoipActionState.access$100(this.this$0), System.currentTimeMillis());
            com.yunke.oppo.voip.VoipActionState.access$000(this.this$0).set(0);
            this.this$0.mStartCount.set(0);
        }
        return;
    }
}
