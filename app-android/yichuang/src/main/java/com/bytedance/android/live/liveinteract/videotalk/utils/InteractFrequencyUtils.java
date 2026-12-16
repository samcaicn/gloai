package com.bytedance.android.live.liveinteract.videotalk.utils;

import com.bytedance.android.livesdk.config.link.InteractFrequencyConfig;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class InteractFrequencyUtils {
    private InteractFrequencyConfig mConfig;
    private List<Long> records = new ArrayList();
    private long lastTs = 0;

    public InteractFrequencyUtils(InteractFrequencyConfig interactFrequencyConfig) {
        this.mConfig = interactFrequencyConfig;
    }

    public boolean canOperate() {
        if (this.mConfig != null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.lastTs <= this.mConfig.cdTime * 1000) {
                return false;
            }
            this.records.add(Long.valueOf(currentTimeMillis));
            if (!Lists.isEmpty(this.records) && this.records.size() > this.mConfig.maxCount) {
                List<Long> list = this.records;
                if (currentTimeMillis - ((Long) ZeusTransformUtils.preCheckCast(list.get(list.size() - this.mConfig.maxCount), Long.class, "com.byted.broadcast.lite")).longValue() < this.mConfig.gapTime * 1000) {
                    this.lastTs = currentTimeMillis;
                    return false;
                }
            }
        }
        return true;
    }
}
