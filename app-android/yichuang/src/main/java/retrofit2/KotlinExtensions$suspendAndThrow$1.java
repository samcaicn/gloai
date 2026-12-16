package retrofit2;

import com.umeng.commonsdk.statistics.UMErrorCode;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import l.j.a;
import l.j.e.a.c;

/* compiled from: KotlinExtensions.kt */
@c(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {UMErrorCode.E_UM_BE_RAW_OVERSIZE}, m = "suspendAndThrow")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public final class KotlinExtensions$suspendAndThrow$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public KotlinExtensions$suspendAndThrow$1(a aVar) {
        super(aVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return KotlinExtensions.d(null, this);
    }
}
