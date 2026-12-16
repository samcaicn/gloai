package com.bytedance.android.openbroadcast.wrapper;

import android.content.Context;
import com.bytedance.android.openbroadcast.wrapper.model.ResumeLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.StartLiveRespWrapper;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import kotlin.Metadata;

/* compiled from: IBroadcastViewCallbackWrapper.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0012H&J\u0017\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0002\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastViewCallbackWrapper;", "", "onCloseClick", "", "onContinueResult", "resp", "Lcom/bytedance/android/openbroadcast/wrapper/model/ResumeLiveRespWrapper;", "onEvent", Api.KEY_V1, "", "onGetPushUrl", "url", "", "onHideClick", "onMoreClick", "context", "Landroid/content/Context;", "onResult", "Lcom/bytedance/android/openbroadcast/wrapper/model/StartLiveRespWrapper;", "onTurnOffResult", "success", "", "(Ljava/lang/Boolean;)V", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IBroadcastViewCallbackWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.IBroadcastViewCallback";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    void onCloseClick();

    void onContinueResult(ResumeLiveRespWrapper resp);

    void onEvent(int event);

    void onGetPushUrl(String url);

    void onHideClick();

    void onMoreClick(Context context);

    void onResult(StartLiveRespWrapper resp);

    void onTurnOffResult(Boolean success);

    /* compiled from: IBroadcastViewCallbackWrapper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastViewCallbackWrapper$Companion;", "", "()V", "BASE_CLASS_NAME", "", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.IBroadcastViewCallback";

        private Companion() {
        }
    }
}
