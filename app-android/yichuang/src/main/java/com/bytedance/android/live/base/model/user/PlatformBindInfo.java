package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class PlatformBindInfo {
    public static final int HASH_31 = 31;

    @SerializedName("allow_sync")
    private boolean allowSync;

    @SerializedName("bind_user_name")
    private String bindUserName;

    @SerializedName("platform")
    private String platform;

    @SerializedName("publish_sync_tips_cnt")
    private int publishSyncTipsCnt;

    @SerializedName("tigger_full_sync")
    private boolean tiggerFullSync;

    public String getPlatform() {
        return this.platform;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }

    public boolean isAllowSync() {
        return this.allowSync;
    }

    public void setAllowSync(boolean z) {
        this.allowSync = z;
    }

    public boolean isTiggerFullSync() {
        return this.tiggerFullSync;
    }

    public void setTiggerFullSync(boolean z) {
        this.tiggerFullSync = z;
    }

    public String getBindUserName() {
        return this.bindUserName;
    }

    public void setBindUserName(String str) {
        this.bindUserName = str;
    }

    public int getPublishSyncTipsCnt() {
        return this.publishSyncTipsCnt;
    }

    public void setPublishSyncTipsCnt(int i) {
        this.publishSyncTipsCnt = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PlatformBindInfo platformBindInfo = (PlatformBindInfo) ZeusTransformUtils.preCheckCast(obj, PlatformBindInfo.class, "com.byted.broadcast.lite");
        if (this.allowSync != platformBindInfo.allowSync || this.tiggerFullSync != platformBindInfo.tiggerFullSync || this.publishSyncTipsCnt != platformBindInfo.publishSyncTipsCnt) {
            return false;
        }
        String str = this.platform;
        if (str == null ? platformBindInfo.platform != null : !str.equals(platformBindInfo.platform)) {
            return false;
        }
        String str2 = this.bindUserName;
        String str3 = platformBindInfo.bindUserName;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public int hashCode() {
        String str = this.platform;
        int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + (this.allowSync ? 1 : 0)) * 31) + (this.tiggerFullSync ? 1 : 0)) * 31;
        String str2 = this.bindUserName;
        return ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.publishSyncTipsCnt;
    }
}
