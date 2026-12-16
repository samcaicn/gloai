package com.bytedance.android.livesdkapi.depend.model.open;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: OpenRoom.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/open/OpenUser;", "", "nickname", "", "avatarThumb", "Lcom/bytedance/android/live/base/model/ImageModel;", "openId", "(Ljava/lang/String;Lcom/bytedance/android/live/base/model/ImageModel;Ljava/lang/String;)V", "getAvatarThumb", "()Lcom/bytedance/android/live/base/model/ImageModel;", "getNickname", "()Ljava/lang/String;", "getOpenId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class OpenUser {

    @SerializedName("avatar_thumb")
    private final ImageModel avatarThumb;

    @SerializedName("nickname")
    private final String nickname;

    @SerializedName("open_id")
    private final String openId;

    public static /* synthetic */ OpenUser copy$default(OpenUser openUser, String str, ImageModel imageModel, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = openUser.nickname;
        }
        if ((i & 2) != 0) {
            imageModel = openUser.avatarThumb;
        }
        if ((i & 4) != 0) {
            str2 = openUser.openId;
        }
        return openUser.copy(str, imageModel, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* renamed from: component2, reason: from getter */
    public final ImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOpenId() {
        return this.openId;
    }

    public final OpenUser copy(String nickname, ImageModel avatarThumb, String openId) {
        return new OpenUser(nickname, avatarThumb, openId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, OpenUser.class)) {
            return false;
        }
        OpenUser openUser = (OpenUser) ZeusTransformUtils.preCheckCast(other, OpenUser.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.nickname, openUser.nickname) && l.a(this.avatarThumb, openUser.avatarThumb) && l.a(this.openId, openUser.openId);
    }

    public int hashCode() {
        String str = this.nickname;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        ImageModel imageModel = this.avatarThumb;
        int hashCode2 = (hashCode + (imageModel != null ? imageModel.hashCode() : 0)) * 31;
        String str2 = this.openId;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "OpenUser(nickname=" + this.nickname + ", avatarThumb=" + this.avatarThumb + ", openId=" + this.openId + ")";
    }

    public OpenUser(String str, ImageModel imageModel, String str2) {
        this.nickname = str;
        this.avatarThumb = imageModel;
        this.openId = str2;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final ImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final String getOpenId() {
        return this.openId;
    }
}
