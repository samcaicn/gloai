package com.bytedance.android.livesdkapi.room.controller;

import android.content.Context;
import com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler;
import com.bytedance.android.livesdkapi.room.state.UserState;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultStartLiveController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/controller/DefaultStartLiveController;", "Lcom/bytedance/android/livesdkapi/room/controller/IStartLivePreviewController;", "()V", "onContextAttached", "", "context", "Landroid/content/Context;", "onUserInfoChanged", "userState", "Lcom/bytedance/android/livesdkapi/room/state/UserState;", "onViewHandlerAttached", "handler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DefaultStartLiveController implements IStartLivePreviewController {
    @Override // com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController
    public void onContextAttached(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "context");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController
    public void onUserInfoChanged(UserState userState) {
        l.d(userState, "userState");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController
    public void onViewHandlerAttached(ILiveRoomViewHandler handler) {
        l.d((ILiveRoomViewHandler) ZeusTransformUtils.wrapperContextForParams(handler, ILiveRoomViewHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "handler");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController
    public void onCreate() {
        IStartLivePreviewController.DefaultImpls.onCreate(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController
    public void onDestroy() {
        IStartLivePreviewController.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController
    public void onDestroyView() {
        IStartLivePreviewController.DefaultImpls.onDestroyView(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController
    public void onStart() {
        IStartLivePreviewController.DefaultImpls.onStart(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController
    public void onStop() {
        IStartLivePreviewController.DefaultImpls.onStop(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController
    public void onViewCreated() {
        IStartLivePreviewController.DefaultImpls.onViewCreated(this);
    }
}
