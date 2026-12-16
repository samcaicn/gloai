package com.bytedance.android.live.base.api.outer.data;

import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class RoomInfo {
    public City city;
    public String count;
    public CouponInfo couponInfo;
    public String cover;
    public HashMap<Integer, String> extraCover;
    public String openRoomId;
    public long orientation;
    public AnchorInfo owner;
    public String requestId;
    public long status;
    public String title;
    public String trackExtra;

    public RoomInfo() {
        this.couponInfo = null;
    }

    public City getCity() {
        return this.city;
    }

    public String getCount() {
        return this.count;
    }

    public CouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    public String getCover() {
        return this.cover;
    }

    public HashMap<Integer, String> getExtraCover() {
        return this.extraCover;
    }

    public String getOpenRoomId() {
        return this.openRoomId;
    }

    public long getOrientation() {
        return this.orientation;
    }

    public AnchorInfo getOwner() {
        return this.owner;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public long getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTrackExtra() {
        return this.trackExtra;
    }

    public void setCount(String str) {
        this.count = str;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setOrientation(long j) {
        this.orientation = j;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public RoomInfo(String str, String str2, String str3, String str4, long j, City city, long j2, AnchorInfo anchorInfo, String str5, String str6, HashMap<Integer, String> hashMap, CouponInfo couponInfo) {
        this.couponInfo = null;
        this.openRoomId = str;
        this.title = str2;
        this.cover = str3;
        this.count = str4;
        this.orientation = j;
        this.city = city;
        this.status = j2;
        this.owner = anchorInfo;
        this.requestId = str5;
        this.trackExtra = str6;
        this.extraCover = hashMap;
        this.couponInfo = couponInfo;
    }
}
