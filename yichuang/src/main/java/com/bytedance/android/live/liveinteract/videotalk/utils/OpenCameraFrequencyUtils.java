package com.bytedance.android.live.liveinteract.videotalk.utils;

import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.link.SwitchCameraFrequencyConfig;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class OpenCameraFrequencyUtils {
    private List<Long> records = new ArrayList();
    private long lastTs = 0;

    public boolean canOpenCamera() {
        SwitchCameraFrequencyConfig switchCameraFrequencyConfig = (SwitchCameraFrequencyConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.CAMERA_FREQUENCY_CONFIG.getValue(), SwitchCameraFrequencyConfig.class, "com.byted.broadcast.lite");
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastTs <= switchCameraFrequencyConfig.cdTime * 1000) {
            return false;
        }
        this.records.add(Long.valueOf(currentTimeMillis));
        if (!Lists.isEmpty(this.records) && this.records.size() > switchCameraFrequencyConfig.maxCount) {
            List<Long> list = this.records;
            if (currentTimeMillis - ((Long) ZeusTransformUtils.preCheckCast(list.get(list.size() - switchCameraFrequencyConfig.maxCount), Long.class, "com.byted.broadcast.lite")).longValue() < switchCameraFrequencyConfig.gapTime * 1000) {
                this.lastTs = currentTimeMillis;
                return false;
            }
        }
        return true;
    }
}
