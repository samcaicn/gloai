package com.bytedance.sdk.open.aweme.base;

import android.os.Bundle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.f.d;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class JoinGroupObject {
    private static final String TAG = "JoinGroupObject";

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("type")
    public int type;

    @SerializedName("user_open_id")
    public String userOpenId;

    public static JoinGroupObject unserialize(Bundle bundle) {
        String string = bundle.getString("_aweme_open_sdk_share_contact_join_group_key", "");
        if (string == null) {
            return null;
        }
        try {
            return (JoinGroupObject) ZeusTransformUtils.preCheckCast(new Gson().fromJson(string, JoinGroupObject.class), JoinGroupObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception e) {
            d.c(TAG, "", e);
            return null;
        }
    }

    public final void serialize(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.putSerializable("_aweme_open_sdk_share_contact_join_group_key", new Gson().toJson(this));
    }
}
