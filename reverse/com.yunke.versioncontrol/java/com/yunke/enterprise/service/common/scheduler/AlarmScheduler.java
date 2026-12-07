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

    public static synthetic void a(android.content.Context p0)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.lambda$resetAlarmTask$5(p0);
        return;
    }

    public static synthetic void b(android.content.Context p0, String p1)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.lambda$init$0(p0, p1);
        return;
    }

    public static synthetic void c(android.content.Context p0, String p1, long p2, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p4)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.lambda$scheduleRepeat$3(p0, p1, p2, p4);
        return;
    }

    private static void cancelAllTasks(android.content.Context p3)
    {
        if (p3 != null) {
            String v1_5 = com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPendingIntents.keySet().iterator();
            while (v1_5.hasNext()) {
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.cancelTaskInner(p3, ((String) v1_5.next()));
            }
            com.elvishew.xlog.XLog$Log.d("AlarmScheduler", "cancelAllTasks end");
            return;
        }
        return;
    }

    public static void cancelTask(android.content.Context p2, String p3)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sHandler.post(new com.yunke.enterprise.service.common.scheduler.d(p2, p3));
        return;
    }

    private static void cancelTaskInner(android.content.Context p4, String p5)
    {
        if ((p4 != null) && (p5 != null)) {
            android.app.PendingIntent v2_2 = ((android.app.PendingIntent) com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPendingIntents.remove(p5));
            if (v2_2 != null) {
                String v4_2 = ((android.app.AlarmManager) p4.getSystemService("alarm"));
                if (v4_2 != null) {
                    v4_2.cancel(v2_2);
                    v2_2.cancel();
                }
            }
            com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sIntent.remove(p5);
            com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sCallbacks.remove(p5);
            com.elvishew.xlog.XLog$Log.d("AlarmScheduler", "cancelTask: ".concat(p5));
            return;
        }
        return;
    }

    public static synthetic void d(String p0, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p1)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.lambda$onDelayTaskTriggered$1(p0, p1);
        return;
    }

    public static synthetic void e(android.content.Context p0, String p1)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.lambda$cancelTask$6(p0, p1);
        return;
    }

    public static synthetic void f(android.content.Context p0, String p1, long p2, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p4)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.lambda$scheduleOneTime$2(p0, p1, p2, p4);
        return;
    }

    public static synthetic void g(android.content.Context p0, String p1, android.content.Intent p2)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.lambda$resetAlarmTask$4(p0, p1, p2);
        return;
    }

    public static int getTaskCount()
    {
        return com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPendingIntents.size();
    }

    public static synthetic void h(android.content.Context p0)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.lambda$release$7(p0);
        return;
    }

    public static boolean hasTask(String p1)
    {
        return com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPendingIntents.containsKey(p1);
    }

    public static bridge synthetic java.util.HashMap i()
    {
        return com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sCallbacks;
    }

    private static void init(android.content.Context p4)
    {
        try {
            if (com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sDelayTaskReceiver == null) {
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sDelayTaskReceiver = new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$1();
                com.yunke.enterprise.service.common.phone.PhoneStateListenerManager v1_4 = new android.content.IntentFilter();
                v1_4.addAction("com.yunke.enterprise.ALARM_SCHEDULER");
                D.j.g(p4, com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sDelayTaskReceiver, v1_4, 4);
            }
            try {
                if (com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPhoneStateListener == null) {
                    com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPhoneStateListener = new com.yunke.enterprise.service.common.scheduler.c(p4);
                    com.yunke.enterprise.service.common.phone.PhoneStateListenerManager.getInstance().addListener(p4, com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sPhoneStateListener);
                }
            } catch (Exception v4_1) {
                com.yunke.enterprise.service.common.phone.PhoneStateListenerManager v1_7 = new StringBuilder("init sPhoneStateListener err: ");
                v1_7.append(v4_1);
                com.elvishew.xlog.XLog$Log.e("AlarmScheduler", v1_7.toString(), v4_1);
            }
            return;
        } catch (com.yunke.enterprise.service.common.phone.PhoneStateListenerManager v1_9) {
            com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$PhoneStateListener v2_5 = new StringBuilder("init sDelayTaskReceiver err: ");
            v2_5.append(v1_9);
            com.elvishew.xlog.XLog$Log.e("AlarmScheduler", v2_5.toString(), v1_9);
        }
    }

    public static bridge synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread j()
    {
        return com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sHandler;
    }

    public static bridge synthetic void k(android.content.Context p0, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p1, String p2)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.onDelayTaskTriggered(p0, p1, p2);
        return;
    }

    public static bridge synthetic void l(android.content.Context p0, String p1, long p2, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p4)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTimeInner(p0, p1, p2, p4);
        return;
    }

    private static synthetic void lambda$cancelTask$6(android.content.Context p0, String p1)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.cancelTaskInner(p0, p1);
        return;
    }

    private static synthetic void lambda$init$0(android.content.Context p1, String p2)
    {
        if (android.text.TextUtils.equals("SCREEN_ON", p2)) {
            com.elvishew.xlog.XLog$Log.d("AlarmScheduler", "onPhoneStateChanged screen on");
            com.yunke.enterprise.service.common.scheduler.AlarmScheduler.resetAlarmTask(p1);
        }
        return;
    }

    private static synthetic void lambda$onDelayTaskTriggered$1(String p3, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p4)
    {
        try {
            String v2_2 = new StringBuilder("onDelayTaskTriggered execute taskId: ");
            v2_2.append(p3);
            com.elvishew.xlog.XLog$Log.d("AlarmScheduler", v2_2.toString());
            p4.onDelayTaskTriggered(p3);
            return;
        } catch (Exception v4_1) {
            StringBuilder v1_2 = new StringBuilder("onDelayTaskTriggered Error executing task callback for task: ");
            v1_2.append(p3);
            com.elvishew.xlog.XLog$Log.e("AlarmScheduler", v1_2.toString(), v4_1);
            return;
        }
    }

    private static synthetic void lambda$release$7(android.content.Context p4)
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

    private static synthetic void lambda$resetAlarmTask$4(android.content.Context p8, String p9, android.content.Intent p10)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback v0_2 = ((com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback) com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sCallbacks.get(p9));
        if (v0_2 != null) {
            long v4_0 = (p10.getLongExtra("trigger_time", 0) - System.currentTimeMillis());
            String v10_2 = new StringBuilder("resetAlarmTask taskId: ");
            v10_2.append(p9);
            v10_2.append(" diffTime: ");
            v10_2.append(v4_0);
            com.elvishew.xlog.XLog$Log.i("AlarmScheduler", v10_2.toString());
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

    private static synthetic void lambda$resetAlarmTask$5(android.content.Context p4)
    {
        try {
            String v2_4 = new StringBuilder("resetAlarmTask start task size: ");
            String v1_6 = com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sIntent;
            v2_4.append(v1_6.size());
            com.elvishew.xlog.XLog$Log.d("AlarmScheduler", v2_4.toString());
            new java.util.HashMap(v1_6).forEach(new cn.hutool.core.map.d(p4, 1));
            return;
        } catch (Exception v4_1) {
            String v1_4 = new StringBuilder("resetAlarmTask err: ");
            v1_4.append(v4_1);
            com.elvishew.xlog.XLog$Log.e("AlarmScheduler", v1_4.toString(), v4_1);
            return;
        }
    }

    private static synthetic void lambda$scheduleOneTime$2(android.content.Context p0, String p1, long p2, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p4)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTimeInner(p0, p1, p2, p4);
        return;
    }

    private static synthetic void lambda$scheduleRepeat$3(android.content.Context p6, String p7, long p8, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p10)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTimeInner(p6, p7, p8, new com.yunke.enterprise.service.common.scheduler.AlarmScheduler$2(p10, p6, p7, p8));
        return;
    }

    private static void onDelayTaskTriggered(android.content.Context p2, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p3, String p4)
    {
        if (p3 != null) {
            com.yunke.enterprise.service.common.scheduler.AlarmScheduler.cancelTaskInner(p2, p4);
            new Thread(new com.yunke.enterprise.service.common.scheduler.d(p4, 2, p3)).start();
            return;
        } else {
            return;
        }
    }

    public static void release(android.content.Context p3)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sHandler.post(new com.yunke.enterprise.service.common.scheduler.b(p3, 1));
        return;
    }

    private static void resetAlarmTask(android.content.Context p3)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sHandler.post(new com.yunke.enterprise.service.common.scheduler.b(p3, 0));
        return;
    }

    public static void scheduleOneTime(android.content.Context p8, String p9, long p10, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p12)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sHandler.post(new com.yunke.enterprise.service.common.scheduler.a(p8, p9, p10, p12, 1));
        return;
    }

    private static void scheduleOneTimeInner(android.content.Context p8, String p9, long p10, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p12)
    {
        if ((p8 != null) && ((p9 != null) && ((p12 != 0) && (p10 >= 0)))) {
            com.yunke.enterprise.service.common.scheduler.AlarmScheduler.init(p8);
            com.yunke.enterprise.service.common.scheduler.AlarmScheduler.cancelTaskInner(p8, p9);
            android.app.AlarmManager v2_2 = ((android.app.AlarmManager) p8.getSystemService("alarm"));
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
                String v8_3 = new StringBuilder("scheduleOneTime taskId: ");
                v8_3.append(p9);
                v8_3.append(" delayTime: ");
                v8_3.append(p10);
                v8_3.append(" triggerTime: ");
                v8_3.append(v3_1);
                com.elvishew.xlog.XLog$Log.i("AlarmScheduler", v8_3.toString());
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
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.sHandler.post(new com.yunke.enterprise.service.common.scheduler.a(p8, p9, p10, p12, 0));
        return;
    }
}
