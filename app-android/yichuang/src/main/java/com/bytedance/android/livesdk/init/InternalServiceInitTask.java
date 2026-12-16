package com.bytedance.android.livesdk.init;

import com.bytedance.android.live.annotation.Task;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.uikit.dialog.b;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.launch.AbsTask;
import com.bytedance.android.livesdk.launch.WorkThreadTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.List;

@Task(2)
@WorkThreadTask
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class InternalServiceInitTask extends AbsTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$run$0() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.launch.AbsTask
    public void run() {
        b.a(new b.InterfaceC0027b() { // from class: com.bytedance.android.livesdk.init.-$$Lambda$InternalServiceInitTask$G8K3sWem9yEJVdvd7KVsTFg7boY
            @Override // com.bytedance.android.live.uikit.dialog.b.InterfaceC0027b
            public final boolean isToggled() {
                return InternalServiceInitTask.lambda$run$0();
            }
        });
        h.k().c().a().a();
        h.k().c().b().a();
        IPullStreamService iPullStreamService = (IPullStreamService) ZeusTransformUtils.preCheckCast(e.a(IPullStreamService.class), IPullStreamService.class, "com.byted.broadcast.lite");
        if (iPullStreamService != null) {
            iPullStreamService.getDnsOptimizer().sync(true);
        }
    }

    @Override // com.bytedance.android.livesdk.launch.AbsTask
    public List<Integer> preTasks() {
        return Arrays.asList(1);
    }
}
