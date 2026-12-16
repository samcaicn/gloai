package q.d.b.d.a;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* compiled from: IdentifierIdClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class b {
    public static Object a = new Object();
    public static Context b;
    public static boolean c;
    public static c d;
    public static c e;

    /* renamed from: f, reason: collision with root package name */
    public static c f596f;

    /* renamed from: g, reason: collision with root package name */
    public static HandlerThread f597g;

    /* renamed from: h, reason: collision with root package name */
    public static Handler f598h;

    /* renamed from: i, reason: collision with root package name */
    public static String f599i;

    /* renamed from: j, reason: collision with root package name */
    public static String f600j;

    /* renamed from: k, reason: collision with root package name */
    public static String f601k;

    /* renamed from: l, reason: collision with root package name */
    public static volatile b f602l;

    /* renamed from: m, reason: collision with root package name */
    public static volatile q.d.b.d.a.a f603m;

    /* renamed from: n, reason: collision with root package name */
    public static int f604n;

    /* renamed from: o, reason: collision with root package name */
    public static int f605o;

    /* renamed from: p, reason: collision with root package name */
    public static int f606p;

    /* renamed from: q, reason: collision with root package name */
    public static int f607q;

    /* renamed from: r, reason: collision with root package name */
    public static int f608r;

    /* renamed from: s, reason: collision with root package name */
    public static int f609s;

    /* renamed from: t, reason: collision with root package name */
    public static int f610t;
    public static int u;
    public static int v;
    public static int w;
    public static int x;
    public static int y;

    /* compiled from: IdentifierIdClient.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.f604n + b.f605o + b.f610t + b.w + b.f606p + b.f607q + b.v + b.w + b.f608r + b.f609s + b.x + b.y > 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("oaid", b.this.g(b.f604n, b.f605o, b.f610t, b.u));
                contentValues.put("vaid", b.this.g(b.f606p, b.f607q, b.v, b.w));
                contentValues.put("aaid", b.this.g(b.f608r, b.f609s, b.x, b.y));
                b.f603m.b(7, "vivo", new ContentValues[]{contentValues});
                int unused = b.f609s = 0;
                int unused2 = b.f608r = 0;
                int unused3 = b.f607q = 0;
                int unused4 = b.f606p = 0;
                int unused5 = b.f605o = 0;
                int unused6 = b.f604n = 0;
                int unused7 = b.y = 0;
                int unused8 = b.x = 0;
                int unused9 = b.w = 0;
                int unused10 = b.v = 0;
                int unused11 = b.u = 0;
                int unused12 = b.f610t = 0;
            }
        }
    }

    /* compiled from: IdentifierIdClient.java */
    /* renamed from: q.d.b.d.a.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class HandlerC0049b extends Handler {
        public HandlerC0049b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 11) {
                int i2 = message.getData().getInt("type");
                try {
                    String a = b.f603m.a(i2, message.getData().getString("appid"));
                    if (i2 == 0) {
                        String unused = b.f599i = a;
                        b.w(8, b.f599i);
                    } else if (i2 == 1) {
                        if (a != null) {
                            String unused2 = b.f600j = a;
                        } else {
                            Log.e("VMS_SDK_Client", "get vaid failed");
                        }
                        b.w(9, b.f600j);
                    } else if (i2 == 2) {
                        if (a != null) {
                            String unused3 = b.f601k = a;
                        } else {
                            Log.e("VMS_SDK_Client", "get aaid failed");
                        }
                        b.w(10, b.f601k);
                    } else if (i2 != 3) {
                        if (i2 == 4) {
                            b.A(a);
                        } else if (i2 == 5) {
                            if (a != null) {
                                b.D(a);
                            } else {
                                Log.e("VMS_SDK_Client", "get guid failed");
                            }
                        }
                    } else if (a != null) {
                        b.y(a);
                    } else {
                        Log.e("VMS_SDK_Client", "get udid failed");
                    }
                } catch (Exception e) {
                    Log.e("VMS_SDK_Client", "readException:" + e.toString());
                }
                synchronized (b.a) {
                    b.a.notify();
                }
                return;
            }
            Log.e("VMS_SDK_Client", "message type valid");
        }
    }

    public b() {
        d();
        f603m = new q.d.b.d.a.a(b);
        t(b);
    }

    public static /* synthetic */ String A(String str) {
        return str;
    }

    public static /* synthetic */ String D(String str) {
        return str;
    }

    public static void d() {
        HandlerThread handlerThread = new HandlerThread("SqlWorkThread");
        f597g = handlerThread;
        handlerThread.start();
        f598h = new HandlerC0049b(f597g.getLooper());
    }

    public static void e() {
        c = "1".equals(i("persist.sys.identifierid.supported", "0")) || "1".equals(i("persist.sys.identifierid", "0"));
    }

    public static String i(String str, String str2) {
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "0");
            } catch (Exception e2) {
                Log.e("VMS_SDK_Client", "getProperty: invoke is error" + e2.getMessage());
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static b k(Context context) {
        if (b == null) {
            if (context == null) {
                return null;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            b = context;
        }
        if (f602l == null) {
            synchronized (b.class) {
                if (f602l == null) {
                    f602l = new b();
                    f602l.c();
                }
            }
        }
        return f602l;
    }

    public static synchronized void m(Context context, int i2, String str) {
        synchronized (b.class) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        if (f596f == null) {
                            f596f = new c(f602l, 2, str);
                            context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/" + context.getPackageName()), false, f596f);
                        }
                    }
                } else if (e == null) {
                    e = new c(f602l, 1, str);
                    context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str), false, e);
                }
            } else if (d == null) {
                d = new c(f602l, 0, null);
                context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), true, d);
            }
        }
    }

    public static boolean n() {
        if (!c) {
            e();
        }
        return c;
    }

    public static b q(Context context) {
        if (n()) {
            return k(context);
        }
        return null;
    }

    public static int t(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.vivo.vms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static void w(int i2, String str) {
        if (i2 == 0) {
            if (str == null) {
                f605o++;
                return;
            } else {
                f604n++;
                return;
            }
        }
        if (i2 == 1) {
            if (str == null) {
                f607q++;
                return;
            } else {
                f606p++;
                return;
            }
        }
        if (i2 == 2) {
            if (str == null) {
                f609s++;
                return;
            } else {
                f608r++;
                return;
            }
        }
        switch (i2) {
            case 8:
                if (str == null) {
                    u++;
                    return;
                } else {
                    f610t++;
                    return;
                }
            case 9:
                if (str == null) {
                    w++;
                    return;
                } else {
                    v++;
                    return;
                }
            case 10:
                if (str == null) {
                    y++;
                    return;
                } else {
                    x++;
                    return;
                }
            default:
                return;
        }
    }

    public static /* synthetic */ String y(String str) {
        return str;
    }

    public final void B(int i2, String str) {
        synchronized (a) {
            l(i2, str);
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                a.wait(2000L);
            } catch (InterruptedException unused) {
                Log.e("VMS_SDK_Client", "queryId: lock error");
            }
            if (SystemClock.uptimeMillis() - uptimeMillis >= 2000) {
                Log.d("VMS_SDK_Client", "query timeout");
            }
        }
    }

    public final void c() {
        Executors.newScheduledThreadPool(1).scheduleWithFixedDelay(new a(), 600L, 600L, TimeUnit.SECONDS);
    }

    public final String g(int i2, int i3, int i4, int i5) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i2);
        stringBuffer.append(",");
        stringBuffer.append(i3);
        stringBuffer.append(";");
        stringBuffer.append(i4);
        stringBuffer.append(",");
        stringBuffer.append(i5);
        return stringBuffer.toString();
    }

    public void l(int i2, String str) {
        Message obtainMessage = f598h.obtainMessage();
        obtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", i2);
        if (i2 == 1 || i2 == 2 || i2 == 6) {
            bundle.putString("appid", str);
        }
        obtainMessage.setData(bundle);
        f598h.sendMessage(obtainMessage);
    }

    public String u() {
        String str = f599i;
        if (str != null) {
            w(0, str);
            return f599i;
        }
        B(0, null);
        if (d == null) {
            m(b, 0, null);
        }
        w(0, f599i);
        return f599i;
    }
}
