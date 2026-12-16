package com.bytedance.android.live.base.model.vip;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class UserVipInfo {

    @SerializedName("badge")
    VipBadge badges;

    @SerializedName("end_time")
    long endTime;

    @SerializedName("vip_level")
    long level;

    @SerializedName("vip_level_name")
    String name;

    @SerializedName("target_consume")
    long needConsume;

    @SerializedName("privileges")
    Map<Long, Boolean> privileges;

    @SerializedName("remaining_days")
    long remainTime;

    @SerializedName("start_time")
    long startTime;

    @SerializedName(NotificationCompat.CATEGORY_STATUS)
    int status = 0;

    @SerializedName("total_consume")
    long totalConsume;

    public long getLevel() {
        return this.level;
    }

    public void setLevel(long j) {
        this.level = j;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public void setStartTime(long j) {
        this.startTime = j;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public void setEndTime(long j) {
        this.endTime = j;
    }

    public long getRemainTime() {
        return this.remainTime;
    }

    public void setRemainTime(long j) {
        this.remainTime = j;
    }

    public long getTotalConsume() {
        return this.totalConsume;
    }

    public void setTotalConsume(long j) {
        this.totalConsume = j;
    }

    public long getNeedConsume() {
        return this.needConsume;
    }

    public void setNeedConsume(long j) {
        this.needConsume = j;
    }

    public VipBadge getBadges() {
        return this.badges;
    }

    public void setBadges(VipBadge vipBadge) {
        this.badges = vipBadge;
    }

    public Map<Long, Boolean> getPrivileges() {
        return this.privileges;
    }

    public void setPrivileges(Map<Long, Boolean> map) {
        this.privileges = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }
}
