package com.yunke.enterprise.service.common.manager;
public class ReceiverManager {
    private static final String TAG = "ReceiverManager";
    private static final Object lock;
    private static final com.yunke.enterprise.service.common.Singleton singleton;
    private final java.util.Map map;

    static ReceiverManager()
    {
        com.yunke.enterprise.service.common.manager.ReceiverManager.lock = new Object();
        com.yunke.enterprise.service.common.manager.ReceiverManager.singleton = new com.yunke.enterprise.service.common.manager.ReceiverManager$1();
        return;
    }

    private ReceiverManager()
    {
        this.map = new java.util.HashMap();
        return;
    }

    synthetic ReceiverManager(com.yunke.enterprise.service.common.manager.ReceiverManager-IA p1)
    {
        return;
    }

    public static com.yunke.enterprise.service.common.manager.ReceiverManager get()
    {
        return ((com.yunke.enterprise.service.common.manager.ReceiverManager) com.yunke.enterprise.service.common.manager.ReceiverManager.singleton.get());
    }

    public void register(android.content.Context p5, com.yunke.enterprise.service.common.constant.ReceiverConst$Type p6, com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener p7)
    {
        try {
            if (((!this.map.containsKey(p6)) || (this.map.get(p6) == null)) && (p5 != null)) {
                this.map.put(p6, new com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher(p5.getApplicationContext(), p6));
                com.yunke.enterprise.service.common.YLog.i("ReceiverManager", new StringBuilder("register type: ").append(p6).toString());
            }
        } catch (String v5_6) {
            throw v5_6;
        }
        String v5_5 = ((com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher) this.map.get(p6));
        if (v5_5 != null) {
            com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher.-$$Nest$madd(v5_5, p7);
        }
        return;
    }

    public void unregister(com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener p4)
    {
        if (p4 != null) {
            try {
                java.util.Iterator v1_2 = this.map.entrySet().iterator();
            } catch (Throwable v4_1) {
                throw v4_1;
            }
            while (v1_2.hasNext()) {
                com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher v2_3 = ((com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher) ((java.util.Map$Entry) v1_2.next()).getValue());
                if (v2_3 != null) {
                    com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiverDispatcher.-$$Nest$mremove(v2_3, p4);
                }
            }
            return;
        } else {
            return;
        }
    }
}
