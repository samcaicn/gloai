package com.bytedance.android.openbroadcast.wrapper.model;

import com.bytedance.geckox.Constants;
import kotlin.Metadata;

/* compiled from: RoomStatusRespWrapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/RoomStatusRespWrapper;", "Lcom/bytedance/android/openbroadcast/wrapper/model/BaseResponseWrapper;", "()V", "roomStatus", "", "getRoomStatus", "()I", "setRoomStatus", "(I)V", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RoomStatusRespWrapper extends BaseResponseWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.model.RoomStatusResp";
    private int roomStatus;

    public final int getRoomStatus() {
        return this.roomStatus;
    }

    public final void setRoomStatus(int i) {
        this.roomStatus = i;
    }
}
