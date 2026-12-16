package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: AppointmentGroupStatusData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/model/AppointmentStatusData;", "", "hasSubscribe", "", "(Z)V", "getHasSubscribe", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.model.d, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class AppointmentStatusData {

    /* renamed from: a, reason: from toString */
    @SerializedName("has_subscribe")
    private final boolean hasSubscribe;

    public AppointmentStatusData() {
        this(false, 1, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, AppointmentStatusData.class)) {
            return this.hasSubscribe == ((AppointmentStatusData) ZeusTransformUtils.preCheckCast(other, AppointmentStatusData.class, "com.byted.broadcast.lite")).hasSubscribe;
        }
        return false;
    }

    public int hashCode() {
        boolean z = this.hasSubscribe;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public String toString() {
        return "AppointmentStatusData(hasSubscribe=" + this.hasSubscribe + ")";
    }

    public AppointmentStatusData(boolean z) {
        this.hasSubscribe = z;
    }

    public /* synthetic */ AppointmentStatusData(boolean z, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? false : z);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getHasSubscribe() {
        return this.hasSubscribe;
    }
}
