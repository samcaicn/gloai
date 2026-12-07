package com.yunke.enterprise.service.common.manager;
public class ReceiverManager$ReceiverDispatcher extends android.content.BroadcastReceiver {
    private static final Object lock;
    private final android.content.Context context;
    private boolean isRegister;
    private final java.util.List items;
    private final com.yunke.enterprise.service.common.constant.ReceiverConst$Type type;

    static bridge synthetic void -$$Nest$madd(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher p0, com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener p1)
    {
        p0.add(p1);
        return;
    }

    static bridge synthetic void -$$Nest$mremove(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher p0, com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener p1)
    {
        p0.remove(p1);
        return;
    }

    static ReceiverManager$ReceiverDispatcher()
    {
        com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher.lock = new Object();
        return;
    }

    public ReceiverManager$ReceiverDispatcher(android.content.Context p2, com.yunke.enterprise.service.common.constant.ReceiverConst$Type p3)
    {
        this.isRegister = 0;
        this.items = new java.util.ArrayList();
        this.context = p2;
        this.type = p3;
        return;
    }

    private void add(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener p5)
    {
        try {
            this.items.add(p5);
        } catch (String v5_4) {
            throw v5_4;
        }
        if (!this.isRegister) {
            if (android.os.Build$VERSION.SDK_INT < 33) {
                this.context.registerReceiver(this, this.getIntentFilter());
            } else {
                this.context.registerReceiver(this, this.getIntentFilter(), 4);
            }
            this.isRegister = 1;
            com.yunke.enterprise.service.common.YLog.i("ReceiverManager", new StringBuilder("registerReceiver type: ").append(this.type).toString());
        }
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
        if (com.yunke.enterprise.service.common.constant.ReceiverConst$Type.Battery != this.type) {
            if (com.yunke.enterprise.service.common.constant.ReceiverConst$Type.PackageChange != this.type) {
                if (com.yunke.enterprise.service.common.constant.ReceiverConst$Type.UserPresent == this.type) {
                    v0_1.addAction("android.intent.action.USER_PRESENT");
                }
                return v0_1;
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

    private void remove(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener p4)
    {
        try {
            this.items.remove(p4);
        } catch (String v4_3) {
            throw v4_3;
        }
        if (this.items.isEmpty()) {
            this.context.unregisterReceiver(this);
            this.isRegister = 0;
            com.yunke.enterprise.service.common.YLog.i("ReceiverManager", new StringBuilder("unregisterReceiver type: ").append(this.type).toString());
        }
        return;
    }

    public void onReceive(android.content.Context p5, android.content.Intent p6)
    {
        String v0 = p6.getAction();
        if (v0 != null) {
            java.util.Iterator v1_1 = this.copyItems().iterator();
            while (v1_1.hasNext()) {
                com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener v2_1 = ((com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener) v1_1.next());
                if (v2_1 != null) {
                    v2_1.onReceive(p5, this.type, v0, p6);
                }
            }
        }
        return;
    }
}
