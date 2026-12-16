package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RoomError.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0004R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0004¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/RoomError;", "", LynxMonitorModule.ERROR_CODE, "", "(I)V", "errMsg", "", "getErrMsg", "()Ljava/lang/String;", "setErrMsg", "(Ljava/lang/String;)V", "errPrompt", "getErrPrompt", "setErrPrompt", "getErrorCode", "()I", "setErrorCode", "reason", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "getReason", "()Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "setReason", "(Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;)V", "roomErrorCode", "getRoomErrorCode", "setRoomErrorCode", "component1", "copy", "equals", "", "other", "hashCode", "toString", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class RoomError {
    private String errMsg = "";
    private String errPrompt = "";
    private int errorCode;
    private EndReason reason;
    private int roomErrorCode;

    public static /* synthetic */ RoomError copy$default(RoomError roomError, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = roomError.errorCode;
        }
        return roomError.copy(i);
    }

    /* renamed from: component1, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    public final RoomError copy(int errorCode) {
        return new RoomError(errorCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, RoomError.class)) {
            return this.errorCode == ((RoomError) ZeusTransformUtils.preCheckCast(other, RoomError.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).errorCode;
        }
        return false;
    }

    public int hashCode() {
        return this.errorCode;
    }

    public String toString() {
        return "RoomError(errorCode=" + this.errorCode + ")";
    }

    public RoomError(int i) {
        this.errorCode = i;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final void setErrorCode(int i) {
        this.errorCode = i;
    }

    public final int getRoomErrorCode() {
        return this.roomErrorCode;
    }

    public final void setRoomErrorCode(int i) {
        this.roomErrorCode = i;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final void setErrMsg(String str) {
        l.d(str, "<set-?>");
        this.errMsg = str;
    }

    public final String getErrPrompt() {
        return this.errPrompt;
    }

    public final void setErrPrompt(String str) {
        l.d(str, "<set-?>");
        this.errPrompt = str;
    }

    public final EndReason getReason() {
        return this.reason;
    }

    public final void setReason(EndReason endReason) {
        this.reason = endReason;
    }
}
