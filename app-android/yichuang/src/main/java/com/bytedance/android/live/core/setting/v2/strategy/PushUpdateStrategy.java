package com.bytedance.android.live.core.setting.v2.strategy;

import com.bytedance.android.live.core.setting.v2.tools.SettingReportMonitor;
import com.bytedance.android.live.core.setting.v2.tools.SettingV2Monitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PushUpdateStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016J@\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0016¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/strategy/PushUpdateStrategy;", "Lcom/bytedance/android/live/core/setting/v2/strategy/ColdUpdateStrategy;", "()V", "printLog", "", "deleteMap", "", "", "", "updateOrAdd", "printMonitor", "isSuccess", "", "isFull", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.a.d.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PushUpdateStrategy extends ColdUpdateStrategy {
    @Override // com.bytedance.android.live.core.setting.v2.strategy.ColdUpdateStrategy
    public void a(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        SettingReportMonitor settingReportMonitor = SettingReportMonitor.f3543a;
        StringBuilder sb = new StringBuilder();
        sb.append("添加数据为：");
        sb.append(map4 != null ? map4.toString() : null);
        sb.append("，删除数据长度为：");
        sb.append(map3 != null ? Integer.valueOf(map3.size()) : null);
        settingReportMonitor.d(sb.toString());
    }

    @Override // com.bytedance.android.live.core.setting.v2.strategy.ColdUpdateStrategy
    public void a(boolean z, boolean z2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        l.d(map3, "deleteMap");
        l.d(map4, "updateOrAdd");
        SettingV2Monitor.a(!z ? 1 : 0, z2 ? "full" : "incr", "frontier", SettingReportMonitor.f3543a.c("ColdStrategy_gson"), map4.size(), map3.size(), "update数据");
    }
}
