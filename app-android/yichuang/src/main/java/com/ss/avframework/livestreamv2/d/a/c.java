package com.ss.avframework.livestreamv2.d.a;

import com.google.gson.JsonObject;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: BmfSdkWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class c {
    static Exception a = null;
    private static final String b = "c";
    private static Constructor<?> c;

    /* renamed from: d, reason: collision with root package name */
    private static Constructor<?> f717d;

    /* renamed from: e, reason: collision with root package name */
    private static Method f718e;

    /* renamed from: f, reason: collision with root package name */
    private static Method f719f;

    c() {
    }

    static {
        try {
            Class<?> forName = ZeusTransformUtils.forName("com.bytedance.bmf.ModuleInfo", "com.byted.broadcast.lite");
            c = forName.getConstructor(String.class, String.class, String.class, String.class);
            Class forName2 = ZeusTransformUtils.forName("com.bytedance.bmf.ModuleFunctor", "com.byted.broadcast.lite");
            f717d = forName2.getConstructor(forName, Object.class, Class[].class, Class[].class);
            f718e = forName2.getMethod("call", Object[].class);
            f719f = forName2.getMethod("free", new Class[0]);
        } catch (Exception e2) {
            AVLog.a(b, "reflect error. ", e2);
            a = e2;
        }
    }

    /* compiled from: BmfSdkWrapper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static class b {
        private final Object a;

        public static b a(String str, String str2, String str3, String str4) throws Throwable {
            if (c.a != null) {
                throw c.a;
            }
            try {
                return new b(str, str2, str3, str4);
            } catch (InvocationTargetException e2) {
                throw e2.getTargetException();
            }
        }

        private b(String str, String str2, String str3, String str4) throws Exception {
            this.a = c.c.newInstance(str, str2, str3, str4);
        }
    }

    /* compiled from: BmfSdkWrapper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static class a {
        final Object a;

        public static a a(b bVar, JsonObject jsonObject) throws Throwable {
            if (c.a != null) {
                throw c.a;
            }
            if (bVar == null || jsonObject == null) {
                throw new Exception("moduleInfo: " + bVar + ", option: " + jsonObject);
            }
            try {
                return new a(bVar, jsonObject);
            } catch (InvocationTargetException e2) {
                throw e2.getTargetException();
            }
        }

        private a(b bVar, JsonObject jsonObject) throws Exception {
            this.a = c.f717d.newInstance(bVar.a, jsonObject, new Class[]{JsonObject.class}, new Class[]{JsonObject.class});
        }

        public JsonObject call(JsonObject jsonObject) throws Throwable {
            try {
                if (c.a != null || this.a == null) {
                    return null;
                }
                return (JsonObject) ZeusTransformUtils.preCheckCast(((Object[]) c.f718e.invoke(this.a, new Object[]{jsonObject}))[0], JsonObject.class, "com.byted.broadcast.lite");
            } catch (InvocationTargetException e2) {
                throw e2.getTargetException();
            }
        }

        public void a() throws Throwable {
            try {
                if (c.a != null || this.a == null) {
                    return;
                }
                c.f719f.invoke(this.a, new Object[0]);
            } catch (InvocationTargetException e2) {
                throw e2.getTargetException();
            }
        }
    }
}
