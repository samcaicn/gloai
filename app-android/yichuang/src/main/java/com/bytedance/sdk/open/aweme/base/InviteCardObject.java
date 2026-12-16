package com.bytedance.sdk.open.aweme.base;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.f.d;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class InviteCardObject {
    public static int DirectInvitation = 1;
    public static int NormalInvitation = 0;
    private static final String TAG = "InviteCardObject";

    @SerializedName("im_card_data")
    public String imCardData;

    @SerializedName("invitee_open_id")
    public String inviteeOpenId;

    @SerializedName("user_open_id")
    public String userOpenId;

    @SerializedName("invite_type")
    public int inviteType = NormalInvitation;

    @SerializedName("share_version")
    public int shareVersion = 1;

    public static InviteCardObject unserialize(Bundle bundle) {
        String string = bundle.getString("_aweme_open_sdk_share_contact_invite_card_key", "");
        if (string == null) {
            return null;
        }
        try {
            return (InviteCardObject) ZeusTransformUtils.preCheckCast(new Gson().fromJson(string, InviteCardObject.class), InviteCardObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception e) {
            d.c(TAG, "", e);
            return null;
        }
    }

    public boolean checkArgs() {
        String str = this.imCardData;
        if (str == null || str.isEmpty()) {
            d.c(TAG, "imCardData is invalid");
            return false;
        }
        int i = this.inviteType;
        if (i != DirectInvitation && i != NormalInvitation) {
            d.c(TAG, "inviteType is invalid");
            return false;
        }
        if (TextUtils.isEmpty(this.userOpenId)) {
            d.a(TAG, "open_id is empty");
            return false;
        }
        if (this.inviteType != DirectInvitation || !TextUtils.isEmpty(this.inviteeOpenId)) {
            return true;
        }
        d.a(TAG, "The direct invitation requires the open_id of the invitee");
        return false;
    }
}
