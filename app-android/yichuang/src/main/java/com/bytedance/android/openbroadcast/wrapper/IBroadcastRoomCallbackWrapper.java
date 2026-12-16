package com.bytedance.android.openbroadcast.wrapper;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.openbroadcast.wrapper.model.ResumeLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.StartLiveRespWrapper;
import com.bytedance.geckox.Constants;
import kotlin.Metadata;

/* compiled from: IBroadcastRoomCallbackWrapper.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u0000  2\u00020\u0001:\u0001 J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\n\u0010\f\u001a\u0004\u0018\u00010\rH&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\b\u0010\u0013\u001a\u00020\u0003H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0018H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\u0017\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH&¢\u0006\u0002\u0010\u001f¨\u0006!"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastRoomCallbackWrapper;", "", "onActivityCreated", "", "bundle", "Landroid/os/Bundle;", "onAttach", "onCloseClick", "onContinueResult", "resp", "Lcom/bytedance/android/openbroadcast/wrapper/model/ResumeLiveRespWrapper;", "onCreate", "onCreatePushView", "Landroid/view/View;", "onDestroyView", "onDetach", "onGetPushUrl", "url", "", "onHideClick", "onMoreClick", "context", "Landroid/content/Context;", "onResult", "Lcom/bytedance/android/openbroadcast/wrapper/model/StartLiveRespWrapper;", "onResume", "onStart", "onStop", "onTurnOffResult", "success", "", "(Ljava/lang/Boolean;)V", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IBroadcastRoomCallbackWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.IBroadcastRoomCallback";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    void onActivityCreated(Bundle bundle);

    void onAttach();

    void onCloseClick();

    void onContinueResult(ResumeLiveRespWrapper resp);

    void onCreate();

    View onCreatePushView();

    void onDestroyView();

    void onDetach();

    void onGetPushUrl(String url);

    void onHideClick();

    void onMoreClick(Context context);

    void onResult(StartLiveRespWrapper resp);

    void onResume();

    void onStart();

    void onStop();

    void onTurnOffResult(Boolean success);

    /* compiled from: IBroadcastRoomCallbackWrapper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastRoomCallbackWrapper$Companion;", "", "()V", "BASE_CLASS_NAME", "", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.IBroadcastRoomCallback";

        private Companion() {
        }
    }
}
