package com.yunke.helper.rgx;
 class MyTinkerResultService$RestartAppRunnable implements java.lang.Runnable {
    private final ref.WeakReference serviceRef;

    MyTinkerResultService$RestartAppRunnable(com.yunke.helper.rgx.MyTinkerResultService p2)
    {
        this.serviceRef = new ref.WeakReference(p2);
        return;
    }

    public void run()
    {
        com.yunke.helper.rgx.MyTinkerResultService v0_2 = ((com.yunke.helper.rgx.MyTinkerResultService) this.serviceRef.get());
        if (v0_2 != null) {
            com.yunke.helper.rgx.MyTinkerResultService.a(v0_2);
        }
        return;
    }
}
