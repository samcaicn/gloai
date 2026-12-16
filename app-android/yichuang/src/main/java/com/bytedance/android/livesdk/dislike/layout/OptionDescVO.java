package com.bytedance.android.livesdk.dislike.layout;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: OptionDescItemLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/dislike/layout/OptionDescVO;", "", "imageResId", "", "textResId", "(II)V", "getImageResId", "()I", "getTextResId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.dislike.layout.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class OptionDescVO {

    /* renamed from: a, reason: from toString */
    private final int imageResId;

    /* renamed from: b, reason: from toString */
    private final int textResId;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, OptionDescVO.class)) {
            return false;
        }
        OptionDescVO optionDescVO = (OptionDescVO) ZeusTransformUtils.preCheckCast(other, OptionDescVO.class, "com.byted.broadcast.lite");
        return this.imageResId == optionDescVO.imageResId && this.textResId == optionDescVO.textResId;
    }

    public int hashCode() {
        return (this.imageResId * 31) + this.textResId;
    }

    public String toString() {
        return "OptionDescVO(imageResId=" + this.imageResId + ", textResId=" + this.textResId + ")";
    }

    public OptionDescVO(int i, int i2) {
        this.imageResId = i;
        this.textResId = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getImageResId() {
        return this.imageResId;
    }

    /* renamed from: b, reason: from getter */
    public final int getTextResId() {
        return this.textResId;
    }
}
