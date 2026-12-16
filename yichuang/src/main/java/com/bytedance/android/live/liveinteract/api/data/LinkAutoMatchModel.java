package com.bytedance.android.live.liveinteract.api.data;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LinkAutoMatchModel {

    @SerializedName("can_high_way")
    private boolean canHighWay;

    @SerializedName("default_avatar")
    private ImageModel defaultAvatar;

    @SerializedName("default_content")
    private String defaultContent;

    @SerializedName("expect_time")
    private long expectTime;

    @SerializedName("preview_user_list")
    private List<a> previewUserList;

    @SerializedName("rival_room")
    private Room rivalRoom;

    @SerializedName("rival_user_id")
    private long rivalUserId;

    public long getRivalUserId() {
        return this.rivalUserId;
    }

    public void setRivalUserId(long j) {
        this.rivalUserId = j;
    }

    public Room getRivalRoom() {
        return this.rivalRoom;
    }

    public void setRivalRoom(Room room) {
        this.rivalRoom = room;
    }

    public String getDefaultContent() {
        return this.defaultContent;
    }

    public void setDefaultContent(String str) {
        this.defaultContent = str;
    }

    public ImageModel getDefaultAvatar() {
        return this.defaultAvatar;
    }

    public void setDefaultAvatar(ImageModel imageModel) {
        this.defaultAvatar = imageModel;
    }

    public List<a> getPreviewUserList() {
        return this.previewUserList;
    }

    public long getExpectTime() {
        return this.expectTime;
    }

    public boolean isCanHighWay() {
        return this.canHighWay;
    }

    public void setCanHighWay(boolean z) {
        this.canHighWay = z;
    }
}
