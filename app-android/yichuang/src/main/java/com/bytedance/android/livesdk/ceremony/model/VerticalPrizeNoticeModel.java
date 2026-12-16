package com.bytedance.android.livesdk.ceremony.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dd;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: VerticalPrizeNoticeModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/ceremony/model/VerticalPrizeNoticeModel;", "", "effectId", "", "filePath", "", "imageInfo", "Lcom/bytedance/android/livesdk/message/model/PrizeNoticeMessage$ImageInfo;", "(JLjava/lang/String;Lcom/bytedance/android/livesdk/message/model/PrizeNoticeMessage$ImageInfo;)V", "getEffectId", "()J", "getFilePath", "()Ljava/lang/String;", "getImageInfo", "()Lcom/bytedance/android/livesdk/message/model/PrizeNoticeMessage$ImageInfo;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ceremony.a.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class VerticalPrizeNoticeModel {

    /* renamed from: a, reason: from toString */
    private final long effectId;

    /* renamed from: b, reason: from toString */
    private final String filePath;

    /* renamed from: c, reason: from toString */
    private final dd.a imageInfo;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, VerticalPrizeNoticeModel.class)) {
            return false;
        }
        VerticalPrizeNoticeModel verticalPrizeNoticeModel = (VerticalPrizeNoticeModel) ZeusTransformUtils.preCheckCast(other, VerticalPrizeNoticeModel.class, "com.byted.broadcast.lite");
        return this.effectId == verticalPrizeNoticeModel.effectId && l.a(this.filePath, verticalPrizeNoticeModel.filePath) && l.a(this.imageInfo, verticalPrizeNoticeModel.imageInfo);
    }

    public int hashCode() {
        int hashCode = hashCode.hashCode(this.effectId) * 31;
        String str = this.filePath;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        dd.a aVar = this.imageInfo;
        return hashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "VerticalPrizeNoticeModel(effectId=" + this.effectId + ", filePath=" + this.filePath + ", imageInfo=" + this.imageInfo + ")";
    }

    public VerticalPrizeNoticeModel(long j, String str, dd.a aVar) {
        l.d(str, "filePath");
        this.effectId = j;
        this.filePath = str;
        this.imageInfo = aVar;
    }

    /* renamed from: a, reason: from getter */
    public final long getEffectId() {
        return this.effectId;
    }

    /* renamed from: b, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    /* renamed from: c, reason: from getter */
    public final dd.a getImageInfo() {
        return this.imageInfo;
    }
}
