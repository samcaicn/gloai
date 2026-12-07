package com.yunke.auxiliary.window;
 class AICallFloatingWindow2$2 implements android.view.View$OnTouchListener {
    final synthetic com.yunke.auxiliary.window.AICallFloatingWindow2 this$0;

    AICallFloatingWindow2$2(com.yunke.auxiliary.window.AICallFloatingWindow2 p1)
    {
        this.this$0 = p1;
        return;
    }

    public boolean onTouch(android.view.View p6, android.view.MotionEvent p7)
    {
        com.yunke.auxiliary.window.AICallFloatingWindow2 v0_0 = p7.getAction();
        if (v0_0 == null) {
            com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fputinitialTouchX(this.this$0, p7.getRawX());
            com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fputinitialTouchY(this.this$0, p7.getRawY());
            if (this.this$0.getLayoutParams() != null) {
                int v6_7 = this.this$0;
                com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fputinitialX(v6_7, v6_7.getLayoutParams().x);
                int v6_8 = this.this$0;
                com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fputinitialY(v6_8, v6_8.getLayoutParams().y);
            }
            com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fputisDragging(this.this$0, 0);
            com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fputjustFinishedDragging(this.this$0, 0);
            return 1;
        } else {
            if (v0_0 == 1) {
                if (!com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fgetisDragging(this.this$0)) {
                    com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fputjustFinishedDragging(this.this$0, 0);
                    com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$mhandleTap(this.this$0, p7.getX());
                    return 1;
                } else {
                    com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fputjustFinishedDragging(this.this$0, 1);
                    p6.postDelayed(new com.yunke.auxiliary.window.AICallFloatingWindow2$2$1(this), 300);
                    com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fputisDragging(this.this$0, 0);
                    return 1;
                }
            } else {
                if (v0_0 == 2) {
                    int v6_17 = (p7.getRawX() - com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fgetinitialTouchX(this.this$0));
                    int v7_11 = (p7.getRawY() - com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fgetinitialTouchY(this.this$0));
                    if ((Math.abs(v6_17) > 1092616192) || (Math.abs(v7_11) > 1092616192)) {
                        com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fputisDragging(this.this$0, 1);
                    }
                    if (com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fgetisDragging(this.this$0)) {
                        com.yunke.auxiliary.window.AICallFloatingWindow2 v0_17 = this.this$0;
                        int v7_13 = com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$mclampY(v0_17, ((int) (((float) com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fgetinitialY(v0_17)) + v7_11)));
                        if (!com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fgetisCollapsed(this.this$0)) {
                            this.this$0.updateWindowPosition(((int) (((float) com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fgetinitialX(this.this$0)) + v6_17)), v7_13);
                        } else {
                            int v6_1 = this.this$0;
                            v6_1.updateWindowPosition(com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$mgetRightEdgeX(v6_1), v7_13);
                        }
                    }
                    return 1;
                } else {
                    if (v0_0 == 3) {
                        com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fputisDragging(this.this$0, 0);
                        com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fputjustFinishedDragging(this.this$0, 0);
                        return 1;
                    } else {
                        return 0;
                    }
                }
            }
        }
    }
}
