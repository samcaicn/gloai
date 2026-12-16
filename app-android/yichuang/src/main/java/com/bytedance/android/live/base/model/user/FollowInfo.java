package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class FollowInfo {
    public static final int FOLLOW_EACH_OTHER = 2;
    public static final int HAS_FOLLOWED = 1;
    public static final int NOT_FOLLOWING = 0;

    @SerializedName("follow_status")
    long followStatus;

    @SerializedName("follower_count")
    long followerCount;

    @SerializedName("following_count")
    long followingCount;

    public long getFollowingCount() {
        return this.followingCount;
    }

    public void setFollowingCount(long j) {
        this.followingCount = j;
    }

    public long getFollowerCount() {
        return this.followerCount;
    }

    public void setFollowerCount(long j) {
        this.followerCount = j;
    }

    public long getFollowStatus() {
        return this.followStatus;
    }

    public void setFollowStatus(long j) {
        this.followStatus = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FollowInfo followInfo = (FollowInfo) ZeusTransformUtils.preCheckCast(obj, FollowInfo.class, "com.byted.broadcast.lite");
        return this.followingCount == followInfo.followingCount && this.followerCount == followInfo.followerCount && this.followStatus == followInfo.followStatus;
    }

    public int hashCode() {
        long j = this.followingCount;
        long j2 = this.followerCount;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.followStatus;
        return i + ((int) (j3 ^ (j3 >>> 32)));
    }

    public boolean isFollowing() {
        return getFollowStatus() == 2 || getFollowStatus() == 1;
    }
}
