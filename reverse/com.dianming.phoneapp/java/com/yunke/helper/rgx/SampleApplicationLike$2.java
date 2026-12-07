package com.yunke.helper.rgx;
 class SampleApplicationLike$2 implements android.content.ComponentCallbacks2 {
    final synthetic com.yunke.helper.rgx.SampleApplicationLike this$0;

    SampleApplicationLike$2(com.yunke.helper.rgx.SampleApplicationLike p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onConfigurationChanged(android.content.res.Configuration p1)
    {
        return;
    }

    public void onLowMemory()
    {
        return;
    }

    public void onTrimMemory(int p3)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("系统内存回调 - 级别: ");
        v0_1.append(p3);
        v0_1.append(" (");
        v0_1.append(com.yunke.helper.rgx.SampleApplicationLike.e(this.this$0, p3));
        v0_1.append(")");
        com.yunke.util.j.a("MemoryMonitor", v0_1.toString());
        return;
    }
}
