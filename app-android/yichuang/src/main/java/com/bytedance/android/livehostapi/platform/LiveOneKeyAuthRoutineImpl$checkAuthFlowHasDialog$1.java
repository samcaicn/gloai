package com.bytedance.android.livehostapi.platform;

import com.bytedance.android.live.base.api.callback.CallbackWrapper;
import com.bytedance.android.live.l.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.coroutines.a.b;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.p;
import kotlinx.coroutines.y;

/* compiled from: LiveOneKeyAuthRoutineImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@DebugMetadata(c = "com.bytedance.android.livehostapi.platform.LiveOneKeyAuthRoutineImpl$checkAuthFlowHasDialog$1", f = "LiveOneKeyAuthRoutineImpl.kt", i = {0}, l = {68}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
final class LiveOneKeyAuthRoutineImpl$checkAuthFlowHasDialog$1 extends k implements Function2<y, d<? super ab>, Object> {
    final /* synthetic */ CallbackWrapper $callback;
    Object L$0;
    Object L$1;
    int label;
    private y p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveOneKeyAuthRoutineImpl$checkAuthFlowHasDialog$1(com.bytedance.android.live.base.api.callback.CallbackWrapper r3, kotlin.coroutines.d r4) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.live.base.api.callback.CallbackWrapper> r0 = com.bytedance.android.live.base.api.callback.CallbackWrapper.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.live.base.api.callback.CallbackWrapper r3 = (com.bytedance.android.live.base.api.callback.CallbackWrapper) r3
            java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            kotlin.coroutines.d r4 = (kotlin.coroutines.d) r4
            r2.$callback = r3
            r3 = 2
            r2.<init>(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livehostapi.platform.LiveOneKeyAuthRoutineImpl$checkAuthFlowHasDialog$1.<init>(com.bytedance.android.live.base.api.callback.CallbackWrapper, kotlin.coroutines.d):void");
    }

    public final d<ab> create(Object obj, d<?> dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        l.d(dVar2, "completion");
        LiveOneKeyAuthRoutineImpl$checkAuthFlowHasDialog$1 liveOneKeyAuthRoutineImpl$checkAuthFlowHasDialog$1 = new LiveOneKeyAuthRoutineImpl$checkAuthFlowHasDialog$1(this.$callback, dVar2);
        liveOneKeyAuthRoutineImpl$checkAuthFlowHasDialog$1.p$ = (y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite");
        return liveOneKeyAuthRoutineImpl$checkAuthFlowHasDialog$1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((LiveOneKeyAuthRoutineImpl$checkAuthFlowHasDialog$1) ZeusTransformUtils.preCheckCast(create(obj, (d) ZeusTransformUtils.preCheckCast(obj2, d.class, "com.byted.broadcast.lite")), LiveOneKeyAuthRoutineImpl$checkAuthFlowHasDialog$1.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
    }

    public final Object invokeSuspend(Object obj) {
        CallbackWrapper callbackWrapper;
        Object a = b.a();
        int i = this.label;
        if (i == 0) {
            p.a(obj);
            y yVar = this.p$;
            CallbackWrapper callbackWrapper2 = this.$callback;
            if (callbackWrapper2 != null) {
                a aVar = a.a;
                this.L$0 = yVar;
                this.L$1 = callbackWrapper2;
                this.label = 1;
                obj = aVar.a(this);
                if (obj == a) {
                    return a;
                }
                callbackWrapper = callbackWrapper2;
            }
            return ab.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        callbackWrapper = (CallbackWrapper) ZeusTransformUtils.preCheckCast(this.L$1, CallbackWrapper.class, "com.byted.broadcast.lite");
        p.a(obj);
        callbackWrapper.invoke(obj);
        return ab.a;
    }
}
