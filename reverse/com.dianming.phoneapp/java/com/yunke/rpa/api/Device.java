package com.yunke.rpa.api;
public class Device {
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final int n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    private android.content.Context a;
    private android.os.PowerManager$WakeLock b;
    private int c;

    static Device()
    {
        com.yunke.rpa.api.Device.d = android.os.Build.ID;
        com.yunke.rpa.api.Device.e = android.os.Build.DISPLAY;
        com.yunke.rpa.api.Device.f = android.os.Build.PRODUCT;
        com.yunke.rpa.api.Device.g = android.os.Build.BOARD;
        com.yunke.rpa.api.Device.h = android.os.Build.BRAND;
        com.yunke.rpa.api.Device.i = android.os.Build.DEVICE;
        com.yunke.rpa.api.Device.j = android.os.Build.MODEL;
        com.yunke.rpa.api.Device.k = android.os.Build.BOOTLOADER;
        com.yunke.rpa.api.Device.l = android.os.Build.HARDWARE;
        com.yunke.rpa.api.Device.m = android.os.Build.FINGERPRINT;
        com.yunke.rpa.api.Device.n = android.os.Build$VERSION.SDK_INT;
        com.yunke.rpa.api.Device.o = android.os.Build$VERSION.INCREMENTAL;
        com.yunke.rpa.api.Device.p = android.os.Build$VERSION.RELEASE;
        com.yunke.rpa.api.Device.q = android.os.Build$VERSION.BASE_OS;
        com.yunke.rpa.api.Device.r = android.os.Build$VERSION.SECURITY_PATCH;
        com.yunke.rpa.api.Device.s = android.os.Build$VERSION.CODENAME;
        com.yunke.rpa.api.Device.t = android.os.Build.SERIAL;
        return;
    }

    public Device(android.content.Context p1)
    {
        this.a = p1;
        return;
    }

    private void b()
    {
        if (this.a.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
            throw new SecurityException("没有读取设备信息权限");
        } else {
            return;
        }
    }

    private void c(int p3)
    {
        if ((this.b != null) && (p3 == this.c)) {
            return;
        } else {
            this.c = p3;
            this.a();
            this.b = ((android.os.PowerManager) this.f("power")).newWakeLock(p3, com.yunke.rpa.api.Device.getName());
            return;
        }
    }

    private Object f(String p4)
    {
        RuntimeException v0_2 = this.a.getSystemService(p4);
        if (v0_2 == null) {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("Should never happen... ");
            v1_1.append(p4);
            throw new RuntimeException(v1_1.toString());
        } else {
            return v0_2;
        }
    }

    public void a()
    {
        android.os.PowerManager$WakeLock v0_0 = this.b;
        if ((v0_0 != null) && (v0_0.isHeld())) {
            this.b.release();
        }
        return;
    }

    public String d()
    {
        return android.provider.Settings$Secure.getString(this.a.getContentResolver(), "android_id");
    }

    public String e()
    {
        this.b();
        try {
            return ((android.telephony.TelephonyManager) this.a.getSystemService("phone")).getDeviceId();
        } catch (SecurityException) {
            return 0;
        }
    }

    public boolean g()
    {
        if (((android.view.WindowManager) this.f("window")).getDefaultDisplay().getState() != 2) {
            return 0;
        } else {
            return 1;
        }
    }

    public void h(int p1)
    {
        this.c(p1);
        this.b.acquire();
        return;
    }

    public void i(int p1, long p2)
    {
        this.c(p1);
        this.b.acquire(p2);
        return;
    }

    public void j()
    {
        this.h(268435466);
        return;
    }

    public void k(long p2)
    {
        this.i(268435466, p2);
        return;
    }

    public void l()
    {
        this.k(200);
        return;
    }

    public void m()
    {
        if (!this.g()) {
            this.l();
        }
        return;
    }
}
