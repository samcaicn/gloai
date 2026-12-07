package com.yunke.enterprise.service.common.support;
 class TopObserveManager$2 extends com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver {
    final synthetic com.yunke.enterprise.service.common.support.TopObserveManager this$0;

    public TopObserveManager$2(com.yunke.enterprise.service.common.support.TopObserveManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onChange(android.content.ComponentName p3, android.content.ComponentName p4)
    {
        super.onChange(p3, p4);
        String v0_2 = new StringBuilder("onChange last: ");
        v0_2.append(p3);
        v0_2.append(" current: ");
        v0_2.append(p4);
        com.elvishew.xlog.XLog$Log.i("TopObserveManager", v0_2.toString());
        com.yunke.enterprise.service.common.support.TopObserveManager.f(this.this$0, p4);
        return;
    }
}
