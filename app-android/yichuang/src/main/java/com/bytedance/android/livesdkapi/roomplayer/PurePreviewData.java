package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PurePreviewData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/PurePreviewData;", "", "streamUrl", "", "roomId", "ownerUserId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOwnerUserId", "()Ljava/lang/String;", "getRoomId", "getStreamUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class PurePreviewData {
    private final String ownerUserId;
    private final String roomId;
    private final String streamUrl;

    public static /* synthetic */ PurePreviewData copy$default(PurePreviewData purePreviewData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = purePreviewData.streamUrl;
        }
        if ((i & 2) != 0) {
            str2 = purePreviewData.roomId;
        }
        if ((i & 4) != 0) {
            str3 = purePreviewData.ownerUserId;
        }
        return purePreviewData.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStreamUrl() {
        return this.streamUrl;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRoomId() {
        return this.roomId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOwnerUserId() {
        return this.ownerUserId;
    }

    public final PurePreviewData copy(String streamUrl, String roomId, String ownerUserId) {
        l.d(streamUrl, "streamUrl");
        l.d(roomId, "roomId");
        l.d(ownerUserId, "ownerUserId");
        return new PurePreviewData(streamUrl, roomId, ownerUserId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PurePreviewData.class)) {
            return false;
        }
        PurePreviewData purePreviewData = (PurePreviewData) ZeusTransformUtils.preCheckCast(other, PurePreviewData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.streamUrl, purePreviewData.streamUrl) && l.a(this.roomId, purePreviewData.roomId) && l.a(this.ownerUserId, purePreviewData.ownerUserId);
    }

    public int hashCode() {
        String str = this.streamUrl;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.roomId;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.ownerUserId;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "PurePreviewData(streamUrl=" + this.streamUrl + ", roomId=" + this.roomId + ", ownerUserId=" + this.ownerUserId + ")";
    }

    public PurePreviewData(String str, String str2, String str3) {
        l.d(str, "streamUrl");
        l.d(str2, "roomId");
        l.d(str3, "ownerUserId");
        this.streamUrl = str;
        this.roomId = str2;
        this.ownerUserId = str3;
    }

    public final String getOwnerUserId() {
        return this.ownerUserId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getStreamUrl() {
        return this.streamUrl;
    }
}
