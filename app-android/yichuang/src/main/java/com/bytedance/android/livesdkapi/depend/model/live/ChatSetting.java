package com.bytedance.android.livesdkapi.depend.model.live;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ChatSetting {

    @SerializedName("fold_stranger_chat_tips")
    private String foldStrangerTips;

    @SerializedName("fold_stranger_chat_tip_threshold")
    private int foldTipThreshold;

    public int getFoldTipThreshold() {
        return this.foldTipThreshold;
    }

    public void setFoldTipThreshold(int i) {
        this.foldTipThreshold = i;
    }

    public String getFoldStrangerTips() {
        return this.foldStrangerTips;
    }

    public void setFoldStrangerTips(String str) {
        this.foldStrangerTips = str;
    }

    public static String toJsonString(ChatSetting chatSetting) {
        return chatSetting == null ? "" : GsonHelper.get().toJson(chatSetting);
    }

    public static ChatSetting fromJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (ChatSetting) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, ChatSetting.class), ChatSetting.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !ZeusTransformUtils.instanceOf(obj, ChatSetting.class)) {
            return false;
        }
        ChatSetting chatSetting = (ChatSetting) ZeusTransformUtils.preCheckCast(obj, ChatSetting.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return TextUtils.equals(this.foldStrangerTips, chatSetting.getFoldStrangerTips()) && getFoldTipThreshold() == chatSetting.getFoldTipThreshold();
    }

    public int hashCode() {
        return super.hashCode();
    }
}
