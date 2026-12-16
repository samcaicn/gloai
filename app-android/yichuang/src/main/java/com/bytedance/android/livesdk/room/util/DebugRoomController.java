package com.bytedance.android.livesdk.room.util;

import android.content.Context;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomMessageHandler;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler;
import com.bytedance.android.livesdkapi.room.state.RoomState;
import com.bytedance.android.livesdkapi.room.state.UserState;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DebugRoomController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\nH\u0016J\b\u0010\u0019\u001a\u00020\nH\u0016J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\nH\u0016J\b\u0010!\u001a\u00020\nH\u0016J\u0010\u0010\"\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/room/util/DebugRoomController;", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomController;", "roomId", "", "(Ljava/lang/String;)V", "getRoomId", "()Ljava/lang/String;", "stateMachine", "Lcom/bytedance/android/livesdk/room/util/DebugRoomStateMachine;", "onActivityCreated", "", "onContextAttached", "context", "Landroid/content/Context;", "onCreate", "onDestroy", "onDestroyView", "onFunctionHandlerAttached", "functionHandler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomFunctionHandler;", "onLiveFinished", "onMessageHandlerAttached", "messageHandler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomMessageHandler;", "onPostExitRoom", "onPreEnterRoom", "onRoomEventHubAttached", "eventHub", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "onRoomStatusChanged", "state", "Lcom/bytedance/android/livesdkapi/room/state/RoomState;", "onStart", "onStop", "onUserStatusChanged", "Lcom/bytedance/android/livesdkapi/room/state/UserState;", "onViewHandlerAttached", "handler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;", "onWidgetLoadFinished", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.d.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DebugRoomController implements ILiveRoomController {
    private final DebugRoomStateMachine a;
    private final String b;

    public DebugRoomController(String str) {
        l.d(str, "roomId");
        this.b = str;
        this.a = new DebugRoomStateMachine();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onSpecificBehaviorLoad(String str, boolean z, boolean z2) {
        l.d(str, "behaviorClassName");
        ILiveRoomController.DefaultImpls.onSpecificBehaviorLoad(this, str, z, z2);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onSpecificBehaviorUnload(String str, boolean z, boolean z2) {
        l.d(str, "behaviorClassName");
        ILiveRoomController.DefaultImpls.onSpecificBehaviorUnload(this, str, z, z2);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onSpecificViewAttached(String str) {
        l.d(str, "viewClassName");
        ILiveRoomController.DefaultImpls.onSpecificViewAttached(this, str);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onSpecificWidgetLoadFinished(String str) {
        l.d(str, "widgetClassName");
        ILiveRoomController.DefaultImpls.onSpecificWidgetLoadFinished(this, str);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onViewHandlerAttached(ILiveRoomViewHandler handler) {
        ILiveRoomViewHandler iLiveRoomViewHandler = (ILiveRoomViewHandler) ZeusTransformUtils.wrapperContextForParams(handler, ILiveRoomViewHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveRoomViewHandler, "handler");
        this.a.onViewHandlerAttached(iLiveRoomViewHandler);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onContextAttached(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        this.a.onContextAttached(context2);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onMessageHandlerAttached(ILiveRoomMessageHandler messageHandler) {
        ILiveRoomMessageHandler iLiveRoomMessageHandler = (ILiveRoomMessageHandler) ZeusTransformUtils.wrapperContextForParams(messageHandler, ILiveRoomMessageHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveRoomMessageHandler, "messageHandler");
        this.a.onMessageHandlerAttached(iLiveRoomMessageHandler);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onFunctionHandlerAttached(ILiveRoomFunctionHandler functionHandler) {
        ILiveRoomFunctionHandler iLiveRoomFunctionHandler = (ILiveRoomFunctionHandler) ZeusTransformUtils.wrapperContextForParams(functionHandler, ILiveRoomFunctionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveRoomFunctionHandler, "functionHandler");
        this.a.onFunctionHandlerAttached(iLiveRoomFunctionHandler);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onRoomEventHubAttached(IRoomEventHub eventHub) {
        IRoomEventHub iRoomEventHub = (IRoomEventHub) ZeusTransformUtils.wrapperContextForParams(eventHub, IRoomEventHub.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iRoomEventHub, "eventHub");
        this.a.onRoomEventHubAttached(iRoomEventHub);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onActivityCreated() {
        this.a.onActivityCreated();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onDestroyView() {
        this.a.onDestroyView();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onStart() {
        this.a.onStart();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onStop() {
        this.a.onStop();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onCreate() {
        this.a.onCreate();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onDestroy() {
        this.a.onDestroy();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onWidgetLoadFinished() {
        this.a.onWidgetLoadFinished();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onLiveFinished() {
        this.a.onLiveFinished();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onRoomStatusChanged(RoomState state) {
        l.d(state, "state");
        this.a.onRoomStatusChanged(state);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onPreEnterRoom() {
        this.a.onPreEnterRoom();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onPostExitRoom() {
        this.a.onPostExitRoom();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onUserStatusChanged(UserState state) {
        l.d(state, "state");
        this.a.onUserStatusChanged(state);
    }
}
