package com.bytedance.android.livesdk.rank.entrance.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RankEntranceData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/model/HorizontalAnimData;", "Lcom/bytedance/android/livesdk/rank/entrance/model/IAnimData;", "nextData", "Lcom/bytedance/android/livesdk/rank/entrance/model/RankPage;", "(Lcom/bytedance/android/livesdk/rank/entrance/model/RankPage;)V", "getNextData", "()Lcom/bytedance/android/livesdk/rank/entrance/model/RankPage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.d.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class HorizontalAnimData implements IAnimData {
    private final RankPage a;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, HorizontalAnimData.class)) {
            return l.a(getA(), ((HorizontalAnimData) ZeusTransformUtils.preCheckCast(other, HorizontalAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA());
        }
        return false;
    }

    public int hashCode() {
        RankPage a = getA();
        if (a != null) {
            return a.hashCode();
        }
        return 0;
    }

    public HorizontalAnimData(RankPage rankPage) {
        l.d(rankPage, "nextData");
        this.a = rankPage;
    }

    @Override // com.bytedance.android.livesdk.rank.entrance.model.IAnimData
    /* renamed from: a, reason: from getter */
    public RankPage getA() {
        return this.a;
    }

    public String toString() {
        return "HorizontalAnimData(nextData=" + getA() + ')';
    }
}
