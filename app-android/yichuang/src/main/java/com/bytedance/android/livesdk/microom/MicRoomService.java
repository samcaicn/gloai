package com.bytedance.android.livesdk.microom;

import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.utils.ntp.a;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class MicRoomService implements IMicRoomService {
    private boolean anchorDisable = false;
    private boolean isPseudoLiving = false;
    private boolean isLoyalAudience = false;
    private int anchorStatus = 0;
    private String micRoomJumpType = "";

    public MicRoomService() {
        e.a((Class<MicRoomService>) IMicRoomService.class, this);
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomOfficialInfoWidget() {
        return MicRoomChannelInfoWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomAnchorWidget() {
        return MicRoomAnchorInfoWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomAnchorTimeControlWidget() {
        return MicRoomAnchorTimeControlWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomEnterOfficialWidget() {
        return MicRoomEnterOfficialWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomAudienceControlWidget() {
        return MicRoomAudienceTimeControlWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomCountDownWidget() {
        return MicRoomCountDownWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomBackUpRoomWidget() {
        return MicRoomBackupRoomWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public void setAnchorDisable(boolean z) {
        this.anchorDisable = z;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public boolean isMicRoom(Room room) {
        return !(room == null || !room.hasMicRoomField() || room.officialChannelInfo == null) || this.anchorStatus == 2;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public boolean isLoyalAudience() {
        if (!this.isPseudoLiving) {
            return this.isLoyalAudience;
        }
        this.isLoyalAudience = false;
        return false;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public void setLoyalAudience(boolean z) {
        this.isLoyalAudience = z;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public void setPseudoLiving(boolean z) {
        this.isPseudoLiving = z;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public boolean willNext(Room room) {
        if (this.anchorDisable) {
            return true;
        }
        if (room.officialChannelInfo == null) {
            return false;
        }
        return room.officialChannelInfo.endTimeStamp - (a.a() / 1000) <= room.officialChannelInfo.forbiddenBeforeEnd;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public void setAnchorMicRoomStatus(int i) {
        this.anchorStatus = i;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public String getMicRoomJumpType() {
        return this.micRoomJumpType;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public String getChangeTypeForLog() {
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        return currentRoom == null ? "" : (isMicRoom(currentRoom) || IMicRoomService.NON_CAROUSEL_TO_CAROUSEL_AUTO.equals(this.micRoomJumpType)) ? (!isMicRoom(currentRoom) || IMicRoomService.CAROUSEL_ANCHOR_CHANGE_AUTO.equals(this.micRoomJumpType) || IMicRoomService.CAROUSEL_TO_NON_CAROUSEL_AUTO.equals(this.micRoomJumpType)) ? this.micRoomJumpType : IMicRoomService.LEAVE_CAROUSEL_ROOM : "";
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public void setMicRoomJumpType(String str) {
        this.micRoomJumpType = str;
    }
}
