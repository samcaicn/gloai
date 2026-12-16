package com.bytedance.android.livesdk.rank.entrance.widget;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: VerticalRankEntranceWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/widget/VerticalRankEntranceItem;", "", "content", "", "contentType", "", "rankType", "icon", "Lcom/bytedance/android/live/base/model/ImageModel;", "(Ljava/lang/String;IILcom/bytedance/android/live/base/model/ImageModel;)V", "getContent", "()Ljava/lang/String;", "getContentType", "()I", "getIcon", "()Lcom/bytedance/android/live/base/model/ImageModel;", "getRankType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.widget.b, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class VerticalRankEntranceItem {

    /* renamed from: a, reason: from toString */
    private final String content;

    /* renamed from: b, reason: from toString */
    private final int contentType;

    /* renamed from: c, reason: from toString */
    private final int rankType;

    /* renamed from: d, reason: from toString */
    private final ImageModel icon;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, VerticalRankEntranceItem.class)) {
            return false;
        }
        VerticalRankEntranceItem verticalRankEntranceItem = (VerticalRankEntranceItem) ZeusTransformUtils.preCheckCast(other, VerticalRankEntranceItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.content, verticalRankEntranceItem.content) && this.contentType == verticalRankEntranceItem.contentType && this.rankType == verticalRankEntranceItem.rankType && l.a(this.icon, verticalRankEntranceItem.icon);
    }

    public int hashCode() {
        String str = this.content;
        int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.contentType) * 31) + this.rankType) * 31;
        ImageModel imageModel = this.icon;
        return hashCode + (imageModel != null ? imageModel.hashCode() : 0);
    }

    public String toString() {
        return "VerticalRankEntranceItem(content=" + this.content + ", contentType=" + this.contentType + ", rankType=" + this.rankType + ", icon=" + this.icon + ")";
    }

    public VerticalRankEntranceItem(String str, int i, int i2, ImageModel imageModel) {
        l.d(str, "content");
        l.d(imageModel, "icon");
        this.content = str;
        this.contentType = i;
        this.rankType = i2;
        this.icon = imageModel;
    }

    /* renamed from: a, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* renamed from: b, reason: from getter */
    public final int getContentType() {
        return this.contentType;
    }

    /* renamed from: c, reason: from getter */
    public final int getRankType() {
        return this.rankType;
    }

    /* renamed from: d, reason: from getter */
    public final ImageModel getIcon() {
        return this.icon;
    }
}
