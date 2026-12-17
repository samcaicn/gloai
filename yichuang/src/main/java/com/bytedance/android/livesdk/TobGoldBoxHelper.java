package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ITobTaskMgrProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/TobGoldBoxHelper;", "", "()V", "proxy", "Lcom/bytedance/android/livesdk/ITobTaskMgrProxy;", "getProxy", "()Lcom/bytedance/android/livesdk/ITobTaskMgrProxy;", "setProxy", "(Lcom/bytedance/android/livesdk/ITobTaskMgrProxy;)V", "account-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.TobGoldBoxHelper, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TobGoldBoxHelper {
    public static final TobGoldBoxHelper a = new TobGoldBoxHelper();
    private static ITobTaskMgrProxy b;

    private TobGoldBoxHelper() {
    }

    public final ITobTaskMgrProxy a() {
        return b;
    }

    public final void a(ITobTaskMgrProxy iTobTaskMgrProxy) {
        b = (ITobTaskMgrProxy) ZeusTransformUtils.wrapperContextForParams(iTobTaskMgrProxy, ITobTaskMgrProxy.class, "com.byted.broadcast.lite");
    }
}
