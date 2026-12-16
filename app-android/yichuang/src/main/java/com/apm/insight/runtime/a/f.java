package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.runtime.a.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static volatile f f825a;

    /* renamed from: b, reason: collision with root package name */
    private Context f826b;

    /* renamed from: c, reason: collision with root package name */
    private Map<CrashType, c> f827c;
    private b d;
    private d e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.apm.insight.runtime.a.f$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f828a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f828a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f828a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f828a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f828a[CrashType.ANR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f828a[CrashType.DART.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f828a[CrashType.CUSTOM_JAVA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f828a[CrashType.BLOCK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f828a[CrashType.ENSURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private f(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f827c = new HashMap();
        this.f826b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        try {
            this.d = b.d();
            this.e = new d(this.f826b);
        } catch (Throwable th) {
            com.apm.insight.b.a().a("NPTH_CATCH", th);
        }
    }

    private c a(CrashType crashType) {
        c cVar = (c) ZeusTransformUtils.preCheckCast(this.f827c.get(crashType), c.class, "com.byted.broadcast.lite");
        if (cVar != null) {
            return cVar;
        }
        switch (AnonymousClass1.f828a[crashType.ordinal()]) {
            case 1:
                cVar = new j(this.f826b, this.d, this.e);
                break;
            case 2:
                cVar = new k(this.f826b, this.d, this.e);
                break;
            case 3:
                cVar = new l(this.f826b, this.d, this.e);
                break;
            case 4:
                cVar = new a(this.f826b, this.d, this.e);
                break;
            case 5:
                cVar = new h(this.f826b, this.d, this.e);
                break;
            case 6:
                cVar = new g(this.f826b, this.d, this.e);
                break;
            case 7:
                cVar = new e(this.f826b, this.d, this.e);
                break;
            case 8:
                cVar = new i(this.f826b, this.d, this.e);
                break;
        }
        if (cVar != null) {
            this.f827c.put(crashType, cVar);
        }
        return cVar;
    }

    public static f a() {
        if (f825a == null) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                throw new IllegalArgumentException("NpthBus not init");
            }
            f825a = new f(context);
        }
        return f825a;
    }

    public com.apm.insight.entity.a a(CrashType crashType, com.apm.insight.entity.a aVar) {
        c a2;
        return (crashType == null || (a2 = a(crashType)) == null) ? aVar : a2.a(aVar, null, false);
    }

    public com.apm.insight.entity.a a(CrashType crashType, com.apm.insight.entity.a aVar, c.a aVar2, boolean z) {
        c a2;
        return (crashType == null || (a2 = a(crashType)) == null) ? aVar : a2.a(aVar, (c.a) ZeusTransformUtils.wrapperContextForParams(aVar2, c.a.class, "com.byted.broadcast.lite"), z);
    }

    public com.apm.insight.entity.a a(List<com.apm.insight.entity.a> list, JSONArray jSONArray) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        com.apm.insight.entity.a aVar = new com.apm.insight.entity.a();
        JSONArray jSONArray2 = new JSONArray();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            jSONArray2.put(((com.apm.insight.entity.a) ZeusTransformUtils.preCheckCast(it.next(), com.apm.insight.entity.a.class, "com.byted.broadcast.lite")).h());
        }
        aVar.a("data", (Object) jSONArray2);
        aVar.a("all_data", (Object) jSONArray);
        Header a2 = Header.a(this.f826b);
        Header.a(a2);
        a2.c();
        a2.d();
        a2.e();
        Header.b(a2);
        aVar.a(a2);
        return aVar;
    }
}
