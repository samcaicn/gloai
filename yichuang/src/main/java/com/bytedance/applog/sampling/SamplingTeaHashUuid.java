package com.bytedance.applog.sampling;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.sampling.util.TeaHashSamplingUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SamplingTeaHashUuid extends AbsSamplingStrategy {
    /* JADX INFO: Access modifiers changed from: package-private */
    public SamplingTeaHashUuid(int i, Set<String> set, Map<String, List<Set<String>>> map, Map<String, List<Map<String, Object>>> map2) {
        super(i, (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.applog.sampling.AbsSamplingStrategy
    public boolean isHitSamplingDrop(AbsSamplingUser absSamplingUser) {
        AbsSamplingUser absSamplingUser2 = (AbsSamplingUser) ZeusTransformUtils.wrapperContextForParams(absSamplingUser, AbsSamplingUser.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int checkSamplingRate = checkSamplingRate();
        if (checkSamplingRate < 0) {
            return true;
        }
        if (checkSamplingRate <= 0 && absSamplingUser2 != null && !TextUtils.isEmpty(absSamplingUser2.getAppIdCallback()) && !TextUtils.isEmpty(absSamplingUser2.getDeviceIdCallback())) {
            if (!TextUtils.isEmpty(absSamplingUser2.getUserUniqueIdCallback())) {
                return !TeaHashSamplingUtils.hitSampling(absSamplingUser2.getAppIdCallback() + ":" + absSamplingUser2.getUserUniqueIdCallback(), 10000L, this.mSamplingRate);
            }
            if (!TextUtils.isEmpty(absSamplingUser2.getUserTypeCallback()) && !TextUtils.isEmpty(absSamplingUser2.getUserIdCallback())) {
                String str = absSamplingUser2.getUserTypeCallback() + "_" + absSamplingUser2.getUserIdCallback();
                return !TeaHashSamplingUtils.hitSampling(absSamplingUser2.getAppIdCallback() + ":" + str, 10000L, this.mSamplingRate);
            }
        }
        return false;
    }
}
