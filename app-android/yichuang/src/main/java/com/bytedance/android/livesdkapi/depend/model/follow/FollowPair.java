package com.bytedance.android.livesdkapi.depend.model.follow;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FollowPair {
    public static final int EACH_FOLLOWED = 2;
    public static final int HAS_FOLLOWED = 1;
    public static final int NOT_FOLLOW = 0;

    @SerializedName("follow_status")
    public int followStatus;
    String fromLabel;
    private boolean isFollow;
    private Type mType = Type.Default;
    long roomId;
    String secUserId;
    boolean syncFollow;
    String url;
    String userId;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum Type {
        Default,
        FromWeb;

        public static Type valueOf(String str) {
            return (Type) ZeusTransformUtils.preCheckCast(Enum.valueOf(Type.class, str), Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public String getUserId() {
        return this.userId;
    }

    public int getFollowStatus() {
        int i = this.followStatus;
        if (i < 0 || i > 2) {
            this.followStatus = 0;
        }
        return this.followStatus;
    }

    public void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public Type getType() {
        return this.mType;
    }

    public void setType(Type type) {
        this.mType = type;
    }

    public String getFromLabel() {
        return this.fromLabel;
    }

    public void setFromLabel(String str) {
        this.fromLabel = str;
    }

    public boolean isFollowOperation() {
        return this.followStatus != 0;
    }

    public boolean isFollow() {
        return this.isFollow;
    }

    public void setFollow(boolean z) {
        this.isFollow = z;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public long getRoomId() {
        return this.roomId;
    }

    public void setRoomId(long j) {
        this.roomId = j;
    }

    public String getSecUserId() {
        return this.secUserId;
    }

    public void setSecUserId(String str) {
        this.secUserId = str;
    }

    public boolean isSyncFollow() {
        return this.syncFollow;
    }

    public void setSyncFollow(boolean z) {
        this.syncFollow = z;
    }
}
