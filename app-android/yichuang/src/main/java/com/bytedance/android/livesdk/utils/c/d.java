package com.bytedance.android.livesdk.utils.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.operators.flowable.FlowableSingleSingle;
import io.reactivex.internal.operators.single.SingleToFlowable;
import io.reactivex.plugins.RxJavaPlugins;

/* compiled from: SingleWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d<T> {
    private Single<T> a;

    public d(Single<T> single) {
        this.a = single;
    }

    public static <T> d<T> a(Single<T> single) {
        return new d<>(single);
    }

    public final Single<T> a(Function<? super Flowable<Throwable>, ? extends org.a.b<?>> function) {
        return RxJavaPlugins.onAssembly(new FlowableSingleSingle(a.a(a()).a((Function<? super Flowable<Throwable>, ? extends org.a.b<?>>) ZeusTransformUtils.wrapperContextForParams(function, Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), (Object) null));
    }

    public final Flowable<T> a() {
        if (ZeusTransformUtils.instanceOf(this, FuseToFlowable.class)) {
            return ((FuseToFlowable) ZeusTransformUtils.preCheckCast(this.a, FuseToFlowable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).fuseToFlowable();
        }
        return RxJavaPlugins.onAssembly(new SingleToFlowable(this.a));
    }
}
