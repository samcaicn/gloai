package com.bytedance.android.livesdk.init;

import com.bytedance.android.live.annotation.Task;
import com.bytedance.android.livesdk.launch.AbsTask;
import com.bytedance.android.livesdk.launch.WorkThreadTask;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.bytedance.ies.d.a.a;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import java.util.Arrays;
import java.util.List;

@Task(4)
@WorkThreadTask
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TaskManagerInitTask extends AbsTask {
    @Override // com.bytedance.android.livesdk.launch.AbsTask
    public void run() {
        com.bytedance.ies.d.a.a.a().a(new a.a().a(PThreadExecutorsUtils.newCachedThreadPool(new SimpleThreadFactory("live-work-threads", true))));
    }

    @Override // com.bytedance.android.livesdk.launch.AbsTask
    public List<Integer> preTasks() {
        return Arrays.asList(0);
    }
}
