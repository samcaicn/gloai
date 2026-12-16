package com.facebook.common.internal;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* compiled from: Objects.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class g {
    @CheckReturnValue
    public static boolean a(@Nullable Object obj, @Nullable Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static int a(@Nullable Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static a a(Object obj) {
        return new a(a(obj.getClass()));
    }

    private static String a(Class<?> cls) {
        String replaceAll = cls.getName().replaceAll("\\$[0-9]+", "\\$");
        int lastIndexOf = replaceAll.lastIndexOf(36);
        if (lastIndexOf == -1) {
            lastIndexOf = replaceAll.lastIndexOf(46);
        }
        return replaceAll.substring(lastIndexOf + 1);
    }

    /* compiled from: Objects.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private final String a;
        private C0117a b;
        private C0117a c;
        private boolean d;

        private a(String str) {
            C0117a c0117a = new C0117a();
            this.b = c0117a;
            this.c = c0117a;
            this.d = false;
            this.a = (String) ZeusTransformUtils.preCheckCast(h.a(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public a a(String str, @Nullable Object obj) {
            return b(str, obj);
        }

        public a a(String str, boolean z) {
            return b(str, String.valueOf(z));
        }

        public a a(String str, int i) {
            return b(str, String.valueOf(i));
        }

        public String toString() {
            boolean z = this.d;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.a);
            sb.append('{');
            String str = "";
            for (C0117a c0117a = this.b.c; c0117a != null; c0117a = c0117a.c) {
                if (!z || c0117a.b != null) {
                    sb.append(str);
                    if (c0117a.a != null) {
                        sb.append(c0117a.a);
                        sb.append('=');
                    }
                    sb.append(c0117a.b);
                    str = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        private C0117a a() {
            C0117a c0117a = new C0117a();
            this.c.c = c0117a;
            this.c = c0117a;
            return c0117a;
        }

        private a b(String str, @Nullable Object obj) {
            C0117a a = a();
            a.b = obj;
            a.a = (String) ZeusTransformUtils.preCheckCast(h.a(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Objects.java */
        /* renamed from: com.facebook.common.internal.g$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class C0117a {

            @Nullable
            String a;

            @Nullable
            Object b;
            C0117a c;

            private C0117a() {
            }
        }
    }
}
