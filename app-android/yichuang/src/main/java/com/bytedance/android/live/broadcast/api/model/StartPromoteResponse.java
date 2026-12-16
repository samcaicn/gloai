package com.bytedance.android.live.broadcast.api.model;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GamePromoteResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\tJ\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/StartPromoteResponse;", "", "isPromoteSuccess", "", "(Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lcom/bytedance/android/live/broadcast/api/model/StartPromoteResponse;", "equals", "other", "hashCode", "", "toString", "", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.model.r, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class StartPromoteResponse {

    /* renamed from: a, reason: collision with root package name and from toString */
    @SerializedName("is_promote_success")
    private final Boolean isPromoteSuccess;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public StartPromoteResponse() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.api.model.StartPromoteResponse.<init>():void");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, StartPromoteResponse.class)) {
            return kotlin.jvm.internal.l.a(this.isPromoteSuccess, ((StartPromoteResponse) ZeusTransformUtils.preCheckCast(other, StartPromoteResponse.class, "com.byted.broadcast.lite")).isPromoteSuccess);
        }
        return false;
    }

    public int hashCode() {
        Boolean bool = this.isPromoteSuccess;
        if (bool != null) {
            return bool.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "StartPromoteResponse(isPromoteSuccess=" + this.isPromoteSuccess + ")";
    }

    public StartPromoteResponse(Boolean bool) {
        this.isPromoteSuccess = bool;
    }

    public /* synthetic */ StartPromoteResponse(Boolean bool, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (Boolean) ZeusTransformUtils.preCheckCast((Object) null, Boolean.class, "com.byted.broadcast.lite") : bool);
    }

    /* renamed from: a, reason: from getter */
    public final Boolean getIsPromoteSuccess() {
        return this.isPromoteSuccess;
    }
}
