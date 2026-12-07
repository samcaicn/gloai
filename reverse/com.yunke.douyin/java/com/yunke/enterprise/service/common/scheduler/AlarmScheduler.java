package com.yunke.enterprise.service.common.scheduler;
public class AlarmScheduler {
    private static final String ACTION = "com.yunke.enterprise.ALARM_SCHEDULER";
    private static final String EXTRA_TASK_ID = "task_id";
    private static final String EXTRA_TRIGGER_TIME = "trigger_time";
    private static final String TAG = "AlarmScheduler";
    private static final java.util.HashMap sCallbacks;
    private static android.content.BroadcastReceiver sDelayTaskReceiver;
    private static final com.yunke.enterprise.service.common.scheduler.YkHandlerThread sHandler;
    private static final java.util.HashMap sIntent;
    private static final java.util.HashMap sPendingIntents;
    private static com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$PhoneStateListener sPhoneStateListener;

    static bridge synthetic java.util.HashMap -$$Nest$sfgetsCallbacks()
    {
        return com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sCallbacks;
    }

    static bridge synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread -$$Nest$sfgetsHandler()
    {
        return com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sHandler;
    }

    static bridge synthetic void -$$Nest$smonDelayTaskTriggered(android.content.Context p0, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p1, String p2)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.onDelayTaskTriggered(p0, p1, p2);
        return;
    }

    static bridge synthetic void -$$Nest$smscheduleOneTimeInner(android.content.Context p0, String p1, long p2, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p4)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTimeInner(p0, p1, p2, p4);
        return;
    }

    static AlarmScheduler()
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sHandler = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread("AlarmScheduler");
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPendingIntents = new java.util.HashMap();
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sIntent = new java.util.HashMap();
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sCallbacks = new java.util.HashMap();
        return;
    }

    public AlarmScheduler()
    {
        return;
    }

    private static void cancelAllTasks(android.content.Context p3)
    {
        if (p3 != null) {
            try {
                String v1_6 = com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPendingIntents.keySet().iterator();
            } catch (String v3_2) {
                com.elvishew.xlog.XLog$Log.e("AlarmScheduler", new StringBuilder("cancelAllTasks err: ").append(v3_2).toString(), v3_2);
                return;
            }
            while (v1_6.hasNext()) {
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.cancelTaskInner(p3, ((String) v1_6.next()));
            }
            com.elvishew.xlog.XLog$Log.d("AlarmScheduler", "cancelAllTasks end");
            return;
        } else {
            return;
        }
    }

    public static void cancelTask(android.content.Context p2, String p3)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sHandler.post(new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$$ExternalSyntheticLambda0(p2, p3));
        return;
    }

    private static void cancelTaskInner(android.content.Context p4, String p5)
    {
        if ((p4 != null) && (p5 != null)) {
            try {
                android.app.PendingIntent v2_2 = ((android.app.PendingIntent) com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPendingIntents.remove(p5));
            } catch (String v4_3) {
                com.elvishew.xlog.XLog$Log.e("AlarmScheduler", new StringBuilder("cancelTask err: ").append(v4_3).toString(), v4_3);
            }
            if (v2_2 != null) {
                String v4_2 = ((android.app.AlarmManager) p4.getSystemService("alarm"));
                if (v4_2 != null) {
                    v4_2.cancel(v2_2);
                    v2_2.cancel();
                }
            }
            com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sIntent.remove(p5);
            com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sCallbacks.remove(p5);
            com.elvishew.xlog.XLog$Log.d("AlarmScheduler", new StringBuilder("cancelTask: ").append(p5).toString());
        }
        return;
    }

    public static int getTaskCount()
    {
        return com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPendingIntents.size();
    }

    public static boolean hasTask(String p1)
    {
        return com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPendingIntents.containsKey(p1);
    }

    private static void init(android.content.Context p4)
    {
        try {
            if (com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sDelayTaskReceiver == null) {
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sDelayTaskReceiver = new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$1();
                com.yunke.enterprise.service.common.phone.PhoneStateListenerManager v1_4 = new android.content.IntentFilter();
                v1_4.addAction("com.yunke.enterprise.ALARM_SCHEDULER");
                androidx.core.content.ContextCompat.registerReceiver(p4, com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sDelayTaskReceiver, v1_4, 4);
            }
            try {
                if (com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPhoneStateListener == null) {
                    com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPhoneStateListener = new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$$ExternalSyntheticLambda3(p4);
                    com.yunke.enterprise.service.common.phone.PhoneStateListenerManager.getInstance().addListener(p4, com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPhoneStateListener);
                }
            } catch (Exception v4_1) {
                com.elvishew.xlog.XLog$Log.e("AlarmScheduler", new StringBuilder("init sPhoneStateListener err: ").append(v4_1).toString(), v4_1);
            }
            return;
        } catch (com.yunke.enterprise.service.common.phone.PhoneStateListenerManager v1_9) {
            com.elvishew.xlog.XLog$Log.e("AlarmScheduler", new StringBuilder("init sDelayTaskReceiver err: ").append(v1_9).toString(), v1_9);
        }
    }

    static synthetic void lambda$cancelTask$6(android.content.Context p0, String p1)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.cancelTaskInner(p0, p1);
        return;
    }

    static synthetic void lambda$init$0(android.content.Context p1, String p2)
    {
        if (android.text.TextUtils.equals("SCREEN_ON", p2)) {
            com.elvishew.xlog.XLog$Log.d("AlarmScheduler", "onPhoneStateChanged screen on");
            com.yunke.enterprise.service.common.scheduler.AlarmScheduler.resetAlarmTask(p1);
        }
        return;
    }

    static synthetic void lambda$onDelayTaskTriggered$1(String p3, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p4)
    {
        try {
            com.elvishew.xlog.XLog$Log.d("AlarmScheduler", new StringBuilder("onDelayTaskTriggered execute taskId: ").append(p3).toString());
            p4.onDelayTaskTriggered(p3);
        } catch (Exception v4_1) {
            com.elvishew.xlog.XLog$Log.e("AlarmScheduler", new StringBuilder("onDelayTaskTriggered Error executing task callback for task: ").append(p3).toString(), v4_1);
        }
        return;
    }

    static synthetic void lambda$release$7(android.content.Context p4)
    {
        if (p4 != null) {
            Exception v1_2 = com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sDelayTaskReceiver;
            if (v1_2 != null) {
                try {
                    p4.unregisterReceiver(v1_2);
                } catch (Exception v1_3) {
                    com.elvishew.xlog.XLog$Log.e("AlarmScheduler", "Error unregistering receiver", v1_3);
                }
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sDelayTaskReceiver = 0;
            }
        }
        if (com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPhoneStateListener != null) {
            com.yunke.enterprise.service.common.phone.PhoneStateListenerManager.getInstance().removeListener(p4, com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPhoneStateListener);
            com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPhoneStateListener = 0;
        }
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.cancelAllTasks(p4);
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPendingIntents.clear();
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sIntent.clear();
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sCallbacks.clear();
        return;
    }

    static synthetic void lambda$resetAlarmTask$4(android.content.Context p8, String p9, android.content.Intent p10)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback v0_2 = ((com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback) com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sCallbacks.get(p9));
        if (v0_2 != null) {
            long v4_0 = (p10.getLongExtra("trigger_time", 0) - System.currentTimeMillis());
            com.elvishew.xlog.XLog$Log.i("AlarmScheduler", new StringBuilder("resetAlarmTask taskId: ").append(p9).append(" diffTime: ").append(v4_0).toString());
            if (v4_0 > 0) {
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTimeInner(p8, p9, v4_0, v0_2);
                return;
            } else {
                com.elvishew.xlog.XLog$Log.d("AlarmScheduler", "resetAlarmTask onDelayTaskTriggered");
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.onDelayTaskTriggered(p8, v0_2, p9);
                return;
            }
        } else {
            return;
        }
    }

    static synthetic void lambda$resetAlarmTask$5(android.content.Context p4)
    {
        try {
            String v1_7 = com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sIntent;
            com.elvishew.xlog.XLog$Log.d("AlarmScheduler", new StringBuilder("resetAlarmTask start task size: ").append(v1_7.size()).toString());
            new java.util.HashMap(v1_7).forEach(new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$$ExternalSyntheticLambda4(p4));
        } catch (Exception v4_1) {
            com.elvishew.xlog.XLog$Log.e("AlarmScheduler", new StringBuilder("resetAlarmTask err: ").append(v4_1).toString(), v4_1);
        }
        return;
    }

    static synthetic void lambda$scheduleOneTime$2(android.content.Context p0, String p1, long p2, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p4)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTimeInner(p0, p1, p2, p4);
        return;
    }

    static synthetic void lambda$scheduleRepeat$3(android.content.Context p7, String p8, long p9, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p11)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler$2 v6 = new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$2;
        v6(p11, p7, p8, p9);
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTimeInner(p7, p8, p9, v6);
        return;
    }

    private static void onDelayTaskTriggered(android.content.Context p1, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p2, String p3)
    {
        if (p2 != null) {
            com.yunke.enterprise.service.common.scheduler.AlarmScheduler.cancelTaskInner(p1, p3);
            new Thread(new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$$ExternalSyntheticLambda6(p3, p2)).start();
            return;
        } else {
            return;
        }
    }

    public static void release(android.content.Context p2)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sHandler.post(new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$$ExternalSyntheticLambda5(p2));
        return;
    }

    private static void resetAlarmTask(android.content.Context p2)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sHandler.post(new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$$ExternalSyntheticLambda7(p2));
        return;
    }

    public static void scheduleOneTime(android.content.Context p8, String p9, long p10, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p12)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler$$ExternalSyntheticLambda1 v7 = new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$$ExternalSyntheticLambda1;
        v7(p8, p9, p10, p12);
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sHandler.post(v7);
        return;
    }

    private static void scheduleOneTimeInner(android.content.Context p8, String p9, long p10, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p12)
    {
        if ((p8 != null) && ((p9 != null) && ((p12 != 0) && (p10 >= 0)))) {
            try {
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.init(p8);
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.cancelTaskInner(p8, p9);
                android.app.AlarmManager v2_2 = ((android.app.AlarmManager) p8.getSystemService("alarm"));
            } catch (String v8_11) {
                com.elvishew.xlog.XLog$Log.e("AlarmScheduler", new StringBuilder("scheduleOneTime err: ").append(v8_11).toString(), v8_11);
                return;
            }
            if (v2_2 != null) {
                long v3_1 = (System.currentTimeMillis() + p10);
                java.util.HashMap v5_1 = new android.content.Intent("com.yunke.enterprise.ALARM_SCHEDULER");
                v5_1.putExtra("task_id", p9);
                v5_1.putExtra("trigger_time", v3_1);
                String v8_1 = android.app.PendingIntent.getBroadcast(p8, p9.hashCode(), v5_1, 201326592);
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPendingIntents.put(p9, v8_1);
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sIntent.put(p9, v5_1);
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sCallbacks.put(p9, p12);
                v2_2.setExactAndAllowWhileIdle(0, v3_1, v8_1);
                com.elvishew.xlog.XLog$Log.i("AlarmScheduler", new StringBuilder("scheduleOneTime taskId: ").append(p9).append(" delayTime: ").append(p10).append(" triggerTime: ").append(v3_1).toString());
                return;
            } else {
                com.elvishew.xlog.XLog$Log.e("AlarmScheduler", " scheduleOneTime AlarmManager is null");
                return;
            }
        } else {
            com.elvishew.xlog.XLog$Log.e("AlarmScheduler", "scheduleOneTime Invalid parameters");
            return;
        }
    }

    public static void scheduleRepeat(android.content.Context p8, String p9, long p10, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p12)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler$$ExternalSyntheticLambda2 v7 = new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$$ExternalSyntheticLambda2;
        v7(p8, p9, p10, p12);
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sHandler.post(v7);
        return;
    }
}
