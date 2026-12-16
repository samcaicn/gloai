package kotlin.jvm.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty0;

/* compiled from: PropertyReference0.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class s extends r implements KProperty0 {
    public s(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }

    @Override // kotlin.jvm.internal.c
    public KCallable computeReflected() {
        return x.a(this);
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return c();
    }

    @Override // kotlin.reflect.KProperty0
    public KProperty0.a a() {
        return ((KProperty0) ZeusTransformUtils.preCheckCast(getReflected(), KProperty0.class, "com.byted.broadcast.lite")).a();
    }
}
