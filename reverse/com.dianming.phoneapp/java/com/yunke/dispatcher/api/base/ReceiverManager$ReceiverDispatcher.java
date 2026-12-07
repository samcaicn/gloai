package com.yunke.dispatcher.api.base;
public class ReceiverManager$ReceiverDispatcher extends android.content.BroadcastReceiver {
    private final android.content.Context context;
    private boolean isRegister;
    private final java.util.List items;
    private final Object lock;
    private final com.yunke.dispatcher.api.base.ReceiverConst$Type type;

    public ReceiverManager$ReceiverDispatcher(android.content.Context p2, com.yunke.dispatcher.api.base.ReceiverConst$Type p3)
    {
        this.isRegister = 0;
        this.lock = new Object();
        this.items = new java.util.ArrayList();
        this.context = p2;
        this.type = p3;
        return;
    }

    static bridge synthetic void a(com.yunke.dispatcher.api.base.ReceiverManager$ReceiverDispatcher p0, com.yunke.dispatcher.api.base.ReceiverManager$ReceiveListener p1)
    {
        p0.add(p1);
        return;
    }

    private void add(com.yunke.dispatcher.api.base.ReceiverManager$ReceiveListener p4)
    {
        this.items.add(p4);
        if (!this.isRegister) {
            androidx.core.content.ContextCompat.registerReceiver(this.context, this, this.getIntentFilter(), 2);
            this.isRegister = 1;
            String v1_2 = new StringBuilder();
            v1_2.append("registerReceiver type: ");
            v1_2.append(this.type);
            com.yunke.dispatcher.api.AssistLog.info("ReceiverManager", v1_2.toString());
        }
        return;
    }

    static bridge synthetic void b(com.yunke.dispatcher.api.base.ReceiverManager$ReceiverDispatcher p0, com.yunke.dispatcher.api.base.ReceiverManager$ReceiveListener p1)
    {
        p0.remove(p1);
        return;
    }

    private java.util.List copyItems()
    {
        try {
            return new java.util.ArrayList(this.items);
        } catch (Throwable v1_2) {
            throw v1_2;
        }
    }

    private android.content.IntentFilter getIntentFilter()
    {
        android.content.IntentFilter v0_1 = new android.content.IntentFilter();
        com.yunke.dispatcher.api.base.ReceiverConst$Type v2 = this.type;
        if (com.yunke.dispatcher.api.base.ReceiverConst$Type.Battery != v2) {
            if (com.yunke.dispatcher.api.base.ReceiverConst$Type.PackageChange != v2) {
                if (com.yunke.dispatcher.api.base.ReceiverConst$Type.UserPresent != v2) {
                    if (com.yunke.dispatcher.api.base.ReceiverConst$Type.ConnectivityChange != v2) {
                        if (com.yunke.dispatcher.api.base.ReceiverConst$Type.ServiceReady != v2) {
                            if (com.yunke.dispatcher.api.base.ReceiverConst$Type.ScreenOnOff == v2) {
                                v0_1.addAction("android.intent.action.SCREEN_ON");
                                v0_1.addAction("android.intent.action.USER_PRESENT");
                                v0_1.addAction("android.intent.action.SCREEN_OFF");
                            }
                            return v0_1;
                        } else {
                            v0_1.addAction("com.yun.access.assist.process.start");
                            return v0_1;
                        }
                    } else {
                        v0_1.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                        return v0_1;
                    }
                } else {
                    v0_1.addAction("android.intent.action.USER_PRESENT");
                    return v0_1;
                }
            } else {
                v0_1.addAction("android.intent.action.PACKAGE_ADDED");
                v0_1.addAction("android.intent.action.PACKAGE_REPLACED");
                v0_1.addAction("android.intent.action.PACKAGE_REMOVED");
                v0_1.addDataScheme("package");
                return v0_1;
            }
        } else {
            v0_1.addAction("android.intent.action.BATTERY_CHANGED");
            v0_1.addAction("android.intent.action.BATTERY_LOW");
            v0_1.addAction("android.intent.action.BATTERY_OKAY");
            v0_1.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            v0_1.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
            return v0_1;
        }
    }

    private void remove(com.yunke.dispatcher.api.base.ReceiverManager$ReceiveListener p4)
    {
        this.items.remove(p4);
        if (this.items.isEmpty()) {
            this.context.unregisterReceiver(this);
            this.isRegister = 0;
            String v1_2 = new StringBuilder();
            v1_2.append("unregisterReceiver type: ");
            v1_2.append(this.type);
            com.yunke.dispatcher.api.AssistLog.info("ReceiverManager", v1_2.toString());
        }
        return;
    }

    public void onReceive(android.content.Context p6, android.content.Intent p7)
    {
        String v0 = p7.getAction();
        if (v0 != null) {
            java.util.Iterator v1_1 = this.copyItems().iterator();
            while (v1_1.hasNext()) {
                String v2_1 = ((com.yunke.dispatcher.api.base.ReceiverManager$ReceiveListener) v1_1.next());
                if (v2_1 != null) {
                    try {
                        v2_1.onReceive(p6, this.type, v0, p7);
                    } catch (String v2_2) {
                        String v3_2 = new StringBuilder();
                        v3_2.append("onReceive e: ");
                        v3_2.append(v2_2);
                        com.yunke.dispatcher.api.AssistLog.info("ReceiverManager", v3_2.toString());
                    }
                }
            }
        }
        return;
    }
}
