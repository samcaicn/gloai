package com.bytedance.retrofit2.rxjava2.adapter;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.CallAdapter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Scheduler;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class RxJava2CallAdapter implements CallAdapter<Object> {
    private final boolean isAsync;
    private final boolean isBody;
    private final boolean isCompletable;
    private final boolean isFlowable;
    private final boolean isMaybe;
    private final boolean isResult;
    private final boolean isSingle;
    private final Type responseType;

    @Nullable
    private final Scheduler scheduler;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RxJava2CallAdapter(Type type, @Nullable Scheduler scheduler, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.responseType = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.scheduler = scheduler;
        this.isAsync = z;
        this.isResult = z2;
        this.isBody = z3;
        this.isFlowable = z4;
        this.isSingle = z5;
        this.isMaybe = z6;
        this.isCompletable = z7;
    }

    @Override // com.bytedance.retrofit2.CallAdapter
    public Type responseType() {
        return this.responseType;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    @Override // com.bytedance.retrofit2.CallAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <R> java.lang.Object adapt(com.bytedance.retrofit2.Call<R> r3) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.retrofit2.Call> r0 = com.bytedance.retrofit2.Call.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.retrofit2.Call r3 = (com.bytedance.retrofit2.Call) r3
            boolean r0 = r2.isAsync
            if (r0 == 0) goto L14
            com.bytedance.retrofit2.rxjava2.adapter.CallEnqueueObservable r0 = new com.bytedance.retrofit2.rxjava2.adapter.CallEnqueueObservable
            r0.<init>(r3)
            goto L19
        L14:
            com.bytedance.retrofit2.rxjava2.adapter.CallExecuteObservable r0 = new com.bytedance.retrofit2.rxjava2.adapter.CallExecuteObservable
            r0.<init>(r3)
        L19:
            boolean r3 = r2.isResult
            if (r3 == 0) goto L24
            com.bytedance.retrofit2.rxjava2.adapter.ResultObservable r3 = new com.bytedance.retrofit2.rxjava2.adapter.ResultObservable
            r3.<init>(r0)
        L22:
            r0 = r3
            goto L2e
        L24:
            boolean r3 = r2.isBody
            if (r3 == 0) goto L2e
            com.bytedance.retrofit2.rxjava2.adapter.BodyObservable r3 = new com.bytedance.retrofit2.rxjava2.adapter.BodyObservable
            r3.<init>(r0)
            goto L22
        L2e:
            io.reactivex.Scheduler r3 = r2.scheduler
            if (r3 == 0) goto L36
            io.reactivex.Observable r0 = r0.subscribeOn(r3)
        L36:
            boolean r3 = r2.isFlowable
            if (r3 == 0) goto L41
            io.reactivex.BackpressureStrategy r3 = io.reactivex.BackpressureStrategy.LATEST
            io.reactivex.Flowable r3 = r0.toFlowable(r3)
            return r3
        L41:
            boolean r3 = r2.isSingle
            if (r3 == 0) goto L4a
            io.reactivex.Single r3 = r0.singleOrError()
            return r3
        L4a:
            boolean r3 = r2.isMaybe
            if (r3 == 0) goto L53
            io.reactivex.Maybe r3 = r0.singleElement()
            return r3
        L53:
            boolean r3 = r2.isCompletable
            if (r3 == 0) goto L5c
            io.reactivex.Completable r3 = r0.ignoreElements()
            return r3
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.retrofit2.rxjava2.adapter.RxJava2CallAdapter.adapt(com.bytedance.retrofit2.Call):java.lang.Object");
    }
}
