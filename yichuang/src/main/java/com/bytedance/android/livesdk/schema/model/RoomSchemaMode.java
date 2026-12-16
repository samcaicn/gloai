package com.bytedance.android.livesdk.schema.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RoomSchemaModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0015HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/schema/model/RoomSchemaMode;", "Lcom/bytedance/android/livesdk/schema/interfaces/BaseSchemaModel;", "Landroid/os/Parcelable;", "roomId", "", "userId", "couponToken", "pullStreamData", "resolution", "usePre", ILiveRoomPlayFragment.ENTER_ROOM_SCHEME, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCouponToken", "()Ljava/lang/String;", "getPullStreamData", "getResolution", "getRoomId", "getSchema", "getUsePre", "getUserId", "describeContents", "", "getSchemaHost", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RoomSchemaMode extends BaseSchemaModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    @SerializedName("live_ad_coupon_token")
    private final String couponToken;

    @SerializedName("pullStreamData")
    private final String pullStreamData;

    @SerializedName("resolution")
    private final String resolution;

    @SerializedName(IPerformanceManager.Params.room_id)
    private final String roomId;

    @SerializedName(ILiveRoomPlayFragment.ENTER_ROOM_SCHEME)
    private final String schema;

    @SerializedName("usePre")
    private final String usePre;

    @SerializedName(Api.KEY_USER_ID)
    private final String userId;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            l.d(parcel, "in");
            return new RoomSchemaMode(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new RoomSchemaMode[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_room";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        l.d(parcel, "parcel");
        parcel.writeString(this.roomId);
        parcel.writeString(this.userId);
        parcel.writeString(this.couponToken);
        parcel.writeString(this.pullStreamData);
        parcel.writeString(this.resolution);
        parcel.writeString(this.usePre);
        parcel.writeString(this.schema);
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getCouponToken() {
        return this.couponToken;
    }

    public final String getPullStreamData() {
        return this.pullStreamData;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final String getUsePre() {
        return this.usePre;
    }

    public final String getSchema() {
        return this.schema;
    }

    public RoomSchemaMode(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.roomId = str;
        this.userId = str2;
        this.couponToken = str3;
        this.pullStreamData = str4;
        this.resolution = str5;
        this.usePre = str6;
        this.schema = str7;
    }
}
