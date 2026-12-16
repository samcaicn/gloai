package kotlin.jvm.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;

/* compiled from: Reflection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class x {
    private static final y a;
    private static final KClass[] b;

    static {
        y yVar = null;
        try {
            yVar = (y) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl", "com.byted.broadcast.lite").newInstance(), y.class, "com.byted.broadcast.lite");
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (yVar == null) {
            yVar = new y();
        }
        a = yVar;
        b = new KClass[0];
    }

    public static KDeclarationContainer a(Class cls) {
        return a.a(cls, "");
    }

    public static KDeclarationContainer a(Class cls, String str) {
        return a.a(cls, str);
    }

    public static KClass b(Class cls) {
        return a.a(cls);
    }

    public static String a(Lambda lambda) {
        return a.a(lambda);
    }

    public static String a(FunctionBase functionBase) {
        return a.a((FunctionBase) ZeusTransformUtils.wrapperContextForParams(functionBase, FunctionBase.class, "com.byted.broadcast.lite"));
    }

    public static KFunction a(j jVar) {
        return a.a(jVar);
    }

    public static KProperty0 a(s sVar) {
        return a.a(sVar);
    }

    public static KProperty1 a(u uVar) {
        return a.a(uVar);
    }

    public static KMutableProperty1 a(o oVar) {
        return a.a(oVar);
    }
}
