package com.bytedance.android.livesdk.chatroom.wgamex;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: WGameXModels.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/wgamex/PermissionItem;", "", "status", "", "authKind", "(II)V", "getAuthKind", "()I", "getStatus", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class PermissionItem {

    @SerializedName("auth_kind")
    private final int authKind;

    @SerializedName("status")
    private final int status;

    public static /* synthetic */ PermissionItem copy$default(PermissionItem permissionItem, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = permissionItem.status;
        }
        if ((i3 & 2) != 0) {
            i2 = permissionItem.authKind;
        }
        return permissionItem.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final int getAuthKind() {
        return this.authKind;
    }

    public final PermissionItem copy(int status, int authKind) {
        return new PermissionItem(status, authKind);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PermissionItem.class)) {
            return false;
        }
        PermissionItem permissionItem = (PermissionItem) ZeusTransformUtils.preCheckCast(other, PermissionItem.class, "com.byted.broadcast.lite");
        return this.status == permissionItem.status && this.authKind == permissionItem.authKind;
    }

    public int hashCode() {
        return (this.status * 31) + this.authKind;
    }

    public String toString() {
        return "PermissionItem(status=" + this.status + ", authKind=" + this.authKind + ")";
    }

    public PermissionItem(int i, int i2) {
        this.status = i;
        this.authKind = i2;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getAuthKind() {
        return this.authKind;
    }
}
