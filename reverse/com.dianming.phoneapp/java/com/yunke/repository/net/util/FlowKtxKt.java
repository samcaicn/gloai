package com.yunke.repository.net.util;
public final class FlowKtxKt {

    public static final kotlinx.coroutines.Job collectIn(kotlinx.coroutines.flow.Flow p8, androidx.lifecycle.LifecycleOwner p9, androidx.lifecycle.Lifecycle$State p10, kotlin.jvm.functions.Function1 p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "lifecycleOwner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "minActiveState");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "listenerBuilder");
        return kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p9), 0, 0, new com.yunke.repository.net.util.FlowKtxKt$collectIn$1(p8, p9, p10, p11, 0), 3, 0);
    }

    public static synthetic kotlinx.coroutines.Job collectIn$default(kotlinx.coroutines.flow.Flow p0, androidx.lifecycle.LifecycleOwner p1, androidx.lifecycle.Lifecycle$State p2, kotlin.jvm.functions.Function1 p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = androidx.lifecycle.Lifecycle$State.STARTED;
        }
        return com.yunke.repository.net.util.FlowKtxKt.collectIn(p0, p1, p2, p3);
    }

    public static final kotlinx.coroutines.flow.Flow launchFlow(kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "requestBlock");
        return kotlinx.coroutines.flow.FlowKt.onCompletion(kotlinx.coroutines.flow.FlowKt.onStart(kotlinx.coroutines.flow.FlowKt.flow(new com.yunke.repository.net.util.FlowKtxKt$launchFlow$1(p2, 0)), new com.yunke.repository.net.util.FlowKtxKt$launchFlow$2(p3, 0)), new com.yunke.repository.net.util.FlowKtxKt$launchFlow$3(p4, 0));
    }

    public static synthetic kotlinx.coroutines.flow.Flow launchFlow$default(kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return com.yunke.repository.net.util.FlowKtxKt.launchFlow(p1, p2, p3);
    }
}
