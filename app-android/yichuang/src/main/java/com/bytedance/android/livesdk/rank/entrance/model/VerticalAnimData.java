package com.bytedance.android.livesdk.rank.entrance.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RankEntranceData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/model/VerticalAnimData;", "Lcom/bytedance/android/livesdk/rank/entrance/model/IAnimData;", "tob", "", "nextData", "Lcom/bytedance/android/livesdk/rank/entrance/model/RankPage;", "(ZLcom/bytedance/android/livesdk/rank/entrance/model/RankPage;)V", "getNextData", "()Lcom/bytedance/android/livesdk/rank/entrance/model/RankPage;", "getTob", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.d.f, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class VerticalAnimData implements IAnimData {

    /* renamed from: a, reason: from toString */
    private final boolean tob;
    private final RankPage b;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, VerticalAnimData.class)) {
            return false;
        }
        VerticalAnimData verticalAnimData = (VerticalAnimData) ZeusTransformUtils.preCheckCast(other, VerticalAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.tob == verticalAnimData.tob && l.a(getB(), verticalAnimData.getB());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        boolean z = this.tob;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = i * 31;
        RankPage b = getB();
        return i2 + (b != null ? b.hashCode() : 0);
    }

    public VerticalAnimData(boolean z, RankPage rankPage) {
        l.d(rankPage, "nextData");
        this.tob = z;
        this.b = rankPage;
    }

    @Override // com.bytedance.android.livesdk.rank.entrance.model.IAnimData
    /* renamed from: a, reason: from getter */
    public RankPage getB() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getTob() {
        return this.tob;
    }

    public String toString() {
        return "VerticalAnimData(tob=" + this.tob + ", nextData=" + getB() + ')';
    }
}
