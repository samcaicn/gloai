package com.bytedance.android.live.broadcast.api.model;

import com.bytedance.android.live.GsonHelper;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import java.util.List;
import kotlin.Metadata;

/* compiled from: InteractEntranceResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0002\u0010\rJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J]\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018¨\u0006+"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "", "interactId", "", "name", "", "iconUrl", "", "rank", "", "groupType", "supportiveEntrance", "extra", "(ILjava/lang/String;Ljava/util/List;JILjava/util/List;Ljava/lang/String;)V", "_gameExtra", "Lcom/bytedance/android/live/broadcast/api/model/InteractGameExtra;", "getExtra", "()Ljava/lang/String;", "gameExtra", "getGameExtra", "()Lcom/bytedance/android/live/broadcast/api/model/InteractGameExtra;", "getGroupType", "()I", "getIconUrl", "()Ljava/util/List;", "getInteractId", "getName", "getRank", "()J", "getSupportiveEntrance", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "livebroadcast-api_release"}, InteractItem = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.model.InteractItem, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class InteractItem {

    /* renamed from: a, reason: collision with root package name */
    private InteractGameExtra f2362a;

    /* renamed from: b, reason: collision with root package name and from toString */
    @SerializedName("interact_id")
    private final int interactId;

    /* renamed from: c, reason: collision with root package name and from toString */
    @SerializedName("name")
    private final String name;

    /* renamed from: d, reason: from toString */
    @SerializedName("icon_url")
    private final List<String> iconUrl;

    /* renamed from: e, reason: from toString */
    @SerializedName("rank")
    private final long rank;

    /* renamed from: f, reason: from toString */
    @SerializedName("group_type")
    private final int groupType;

    /* renamed from: g, reason: from toString */
    @SerializedName("support_live_entrance_list")
    private final List<Integer> supportiveEntrance;

    /* renamed from: h, reason: from toString */
    @SerializedName("extra")
    private final String extra;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, InteractItem.class)) {
            return false;
        }
        InteractItem interactItem = (InteractItem) ZeusTransformUtils.preCheckCast(other, InteractItem.class, "com.byted.broadcast.lite");
        return this.interactId == interactItem.interactId && kotlin.jvm.internal.l.a(this.name, interactItem.name) && kotlin.jvm.internal.l.a(this.iconUrl, interactItem.iconUrl) && this.rank == interactItem.rank && this.groupType == interactItem.groupType && kotlin.jvm.internal.l.a(this.supportiveEntrance, interactItem.supportiveEntrance) && kotlin.jvm.internal.l.a(this.extra, interactItem.extra);
    }

    public int hashCode() {
        int i = this.interactId * 31;
        String str = this.name;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        List<String> list = this.iconUrl;
        int hashCode2 = (((((hashCode + (list != null ? list.hashCode() : 0)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.rank)) * 31) + this.groupType) * 31;
        List<Integer> list2 = this.supportiveEntrance;
        int hashCode3 = (hashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str2 = this.extra;
        return hashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "InteractItem(interactId=" + this.interactId + ", name=" + this.name + ", iconUrl=" + this.iconUrl + ", rank=" + this.rank + ", groupType=" + this.groupType + ", supportiveEntrance=" + this.supportiveEntrance + ", extra=" + this.extra + ")";
    }

    /* renamed from: b, reason: from getter */
    public final int getInteractId() {
        return this.interactId;
    }

    /* renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<String> d() {
        return this.iconUrl;
    }

    /* renamed from: e, reason: from getter */
    public final long getRank() {
        return this.rank;
    }

    /* renamed from: f, reason: from getter */
    public final int getGroupType() {
        return this.groupType;
    }

    public final List<Integer> g() {
        return this.supportiveEntrance;
    }

    public final InteractGameExtra a() {
        InteractGameExtra interactGameExtra;
        if (this.f2362a == null) {
            try {
                interactGameExtra = (InteractGameExtra) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(this.extra, InteractGameExtra.class), InteractGameExtra.class, "com.byted.broadcast.lite");
            } catch (Exception unused) {
                interactGameExtra = null;
            }
            this.f2362a = interactGameExtra;
        }
        return this.f2362a;
    }
}
