package com.bytedance.android.livesdk.log.filter;

import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: LiveEndPageFilter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/log/filter/LiveEndPageFilter;", "Lcom/bytedance/android/livesdk/log/filter/AbsLiveLogFilter;", "Lcom/bytedance/android/livesdk/log/model/LiveEndPageLog;", "()V", "filter", "", "map", "", "", "data", "livelogger_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.u.b.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveEndPageFilter extends a<LiveEndPageLog> {
    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (LiveEndPageLog) ZeusTransformUtils.preCheckCast(obj, LiveEndPageLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(Map<String, String> map, LiveEndPageLog liveEndPageLog) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(map2, (Map<String, String>) liveEndPageLog);
        if (liveEndPageLog == null) {
            return;
        }
        if (!StringUtils.isEmpty(liveEndPageLog.getA()) && map2 != null) {
        }
        if (!StringUtils.isEmpty(liveEndPageLog.getC()) && map2 != null) {
        }
        if (StringUtils.isEmpty(liveEndPageLog.getB()) || map2 == null) {
            return;
        }
    }
}
