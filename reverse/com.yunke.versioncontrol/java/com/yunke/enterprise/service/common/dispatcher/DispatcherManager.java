package com.yunke.enterprise.service.common.dispatcher;
public class DispatcherManager {
    private static final String TAG = "DispatcherManager";
    private static volatile com.yunke.enterprise.service.common.dispatcher.DispatcherManager instance;
    private final java.util.List dispatchers;
    private final android.os.Handler mHandler;

    private DispatcherManager()
    {
        this.dispatchers = new java.util.ArrayList();
        android.os.Looper v0_4 = new android.os.HandlerThread("Dispatcher-Thread");
        v0_4.start();
        this.mHandler = new android.os.Handler(v0_4.getLooper());
        return;
    }

    public static synthetic void a(com.yunke.enterprise.service.common.dispatcher.DispatcherManager p0, android.app.Application p1)
    {
        p0.lambda$performOnCreate$0(p1);
        return;
    }

    public static synthetic void b(com.yunke.enterprise.service.common.dispatcher.DispatcherManager p0, android.app.Application p1)
    {
        p0.lambda$performOnInitComplete$1(p1);
        return;
    }

    public static com.yunke.enterprise.service.common.dispatcher.DispatcherManager getInstance()
    {
        if (com.yunke.enterprise.service.common.dispatcher.DispatcherManager.instance == null) {
            if (com.yunke.enterprise.service.common.dispatcher.DispatcherManager.instance == null) {
                com.yunke.enterprise.service.common.dispatcher.DispatcherManager.instance = new com.yunke.enterprise.service.common.dispatcher.DispatcherManager();
            }
        }
        return com.yunke.enterprise.service.common.dispatcher.DispatcherManager.instance;
    }

    private synthetic void lambda$performOnCreate$0(android.app.Application p4)
    {
        com.elvishew.xlog.XLog$Log.i("DispatcherManager", "performOnCreate");
        java.util.Iterator v0_2 = this.getDispatchers().iterator();
        while (v0_2.hasNext()) {
            ((com.yunke.enterprise.service.common.dispatcher.Dispatcher) v0_2.next()).onCreate(p4);
        }
        com.elvishew.xlog.XLog$Log.i("DispatcherManager", "performOnCreate end");
        return;
    }

    private synthetic void lambda$performOnInitComplete$1(android.app.Application p3)
    {
        com.elvishew.xlog.XLog$Log.i("DispatcherManager", "performOnInitComplete");
        java.util.Iterator v0_2 = this.getDispatchers().iterator();
        while (v0_2.hasNext()) {
            ((com.yunke.enterprise.service.common.dispatcher.Dispatcher) v0_2.next()).onInitComplete(p3);
        }
        return;
    }

    private void unregisterDispatcher(com.yunke.enterprise.service.common.dispatcher.Dispatcher p2)
    {
        if (p2 != null) {
            this.dispatchers.remove(p2);
        }
        return;
    }

    public com.yunke.enterprise.service.common.dispatcher.Dispatcher getDispatcher(Class p4)
    {
        java.util.Iterator v0_1 = this.getDispatchers().iterator();
        while (v0_1.hasNext()) {
            com.yunke.enterprise.service.common.dispatcher.Dispatcher v1_1 = ((com.yunke.enterprise.service.common.dispatcher.Dispatcher) v0_1.next());
            if (p4.isInstance(v1_1)) {
                return v1_1;
            }
        }
        return 0;
    }

    public java.util.List getDispatcherList(Class p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v1_1 = this.getDispatchers().iterator();
        while (v1_1.hasNext()) {
            com.yunke.enterprise.service.common.dispatcher.Dispatcher v2_1 = ((com.yunke.enterprise.service.common.dispatcher.Dispatcher) v1_1.next());
            if (p5.isInstance(v2_1)) {
                v0_1.add(v2_1);
            }
        }
        return v0_1;
    }

    public java.util.List getDispatchers()
    {
        try {
            return new java.util.ArrayList(this.dispatchers);
        } catch (Throwable v0_2) {
            throw v0_2;
        }
    }

    public void loadAutoDispatchers()
    {
        java.util.Iterator v0_2 = java.util.ServiceLoader.load(com.yunke.enterprise.service.common.dispatcher.Dispatcher).iterator();
        while (v0_2.hasNext()) {
            com.yunke.enterprise.service.common.dispatcher.Dispatcher v1_1 = ((com.yunke.enterprise.service.common.dispatcher.Dispatcher) v0_2.next());
            com.elvishew.xlog.XLog$Log.i("DispatcherManager", "loadDispatchers loading: ".concat(v1_1.getClass().getName()));
            this.registerDispatcher(v1_1);
        }
        return;
    }

    public void performOnConfigure(android.app.Application p4)
    {
        com.elvishew.xlog.XLog$Log.i("DispatcherManager", "performOnConfigure");
        java.util.Iterator v0_2 = this.getDispatchers().iterator();
        while (v0_2.hasNext()) {
            ((com.yunke.enterprise.service.common.dispatcher.Dispatcher) v0_2.next()).onConfigure(p4);
        }
        com.elvishew.xlog.XLog$Log.i("DispatcherManager", "performOnConfigure end");
        return;
    }

    public void performOnCreate(android.app.Application p4)
    {
        this.mHandler.post(new E1.a(this, p4, 1));
        return;
    }

    public void performOnInitComplete(android.app.Application p4)
    {
        this.mHandler.post(new E1.a(this, p4, 0));
        return;
    }

    public void performOnLogin(android.content.Context p3)
    {
        com.elvishew.xlog.XLog$Log.i("DispatcherManager", "performOnLogin");
        String v0_3 = this.getDispatchers().iterator();
        while (v0_3.hasNext()) {
            ((com.yunke.enterprise.service.common.dispatcher.Dispatcher) v0_3.next()).onLogin(p3);
        }
        com.elvishew.xlog.XLog$Log.i("DispatcherManager", "performOnLogin end");
        return;
    }

    public void performOnLogout(android.content.Context p3)
    {
        com.elvishew.xlog.XLog$Log.i("DispatcherManager", "performOnLogout");
        java.util.Iterator v0_2 = this.getDispatchers().iterator();
        while (v0_2.hasNext()) {
            ((com.yunke.enterprise.service.common.dispatcher.Dispatcher) v0_2.next()).onLogout(p3);
        }
        return;
    }

    public void postThread(Runnable p2)
    {
        this.mHandler.post(p2);
        return;
    }

    public void postThread(Runnable p2, long p3)
    {
        this.mHandler.postDelayed(p2, p3);
        return;
    }

    public void registerDispatcher(com.yunke.enterprise.service.common.dispatcher.Dispatcher p4)
    {
        if ((p4 != null) && (!this.dispatchers.contains(p4))) {
            com.elvishew.xlog.XLog$Log.i("DispatcherManager", "registerDispatcher register: ".concat(p4.getClass().getName()));
            this.dispatchers.add(p4);
        }
        return;
    }
}
