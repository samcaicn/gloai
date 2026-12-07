package com.yunke.oppo.voip;
public class ScheduleAlarm {
    private static String ALARM_EVENT = "com.yunke.versioncontrol.service.alarm";
    private static final String TAG = "ScheduleAlarm_VC";
    private static android.app.AlarmManager mAlarmManager = None;
    public static int mDelayTime = 600000;
    private static android.app.PendingIntent pIntent;
    private static android.content.BroadcastReceiver timeReceiver;

    static ScheduleAlarm()
    {
        com.yunke.oppo.voip.ScheduleAlarm.timeReceiver = new com.yunke.oppo.voip.ScheduleAlarm$1();
        return;
    }

    public ScheduleAlarm()
    {
        return;
    }

    public static void repeatAlarm(int p5)
    {
        com.elvishew.xlog.XLog$Log.d("ScheduleAlarm_VC", new StringBuilder("repeatAlarm versionControl call delay time :").append(p5).toString());
        com.yunke.oppo.voip.ScheduleAlarm.mAlarmManager.cancel(com.yunke.oppo.voip.ScheduleAlarm.pIntent);
        com.yunke.oppo.voip.ScheduleAlarm.mAlarmManager.setExactAndAllowWhileIdle(0, (System.currentTimeMillis() + ((long) p5)), com.yunke.oppo.voip.ScheduleAlarm.pIntent);
        return;
    }

    public static void setAlarm(android.content.Context p3)
    {
        int v1_3 = new Object[0];
        p3.registerReceiver(com.yunke.oppo.voip.ScheduleAlarm.timeReceiver, new android.content.IntentFilter(String.format(com.yunke.oppo.voip.ScheduleAlarm.ALARM_EVENT, v1_3)));
        com.yunke.oppo.voip.ScheduleAlarm.pIntent = android.app.PendingIntent.getBroadcast(p3, 56789, new android.content.Intent(com.yunke.oppo.voip.ScheduleAlarm.ALARM_EVENT), 134217728);
        int v3_2 = ((android.app.AlarmManager) p3.getSystemService("alarm"));
        com.yunke.oppo.voip.ScheduleAlarm.mAlarmManager = v3_2;
        if (v3_2 != 0) {
            com.yunke.oppo.voip.ScheduleAlarm.repeatAlarm(com.yunke.oppo.voip.ScheduleAlarm.mDelayTime);
        }
        return;
    }
}
