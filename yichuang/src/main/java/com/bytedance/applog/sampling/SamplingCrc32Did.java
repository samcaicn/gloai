package com.bytedance.applog.sampling;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.CRC32;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SamplingCrc32Did extends AbsSamplingStrategy {
    /* JADX INFO: Access modifiers changed from: package-private */
    public SamplingCrc32Did(int i, Set<String> set, Map<String, List<Set<String>>> map, Map<String, List<Map<String, Object>>> map2) {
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
        if (checkSamplingRate > 0 || absSamplingUser2 == null || TextUtils.isEmpty(absSamplingUser2.getDeviceIdCallback())) {
            return false;
        }
        CRC32 crc32 = new CRC32();
        crc32.update(absSamplingUser2.getDeviceIdCallback().getBytes());
        return crc32.getValue() % 10000 >= ((long) this.mSamplingRate);
    }
}
