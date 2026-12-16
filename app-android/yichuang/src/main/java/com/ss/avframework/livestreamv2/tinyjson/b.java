package com.ss.avframework.livestreamv2.tinyjson;

import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: definition.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a\u0010\u0010\u0004\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0002\u001a\u0010\u0010\u0005\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0002\u001a\u0010\u0010\u0006\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0002\u001a\u0010\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0002\u001a\u0010\u0010\b\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0002\u001a\u0010\u0010\t\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0002\u001a\u0010\u0010\n\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0002\u001a\u001c\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u001a3\u0010\u0011\u001a\u0004\u0018\u0001H\u0012\"\b\b\u0000\u0010\u0013*\u00020\u000f\"\b\b\u0001\u0010\u0012*\u00020\u000f*\u0002H\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0002¢\u0006\u0002\u0010\u0015\"\u0019\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0016"}, d2 = {"isDirectType", "", "Ljava/lang/Class;", "(Ljava/lang/Class;)Z", "isBoolean", "isByte", "isDouble", "isFloat", "isInt", "isLong", "isShort", "safelySet", "", "Ljava/lang/reflect/Field;", "obj", "", "value", "smartCastAs", "R", "T", DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;", "velive_release"}, k = 2, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b {
    public static final boolean a(Class<?> isDirectType) {
        l.e(isDirectType, "$this$isDirectType");
        return isDirectType.isPrimitive() || isDirectType.isAssignableFrom(String.class) || isDirectType.isAssignableFrom(JSONObject.class) || isDirectType.isAssignableFrom(JSONArray.class) || l.a(isDirectType, Boolean.class) || l.a(isDirectType, Integer.class) || l.a(isDirectType, Float.class) || l.a(isDirectType, Double.class) || l.a(isDirectType, Short.class) || l.a(isDirectType, Byte.class);
    }

    private static final boolean b(Class<?> cls) {
        return l.a(cls, Integer.TYPE) || l.a(cls, Integer.class) || l.a(cls, Integer.TYPE);
    }

    private static final boolean c(Class<?> cls) {
        return l.a(cls, Float.TYPE) || l.a(cls, Float.class) || l.a(cls, Float.TYPE);
    }

    private static final boolean d(Class<?> cls) {
        return l.a(cls, Long.TYPE) || l.a(cls, Long.class) || l.a(cls, Long.TYPE);
    }

    private static final boolean e(Class<?> cls) {
        return l.a(cls, Double.TYPE) || l.a(cls, Double.class) || l.a(cls, Double.TYPE);
    }

    private static final boolean f(Class<?> cls) {
        return l.a(cls, Short.TYPE) || l.a(cls, Short.class) || l.a(cls, Short.TYPE);
    }

    private static final boolean g(Class<?> cls) {
        return l.a(cls, Boolean.TYPE) || l.a(cls, Boolean.class) || l.a(cls, Boolean.TYPE);
    }

    private static final boolean h(Class<?> cls) {
        return l.a(cls, Byte.TYPE) || l.a(cls, Byte.class) || l.a(cls, Byte.TYPE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0181, code lost:
    
        if (java.util.Map.class.isAssignableFrom(r4) != false) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T, R> R a(T r3, java.lang.Class<R> r4) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.tinyjson.b.a(java.lang.Object, java.lang.Class):java.lang.Object");
    }

    public static final void a(Field safelySet, Object obj, Object obj2) {
        l.e(safelySet, "$this$safelySet");
        l.e(obj, "obj");
        try {
            safelySet.set(obj, obj2);
        } catch (Exception unused) {
        }
    }
}
