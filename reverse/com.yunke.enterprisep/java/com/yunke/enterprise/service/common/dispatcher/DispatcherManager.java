package com.yunke.enterprise.service.common.dispatcher;
public class DispatcherManager {
    private static final String TAG = "DispatcherManager";
    private static volatile com.yunke.enterprise.service.common.dispatcher.DispatcherManager instance;
    private android.app.Application application;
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
        p0.lambda$performOnStart$3(p1);
        return;
    }

    public static synthetic void b(com.yunke.enterprise.service.common.dispatcher.DispatcherManager p0, android.app.Application p1)
    {
        p0.lambda$performOnCreate$2(p1);
        return;
    }

    public static synthetic void c(com.yunke.enterprise.service.common.dispatcher.DispatcherManager p0, com.yunke.enterprise.service.common.dispatcher.Dispatcher p1)
    {
        p0.lambda$unregisterDispatcher$1(p1);
        return;
    }

    public static synthetic void d(com.yunke.enterprise.service.common.dispatcher.DispatcherManager p0, com.yunke.enterprise.service.common.dispatcher.Dispatcher p1)
    {
        p0.lambda$registerDispatcher$0(p1);
        return;
    }

    public static com.yunke.enterprise.service.common.dispatcher.DispatcherManager getInstance()
    {
        if (com.yunke.enterprise.service.common.dispatcher.DispatcherManager.instance == null) {
            try {
                if (com.yunke.enterprise.service.common.dispatcher.DispatcherManager.instance == null) {
                    com.yunke.enterprise.service.common.dispatcher.DispatcherManager.instance = new com.yunke.enterprise.service.common.dispatcher.DispatcherManager();
                }
            } catch (com.yunke.enterprise.service.common.dispatcher.DispatcherManager v1_3) {
                throw v1_3;
            }
        }
        return com.yunke.enterprise.service.common.dispatcher.DispatcherManager.instance;
    }

    private synthetic void lambda$performOnCreate$2(android.app.Application p3)
    {
        com.elvishew.xlog.XLog$Log.i("DispatcherManager", "performOnCreate");
        java.util.Iterator v0_2 = this.dispatchers.iterator();
        while (v0_2.hasNext()) {
            ((com.yunke.enterprise.service.common.dispatcher.Dispatcher) v0_2.next()).onCreate(p3);
        }
        return;
    }

    private synthetic void lambda$performOnStart$3(android.app.Application p3)
    {
        com.elvishew.xlog.XLog$Log.i("DispatcherManager", "performOnStart");
        java.util.Iterator v0_2 = this.dispatchers.iterator();
        while (v0_2.hasNext()) {
            ((com.yunke.enterprise.service.common.dispatcher.Dispatcher) v0_2.next()).onStart(p3);
        }
        return;
    }

    private synthetic void lambda$registerDispatcher$0(com.yunke.enterprise.service.common.dispatcher.Dispatcher p3)
    {
        if ((p3 != null) && (!this.dispatchers.contains(p3))) {
            com.elvishew.xlog.XLog$Log.i("DispatcherManager", "registerDispatcher register: ".concat(p3.getClass().getName()));
            this.dispatchers.add(p3);
        }
        return;
    }

    private synthetic void lambda$unregisterDispatcher$1(com.yunke.enterprise.service.common.dispatcher.Dispatcher p2)
    {
        if (p2 != null) {
            this.dispatchers.remove(p2);
        }
        return;
    }

    private void unregisterDispatcher(com.yunke.enterprise.service.common.dispatcher.Dispatcher p4)
    {
        this.mHandler.post(new y.a(this, p4, 1));
        return;
    }

    public com.yunke.enterprise.service.common.dispatcher.Dispatcher getDispatcher(Class p4)
    {
        java.util.Iterator v0_1 = this.dispatchers.iterator();
        while (v0_1.hasNext()) {
            com.yunke.enterprise.service.common.dispatcher.Dispatcher v1_0 = ((com.yunke.enterprise.service.common.dispatcher.Dispatcher) v0_1.next());
            if (p4.isInstance(v1_0)) {
                return v1_0;
            }
        }
        return 0;
    }

    public void loadAutoDispatchers(android.app.Application p4)
    {
        this.application = p4;
        java.util.Iterator v4_3 = java.util.ServiceLoader.load(com.yunke.enterprise.service.common.dispatcher.Dispatcher).iterator();
        while (v4_3.hasNext()) {
            com.yunke.enterprise.service.common.dispatcher.Dispatcher v0_1 = ((com.yunke.enterprise.service.common.dispatcher.Dispatcher) v4_3.next());
            com.elvishew.xlog.XLog$Log.i("DispatcherManager", "loadDispatchers loading: ".concat(v0_1.getClass().getName()));
            this.registerDispatcher(v0_1);
        }
        return;
    }

    public void performOnCreate(android.app.Application p4)
    {
        this.mHandler.post(new y.b(this, p4, 1));
        return;
    }

    public void performOnStart(android.app.Application p4)
    {
        this.mHandler.post(new y.b(this, p4, 0));
        return;
    }

    public void registerDispatcher(com.yunke.enterprise.service.common.dispatcher.Dispatcher p4)
    {
        this.mHandler.post(new y.a(this, p4, 0));
        return;
    }
}
