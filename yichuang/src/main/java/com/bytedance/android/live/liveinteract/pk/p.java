package com.bytedance.android.live.liveinteract.pk;

import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: PkTeamTaskState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0016\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"reset", "", "curState", "Lcom/bytedance/android/live/liveinteract/pk/PkTeamTaskState;", "transition", "action", "Lcom/bytedance/android/live/liveinteract/pk/IPkTeamTaskAction;", "liveinteract-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class p {
    public static final void a(PkTeamTaskState pkTeamTaskState, IPkTeamTaskAction iPkTeamTaskAction) {
        IPkTeamTaskAction iPkTeamTaskAction2 = (IPkTeamTaskAction) ZeusTransformUtils.wrapperContextForParams(iPkTeamTaskAction, IPkTeamTaskAction.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(pkTeamTaskState, "curState");
        kotlin.jvm.internal.l.d(iPkTeamTaskAction2, "action");
        if (pkTeamTaskState.getA() == c.h.a) {
            if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskEggTipAction.class)) {
                pkTeamTaskState.a(c.h.b);
                return;
            }
            if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskNoticeAction.class)) {
                pkTeamTaskState.a(c.h.c);
                return;
            }
            if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskStartAction.class)) {
                pkTeamTaskState.a(c.h.d);
                return;
            }
            if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskSucceedAction.class)) {
                pkTeamTaskState.a(c.h.e);
                return;
            }
            if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskWaitingAdditionAction.class)) {
                pkTeamTaskState.a(c.h.g);
                return;
            }
            if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskInAdditionAction.class)) {
                pkTeamTaskState.a(c.h.h);
                return;
            } else if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskAdditionFinishAction.class)) {
                pkTeamTaskState.a(c.h.i);
                return;
            } else {
                if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskFinishAction.class)) {
                    pkTeamTaskState.a(c.h.a);
                    return;
                }
                return;
            }
        }
        if (pkTeamTaskState.getA() == c.h.b) {
            if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskNoticeAction.class)) {
                pkTeamTaskState.a(c.h.c);
                return;
            }
            return;
        }
        if (pkTeamTaskState.getA() == c.h.c) {
            if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskStartAction.class)) {
                pkTeamTaskState.a(c.h.d);
                return;
            }
            return;
        }
        if (pkTeamTaskState.getA() == c.h.d) {
            if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskSucceedAction.class)) {
                pkTeamTaskState.a(c.h.e);
                return;
            } else if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskFailureAction.class)) {
                pkTeamTaskState.a(c.h.f);
                return;
            } else {
                if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskFinishAction.class)) {
                    pkTeamTaskState.a(c.h.a);
                    return;
                }
                return;
            }
        }
        if (pkTeamTaskState.getA() == c.h.e) {
            if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskWaitingAdditionAction.class)) {
                pkTeamTaskState.a(c.h.g);
                return;
            } else {
                if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskInAdditionAction.class)) {
                    pkTeamTaskState.a(c.h.h);
                    return;
                }
                return;
            }
        }
        if (pkTeamTaskState.getA() == c.h.f) {
            if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskFinishAction.class)) {
                pkTeamTaskState.a(c.h.a);
            }
        } else if (pkTeamTaskState.getA() == c.h.g) {
            if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskInAdditionAction.class)) {
                pkTeamTaskState.a(c.h.h);
            }
        } else if (pkTeamTaskState.getA() == c.h.h) {
            if (ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskAdditionFinishAction.class)) {
                pkTeamTaskState.a(c.h.i);
            }
        } else if (pkTeamTaskState.getA() == c.h.i && ZeusTransformUtils.instanceOf(iPkTeamTaskAction2, TaskFinishAction.class)) {
            pkTeamTaskState.a(c.h.a);
        }
    }

    public static final void a(PkTeamTaskState pkTeamTaskState) {
        kotlin.jvm.internal.l.d(pkTeamTaskState, "curState");
        pkTeamTaskState.a(c.h.a);
    }
}
