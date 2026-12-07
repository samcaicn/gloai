package com.yunke.auxiliary;
 class AuxiliaryUtil$1 implements com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback {

    AuxiliaryUtil$1()
    {
        return;
    }

    public void onDelayTaskTriggered(String p4)
    {
        try {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$sfgetTAG(), "AIAux config poll triggered, checking isEnableAIAuxiliary.");
        } catch (int v4_5) {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$sfgetTAG(), new StringBuilder("AIAux config poll caught: ").append(v4_5.getMessage()).toString());
            com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$smscheduleConfigAINextPoll();
            return;
        }
        if (com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$smisPhoneConfigReady()) {
            if (!com.yunke.auxiliary.util.YunkeUtil.INSTANCE.isEnableAIAuxiliary()) {
                com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$sfgetTAG(), "AIAux config ready but disabled.");
                com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$smstopAIAuxiliaryPolling(0);
                return;
            } else {
                com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$sfgetTAG(), "AIAux config enabled, starting service poll.");
                com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$smstartAIAuxiliaryPolling();
                return;
            }
        } else {
            com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$sfgetTAG(), "AIAux config not ready, wait next poll.");
            com.yunke.auxiliary.AuxiliaryUtil.-$$Nest$smscheduleConfigAINextPoll();
            return;
        }
    }
}
