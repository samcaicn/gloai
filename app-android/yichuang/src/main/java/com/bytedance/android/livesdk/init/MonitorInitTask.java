package com.bytedance.android.livesdk.init;

import com.bytedance.android.live.annotation.Task;
import com.bytedance.android.live.core.performance.b;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.launch.AbsTask;
import com.bytedance.android.livesdk.launch.WorkThreadTask;

@Task(3)
@WorkThreadTask
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class MonitorInitTask extends AbsTask {
    @Override // com.bytedance.android.livesdk.launch.AbsTask
    public void run() {
        b.a().a(false, LiveInitSettingKeys.get_LIVE_PERFORMANCE_SAMPLE_RATE());
        c.a(false);
    }
}
