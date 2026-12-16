package com.bytedance.android.livesdkapi.depend.model.share;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveWebShareModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/share/LiveWebShareMode;", "", "platformId", "", "mode", "", "(Ljava/lang/String;I)V", "getMode", "()I", "getPlatformId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class LiveWebShareMode {

    @SerializedName("mode")
    private final int mode;

    @SerializedName("platform_id")
    private final String platformId;

    public static /* synthetic */ LiveWebShareMode copy$default(LiveWebShareMode liveWebShareMode, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = liveWebShareMode.platformId;
        }
        if ((i2 & 2) != 0) {
            i = liveWebShareMode.mode;
        }
        return liveWebShareMode.copy(str, i);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPlatformId() {
        return this.platformId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMode() {
        return this.mode;
    }

    public final LiveWebShareMode copy(String platformId, int mode) {
        l.d(platformId, "platformId");
        return new LiveWebShareMode(platformId, mode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveWebShareMode.class)) {
            return false;
        }
        LiveWebShareMode liveWebShareMode = (LiveWebShareMode) ZeusTransformUtils.preCheckCast(other, LiveWebShareMode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.platformId, liveWebShareMode.platformId) && this.mode == liveWebShareMode.mode;
    }

    public int hashCode() {
        String str = this.platformId;
        return ((str != null ? str.hashCode() : 0) * 31) + this.mode;
    }

    public String toString() {
        return "LiveWebShareMode(platformId=" + this.platformId + ", mode=" + this.mode + ")";
    }

    public LiveWebShareMode(String str, int i) {
        l.d(str, "platformId");
        this.platformId = str;
        this.mode = i;
    }

    public final String getPlatformId() {
        return this.platformId;
    }

    public final int getMode() {
        return this.mode;
    }
}
