package com.bytedance.android.openlive;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openlive.LiveContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: LiveContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/openlive/LiveContext$Builder$setUserIdGetter$1$1"}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class LiveContext$Builder$setUserIdGetter$$inlined$apply$lambda$1 extends m implements Function0<String> {
    final /* synthetic */ LiveContext.Builder.IUserIdGetter $userIdGetter$inlined;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveContext$Builder$setUserIdGetter$$inlined$apply$lambda$1(LiveContext.Builder.IUserIdGetter iUserIdGetter) {
        super(0);
        this.$userIdGetter$inlined = (LiveContext.Builder.IUserIdGetter) ZeusTransformUtils.wrapperContextForParams(iUserIdGetter, LiveContext.Builder.IUserIdGetter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final String invoke() {
        return this.$userIdGetter$inlined.getUserId();
    }
}
