package f.a0.a.v;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.volcengine.zeus.util.FieldUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public static final c a;

    /* renamed from: f.a0.a.v.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class C0015a implements c {
        public C0015a() {
        }

        public static Object b(Object obj, String str) {
            if (obj == null) {
                return null;
            }
            try {
                return FieldUtils.readField(obj, str);
            } catch (Throwable unused) {
                return null;
            }
        }

        public static Object c(Context context) {
            Field field;
            Object readField;
            try {
                Field field2 = FieldUtils.getField(Class.forName("android.app.LoadedApk"), "mReceiverResource");
                if (field2 == null || (field = FieldUtils.getField(Class.forName("android.app.ContextImpl"), "mPackageInfo")) == null || (readField = FieldUtils.readField(field, context)) == null) {
                    return null;
                }
                return FieldUtils.readField(field2, readField);
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // f.a0.a.v.a.c
        public boolean a(Context context) {
            Object c = c(context);
            Object b = b(c, "mWhiteList");
            if (!(b instanceof String[])) {
                if (c == null) {
                    return false;
                }
                FieldUtils.writeField(c, "mResourceConfig", (Object) null);
                return false;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(context.getPackageName());
            Collections.addAll(arrayList, (String[]) b);
            FieldUtils.writeField(c, "mWhiteList", arrayList.toArray(new String[arrayList.size()]));
            return true;
        }

        public /* synthetic */ C0015a(byte b) {
            this();
        }

        public static Object a(Context context, String str) {
            return b(c(context), str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class b extends e {
        public b() {
            super((byte) 0);
        }

        @Override // f.a0.a.v.a.e, f.a0.a.v.a.C0015a, f.a0.a.v.a.c
        public final boolean a(Context context) {
            return false;
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface c {
        boolean a(Context context);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class d extends C0015a {
        public d() {
            super((byte) 0);
        }

        @Override // f.a0.a.v.a.C0015a, f.a0.a.v.a.c
        public final boolean a(Context context) {
            Object a = C0015a.a(context, "mWhiteList");
            if (!(a instanceof List)) {
                return false;
            }
            ((List) a).add(context.getPackageName());
            return true;
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class e extends C0015a {
        public e() {
            super((byte) 0);
        }

        @Override // f.a0.a.v.a.C0015a, f.a0.a.v.a.c
        public boolean a(Context context) {
            Object a = C0015a.a(context, "mWhiteListMap");
            if (!(a instanceof Map)) {
                return false;
            }
            Map map = (Map) a;
            List list = (List) map.get(0);
            if (list == null) {
                list = new ArrayList();
                map.put(0, list);
            }
            list.add(context.getPackageName());
            return true;
        }

        public /* synthetic */ e(byte b) {
            this();
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        byte b2 = 0;
        if (i2 < 24) {
            a = new C0015a(b2);
            return;
        }
        if (i2 < 26) {
            a = new d(b2);
        } else if (i2 < 28) {
            a = new e(b2);
        } else {
            a = new b(b2);
        }
    }

    public static void a(Application application) {
        if (application != null) {
            try {
                if (TextUtils.equals(Build.BRAND.toLowerCase(), "huawei")) {
                    a.a(application.getBaseContext());
                }
            } catch (Throwable unused) {
            }
        }
    }
}
