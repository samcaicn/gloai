package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: EnterExtra.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0006\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/live/EnterExtra;", "", "isOfficialChannel", "", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class EnterExtra {
    private final boolean isOfficialChannel;

    public static /* synthetic */ EnterExtra copy$default(EnterExtra enterExtra, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = enterExtra.isOfficialChannel;
        }
        return enterExtra.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsOfficialChannel() {
        return this.isOfficialChannel;
    }

    public final EnterExtra copy(boolean isOfficialChannel) {
        return new EnterExtra(isOfficialChannel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, EnterExtra.class)) {
            return this.isOfficialChannel == ((EnterExtra) ZeusTransformUtils.preCheckCast(other, EnterExtra.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isOfficialChannel;
        }
        return false;
    }

    public int hashCode() {
        boolean z = this.isOfficialChannel;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public String toString() {
        return "EnterExtra(isOfficialChannel=" + this.isOfficialChannel + ")";
    }

    public EnterExtra(boolean z) {
        this.isOfficialChannel = z;
    }

    public final boolean isOfficialChannel() {
        return this.isOfficialChannel;
    }
}
