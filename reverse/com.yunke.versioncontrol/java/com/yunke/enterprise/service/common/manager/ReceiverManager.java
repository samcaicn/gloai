package com.yunke.enterprise.service.common.manager;
public class ReceiverManager {
    private static final String TAG = "ReceiverManager";
    private static final com.yunke.enterprise.service.common.Singleton singleton;
    private final Object lock;
    private volatile android.os.Handler mThread;
    private final java.util.Map map;

    static ReceiverManager()
    {
        com.yunke.enterprise.service.common.manager.ReceiverManager.singleton = new com.yunke.enterprise.service.common.manager.ReceiverManager$1();
        return;
    }

    private ReceiverManager()
    {
        this.map = new java.util.HashMap();
        this.lock = new Object();
        return;
    }

    public synthetic ReceiverManager(int p1)
    {
        return;
    }

    public static bridge synthetic android.os.Handler a(com.yunke.enterprise.service.common.manager.ReceiverManager p0)
    {
        return p0.getHandler();
    }

    public static com.yunke.enterprise.service.common.manager.ReceiverManager get()
    {
        return ((com.yunke.enterprise.service.common.manager.ReceiverManager) com.yunke.enterprise.service.common.manager.ReceiverManager.singleton.get());
    }

    private android.os.Handler getHandler()
    {
        if (this.mThread == null) {
            if (this.mThread == null) {
                android.os.Looper v0_6 = new android.os.HandlerThread("ReceiverManager");
                v0_6.start();
                this.mThread = new android.os.Handler(v0_6.getLooper());
            }
        }
        return this.mThread;
    }

    public void register(android.content.Context p5, com.yunke.enterprise.service.common.constant.ReceiverConst$Type p6, com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener p7)
    {
        if (p7 != null) {
            try {
            } catch (String v5_7) {
                StringBuilder v7_2 = new StringBuilder("register e: ");
                v7_2.append(v5_7);
                com.yunke.enterprise.service.common.YLog.e("ReceiverManager", v7_2.toString());
            }
            if (!this.map.containsKey(p6)) {
                if (p5 != null) {
                    this.map.put(p6, new com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher(p5.getApplicationContext(), p6));
                    StringBuilder v2_2 = new StringBuilder("register type: ");
                    v2_2.append(p6);
                    com.yunke.enterprise.service.common.YLog.i("ReceiverManager", v2_2.toString());
                }
            } else {
                if (this.map.get(p6) == null) {
                }
            }
            String v5_5 = ((com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher) this.map.get(p6));
            if (v5_5 != null) {
                com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher.c(v5_5, p7);
            }
            return;
        }
        return;
    }

    public void unregister(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener p4)
    {
        if (p4 != null) {
            try {
            } catch (Throwable v4_2) {
                java.util.Iterator v1_2 = new StringBuilder("unregister e: ");
                v1_2.append(v4_2);
                com.yunke.enterprise.service.common.YLog.e("ReceiverManager", v1_2.toString());
            }
            java.util.Iterator v1_4 = this.map.entrySet().iterator();
            while (v1_4.hasNext()) {
                com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher v2_3 = ((com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher) ((java.util.Map$Entry) v1_4.next()).getValue());
                if (v2_3 != null) {
                    com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher.e(v2_3, p4);
                }
            }
            return;
        }
        return;
    }
}
