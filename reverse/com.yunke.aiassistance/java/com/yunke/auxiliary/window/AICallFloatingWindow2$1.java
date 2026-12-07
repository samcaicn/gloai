package com.yunke.auxiliary.window;
 class AICallFloatingWindow2$1 extends com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver {
    final synthetic com.yunke.auxiliary.window.AICallFloatingWindow2 this$0;

    AICallFloatingWindow2$1(com.yunke.auxiliary.window.AICallFloatingWindow2 p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onChange(android.content.ComponentName p3, android.content.ComponentName p4)
    {
        super.onChange(p3, p4);
        if ((p3 != null) && (p3.equals(new android.content.ComponentName("com.android.incallui", "com.android.incallui.InCallActivity")))) {
            com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(this.this$0.getContext()).unregister(com.yunke.auxiliary.window.AICallFloatingWindow2.-$$Nest$fgetmCompObserver(this.this$0));
        }
        return;
    }
}
