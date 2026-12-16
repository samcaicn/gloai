package com.bytedance.android.livesdk.rank.entrance.model;

import com.bytedance.android.livesdk.rank.entrance.animator.Action;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RankEntranceData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/model/RankEntranceAction;", "", "action", "Lcom/bytedance/android/livesdk/rank/entrance/animator/Action;", "data", "Lcom/bytedance/android/livesdk/rank/entrance/model/RankEntranceData;", "(Lcom/bytedance/android/livesdk/rank/entrance/animator/Action;Lcom/bytedance/android/livesdk/rank/entrance/model/RankEntranceData;)V", "getAction", "()Lcom/bytedance/android/livesdk/rank/entrance/animator/Action;", "getData", "()Lcom/bytedance/android/livesdk/rank/entrance/model/RankEntranceData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.d.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class RankEntranceAction {

    /* renamed from: a, reason: from toString */
    private final Action action;

    /* renamed from: b, reason: from toString */
    private final RankEntranceData data;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, RankEntranceAction.class)) {
            return false;
        }
        RankEntranceAction rankEntranceAction = (RankEntranceAction) ZeusTransformUtils.preCheckCast(other, RankEntranceAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.action, rankEntranceAction.action) && l.a(this.data, rankEntranceAction.data);
    }

    public int hashCode() {
        Action action = this.action;
        int hashCode = (action != null ? action.hashCode() : 0) * 31;
        RankEntranceData rankEntranceData = this.data;
        return hashCode + (rankEntranceData != null ? rankEntranceData.hashCode() : 0);
    }

    public RankEntranceAction(Action action, RankEntranceData rankEntranceData) {
        l.d(action, "action");
        l.d(rankEntranceData, "data");
        this.action = action;
        this.data = rankEntranceData;
    }

    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final RankEntranceData getData() {
        return this.data;
    }

    public String toString() {
        return "RankEntranceAction(action=" + this.action + ", data=" + this.data + ')';
    }
}
