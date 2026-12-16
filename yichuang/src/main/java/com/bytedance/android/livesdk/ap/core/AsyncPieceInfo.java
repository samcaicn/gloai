package com.bytedance.android.livesdk.ap.core;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.ap.data.RenderPiece;
import com.bytedance.android.livesdk.ap.span.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: SpannableCreator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003J]\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006,"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/AsyncPieceInfo;", "", "startIndex", "", "endIndex", "tar", "Lcom/bytedance/android/livesdk/textrender/data/RenderPiece;", "toloadImg", "Lcom/bytedance/android/live/base/model/ImageModel;", "w", "h", "scale", "", "placeHolderSpan", "Lcom/bytedance/android/livesdk/textrender/span/PlaceHolderSpan;", "(IILcom/bytedance/android/livesdk/textrender/data/RenderPiece;Lcom/bytedance/android/live/base/model/ImageModel;IIFLcom/bytedance/android/livesdk/textrender/span/PlaceHolderSpan;)V", "getEndIndex", "()I", "getH", "getPlaceHolderSpan", "()Lcom/bytedance/android/livesdk/textrender/span/PlaceHolderSpan;", "getScale", "()F", "getStartIndex", "getTar", "()Lcom/bytedance/android/livesdk/textrender/data/RenderPiece;", "getToloadImg", "()Lcom/bytedance/android/live/base/model/ImageModel;", "getW", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.a.b, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class AsyncPieceInfo {

    /* renamed from: a, reason: from toString */
    private final int startIndex;

    /* renamed from: b, reason: from toString */
    private final int endIndex;

    /* renamed from: c, reason: from toString */
    private final RenderPiece tar;

    /* renamed from: d, reason: from toString */
    private final ImageModel toloadImg;

    /* renamed from: e, reason: from toString */
    private final int w;

    /* renamed from: f, reason: from toString */
    private final int h;

    /* renamed from: g, reason: from toString */
    private final float scale;

    /* renamed from: h, reason: from toString */
    private final a placeHolderSpan;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, AsyncPieceInfo.class)) {
            return false;
        }
        AsyncPieceInfo asyncPieceInfo = (AsyncPieceInfo) ZeusTransformUtils.preCheckCast(other, AsyncPieceInfo.class, "com.byted.broadcast.lite");
        return this.startIndex == asyncPieceInfo.startIndex && this.endIndex == asyncPieceInfo.endIndex && l.a(this.tar, asyncPieceInfo.tar) && l.a(this.toloadImg, asyncPieceInfo.toloadImg) && this.w == asyncPieceInfo.w && this.h == asyncPieceInfo.h && Float.compare(this.scale, asyncPieceInfo.scale) == 0 && l.a(this.placeHolderSpan, asyncPieceInfo.placeHolderSpan);
    }

    public int hashCode() {
        int i = ((this.startIndex * 31) + this.endIndex) * 31;
        RenderPiece renderPiece = this.tar;
        int hashCode = (i + (renderPiece != null ? renderPiece.hashCode() : 0)) * 31;
        ImageModel imageModel = this.toloadImg;
        int hashCode2 = (((((((hashCode + (imageModel != null ? imageModel.hashCode() : 0)) * 31) + this.w) * 31) + this.h) * 31) + Float.floatToIntBits(this.scale)) * 31;
        a aVar = this.placeHolderSpan;
        return hashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "AsyncPieceInfo(startIndex=" + this.startIndex + ", endIndex=" + this.endIndex + ", tar=" + this.tar + ", toloadImg=" + this.toloadImg + ", w=" + this.w + ", h=" + this.h + ", scale=" + this.scale + ", placeHolderSpan=" + this.placeHolderSpan + ")";
    }

    public AsyncPieceInfo(int i, int i2, RenderPiece renderPiece, ImageModel imageModel, int i3, int i4, float f, a aVar) {
        l.d(renderPiece, "tar");
        this.startIndex = i;
        this.endIndex = i2;
        this.tar = renderPiece;
        this.toloadImg = imageModel;
        this.w = i3;
        this.h = i4;
        this.scale = f;
        this.placeHolderSpan = aVar;
    }

    /* renamed from: a, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    /* renamed from: b, reason: from getter */
    public final int getEndIndex() {
        return this.endIndex;
    }

    /* renamed from: c, reason: from getter */
    public final RenderPiece getTar() {
        return this.tar;
    }

    public /* synthetic */ AsyncPieceInfo(int i, int i2, RenderPiece renderPiece, ImageModel imageModel, int i3, int i4, float f, a aVar, int i5, g gVar) {
        this(i, i2, renderPiece, (i5 & 8) != 0 ? (ImageModel) ZeusTransformUtils.preCheckCast((Object) null, ImageModel.class, "com.byted.broadcast.lite") : imageModel, (i5 & 16) != 0 ? -1 : i3, (i5 & 32) != 0 ? -1 : i4, (i5 & 64) != 0 ? 1.0f : f, (i5 & 128) != 0 ? (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite") : aVar);
    }

    /* renamed from: d, reason: from getter */
    public final ImageModel getToloadImg() {
        return this.toloadImg;
    }

    /* renamed from: e, reason: from getter */
    public final a getPlaceHolderSpan() {
        return this.placeHolderSpan;
    }
}
