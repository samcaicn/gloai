package com.yunke.auxiliary;
 class AuxiliaryUtil$3 implements com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback {

    AuxiliaryUtil$3()
    {
        return;
    }

    public void onDelayTaskTriggered(String p4)
    {
        try {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$sfgetTAG(), "AIAux onDelayTaskTriggered refreshAIAuxiliaryFromServer.");
            com.yunke.auxiliary.AuxiliaryUtil.refreshAIAuxiliaryFromServer();
            com.yunke.enterprise.service.common.performance.PerformanceManager.collectUsageInfo();
            com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$smscheduleNextPoll();
            return;
        } catch (Throwable v0_1) {
            try {
                com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$sfgetTAG(), new StringBuilder("AIAux poll refresh caught: ").append(v0_1.getMessage()).toString());
                com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$smscheduleNextPoll();
                return;
            } catch (Throwable v4_4) {
                com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$smscheduleNextPoll();
                throw v4_4;
            }
        }
    }
}
