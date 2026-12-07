package com.yunke.phonebridge;
public class PhoneBridgeApp extends android.app.Application {
    public static android.content.Context i;
    public Z1.b h;

    public PhoneBridgeApp()
    {
        return;
    }

    public final void attachBaseContext(android.content.Context p10)
    {
        super.attachBaseContext(p10);
        com.yunke.phonebridge.hotupdate.PluginManager.getInstance().init(this);
        com.yunke.phonebridge.PhoneBridgeApp.i = p10;
        Thread$UncaughtExceptionHandler v10_6 = new z0.a();
        v10_6.a = "X-LOG";
        Thread$UncaughtExceptionHandler v10_1 = v10_6.a();
        Throwable v3_5 = new N1.e(12);
        String v4_5 = new H.e();
        String v5_1 = new d2.b(11, 0);
        v5_1.i = new B2.b(1);
        v4_5.b = v5_1;
        v4_5.d = new N1.e(14);
        v4_5.c = new J0.a(new androidx.emoji2.text.s(9));
        v4_5.e = new A0.a();
        if (((P0.a) v4_5.b) == null) {
            v4_5.b = new N1.e(16);
        }
        if (((J0.a) v4_5.c) == null) {
            v4_5.c = new J0.a(new N1.e(13));
        }
        if (((N1.e) v4_5.d) == null) {
            v4_5.d = new N1.e(15);
        }
        if (((K.m) v4_5.f) == null) {
            v4_5.f = new K.m(1);
        }
        String v5_25 = new M0.c(v4_5);
        String v4_7 = new L0.a[2];
        v4_7[0] = v3_5;
        v4_7[1] = v5_25;
        if (z0.b.k) {
            I0.b.a.d("XLog is already initialized, do not initialize again");
        }
        z0.b.k = 1;
        z0.b.i = v10_1;
        boolean v1_3 = new d2.b(7, 0);
        v1_3.i = v4_7;
        z0.b.j = v1_3;
        Throwable v3_11 = new q0.i(15, 0);
        v3_11.i = v10_1;
        v3_11.j = v1_3;
        z0.b.h = v3_11;
        Thread$UncaughtExceptionHandler v10_8 = new java.io.File(this.getFilesDir(), "native_crash.log");
        if (v10_8.exists()) {
            try {
                X1.j v2_1 = new java.io.FileInputStream(v10_8);
                try {
                    Throwable v3_1 = new java.io.BufferedReader(new java.io.InputStreamReader(v2_1));
                    try {
                        while(true) {
                            boolean v0_2 = v3_1.readLine();
                            q0.j.g("PhoneBridgeApp", v0_2);
                        }
                        v3_1.close();
                        try {
                            v2_1.close();
                        } catch (Throwable) {
                        }
                        if (!v10_8.delete()) {
                            v10_8.deleteOnExit();
                        }
                    } catch (boolean v0_1) {
                        try {
                            q0.j.h("PhoneBridgeApp", "flushPendingNativeCrash err", v0_1);
                        } catch (boolean v0_3) {
                            try {
                                if (v3_1 != null) {
                                    v3_1.close();
                                }
                                try {
                                    if (v2_1 != null) {
                                        v2_1.close();
                                    }
                                } catch (Throwable) {
                                }
                                if (!v10_8.delete()) {
                                    v10_8.deleteOnExit();
                                }
                                throw v0_3;
                            } catch (Throwable) {
                            }
                        }
                        try {
                            if (v3_1 != null) {
                                v3_1.close();
                            }
                            try {
                                if (v2_1 != null) {
                                    v2_1.close();
                                }
                            } catch (Throwable) {
                            }
                            if (!v10_8.delete()) {
                            }
                        } catch (Throwable) {
                        }
                    }
                    if (!v0_2) {
                    }
                } catch (Throwable v3_3) {
                    v3_1 = 0;
                    v0_1 = v3_3;
                }
            } catch (X1.j v2_2) {
                v3_1 = 0;
                v0_1 = v2_2;
                v2_1 = 0;
            }
        }
        try {
            com.yunke.phonebridge.HardwareBufferJni.a.nativeInitCrashMonitor(v10_8.getAbsolutePath());
        } catch (Thread$UncaughtExceptionHandler v10_3) {
            q0.j.h("PhoneBridgeApp", "nativeInitCrashMonitor err", v10_3);
        }
        Thread.setDefaultUncaughtExceptionHandler(new X1.j(Thread.getDefaultUncaughtExceptionHandler()));
        return;
    }

    public final void onCreate()
    {
        super.onCreate();
        android.util.Log.i("PhoneBridgeApp", "=== Application onCreate ===");
        Thread v1_26 = new StringBuilder("进程ID: ");
        v1_26.append(android.os.Process.myPid());
        android.util.Log.i("PhoneBridgeApp", v1_26.toString());
        Thread v1_8 = new StringBuilder("用户ID: ");
        v1_8.append(android.os.Process.myUid());
        android.util.Log.i("PhoneBridgeApp", v1_8.toString());
        String v0_4 = new android.app.NotificationChannel("phone_bridge_service_channel", "电话增强服务", 3);
        Thread v1_14 = ((android.app.NotificationManager) this.getSystemService(android.app.NotificationManager));
        if (v1_14 != null) {
            v1_14.createNotificationChannel(v0_4);
        }
        String v0_5 = U1.b.g();
        v0_5.getClass();
        Thread v1_17 = java.util.ServiceLoader.load(U1.a).iterator();
        while (v1_17.hasNext()) {
            Z1.a v2_5 = ((U1.a) v1_17.next());
            q0.j.m("DispatcherManager", "loadDispatchers loading: ".concat(v2_5.getClass().getName()));
            if (!((java.util.ArrayList) v0_5.i).contains(v2_5)) {
                q0.j.m("DispatcherManager", "registerDispatcher register: ".concat(v2_5.getClass().getName()));
                ((java.util.ArrayList) v0_5.i).add(v2_5);
            }
        }
        String v0_7 = U1.b.g();
        v0_7.getClass();
        q0.j.m("DispatcherManager", "performOnConfigure");
        String v0_8 = new java.util.ArrayList(((java.util.ArrayList) v0_7.i)).iterator();
        while (v0_8.hasNext()) {
            ((U1.a) v0_8.next()).getClass();
        }
        String v0_9 = U1.b.g();
        ((android.os.Handler) v0_9.j).post(new B.n(v0_9, 1, this));
        String v0_10 = c2.b.k(this);
        if (!((java.util.concurrent.atomic.AtomicBoolean) v0_10.i).getAndSet(1)) {
            new Thread(new c2.a(v0_10, 0), "InjectPermissionThread").start();
            new Thread(new c2.a(v0_10, 1), "InjectExecutorThread").start();
            q0.j.m("InjectExecutor", "InjectExecutor started");
        }
        if (this.h == null) {
            String v0_15 = new Z1.b();
            this.h = v0_15;
            v0_15.a.post(new Z1.a(v0_15, 0));
            new Thread(new Z1.a(v0_15, 1), "AnrWatchdog").start();
            return;
        } else {
            return;
        }
    }
}
