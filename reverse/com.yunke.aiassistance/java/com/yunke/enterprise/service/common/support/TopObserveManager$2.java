package com.yunke.enterprise.service.common.support;
 class TopObserveManager$2 extends com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver {
    final synthetic com.yunke.enterprise.service.common.support.TopObserveManager this$0;

    TopObserveManager$2(com.yunke.enterprise.service.common.support.TopObserveManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onChange(android.content.ComponentName p3, android.content.ComponentName p4)
    {
        super.onChange(p3, p4);
        com.elvishew.xlog.XLog$Log.i("TopObserveManager", new StringBuilder("onChange last: ").append(p3).append(" current: ").append(p4).toString());
        com.yunke.enterprise.service.common.support.TopObserveManager.-$$Nest$mupdateTextView(this.this$0, p4);
        return;
    }
}
