package kotlin.jvm.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty;

/* compiled from: PropertyReference.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class r extends c implements KProperty {
    public r() {
    }

    public r(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
    }

    @Override // kotlin.jvm.internal.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public KProperty getReflected() {
        return (KProperty) ZeusTransformUtils.preCheckCast(super.getReflected(), KProperty.class, "com.byted.broadcast.lite");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(obj, r.class)) {
            r rVar = (r) ZeusTransformUtils.preCheckCast(obj, r.class, "com.byted.broadcast.lite");
            return getOwner().equals(rVar.getOwner()) && getName().equals(rVar.getName()) && getSignature().equals(rVar.getSignature()) && l.a(getBoundReceiver(), rVar.getBoundReceiver());
        }
        if (ZeusTransformUtils.instanceOf(obj, KProperty.class)) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    public String toString() {
        KCallable compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
