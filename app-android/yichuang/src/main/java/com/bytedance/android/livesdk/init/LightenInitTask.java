package com.bytedance.android.livesdk.init;

import android.content.Context;
import com.bytedance.android.live.annotation.Task;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.launch.AbsTask;
import com.bytedance.android.livesdk.launch.WorkThreadTask;
import com.bytedance.lighten.a.p;
import com.bytedance.lighten.a.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;

@Task(8)
@WorkThreadTask
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LightenInitTask extends AbsTask {
    @Override // com.bytedance.android.livesdk.launch.AbsTask
    public void run() {
        p.a(q.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a());
    }
}
