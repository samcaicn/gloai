package com.yunke.oppo.voip;
 class VoipActionState$2 implements java.lang.Runnable {
    final synthetic com.yunke.oppo.voip.VoipActionState this$0;
    final synthetic android.content.Context val$context;
    final synthetic boolean val$state;
    final synthetic long val$time;

    VoipActionState$2(com.yunke.oppo.voip.VoipActionState p1, android.content.Context p2, boolean p3, long p4)
    {
        this.this$0 = p1;
        this.val$context = p2;
        this.val$state = p3;
        this.val$time = p4;
        return;
    }

    public void run()
    {
        com.yunke.oppo.voip.VoipActionState.access$300(this.this$0, this.val$context, this.val$state, this.val$time);
        return;
    }
}
