package com.mob.commons.b_;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import com.mob.tools.MobLog;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class h {
    public final Context a;
    public final String b;
    private boolean c = false;
    private String d = null;
    private int e = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ServiceConnection {
        public boolean a;
        private final BlockingQueue<IBinder> c;

        private a() {
            this.a = false;
            this.c = new LinkedBlockingQueue();
        }

        public IBinder a(long j) {
            if (!this.a) {
                this.a = true;
                BlockingQueue<IBinder> blockingQueue = this.c;
                if (j <= 0) {
                    j = 1500;
                }
                return blockingQueue.poll(j, TimeUnit.MILLISECONDS);
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.c.put(iBinder);
            } catch (Throwable unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public String a;
    }

    public h(Context context) {
        this.a = context;
        this.b = context.getPackageName();
    }

    private synchronized void e() {
        if (this.c) {
            return;
        }
        if (!a(a())) {
            if (this.e >= 4) {
                this.c = true;
            }
        } else {
            this.c = true;
        }
    }

    public Intent a() {
        return null;
    }

    public b a(IBinder iBinder) {
        return null;
    }

    public synchronized void a(String str) {
        if (str != null) {
            if (!Pattern.compile("^[0fF\\-]+").matcher(str).matches()) {
                this.d = str;
            }
        }
    }

    public b b() {
        return null;
    }

    public long c() {
        return (((this.e - 1) * 2) + 2) * 1000;
    }

    public synchronized String d() {
        e();
        return this.d;
    }

    private synchronized boolean a(Intent intent) {
        boolean z;
        b b2;
        z = true;
        this.e++;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            b2 = b();
            if (b2 == null) {
                b2 = a(this.a, intent);
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        if (b2 != null) {
            this.d = b2.a;
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            MobLog.getInstance().d("oa use time: " + elapsedRealtime2, new Object[0]);
        }
        z = false;
        long elapsedRealtime22 = SystemClock.elapsedRealtime() - elapsedRealtime;
        MobLog.getInstance().d("oa use time: " + elapsedRealtime22, new Object[0]);
        return z;
    }

    public String a(String str, IBinder iBinder, String str2, int i, String... strArr) {
        Parcel parcel;
        Parcel parcel2;
        try {
            parcel = Parcel.obtain();
            try {
                parcel2 = Parcel.obtain();
                try {
                    parcel.writeInterfaceToken(str2);
                    if (strArr != null && strArr.length > 0) {
                        for (String str3 : strArr) {
                            parcel.writeString(str3);
                        }
                    }
                    iBinder.transact(i, parcel, parcel2, 0);
                    parcel2.readException();
                    String readString = parcel2.readString();
                    if (parcel2 != null) {
                        try {
                            parcel2.recycle();
                        } catch (Throwable unused) {
                        }
                    }
                    return readString;
                } catch (Throwable th) {
                    th = th;
                    try {
                        MobLog.getInstance().d("getStringValue: " + str + " failed! " + th.getMessage(), new Object[0]);
                        if (parcel2 != null) {
                            try {
                                parcel2.recycle();
                            } catch (Throwable unused2) {
                                return null;
                            }
                        }
                        if (parcel != null) {
                            parcel.recycle();
                        }
                        return null;
                    } finally {
                        if (parcel2 != null) {
                            try {
                                parcel2.recycle();
                            } catch (Throwable unused3) {
                            }
                        }
                        if (parcel != null) {
                            parcel.recycle();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                parcel2 = null;
            }
        } catch (Throwable th3) {
            th = th3;
            parcel = null;
            parcel2 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005f A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #1 {all -> 0x0062, blocks: (B:37:0x005a, B:32:0x005f), top: B:36:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int a(java.lang.String r4, android.os.IBinder r5, java.lang.String r6, int r7) {
        /*
            r3 = this;
            r0 = 0
            r1 = 0
            android.os.Parcel r2 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L27 android.os.RemoteException -> L2a
            android.os.Parcel r0 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L22 android.os.RemoteException -> L24
            r2.writeInterfaceToken(r6)     // Catch: java.lang.Throwable -> L22 android.os.RemoteException -> L24
            r5.transact(r7, r2, r0, r1)     // Catch: java.lang.Throwable -> L22 android.os.RemoteException -> L24
            r0.readException()     // Catch: java.lang.Throwable -> L22 android.os.RemoteException -> L24
            int r4 = r0.readInt()     // Catch: java.lang.Throwable -> L22 android.os.RemoteException -> L24
            if (r0 == 0) goto L1c
            r0.recycle()     // Catch: java.lang.Throwable -> L21
        L1c:
            if (r2 == 0) goto L21
            r2.recycle()     // Catch: java.lang.Throwable -> L21
        L21:
            return r4
        L22:
            r4 = move-exception
            goto L58
        L24:
            r5 = r0
            r0 = r2
            goto L2b
        L27:
            r4 = move-exception
            r2 = r0
            goto L58
        L2a:
            r5 = r0
        L2b:
            com.mob.tools.log.NLog r6 = com.mob.tools.MobLog.getInstance()     // Catch: java.lang.Throwable -> L55
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L55
            r7.<init>()     // Catch: java.lang.Throwable -> L55
            java.lang.String r2 = "getIntValue: "
            r7.append(r2)     // Catch: java.lang.Throwable -> L55
            r7.append(r4)     // Catch: java.lang.Throwable -> L55
            java.lang.String r4 = " failed! (remoteException)"
            r7.append(r4)     // Catch: java.lang.Throwable -> L55
            java.lang.String r4 = r7.toString()     // Catch: java.lang.Throwable -> L55
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L55
            r6.d(r4, r7)     // Catch: java.lang.Throwable -> L55
            if (r5 == 0) goto L4f
            r5.recycle()     // Catch: java.lang.Throwable -> L54
        L4f:
            if (r0 == 0) goto L54
            r0.recycle()     // Catch: java.lang.Throwable -> L54
        L54:
            return r1
        L55:
            r4 = move-exception
            r2 = r0
            r0 = r5
        L58:
            if (r0 == 0) goto L5d
            r0.recycle()     // Catch: java.lang.Throwable -> L62
        L5d:
            if (r2 == 0) goto L62
            r2.recycle()     // Catch: java.lang.Throwable -> L62
        L62:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.b_.h.a(java.lang.String, android.os.IBinder, java.lang.String, int):int");
    }

    private b a(Context context, Intent intent) {
        boolean bindService;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            a aVar = new a();
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    bindService = context.bindService(intent, aVar, 513);
                } else {
                    bindService = context.bindService(intent, aVar, 1);
                }
                if (intent != null && bindService) {
                    long c = c();
                    MobLog.getInstance().d("wte " + c, new Object[0]);
                    IBinder a2 = aVar.a(c());
                    if (a2 != null) {
                        return a(a2);
                    }
                    throw new Throwable("get binder " + intent.getComponent() + " failed!");
                }
                StringBuilder sb = new StringBuilder();
                sb.append("bind service ");
                sb.append(intent == null ? "null" : intent.getComponent());
                sb.append(" failed!");
                throw new Throwable(sb.toString());
            } finally {
                try {
                    context.unbindService(aVar);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
        }
        throw new Throwable("unable to invoke in main thread!");
    }
}
