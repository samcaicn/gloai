package kotlin.jvm.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;

/* compiled from: ReflectionFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class y {
    public KFunction a(j jVar) {
        return jVar;
    }

    public KMutableProperty1 a(o oVar) {
        return oVar;
    }

    public KProperty0 a(s sVar) {
        return sVar;
    }

    public KProperty1 a(u uVar) {
        return uVar;
    }

    public KDeclarationContainer a(Class cls, String str) {
        return new PackageReference(cls, str);
    }

    public KClass a(Class cls) {
        return new ClassReference(cls);
    }

    public String a(Lambda lambda) {
        return a((FunctionBase) lambda);
    }

    public String a(FunctionBase functionBase) {
        String obj = ((FunctionBase) ZeusTransformUtils.wrapperContextForParams(functionBase, FunctionBase.class, "com.byted.broadcast.lite")).getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }
}
