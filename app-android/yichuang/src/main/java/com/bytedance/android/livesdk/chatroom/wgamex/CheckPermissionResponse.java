package com.bytedance.android.livesdk.chatroom.wgamex;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: WGameXModels.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/wgamex/CheckPermissionResponse;", "", "permissions", "", "Lcom/bytedance/android/livesdk/chatroom/wgamex/PermissionItem;", "(Ljava/util/List;)V", "getPermissions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class CheckPermissionResponse {

    @SerializedName("permissions")
    private final List<PermissionItem> permissions;

    public static /* synthetic */ CheckPermissionResponse copy$default(CheckPermissionResponse checkPermissionResponse, List list, int i, Object obj) {
        List<PermissionItem> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            list2 = checkPermissionResponse.permissions;
        }
        return checkPermissionResponse.copy(list2);
    }

    public final List<PermissionItem> component1() {
        return this.permissions;
    }

    public final CheckPermissionResponse copy(List<PermissionItem> permissions) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(permissions, List.class, "com.byted.broadcast.lite");
        l.d(list, "permissions");
        return new CheckPermissionResponse(list);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, CheckPermissionResponse.class)) {
            return l.a(this.permissions, ((CheckPermissionResponse) ZeusTransformUtils.preCheckCast(other, CheckPermissionResponse.class, "com.byted.broadcast.lite")).permissions);
        }
        return false;
    }

    public int hashCode() {
        List<PermissionItem> list = this.permissions;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "CheckPermissionResponse(permissions=" + this.permissions + ")";
    }

    public CheckPermissionResponse(List<PermissionItem> list) {
        List<PermissionItem> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "permissions");
        this.permissions = list2;
    }

    public final List<PermissionItem> getPermissions() {
        return this.permissions;
    }
}
