package com.yunke.enterprise.service.common.manager;
public class ReceiverManager$ReceiverDispatcher {
    private android.content.BroadcastReceiver broadcastReceiver;
    private android.database.ContentObserver contentObserver;
    private final android.content.Context context;
    private boolean isRegister;
    private final java.util.List items;
    private final Object lock;
    private final com.yunke.enterprise.service.common.constant.ReceiverConst$Type type;

    public ReceiverManager$ReceiverDispatcher(android.content.Context p2, com.yunke.enterprise.service.common.constant.ReceiverConst$Type p3)
    {
        this.isRegister = 0;
        this.lock = new Object();
        this.items = new java.util.ArrayList();
        this.context = p2;
        this.type = p3;
        return;
    }

    public static bridge synthetic android.content.Context a(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher p0)
    {
        return p0.context;
    }

    private void add(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener p8)
    {
        this.items.add(p8);
        if (!this.isRegister) {
            if (this.type.getTypeInt() != 0) {
                if (this.type.getTypeInt() == 1) {
                    this.contentObserver = this.createContentObserver();
                }
            } else {
                this.broadcastReceiver = this.createBroadcastReceiver();
            }
            String v8_5 = this.broadcastReceiver;
            if (v8_5 != null) {
                D.j.g(this.context, v8_5, this.getIntentFilter(), 2);
                StringBuilder v4_2 = new StringBuilder("registerReceiver type: ");
                v4_2.append(this.type);
                com.yunke.enterprise.service.common.YLog.i("ReceiverManager", v4_2.toString());
            }
            if (this.contentObserver != null) {
                String v8_8 = this.getUriFor();
                if (v8_8 != null) {
                    this.context.getContentResolver().registerContentObserver(v8_8, 0, this.contentObserver);
                    StringBuilder v4_5 = new StringBuilder("registerContentObserver uri: ");
                    v4_5.append(v8_8);
                    v4_5.append(" type: ");
                    v4_5.append(this.type);
                    com.yunke.enterprise.service.common.YLog.i("ReceiverManager", v4_5.toString());
                } else {
                    com.yunke.enterprise.service.common.YLog.i("ReceiverManager", "registerContentObserver error uri is null");
                    return;
                }
            }
            this.isRegister = 1;
            return;
        } else {
            return;
        }
    }

    public static bridge synthetic com.yunke.enterprise.service.common.constant.ReceiverConst$Type b(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher p0)
    {
        return p0.type;
    }

    public static bridge synthetic void c(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher p0, com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener p1)
    {
        p0.add(p1);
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

    private android.content.BroadcastReceiver createBroadcastReceiver()
    {
        return new com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher$1(this);
    }

    private android.database.ContentObserver createContentObserver()
    {
        return new com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher$2(this, com.yunke.enterprise.service.common.manager.ReceiverManager.a(com.yunke.enterprise.service.common.manager.ReceiverManager.get()));
    }

    public static bridge synthetic void d(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher p0, android.content.Context p1, com.yunke.enterprise.service.common.constant.ReceiverConst$Type p2, String p3, android.content.Intent p4)
    {
        p0.onDataChange(p1, p2, p3, p4);
        return;
    }

    public static bridge synthetic void e(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher p0, com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener p1)
    {
        p0.remove(p1);
        return;
    }

    private android.content.IntentFilter getIntentFilter()
    {
        android.content.IntentFilter v0_1 = new android.content.IntentFilter();
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type v2 = this.type;
        if (com.yunke.enterprise.service.common.constant.ReceiverConst$Type.Battery != v2) {
            if (com.yunke.enterprise.service.common.constant.ReceiverConst$Type.PackageChange != v2) {
                if (com.yunke.enterprise.service.common.constant.ReceiverConst$Type.UserPresent != v2) {
                    if (com.yunke.enterprise.service.common.constant.ReceiverConst$Type.ConnectivityChange == v2) {
                        v0_1.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    }
                    return v0_1;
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

    private android.net.Uri getUriFor()
    {
        com.yunke.enterprise.service.common.constant.ReceiverConst$Type v1 = this.type;
        if (com.yunke.enterprise.service.common.constant.ReceiverConst$Type.InputMethodSettings != v1) {
            if (com.yunke.enterprise.service.common.constant.ReceiverConst$Type.InputMethodEnabled != v1) {
                return 0;
            } else {
                return android.provider.Settings$Secure.getUriFor("enabled_input_methods");
            }
        } else {
            return android.provider.Settings$Secure.getUriFor("default_input_method");
        }
    }

    private void onDataChange(android.content.Context p5, com.yunke.enterprise.service.common.constant.ReceiverConst$Type p6, String p7, android.content.Intent p8)
    {
        java.util.Iterator v0_1 = this.copyItems().iterator();
        while (v0_1.hasNext()) {
            String v1_0 = ((com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener) v0_1.next());
            if (v1_0 != null) {
                try {
                    v1_0.onReceive(p5, p6, p7, p8);
                } catch (String v1_1) {
                    String v2_1 = new StringBuilder("onReceive e: ");
                    v2_1.append(v1_1);
                    com.yunke.enterprise.service.common.YLog.e("ReceiverManager", v2_1.toString());
                }
            }
        }
        return;
    }

    private void remove(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener p5)
    {
        this.items.remove(p5);
        if (this.items.isEmpty()) {
            int v5_10 = this.broadcastReceiver;
            if (v5_10 != 0) {
                this.context.unregisterReceiver(v5_10);
                StringBuilder v3_2 = new StringBuilder("unregisterReceiver type: ");
                v3_2.append(this.type);
                com.yunke.enterprise.service.common.YLog.i("ReceiverManager", v3_2.toString());
            }
            if (this.contentObserver != null) {
                this.context.getContentResolver().unregisterContentObserver(this.contentObserver);
                StringBuilder v1_5 = new StringBuilder("unregisterContentObserver type: ");
                v1_5.append(this.type);
                com.yunke.enterprise.service.common.YLog.i("ReceiverManager", v1_5.toString());
            }
            this.isRegister = 0;
            return;
        } else {
            return;
        }
    }
}
