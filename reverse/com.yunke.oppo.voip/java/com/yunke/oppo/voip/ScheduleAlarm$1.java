package com.yunke.oppo.voip;
 class ScheduleAlarm$1 extends android.content.BroadcastReceiver {

    ScheduleAlarm$1()
    {
        return;
    }

    public void onReceive(android.content.Context p1, android.content.Intent p2)
    {
        com.yunke.oppo.voip.ScheduleAlarm.repeatAlarm(com.yunke.oppo.voip.ScheduleAlarm.mDelayTime);
        com.elvishew.xlog.XLog$Log.d("ScheduleAlarm_VC", "timeReceiver 定时时间到了");
        return;
    }
}
