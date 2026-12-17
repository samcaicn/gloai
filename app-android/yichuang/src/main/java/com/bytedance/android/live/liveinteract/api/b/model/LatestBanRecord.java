package com.bytedance.android.live.liveinteract.api.b.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: LatestBanRecord.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR \u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0018\"\u0004\b%\u0010\u001a¨\u0006&"}, d2 = {"Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LatestBanRecord;", "", "()V", "appealUrl", "", "getAppealUrl", "()Ljava/lang/String;", "setAppealUrl", "(Ljava/lang/String;)V", "banCount", "", "getBanCount", "()I", "setBanCount", "(I)V", "banDuration", "getBanDuration", "setBanDuration", "banReason", "getBanReason", "setBanReason", "banTime", "", "getBanTime", "()J", "setBanTime", "(J)V", "detailUrl", "getDetailUrl", "setDetailUrl", "isBannedForever", "", "()Z", "setBannedForever", "(Z)V", "logId", "getLogId", "setLogId", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.api.b.model.LatestBanRecord, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatestBanRecord {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("ban_time")
    private long f4422a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("ban_duration")
    private int f4423b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("ban_count")
    private int f4424c;

    @SerializedName("is_banned_forever")
    private boolean d;

    @SerializedName("log_id")
    private long e;

    @SerializedName("ban_reason")
    private String f;

    @SerializedName("detail_url")
    private String g;

    @SerializedName("appeal_url")
    private String h;

    /* renamed from: a, reason: from getter */
    public final long getF4422a() {
        return this.f4422a;
    }

    /* renamed from: b, reason: from getter */
    public final int getF4423b() {
        return this.f4423b;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final String getG() {
        return this.g;
    }

    /* renamed from: e, reason: from getter */
    public final String getH() {
        return this.h;
    }
}
