package kotlin.jvm.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.reflect.KCallable;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty1;

/* compiled from: MutablePropertyReference1.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class o extends n implements KMutableProperty1 {
    public o() {
    }

    public o(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }

    @Override // kotlin.jvm.internal.c
    public KCallable computeReflected() {
        return x.a(this);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return a(obj);
    }

    @Override // kotlin.reflect.KProperty1
    public KProperty1.a a() {
        return ((KMutableProperty1) ZeusTransformUtils.preCheckCast(getReflected(), KMutableProperty1.class, "com.byted.broadcast.lite")).a();
    }
}
