package kotlin.coroutines.jvm.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;

/* compiled from: DebugProbes.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\"\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0001\u001a\u0014\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0001\u001a\u0014\u0010\u0007\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0001¨\u0006\b"}, d2 = {"probeCoroutineCreated", "Lkotlin/coroutines/Continuation;", "T", "completion", "probeCoroutineResumed", "", "frame", "probeCoroutineSuspended", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1}, xi = 48)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class g {
    public static final <T> Continuation<T> a(Continuation<? super T> continuation) {
        Continuation<T> completion = (Continuation) ZeusTransformUtils.wrapperContextForParams(continuation, Continuation.class, "com.byted.broadcast.lite");
        l.e(completion, "completion");
        return completion;
    }

    public static final void b(Continuation<?> continuation) {
        Continuation frame = (Continuation) ZeusTransformUtils.wrapperContextForParams(continuation, Continuation.class, "com.byted.broadcast.lite");
        l.e(frame, "frame");
    }

    public static final void c(Continuation<?> continuation) {
        Continuation frame = (Continuation) ZeusTransformUtils.wrapperContextForParams(continuation, Continuation.class, "com.byted.broadcast.lite");
        l.e(frame, "frame");
    }
}
