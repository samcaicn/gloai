package com.ss.avframework.livestreamv2.k;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VideoDumpProxy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    private static int a = -1;
    private static int b = -1;
    private static int c = -1;

    /* renamed from: d, reason: collision with root package name */
    private static Class<?> f865d;

    /* renamed from: e, reason: collision with root package name */
    private static Method f866e;

    /* renamed from: f, reason: collision with root package name */
    private static final List<a> f867f = new ArrayList();

    /* compiled from: VideoDumpProxy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private Object a;

        public void a() {
            synchronized (e.f867f) {
                e.f867f.remove(this);
            }
            b();
        }

        private void b() {
            if (c()) {
                Object obj = this.a;
                this.a = null;
                try {
                    if (e.f866e == null) {
                        Method unused = e.f866e = e.f865d.getMethod("release", new Class[0]);
                    }
                    e.f866e.invoke(obj, new Object[0]);
                } catch (Exception unused2) {
                }
            }
        }

        private boolean c() {
            return e.c == 1 && this.a != null;
        }
    }
}
