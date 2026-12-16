package com.bytedance.android.openbroadcast.wrapper;

import android.app.Activity;
import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.bytedance.android.openbroadcast.wrapper.model.ResumeLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.StartLiveRespWrapper;
import com.bytedance.geckox.Constants;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import kotlin.Metadata;

/* compiled from: IBroadcastDialogCallbackWrapper.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bg\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\rH&J\u001a\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0010H&J\b\u0010\u0015\u001a\u00020\u0007H&¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastDialogCallbackWrapper;", "", "canAttach", "", "activity", "Landroid/app/Activity;", "onCancel", "", "onClose", "onContinueResult", "resp", "Lcom/bytedance/android/openbroadcast/wrapper/model/ResumeLiveRespWrapper;", "onCreateResult", "Lcom/bytedance/android/openbroadcast/wrapper/model/StartLiveRespWrapper;", LynxVideoManagerLite.EVENT_ON_ERROR, LynxMonitorModule.ERROR_CODE, "", "errorMsg", "", "onEvent", "code", "onMoreClick", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IBroadcastDialogCallbackWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.IBroadcastDialogCallback";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    boolean canAttach(Activity activity);

    void onCancel();

    void onClose();

    void onContinueResult(ResumeLiveRespWrapper resp);

    void onCreateResult(StartLiveRespWrapper resp);

    void onError(int errorCode, String errorMsg);

    void onEvent(int code);

    void onMoreClick();

    /* compiled from: IBroadcastDialogCallbackWrapper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastDialogCallbackWrapper$Companion;", "", "()V", "BASE_CLASS_NAME", "", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.IBroadcastDialogCallback";

        private Companion() {
        }
    }
}
