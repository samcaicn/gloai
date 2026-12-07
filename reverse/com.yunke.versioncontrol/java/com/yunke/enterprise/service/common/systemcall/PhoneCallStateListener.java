package com.yunke.enterprise.service.common.systemcall;
public class PhoneCallStateListener extends android.content.BroadcastReceiver {
    private static final boolean ENABLE_STATE_LISTEN = True;
    private static final String TAG = "DeviceStatusMonitor:PhoneCallStateListener";
    private final java.util.concurrent.Executor MAIN_EXECUTOR;
    private final int STATE_OUTGOING;
    private final int TYPE_FROM_LISTENER;
    private final int TYPE_FROM_RECEIVER;
    private final java.util.List mBoundTelephonyManagers;
    private final android.content.Context mContext;
    private android.telephony.PhoneStateListener mPhoneStateListener;
    private Integer sLastCallState;
    private final java.util.concurrent.atomic.AtomicBoolean sRegister;

    public PhoneCallStateListener(android.content.Context p3)
    {
        this.sRegister = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.mBoundTelephonyManagers = new java.util.ArrayList();
        this.MAIN_EXECUTOR = new com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$MainExecutor(0);
        this.STATE_OUTGOING = 4;
        this.TYPE_FROM_LISTENER = 101;
        this.TYPE_FROM_RECEIVER = 102;
        this.mContext = p3;
        return;
    }

    public static bridge synthetic java.util.concurrent.atomic.AtomicBoolean a(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener p0)
    {
        return p0.sRegister;
    }

    public static bridge synthetic int b(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener p0)
    {
        return p0.getCallStatus();
    }

    private void bind2ListenAboveS(android.content.Context p6)
    {
        new com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$4(this);
        com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$5 v0_2 = new com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$5(this);
        android.telephony.TelephonyManager v1_2 = ((android.telephony.TelephonyManager) p6.getSystemService("phone"));
        java.util.Iterator v6_3 = ((android.telephony.SubscriptionManager) p6.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoList();
        if (v6_3 != null) {
            java.util.Iterator v6_4 = v6_3.iterator();
            while (v6_4.hasNext()) {
                String v2_2 = ((android.telephony.SubscriptionInfo) v6_4.next());
                P.d.g(v1_2.createForSubscriptionId(v2_2.getSubscriptionId()), this.MAIN_EXECUTOR, v0_2);
                String v3_3 = new StringBuilder("bind2ListenAboveS: ");
                v3_3.append(v2_2.getSubscriptionId());
                com.elvishew.xlog.XLog$Log.d("DeviceStatusMonitor:PhoneCallStateListener", v3_3.toString());
            }
        }
        return;
    }

    private void bind2ListenCall(android.content.Context p7)
    {
        com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$3 v1_1 = new com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$3(this);
        this.mPhoneStateListener = v1_1;
        android.telephony.TelephonyManager v2_2 = ((android.telephony.TelephonyManager) p7.getSystemService("phone"));
        java.util.Iterator v7_2 = ((android.telephony.SubscriptionManager) p7.getSystemService("telephony_subscription_service"));
        if ((v2_2 != null) && (v7_2 != null)) {
            java.util.Iterator v7_3 = v7_2.getActiveSubscriptionInfoList();
            if (v7_3 != null) {
                java.util.Iterator v7_4 = v7_3.iterator();
                while (v7_4.hasNext()) {
                    String v3_2 = ((android.telephony.SubscriptionInfo) v7_4.next());
                    try {
                        StringBuilder v4_1 = v2_2.createForSubscriptionId(v3_2.getSubscriptionId());
                    } catch (String v3_5) {
                        com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:PhoneCallStateListener", "bind2ListenCall listen cause error ", v3_5);
                    }
                    if (v4_1 != null) {
                        v4_1.listen(v1_1, 32);
                        this.mBoundTelephonyManagers.add(v4_1);
                        StringBuilder v4_3 = new StringBuilder();
                        v4_3.append("bind2ListenCall: ");
                        v4_3.append(v3_2.getSubscriptionId());
                        com.elvishew.xlog.XLog$Log.d("DeviceStatusMonitor:PhoneCallStateListener", v4_3.toString());
                    } else {
                    }
                }
            }
        }
        return;
    }

    public static bridge synthetic void c(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener p0, android.content.Context p1)
    {
        p0.registerInner(p1);
        return;
    }

    public static bridge synthetic void d(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener p0, android.content.Context p1)
    {
        p0.unregisterInner(p1);
        return;
    }

    public static bridge synthetic void e(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener p1, String p2, int p3)
    {
        p1.updateStatus(p2, p3, 101);
        return;
    }

    private int getCallStatus()
    {
        try {
            int v0_4 = ((android.telephony.TelephonyManager) this.mContext.getSystemService("phone"));
            java.util.Iterator v1_6 = ((android.telephony.SubscriptionManager) this.mContext.getSystemService("telephony_subscription_service"));
        } catch (int v0_2) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:PhoneCallStateListener", "getCallStatus cause error ", v0_2);
            return 0;
        }
        if (v0_4 == 0) {
            return 0;
        } else {
            if (v1_6 != null) {
                java.util.Iterator v1_1 = v1_6.getActiveSubscriptionInfoList();
                if (v1_1 != null) {
                    java.util.Iterator v1_2 = v1_1.iterator();
                    while (v1_2.hasNext()) {
                        int v2_4 = v0_4.createForSubscriptionId(((android.telephony.SubscriptionInfo) v1_2.next()).getSubscriptionId());
                        if (v2_4 != 0) {
                            int v2_5 = v2_4.getCallState();
                            if (v2_5 != 0) {
                                return v2_5;
                            }
                        } else {
                        }
                    }
                    return 0;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
    }

    private android.telephony.TelephonyManager getTelManager(android.content.Context p2)
    {
        return ((android.telephony.TelephonyManager) p2.getSystemService("phone"));
    }

    private void registerInner(android.content.Context p4)
    {
        try {
            String v1_3 = new android.content.IntentFilter();
            v1_3.addAction("android.intent.action.NEW_OUTGOING_CALL");
            v1_3.addAction("android.intent.action.PHONE_STATE");
            v1_3.setPriority(2147483647);
            p4.registerReceiver(this, v1_3);
            try {
                this.bind2ListenCall(p4);
            } catch (Throwable v4_1) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:PhoneCallStateListener", "registerInner bind2ListenCall cause error ", v4_1);
            }
            return;
        } catch (String v1_1) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:PhoneCallStateListener", "registerInner registerReceiver cause error ", v1_1);
        }
    }

    private void unregisterInner(android.content.Context p5)
    {
        if (this.mPhoneStateListener != null) {
            int v0_3 = this.mBoundTelephonyManagers.iterator();
            while (v0_3.hasNext()) {
                try {
                    ((android.telephony.TelephonyManager) v0_3.next()).listen(this.mPhoneStateListener, 0);
                } catch (Throwable v1_2) {
                    com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:PhoneCallStateListener", "unregisterInner listen NONE cause error ", v1_2);
                }
            }
            this.mBoundTelephonyManagers.clear();
            this.mPhoneStateListener = 0;
        }
        try {
            p5.unregisterReceiver(this);
        } catch (Throwable) {
        }
        return;
    }

    private declared_synchronized void updateStatus(String p4, int p5, int p6)
    {
        int v4_2;
        StringBuilder v2_1 = new StringBuilder("LISTEN a call,STATE is ");
        v2_1.append(p5);
        v2_1.append(" ,PHONE number is ");
        v2_1.append(p4);
        v2_1.append(",TYPE  ");
        if (p6 != 101) {
            v4_2 = "RECEIVER ";
        } else {
            v4_2 = "LISTENER";
        }
        v2_1.append(v4_2);
        com.elvishew.xlog.XLog$Log.d("DeviceStatusMonitor:PhoneCallStateListener", v2_1.toString());
        int v4_4 = this.getCallStatus();
        Integer v5_1 = this.sLastCallState;
        if ((v5_1 == null) || (v4_4 != v5_1.intValue())) {
            this.sLastCallState = Integer.valueOf(v4_4);
            if (v4_4 != 0) {
                this.onCall();
            } else {
                this.onIdleCall();
            }
        }
        return;
    }

    public com.yunke.enterprise.service.common.performance.DeviceStatus getStatus()
    {
        if (this.sLastCallState == null) {
            this.sLastCallState = Integer.valueOf(this.getCallStatus());
        }
        if (this.sLastCallState.intValue() != 0) {
            return com.yunke.enterprise.service.common.performance.DeviceStatus.CALL_IN_CALL;
        } else {
            return com.yunke.enterprise.service.common.performance.DeviceStatus.CALL_IDLE;
        }
    }

    public void onCall()
    {
        return;
    }

    public void onIdleCall()
    {
        return;
    }

    public void onReceive(android.content.Context p6, android.content.Intent p7)
    {
        if (p7 != 0) {
            String v0_2 = p7.getAction();
            if (!android.text.TextUtils.isEmpty(v0_2)) {
                String v0_1;
                int v1_4 = v0_2.hashCode();
                int v3 = 0;
                if (v1_4 == -1326089125) {
                    if (!v0_2.equals("android.intent.action.PHONE_STATE")) {
                        v0_1 = -1;
                    } else {
                        v0_1 = 0;
                    }
                } else {
                    if (v1_4 == 1901012141) {
                        if (!v0_2.equals("android.intent.action.NEW_OUTGOING_CALL")) {
                        } else {
                            v0_1 = 1;
                        }
                    } else {
                    }
                }
                if (v0_1 == null) {
                    int v7_1 = p7.getStringExtra("incoming_number");
                    String v6_1 = this.getTelManager(p6);
                    if (v6_1 != null) {
                        v3 = v6_1.getCallState();
                    }
                    this.updateStatus(v7_1, v3, 102);
                    return;
                } else {
                    if (v0_1 == 1) {
                        this.updateStatus(p7.getStringExtra("android.intent.extra.PHONE_NUMBER"), 4, 102);
                        return;
                    } else {
                    }
                }
            } else {
            }
        }
        return;
    }

    public void register(android.content.Context p2)
    {
        this.register(p2, 1);
        return;
    }

    public void register(android.content.Context p2, boolean p3)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$1(this, p2, p3));
        return;
    }

    public void unregister(android.content.Context p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$2(this, p2));
        return;
    }
}
