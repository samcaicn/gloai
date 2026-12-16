package com.bytedance.android.openbroadcast.wrapper.model;

import com.bytedance.geckox.Constants;
import kotlin.Metadata;

/* compiled from: AccountInfoRespWrapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/AccountInfoRespWrapper;", "Lcom/bytedance/android/openbroadcast/wrapper/model/BaseResponseWrapper;", "()V", "avatarLarge", "", "getAvatarLarge", "()Ljava/lang/String;", "setAvatarLarge", "(Ljava/lang/String;)V", "avatarMedium", "getAvatarMedium", "setAvatarMedium", "avatarThumb", "getAvatarThumb", "setAvatarThumb", "nickName", "getNickName", "setNickName", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AccountInfoRespWrapper extends BaseResponseWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.model.AccountInfoResp";
    private String avatarLarge;
    private String avatarMedium;
    private String avatarThumb;
    private String nickName;

    public final String getNickName() {
        return this.nickName;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final String getAvatarThumb() {
        return this.avatarThumb;
    }

    public final void setAvatarThumb(String str) {
        this.avatarThumb = str;
    }

    public final String getAvatarMedium() {
        return this.avatarMedium;
    }

    public final void setAvatarMedium(String str) {
        this.avatarMedium = str;
    }

    public final String getAvatarLarge() {
        return this.avatarLarge;
    }

    public final void setAvatarLarge(String str) {
        this.avatarLarge = str;
    }
}
