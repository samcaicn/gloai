package com.bytedance.android.livesdkapi.depend.model.live;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ChatSDKSetting {

    @SerializedName("markread_upper_limit")
    private int markReadLimit;

    @SerializedName("pull_unread_convs_interval")
    private int pullUnreadInterval;

    @SerializedName("req_retry")
    private int requestRetry;

    @SerializedName("req_timeout")
    private int requestTimeOut;

    public int getRequestTimeOut() {
        return this.requestTimeOut;
    }

    public void setRequestTimeOut(int i) {
        this.requestTimeOut = i;
    }

    public int getRequestRetry() {
        return this.requestRetry;
    }

    public void setRequestRetry(int i) {
        this.requestRetry = i;
    }

    public int getPullUnreadInterval() {
        return this.pullUnreadInterval;
    }

    public void setPullUnreadInterval(int i) {
        this.pullUnreadInterval = i;
    }

    public int getMarkReadLimit() {
        return this.markReadLimit;
    }

    public void setMarkReadLimit(int i) {
        this.markReadLimit = i;
    }

    public static String toJsonString(ChatSDKSetting chatSDKSetting) {
        return chatSDKSetting == null ? "" : GsonHelper.get().toJson(chatSDKSetting);
    }

    public static ChatSDKSetting fromJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (ChatSDKSetting) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, ChatSDKSetting.class), ChatSDKSetting.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !ZeusTransformUtils.instanceOf(obj, ChatSDKSetting.class)) {
            return false;
        }
        ChatSDKSetting chatSDKSetting = (ChatSDKSetting) ZeusTransformUtils.preCheckCast(obj, ChatSDKSetting.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.requestTimeOut == chatSDKSetting.getRequestTimeOut() && this.requestRetry == chatSDKSetting.getRequestRetry() && this.pullUnreadInterval == chatSDKSetting.getPullUnreadInterval() && this.markReadLimit == chatSDKSetting.getMarkReadLimit();
    }

    public int hashCode() {
        return super.hashCode();
    }
}
