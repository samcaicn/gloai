package com.bytedance.android.livesdk.utils;

import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: ManyAnimator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006*\u0018\b\u0000\u0010\u0007\"\b\u0012\u0004\u0012\u00020\u00050\b2\b\u0012\u0004\u0012\u00020\u00050\b¨\u0006\t"}, d2 = {"quickAnimate", "Lcom/bytedance/android/livesdk/utils/ManyAnimator$Controller;", "init", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdk/utils/ManyAnimator;", "", "Lkotlin/ExtensionFunctionType;", "Listener", "Lkotlin/Function0;", "liveutility_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class az {
    public static final ManyAnimator.a a(Function1<? super ManyAnimator, kotlin.ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(function12, "init");
        ManyAnimator manyAnimator = new ManyAnimator();
        function12.invoke(manyAnimator);
        return new ManyAnimator.a(manyAnimator);
    }
}
