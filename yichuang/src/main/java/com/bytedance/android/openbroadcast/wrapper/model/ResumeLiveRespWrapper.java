package com.bytedance.android.openbroadcast.wrapper.model;

import com.bytedance.geckox.Constants;
import kotlin.Metadata;

/* compiled from: ResumeLiveRespWrapper.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/ResumeLiveRespWrapper;", "Lcom/bytedance/android/openbroadcast/wrapper/model/BaseResponseWrapper;", "()V", "extraParams", "", "getExtraParams", "()Ljava/lang/String;", "setExtraParams", "(Ljava/lang/String;)V", "openRoomId", "getOpenRoomId", "setOpenRoomId", "pushUrl", "getPushUrl", "setPushUrl", "roomId", "", "getRoomId", "()J", "setRoomId", "(J)V", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ResumeLiveRespWrapper extends BaseResponseWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.model.ResumeLiveResp";
    private String extraParams;
    private String openRoomId;
    private String pushUrl;
    private long roomId;

    public final long getRoomId() {
        return this.roomId;
    }

    public final void setRoomId(long j) {
        this.roomId = j;
    }

    public final String getOpenRoomId() {
        return this.openRoomId;
    }

    public final void setOpenRoomId(String str) {
        this.openRoomId = str;
    }

    public final String getPushUrl() {
        return this.pushUrl;
    }

    public final void setPushUrl(String str) {
        this.pushUrl = str;
    }

    public final String getExtraParams() {
        return this.extraParams;
    }

    public final void setExtraParams(String str) {
        this.extraParams = str;
    }
}
