package com.yunke.enterprise.service.common.systemcall;
 class PhoneCallStateListener$MainExecutor implements java.util.concurrent.Executor {

    private PhoneCallStateListener$MainExecutor()
    {
        return;
    }

    public synthetic PhoneCallStateListener$MainExecutor(int p1)
    {
        return;
    }

    public void execute(Runnable p1)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(p1);
        return;
    }
}
