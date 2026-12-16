package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: RoomStatsMessage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0016R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/message/model/RoomStatsMessage;", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "()V", "displayLong", "", "displayMiddle", "displayShort", "displayType", "", "displayValue", "", "displayVersion", "incremental", "", "is_hidden", "total", "toString", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.message.model.ec, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomStatsMessage extends i {

    /* renamed from: a, reason: from toString */
    @SerializedName("display_short")
    public String displayShort;

    /* renamed from: b, reason: from toString */
    @SerializedName("display_middle")
    public String displayMiddle;

    /* renamed from: c, reason: from toString */
    @SerializedName("display_long")
    public String displayLong;

    /* renamed from: d, reason: from toString */
    @SerializedName("display_value")
    public long displayValue;

    /* renamed from: e, reason: from toString */
    @SerializedName("display_version")
    public long displayVersion;

    @SerializedName("incremental")
    public boolean f;

    /* renamed from: g, reason: from toString */
    @SerializedName("is_hidden")
    public boolean is_hidden;

    @SerializedName("display_type")
    public int h;

    /* renamed from: i, reason: from toString */
    @SerializedName("total")
    public long total;

    public RoomStatsMessage() {
        this.type = MessageType.ROOM_STATS;
        this.displayShort = "";
        this.displayMiddle = "";
        this.displayLong = "";
        this.h = RoomViewStats.a.a;
    }

    public String toString() {
        return "RoomStatsMessage(displayShort=" + this.displayShort + ", displayMiddle=" + this.displayMiddle + ", displayLong=" + this.displayLong + ", displayValue=" + this.displayValue + ", displayVersion=" + this.displayVersion + ", incremental=" + this.f + ", is_hidden=" + this.is_hidden + ", total=" + this.total + ')';
    }
}
