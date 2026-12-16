package com.bytedance.android.live.liveinteract.multianchor.pk;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MultiPkState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiPKStartAction;", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/IMultiAction;", "battleSetting", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleSetting;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/BattleSetting;)V", "getBattleSetting", "()Lcom/bytedance/android/livesdkapi/depend/model/live/BattleSetting;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.h, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class MultiPKStartAction implements IMultiAction {

    /* renamed from: a, reason: from toString */
    private final BattleSetting battleSetting;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, MultiPKStartAction.class)) {
            return l.a(this.battleSetting, ((MultiPKStartAction) ZeusTransformUtils.preCheckCast(other, MultiPKStartAction.class, "com.byted.broadcast.lite")).battleSetting);
        }
        return false;
    }

    public int hashCode() {
        BattleSetting battleSetting = this.battleSetting;
        if (battleSetting != null) {
            return battleSetting.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "MultiPKStartAction(battleSetting=" + this.battleSetting + ")";
    }

    public MultiPKStartAction(BattleSetting battleSetting) {
        this.battleSetting = battleSetting;
    }

    /* renamed from: a, reason: from getter */
    public final BattleSetting getBattleSetting() {
        return this.battleSetting;
    }
}
