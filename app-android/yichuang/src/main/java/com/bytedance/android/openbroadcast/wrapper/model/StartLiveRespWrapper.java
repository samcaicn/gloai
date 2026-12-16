package com.bytedance.android.openbroadcast.wrapper.model;

import com.bytedance.geckox.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import org.json.JSONObject;

/* compiled from: StartLiveRespWrapper.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/StartLiveRespWrapper;", "Lcom/bytedance/android/openbroadcast/wrapper/model/BaseResponseWrapper;", "()V", "createExtra", "Lorg/json/JSONObject;", "getCreateExtra", "()Lorg/json/JSONObject;", "setCreateExtra", "(Lorg/json/JSONObject;)V", "extraParams", "", "getExtraParams", "()Ljava/lang/String;", "setExtraParams", "(Ljava/lang/String;)V", "openRoomId", "getOpenRoomId", "setOpenRoomId", "roomId", "", "getRoomId", "()J", "setRoomId", "(J)V", "rtmpPushUrl", "getRtmpPushUrl", "setRtmpPushUrl", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class StartLiveRespWrapper extends BaseResponseWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.model.StartLiveResp";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private JSONObject createExtra;
    private String extraParams;
    private String openRoomId;
    private long roomId;
    private String rtmpPushUrl;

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

    public final String getRtmpPushUrl() {
        return this.rtmpPushUrl;
    }

    public final void setRtmpPushUrl(String str) {
        this.rtmpPushUrl = str;
    }

    public final JSONObject getCreateExtra() {
        return this.createExtra;
    }

    public final void setCreateExtra(JSONObject jSONObject) {
        this.createExtra = jSONObject;
    }

    public final String getExtraParams() {
        return this.extraParams;
    }

    public final void setExtraParams(String str) {
        this.extraParams = str;
    }

    /* compiled from: StartLiveRespWrapper.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/StartLiveRespWrapper$Companion;", "", "()V", "BASE_CLASS_NAME", "", "createUnAuthResp", "Lcom/bytedance/android/openbroadcast/wrapper/model/StartLiveRespWrapper;", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }

        public final StartLiveRespWrapper createUnAuthResp() {
            StartLiveRespWrapper startLiveRespWrapper = new StartLiveRespWrapper();
            startLiveRespWrapper.setStatusCode(4019002);
            startLiveRespWrapper.setPrompts("未授权");
            return startLiveRespWrapper;
        }
    }
}
