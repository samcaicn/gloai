package c.a.concurrent.scheduler;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: CreateMainScheduler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"createMainScheduler", "Lbytekn/foundation/concurrent/scheduler/Scheduler;", "kn_common_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class c {
    public static final Scheduler a() {
        return (Scheduler) ZeusTransformUtils.preCheckCast(new MainScheduler(), Scheduler.class, "com.byted.broadcast.lite");
    }
}
