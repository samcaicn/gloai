package com.bytedance.android.livesdkapi.livestate;

import com.bytedance.android.livesdkapi.model.UserLiveStatusModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LiveStateRequest.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "", "", "", "Lcom/bytedance/android/livesdkapi/model/UserLiveStatusModel;", "invoke"}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class LiveStateRequest$Builder$callback$1 extends m implements Function1<Map<Long, ? extends Map<String, ? extends UserLiveStatusModel>>, ab> {
    public static final LiveStateRequest$Builder$callback$1 INSTANCE = new LiveStateRequest$Builder$callback$1();

    LiveStateRequest$Builder$callback$1() {
        super(1);
    }

    public final void invoke(Map<Long, ? extends Map<String, ? extends UserLiveStatusModel>> map) {
        l.d((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "it");
    }

    public /* synthetic */ Object invoke(Object obj) {
        invoke((Map<Long, ? extends Map<String, ? extends UserLiveStatusModel>>) ZeusTransformUtils.preCheckCast(obj, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return ab.a;
    }
}
