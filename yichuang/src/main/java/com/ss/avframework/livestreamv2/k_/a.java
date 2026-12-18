package com.ss.avframework.livestreamv2.k_;

import com.ss.android.ttvecamera.TECameraCapture;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: PrivacyCertManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private static a a = null;

    /* renamed from: d, reason: collision with root package name */
    private static int f860d = -1;

    /* renamed from: e, reason: collision with root package name */
    private static Class<?> f861e;

    /* renamed from: f, reason: collision with root package name */
    private static Method f862f;

    /* renamed from: g, reason: collision with root package name */
    private static Method f863g;
    private static Method h;
    private static Method i;
    private static String j;
    private static String k;
    private ThreadLocal<C0038a>[] b = new ThreadLocal[2];
    private final Object c = new Object();

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (a == null) {
                a = new a();
            }
            aVar = a;
        }
        return aVar;
    }

    public void a(int i2, C0038a c0038a) {
        if (i2 < 0 || i2 >= 2) {
            return;
        }
        synchronized (this.c) {
            ThreadLocal<C0038a>[] threadLocalArr = this.b;
            if (threadLocalArr[i2] != null && threadLocalArr[i2].get() != null) {
                AVLog.h("PrivacyCertManager", "save cert while it's not emptied before.");
                AVLog.b(6, "PrivacyCertManager", "save cert while it's not emptied before.", new Throwable());
            }
            ThreadLocal<C0038a>[] threadLocalArr2 = this.b;
            if (threadLocalArr2[i2] == null) {
                threadLocalArr2[i2] = new ThreadLocal<>();
            }
            this.b[i2].set(c0038a);
        }
    }

    public C0038a a(int i2) {
        C0038a c0038a = null;
        if (i2 < 0 || i2 >= 2) {
            return null;
        }
        synchronized (this.c) {
            ThreadLocal<C0038a>[] threadLocalArr = this.b;
            if (threadLocalArr[i2] != null) {
                C0038a c0038a2 = (C0038a) ZeusTransformUtils.preCheckCast(threadLocalArr[i2].get(), C0038a.class, "com.byted.broadcast.lite");
                this.b[i2].set(null);
                c0038a = c0038a2;
            }
        }
        return c0038a;
    }

    private static void f() {
        try {
            if (f860d == -1) {
                if (f861e == null) {
                    f861e = ZeusTransformUtils.forName("com.bytedance.bpea.basics.Cert", "com.byted.broadcast.lite");
                }
                if (f863g == null) {
                    f863g = TECameraCapture.class.getMethod("connect", TECameraSettings.class, f861e);
                }
                if (h == null) {
                    h = TECameraCapture.class.getMethod("disConnect", f861e);
                }
                if (i == null) {
                    i = TECameraCapture.class.getMethod("switchCamera", Integer.TYPE, f861e);
                }
                f860d = 1;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            f860d = 0;
        }
    }

    public static int a(TECameraCapture tECameraCapture, TECameraSettings tECameraSettings) {
        TECameraCapture tECameraCapture2 = (TECameraCapture) ZeusTransformUtils.wrapperContextForParams(tECameraCapture, TECameraCapture.class, "com.byted.broadcast.lite");
        TECameraSettings tECameraSettings2 = (TECameraSettings) ZeusTransformUtils.wrapperContextForParams(tECameraSettings, TECameraSettings.class, "com.byted.broadcast.lite");
        C0038a a2 = a().a(0);
        if (a2 != null) {
            f();
            try {
                if (f860d > 0 && (a2.b == null || ZeusTransformUtils.instanceOf(f861e, a2.b))) {
                    AVLog.e("PrivacyCertManager", "TECameraCapture.connect with Cert");
                    return ((Integer) ZeusTransformUtils.preCheckCast(f863g.invoke(tECameraCapture2, tECameraSettings2, a2.b), Integer.class, "com.byted.broadcast.lite")).intValue();
                }
            } catch (Exception e2) {
                AVLog.c(6, "PrivacyCertManager", "cameraConnectWithCert failed", e2);
                AVLog.b(6, "PrivacyCertManager", "cameraConnectWithCert failed", e2);
                return -1128616532;
            }
        }
        return tECameraCapture2.connect(tECameraSettings2);
    }

    public static void a(TECameraCapture tECameraCapture) {
        TECameraCapture tECameraCapture2 = (TECameraCapture) ZeusTransformUtils.wrapperContextForParams(tECameraCapture, TECameraCapture.class, "com.byted.broadcast.lite");
        C0038a a2 = a().a(0);
        if (a2 != null) {
            f();
            try {
                if (f860d > 0 && (a2.b == null || ZeusTransformUtils.instanceOf(f861e, a2.b))) {
                    AVLog.e("PrivacyCertManager", "TECameraCapture.disConnect with Cert");
                    h.invoke(tECameraCapture2, a2.b);
                    return;
                }
            } catch (Exception e2) {
                AVLog.c(6, "PrivacyCertManager", "cameraDisconnectWithCert failed", e2);
                AVLog.b(6, "PrivacyCertManager", "cameraDisconnectWithCert failed", e2);
            }
        }
        tECameraCapture2.disConnect();
    }

    public static void a(TECameraCapture tECameraCapture, int i2) {
        TECameraCapture tECameraCapture2 = (TECameraCapture) ZeusTransformUtils.wrapperContextForParams(tECameraCapture, TECameraCapture.class, "com.byted.broadcast.lite");
        C0038a a2 = a().a(0);
        if (a2 != null) {
            f();
            try {
                if (f860d > 0 && (a2.b == null || ZeusTransformUtils.instanceOf(f861e, a2.b))) {
                    AVLog.e("PrivacyCertManager", "TECameraCapture.switchCamera with Cert");
                    i.invoke(tECameraCapture2, Integer.valueOf(i2), a2.b);
                    return;
                }
            } catch (Exception e2) {
                AVLog.c(6, "PrivacyCertManager", "switchCameraWithCert failed", e2);
                AVLog.b(6, "PrivacyCertManager", "switchCameraWithCert failed", e2);
                return;
            }
        }
        tECameraCapture2.switchCamera(i2);
    }

    /* compiled from: PrivacyCertManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b implements Runnable {
        private HashMap<Integer, C0038a> a;
        private Runnable b;

        public b(Runnable runnable, int[] iArr) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            this.a = new HashMap<>();
            this.b = runnable2;
            for (int i : iArr) {
                if (i >= 0 && i < 2) {
                    this.a.put(Integer.valueOf(i), a.a().a(i));
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator<Map.Entry<Integer, C0038a>> it = this.a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a.a().a(((Integer) ZeusTransformUtils.preCheckCast(entry.getKey(), Integer.class, "com.byted.broadcast.lite")).intValue(), (C0038a) ZeusTransformUtils.preCheckCast(entry.getValue(), C0038a.class, "com.byted.broadcast.lite"));
            }
            Runnable runnable = this.b;
            if (runnable != null) {
                runnable.run();
            }
            Iterator<Integer> it2 = this.a.keySet().iterator();
            while (it2.hasNext()) {
                a.a().a(((Integer) ZeusTransformUtils.preCheckCast(it2.next(), Integer.class, "com.byted.broadcast.lite")).intValue());
            }
        }
    }

    /* compiled from: PrivacyCertManager.java */
    /* renamed from: com.ss.avframework.livestreamv2.k_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class C0038a {

        /* renamed from: d, reason: collision with root package name */
        private static int f864d = -1;
        public int a;
        public Object b;
        public String c;

        public void a() throws Exception {
            int i = f864d;
            if (i == 0) {
                return;
            }
            if (i == -1) {
                try {
                    Class forName = ZeusTransformUtils.forName("com.bytedance.bpea.entry.common.BPEACertAuthEntry", "com.byted.broadcast.lite");
                    if (a.f861e == null) {
                        Class unused = a.f861e = ZeusTransformUtils.forName("com.bytedance.bpea.basics.Cert", "com.byted.broadcast.lite");
                    }
                    if (a.f862f == null) {
                        Method unused2 = a.f862f = forName.getMethod("checkSDKCert", a.f861e, String[].class, String.class, String.class);
                    }
                    if (a.k == null || a.j == null) {
                        Class forName2 = ZeusTransformUtils.forName("com.bytedance.bpea.entry.common.DataType", "com.byted.broadcast.lite");
                        Field declaredField = forName2.getDeclaredField("AUDIO");
                        Field declaredField2 = forName2.getDeclaredField("VIDEO");
                        String unused3 = a.k = (String) ZeusTransformUtils.preCheckCast(declaredField.get(forName2), String.class, "com.byted.broadcast.lite");
                        String unused4 = a.j = (String) ZeusTransformUtils.preCheckCast(declaredField2.get(forName2), String.class, "com.byted.broadcast.lite");
                    }
                    f864d = 1;
                } catch (ClassNotFoundException e2) {
                    e2.printStackTrace();
                    f864d = 0;
                } catch (NoSuchMethodException e3) {
                    e3.printStackTrace();
                    f864d = 0;
                }
            }
            String a = a(this.a);
            if (f864d <= 0 || a.f862f == null || a == null) {
                return;
            }
            if (this.b == null || ZeusTransformUtils.instanceOf(a.f861e, this.b)) {
                AVLog.e("PrivacyCertManager", "checkSDKCert(" + this.b + ", \"" + a + "\", \"LiveCore\", \"" + this.c + "\")");
                a.f862f.invoke(null, this.b, new String[]{a}, "LiveCore", this.c);
            }
        }

        private String a(int i) {
            if (i == 0) {
                return a.j;
            }
            if (i != 1) {
                return null;
            }
            return a.k;
        }
    }
}
