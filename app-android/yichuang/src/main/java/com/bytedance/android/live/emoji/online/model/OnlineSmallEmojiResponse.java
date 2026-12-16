package com.bytedance.android.live.emoji.online.model;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: OnlineSmallEmojiResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResponse;", "", "resources", "Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiRes;", "emojiStatus", "", "iosResources", "iosEmojiStatus", "(Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiRes;ILcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiRes;I)V", "getEmojiStatus", "()I", "getIosEmojiStatus", "getIosResources", "()Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiRes;", "getResources", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.emoji.online.a.d, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class OnlineSmallEmojiResponse {

    /* renamed from: a, reason: collision with root package name and from toString */
    @SerializedName("android_emoji_resource")
    private final OnlineSmallEmojiRes resources;

    /* renamed from: b, reason: collision with root package name and from toString */
    @SerializedName("android_emoji_status")
    private final int emojiStatus;

    /* renamed from: c, reason: collision with root package name and from toString */
    @SerializedName("ios_emoji_resource")
    private final OnlineSmallEmojiRes iosResources;

    /* renamed from: d, reason: from toString */
    @SerializedName("ios_emoji_status")
    private final int iosEmojiStatus;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, OnlineSmallEmojiResponse.class)) {
            return false;
        }
        OnlineSmallEmojiResponse onlineSmallEmojiResponse = (OnlineSmallEmojiResponse) ZeusTransformUtils.preCheckCast(other, OnlineSmallEmojiResponse.class, "com.byted.broadcast.lite");
        return l.a(this.resources, onlineSmallEmojiResponse.resources) && this.emojiStatus == onlineSmallEmojiResponse.emojiStatus && l.a(this.iosResources, onlineSmallEmojiResponse.iosResources) && this.iosEmojiStatus == onlineSmallEmojiResponse.iosEmojiStatus;
    }

    public int hashCode() {
        OnlineSmallEmojiRes onlineSmallEmojiRes = this.resources;
        int hashCode = (((onlineSmallEmojiRes != null ? onlineSmallEmojiRes.hashCode() : 0) * 31) + this.emojiStatus) * 31;
        OnlineSmallEmojiRes onlineSmallEmojiRes2 = this.iosResources;
        return ((hashCode + (onlineSmallEmojiRes2 != null ? onlineSmallEmojiRes2.hashCode() : 0)) * 31) + this.iosEmojiStatus;
    }

    public String toString() {
        return "OnlineSmallEmojiResponse(resources=" + this.resources + ", emojiStatus=" + this.emojiStatus + ", iosResources=" + this.iosResources + ", iosEmojiStatus=" + this.iosEmojiStatus + ")";
    }

    public final OnlineSmallEmojiRes getResources() {
        return this.resources;
    }

    /* renamed from: a, reason: from getter */
    public final int getEmojiStatus() {
        return this.emojiStatus;
    }
}
