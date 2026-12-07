package com.yunke.dispatcher.api.base;
public class ReceiverManager {
    private static final String TAG = "ReceiverManager";
    private static final com.yunke.dispatcher.api.base.Singleton singleton;
    private final Object lock;
    private final java.util.Map map;

    static ReceiverManager()
    {
        com.yunke.dispatcher.api.base.ReceiverManager.singleton = new com.yunke.dispatcher.api.base.ReceiverManager$1();
        return;
    }

    private ReceiverManager()
    {
        this.map = new java.util.HashMap();
        this.lock = new Object();
        return;
    }

    synthetic ReceiverManager(com.yunke.dispatcher.api.base.a p1)
    {
        return;
    }

    public static com.yunke.dispatcher.api.base.ReceiverManager get()
    {
        return ((com.yunke.dispatcher.api.base.ReceiverManager) com.yunke.dispatcher.api.base.ReceiverManager.singleton.get());
    }

    public void register(android.content.Context p4, com.yunke.dispatcher.api.base.ReceiverConst$Type p5, com.yunke.dispatcher.api.base.ReceiverManager$ReceiveListener p6)
    {
        if (p6 != null) {
            try {
            } catch (String v4_7) {
                StringBuilder v6_2 = new StringBuilder();
                v6_2.append("register e: ");
                v6_2.append(v4_7);
                com.yunke.dispatcher.api.AssistLog.info("ReceiverManager", v6_2.toString());
            }
            if (!this.map.containsKey(p5)) {
                if (p4 != null) {
                    this.map.put(p5, new com.yunke.dispatcher.api.base.ReceiverManager$ReceiverDispatcher(p4.getApplicationContext(), p5));
                    String v1_2 = new StringBuilder();
                    v1_2.append("register type: ");
                    v1_2.append(p5);
                    com.yunke.dispatcher.api.AssistLog.info("ReceiverManager", v1_2.toString());
                }
            } else {
                if (this.map.get(p5) == null) {
                }
            }
            String v4_5 = ((com.yunke.dispatcher.api.base.ReceiverManager$ReceiverDispatcher) this.map.get(p5));
            if (v4_5 != null) {
                com.yunke.dispatcher.api.base.ReceiverManager$ReceiverDispatcher.a(v4_5, p6);
            }
            return;
        }
        return;
    }

    public void unregister(com.yunke.dispatcher.api.base.ReceiverManager$ReceiveListener p4)
    {
        if (p4 != null) {
            try {
            } catch (Throwable v4_2) {
                java.util.Iterator v1_2 = new StringBuilder();
                v1_2.append("unregister e: ");
                v1_2.append(v4_2);
                com.yunke.dispatcher.api.AssistLog.info("ReceiverManager", v1_2.toString());
            }
            java.util.Iterator v1_4 = this.map.entrySet().iterator();
            while (v1_4.hasNext()) {
                com.yunke.dispatcher.api.base.ReceiverManager$ReceiverDispatcher v2_3 = ((com.yunke.dispatcher.api.base.ReceiverManager$ReceiverDispatcher) ((java.util.Map$Entry) v1_4.next()).getValue());
                if (v2_3 != null) {
                    com.yunke.dispatcher.api.base.ReceiverManager$ReceiverDispatcher.b(v2_3, p4);
                }
            }
            return;
        }
        return;
    }
}
