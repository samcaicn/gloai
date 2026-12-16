package com.bytedance.android.livesdkapi.livestate;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LiveStateRequest.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class LiveStateRequest$Builder$errorCallback$1 extends m implements Function1<Throwable, ab> {
    public static final LiveStateRequest$Builder$errorCallback$1 INSTANCE = new LiveStateRequest$Builder$errorCallback$1();

    LiveStateRequest$Builder$errorCallback$1() {
        super(1);
    }

    public final void invoke(Throwable th) {
        l.d(th, "it");
    }

    public /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return ab.a;
    }
}
