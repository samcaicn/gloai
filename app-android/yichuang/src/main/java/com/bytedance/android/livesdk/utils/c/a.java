package com.bytedance.android.livesdk.utils.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Flowable;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableRetryWhen;
import io.reactivex.plugins.RxJavaPlugins;

/* compiled from: FlowableWapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a<T> {
    private Flowable<T> a;

    private a(Flowable<T> flowable) {
        this.a = flowable;
    }

    public static <T> a<T> a(Flowable<T> flowable) {
        return new a<>(flowable);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> a(Function<? super Flowable<Throwable>, ? extends org.a.b<?>> function) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ObjectHelper.requireNonNull(function2, "handler is null");
        return RxJavaPlugins.onAssembly(new FlowableRetryWhen(this.a, function2));
    }
}
