package com.yunke.auxiliary.window;
 class AICallFloatingWindow2$3 implements java.lang.Runnable {
    final synthetic com.yunke.auxiliary.window.AICallFloatingWindow2 this$0;
    final synthetic int val$y;

    AICallFloatingWindow2$3(com.yunke.auxiliary.window.AICallFloatingWindow2 p1, int p2)
    {
        this.this$0 = p1;
        this.val$y = p2;
        return;
    }

    public void run()
    {
        com.yunke.auxiliary.window.AICallFloatingWindow2 v0 = this.this$0;
        v0.updateWindowPosition(com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$mgetRightEdgeX(v0), this.val$y);
        return;
    }
}
