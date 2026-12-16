package kotlin.jvm.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableMap;

/* compiled from: TypeIntrinsics.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class aa {
    private static <T extends Throwable> T a(T t) {
        return (T) l.a((Throwable) t, aa.class.getName());
    }

    public static void a(Object obj, String str) {
        a((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void a(String str) {
        throw a(new ClassCastException(str));
    }

    public static ClassCastException a(ClassCastException classCastException) {
        throw ((ClassCastException) ZeusTransformUtils.preCheckCast(a(classCastException), ClassCastException.class, "com.byted.broadcast.lite"));
    }

    public static Collection a(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, KMappedMarker.class) && !ZeusTransformUtils.instanceOf(obj, KMutableCollection.class)) {
            a(obj, "kotlin.collections.MutableCollection");
        }
        return b(obj);
    }

    public static Collection b(Object obj) {
        try {
            return (Collection) ZeusTransformUtils.preCheckCast(obj, Collection.class, "com.byted.broadcast.lite");
        } catch (ClassCastException e2) {
            throw a(e2);
        }
    }

    public static boolean c(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, List.class) && (!ZeusTransformUtils.instanceOf(obj, KMappedMarker.class) || ZeusTransformUtils.instanceOf(obj, KMutableList.class));
    }

    public static List d(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, KMappedMarker.class) && !ZeusTransformUtils.instanceOf(obj, KMutableList.class)) {
            a(obj, "kotlin.collections.MutableList");
        }
        return e(obj);
    }

    public static List e(Object obj) {
        try {
            return (List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite");
        } catch (ClassCastException e2) {
            throw a(e2);
        }
    }

    public static boolean f(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, Map.class) && (!ZeusTransformUtils.instanceOf(obj, KMappedMarker.class) || ZeusTransformUtils.instanceOf(obj, KMutableMap.class));
    }

    public static Map g(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, KMappedMarker.class) && !ZeusTransformUtils.instanceOf(obj, KMutableMap.class)) {
            a(obj, "kotlin.collections.MutableMap");
        }
        return h(obj);
    }

    public static Map h(Object obj) {
        try {
            return (Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite");
        } catch (ClassCastException e2) {
            throw a(e2);
        }
    }

    public static int i(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, FunctionBase.class)) {
            return ((FunctionBase) ZeusTransformUtils.preCheckCast(obj, FunctionBase.class, "com.byted.broadcast.lite")).getArity();
        }
        if (ZeusTransformUtils.instanceOf(obj, Function0.class)) {
            return 0;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function1.class)) {
            return 1;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function2.class)) {
            return 2;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function3.class)) {
            return 3;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function4.class)) {
            return 4;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function5.class)) {
            return 5;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function6.class)) {
            return 6;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function7.class)) {
            return 7;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function8.class)) {
            return 8;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function9.class)) {
            return 9;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function10.class)) {
            return 10;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function11.class)) {
            return 11;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function12.class)) {
            return 12;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function13.class)) {
            return 13;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function14.class)) {
            return 14;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function15.class)) {
            return 15;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function16.class)) {
            return 16;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function17.class)) {
            return 17;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function18.class)) {
            return 18;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function19.class)) {
            return 19;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function20.class)) {
            return 20;
        }
        if (ZeusTransformUtils.instanceOf(obj, Function21.class)) {
            return 21;
        }
        return ZeusTransformUtils.instanceOf(obj, Function22.class) ? 22 : -1;
    }

    public static boolean a(Object obj, int i) {
        return ZeusTransformUtils.instanceOf(obj, Function.class) && i(obj) == i;
    }

    public static Object b(Object obj, int i) {
        if (obj != null && !a(obj, i)) {
            a(obj, "kotlin.jvm.functions.Function" + i);
        }
        return obj;
    }
}
