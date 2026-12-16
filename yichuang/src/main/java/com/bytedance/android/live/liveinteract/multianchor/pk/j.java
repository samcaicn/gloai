package com.bytedance.android.live.liveinteract.multianchor.pk;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MultiPkState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u0016\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u0016\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0016\"\u001a\u0010\u0000\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0006\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0003\"\u0004\b\b\u0010\u0005\"\u001a\u0010\t\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0003\"\u0004\b\u000b\u0010\u0005¨\u0006\u0017"}, d2 = {"DISABLED", "", "getDISABLED", "()I", "setDISABLED", "(I)V", "PENAL", "getPENAL", "setPENAL", "PK", "getPK", "setPK", "isPenalFinish", "", "battleSetting", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleSetting;", "serverTime", "", "isPkFinish", "transition", "curState", "action", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/IMultiAction;", "liveinteract-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class j {
    private static int a = 0;
    private static int b = 1;
    private static int c = 2;

    public static final int a() {
        return a;
    }

    public static final int b() {
        return b;
    }

    public static final int c() {
        return c;
    }

    public static final int a(int i, IMultiAction iMultiAction) {
        BattleSetting battleSetting;
        BattleSetting battleSetting2;
        IMultiAction iMultiAction2 = (IMultiAction) ZeusTransformUtils.wrapperContextForParams(iMultiAction, IMultiAction.class, "com.byted.broadcast.lite");
        l.d(iMultiAction2, "action");
        if (i == a) {
            if (!ZeusTransformUtils.instanceOf(iMultiAction2, MultiPKStartAction.class) || (battleSetting2 = ((MultiPKStartAction) ZeusTransformUtils.preCheckCast(iMultiAction2, MultiPKStartAction.class, "com.byted.broadcast.lite")).getBattleSetting()) == null) {
                return i;
            }
            if (battleSetting2.battleId == 0) {
                return a;
            }
            if (battleSetting2.finished > 0) {
                if (a(battleSetting2, br.a())) {
                    return a;
                }
                return c;
            }
            return b;
        }
        if (i == b) {
            if (ZeusTransformUtils.instanceOf(iMultiAction2, MultiPKEndAction.class)) {
                return c;
            }
            if (ZeusTransformUtils.instanceOf(iMultiAction2, MultiPenalFinishAction.class)) {
                return a;
            }
            return a;
        }
        if (i != c) {
            return i;
        }
        if (ZeusTransformUtils.instanceOf(iMultiAction2, MultiPenalFinishAction.class)) {
            return a;
        }
        if (!ZeusTransformUtils.instanceOf(iMultiAction2, MultiPKStartAction.class) || (battleSetting = ((MultiPKStartAction) ZeusTransformUtils.preCheckCast(iMultiAction2, MultiPKStartAction.class, "com.byted.broadcast.lite")).getBattleSetting()) == null) {
            return i;
        }
        if (battleSetting.finished > 0) {
            if (a(battleSetting, br.a())) {
                return a;
            }
            return c;
        }
        return b;
    }

    public static final boolean a(BattleSetting battleSetting, long j) {
        l.d(battleSetting, "battleSetting");
        return battleSetting.punishStartTimeMs != 0 ? j - battleSetting.punishStartTimeMs > battleSetting.punishDuration * ((long) 1000) : j - battleSetting.startTimeMs > (((long) battleSetting.duration) + battleSetting.punishDuration) * ((long) 1000);
    }
}
