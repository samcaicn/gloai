package com.yunke.enterprise.service.common.scheduler;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic android.content.Context b;

    public synthetic b(android.content.Context p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.a(this.b);
                return;
            case 1:
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.h(this.b);
                return;
            case 2:
                android.os.LocaleList v0_3 = android.os.Build$VERSION.SDK_INT;
                if (v0_3 >= 33) {
                    android.content.Context v4_1 = this.b;
                    android.content.ComponentName v3_1 = new android.content.ComponentName(v4_1, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (v4_1.getPackageManager().getComponentEnabledSetting(v3_1) != 1) {
                        L.g v2_2;
                        if (v0_3 < 33) {
                            v2_2 = f.o.c;
                            if (v2_2 == null) {
                                v2_2 = L.g.b;
                            }
                        } else {
                            android.os.LocaleList v0_4 = f.o.g;
                            v0_4.getClass();
                            L.g v2_4 = new androidx.collection.b(v0_4);
                            while (v2_4.hasNext()) {
                                android.os.LocaleList v0_10 = ((f.o) ((ref.WeakReference) v2_4.next()).get());
                                if (v0_10 != null) {
                                    android.os.LocaleList v0_12 = ((f.B) v0_10).k;
                                    if (v0_12 != null) {
                                        android.os.LocaleList v0_6 = v0_12.getSystemService("locale");
                                    }
                                }
                                if (v0_6 == null) {
                                } else {
                                    v2_2 = new L.g(new L.h(f.m.a(v0_6)));
                                }
                            }
                            v0_6 = 0;
                        }
                        if (v2_2.a.a.isEmpty()) {
                            android.os.LocaleList v0_17 = D.j.f(v4_1);
                            L.g v2_6 = v4_1.getSystemService("locale");
                            if (v2_6 != null) {
                                f.m.b(v2_6, f.l.a(v0_17));
                            }
                        }
                        v4_1.getPackageManager().setComponentEnabledSetting(v3_1, 1, 1);
                    }
                }
                f.o.f = 1;
                return;
            case 3:
                new java.util.concurrent.ThreadPoolExecutor(0, 1, 0, java.util.concurrent.TimeUnit.MILLISECONDS, new java.util.concurrent.LinkedBlockingQueue()).execute(new com.yunke.enterprise.service.common.scheduler.b(this.b, 4));
                return;
            default:
                i0.g.t(this.b, new i0.e(0), i0.g.a, 0);
                return;
        }
    }
}
