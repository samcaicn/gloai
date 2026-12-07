package com.yunke.enterprise.service.common.systemcall;
public class PhoneCallStateListener extends android.content.BroadcastReceiver {
    private static final boolean ENABLE_STATE_LISTEN = True;
    private static final String TAG = "DeviceStatusMonitor:PhoneCallStateListener";
    private final java.util.concurrent.Executor MAIN_EXECUTOR;
    private final int STATE_OUTGOING;
    private final int TYPE_FROM_LISTENER;
    private final int TYPE_FROM_RECEIVER;
    private final android.content.Context mContext;
    private Integer sLastCallState;
    private final java.util.concurrent.atomic.AtomicBoolean sRegister;

    public PhoneCallStateListener(android.content.Context p3)
    {
        this.sRegister = new java.util.concurrent.atomic.AtomicBoolean(0);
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

    public static bridge synthetic void b(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener p1, String p2, int p3)
    {
        p1.onInnerCallStateChanged(p2, p3, 101);
        return;
    }

    private void bind2ListenAboveS(android.content.Context p6)
    {
        new com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$3(this);
        com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$4 v0_2 = new com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$4(this);
        android.telephony.TelephonyManager v1_2 = ((android.telephony.TelephonyManager) p6.getSystemService("phone"));
        java.util.Iterator v6_3 = ((android.telephony.SubscriptionManager) p6.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoList();
        if (v6_3 != null) {
            java.util.Iterator v6_4 = v6_3.iterator();
            while (v6_4.hasNext()) {
                String v2_2 = ((android.telephony.SubscriptionInfo) v6_4.next());
                androidx.core.view.b.q(v1_2.createForSubscriptionId(v2_2.getSubscriptionId()), this.MAIN_EXECUTOR, v0_2);
                String v3_3 = new StringBuilder("bind2ListenAboveS: ");
                v3_3.append(v2_2.getSubscriptionId());
                com.elvishew.xlog.XLog$Log.d("DeviceStatusMonitor:PhoneCallStateListener", v3_3.toString());
            }
            return;
        } else {
            return;
        }
    }

    private void bind2ListenCall(android.content.Context p6)
    {
        com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$2 v0_1 = new com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$2(this);
        android.telephony.TelephonyManager v1_2 = ((android.telephony.TelephonyManager) p6.getSystemService("phone"));
        java.util.Iterator v6_1 = ((android.telephony.SubscriptionManager) p6.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoList();
        if (v6_1 != null) {
            java.util.Iterator v6_2 = v6_1.iterator();
            while (v6_2.hasNext()) {
                String v2_2 = ((android.telephony.SubscriptionInfo) v6_2.next());
                v1_2.createForSubscriptionId(v2_2.getSubscriptionId()).listen(v0_1, 32);
                String v3_3 = new StringBuilder("bind2ListenCall: ");
                v3_3.append(v2_2.getSubscriptionId());
                com.elvishew.xlog.XLog$Log.d("DeviceStatusMonitor:PhoneCallStateListener", v3_3.toString());
            }
            return;
        } else {
            return;
        }
    }

    public static bridge synthetic void c(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener p0, android.content.Context p1)
    {
        p0.registerInner(p1);
        return;
    }

    private int getCallStatus()
    {
        android.telephony.TelephonyManager v0_2 = ((android.telephony.TelephonyManager) this.mContext.getSystemService("phone"));
        java.util.Iterator v1_1 = ((android.telephony.SubscriptionManager) this.mContext.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoList();
        int v2_0 = 0;
        if (v1_1 != null) {
            java.util.Iterator v1_2 = v1_1.iterator();
            while (v1_2.hasNext()) {
                int v3_4 = v0_2.createForSubscriptionId(((android.telephony.SubscriptionInfo) v1_2.next()).getSubscriptionId());
                if (v3_4 != 0) {
                    int v3_5 = v3_4.getCallState();
                    if (v3_5 != 0) {
                        v2_0 = v3_5;
                        break;
                    }
                }
            }
            return v2_0;
        } else {
            return 0;
        }
    }

    private android.telephony.TelephonyManager getTelManager(android.content.Context p2)
    {
        return ((android.telephony.TelephonyManager) p2.getSystemService("phone"));
    }

    private declared_synchronized void onInnerCallStateChanged(String p4, int p5, int p6)
    {
        try {
            int v4_2;
            StringBuilder v2_1 = new StringBuilder("LISTEN a call,STATE is ");
            v2_1.append(p5);
            v2_1.append(" ,PHONE number is ");
            v2_1.append(p4);
            v2_1.append(",TYPE  ");
        } catch (int v4_5) {
            throw v4_5;
        }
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

    private void registerInner(android.content.Context p3)
    {
        int v0_1 = new android.content.IntentFilter();
        v0_1.addAction("android.intent.action.NEW_OUTGOING_CALL");
        v0_1.addAction("android.intent.action.PHONE_STATE");
        v0_1.setPriority(2147483647);
        p3.registerReceiver(this, v0_1);
        this.getTelManager(p3);
        this.bind2ListenCall(p3);
        this.onInnerCallStateChanged(0, this.getCallStatus(), 101);
        return;
    }

    public int getStatus()
    {
        if (this.sLastCallState == null) {
            this.onInnerCallStateChanged(0, this.getCallStatus(), 101);
        }
        int v0_1;
        if (this.sLastCallState.intValue() != 0) {
            v0_1 = 1;
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }

    public void onCall()
    {
        return;
    }

    public void onIdleCall()
    {
        return;
    }

    public void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        String v0_0 = p5.getAction();
        if (!android.text.TextUtils.isEmpty(v0_0)) {
            v0_0.getClass();
            if (v0_0.equals("android.intent.action.PHONE_STATE")) {
                this.onInnerCallStateChanged(p5.getStringExtra("incoming_number"), this.getTelManager(p4).getCallState(), 102);
            } else {
                if (v0_0.equals("android.intent.action.NEW_OUTGOING_CALL")) {
                    this.onInnerCallStateChanged(p5.getStringExtra("android.intent.extra.PHONE_NUMBER"), 4, 102);
                }
            }
            return;
        } else {
            return;
        }
    }

    public void register(android.content.Context p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$1(this, p2));
        return;
    }
}
