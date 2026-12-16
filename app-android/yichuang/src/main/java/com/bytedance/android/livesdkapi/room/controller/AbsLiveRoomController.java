package com.bytedance.android.livesdkapi.room.controller;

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

/* compiled from: AbsLiveRoomController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010&\u001a\u00020$H\u0016J\b\u0010'\u001a\u00020$H\u0016J\b\u0010(\u001a\u00020$H\u0016J\u0010\u0010)\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010*\u001a\u00020$H\u0016J\u0010\u0010+\u001a\u00020$2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010,\u001a\u00020$H\u0016J\u0010\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020\nH\u0017J\b\u0010/\u001a\u00020$H\u0016J\b\u00100\u001a\u00020$H\u0016J\u0010\u00101\u001a\u00020$2\u0006\u0010.\u001a\u00020\u0010H\u0017J\u0010\u00102\u001a\u00020$2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u00103\u001a\u00020$H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/controller/AbsLiveRoomController;", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomController;", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "currentRoomState", "Lcom/bytedance/android/livesdkapi/room/state/RoomState;", "getCurrentRoomState", "()Lcom/bytedance/android/livesdkapi/room/state/RoomState;", "setCurrentRoomState", "(Lcom/bytedance/android/livesdkapi/room/state/RoomState;)V", "currentUserState", "Lcom/bytedance/android/livesdkapi/room/state/UserState;", "getCurrentUserState", "()Lcom/bytedance/android/livesdkapi/room/state/UserState;", "setCurrentUserState", "(Lcom/bytedance/android/livesdkapi/room/state/UserState;)V", "functionHandler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomFunctionHandler;", "getFunctionHandler", "()Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomFunctionHandler;", "setFunctionHandler", "(Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomFunctionHandler;)V", "handler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;", "getHandler", "()Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;", "setHandler", "(Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;)V", "messageHandler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomMessageHandler;", "onActivityCreated", "", "onContextAttached", "onCreate", "onDestroy", "onDestroyView", "onFunctionHandlerAttached", "onLiveFinished", "onMessageHandlerAttached", "onPostExitRoom", "onRoomStatusChanged", "state", "onStart", "onStop", "onUserStatusChanged", "onViewHandlerAttached", "onWidgetLoadFinished", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AbsLiveRoomController implements ILiveRoomController {
    private Context context;
    private RoomState currentRoomState;
    private UserState currentUserState;
    private ILiveRoomFunctionHandler functionHandler;
    private ILiveRoomViewHandler handler;
    private ILiveRoomMessageHandler messageHandler;

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onPreEnterRoom() {
        ILiveRoomController.DefaultImpls.onPreEnterRoom(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onRoomEventHubAttached(IRoomEventHub iRoomEventHub) {
        IRoomEventHub iRoomEventHub2 = (IRoomEventHub) ZeusTransformUtils.wrapperContextForParams(iRoomEventHub, IRoomEventHub.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iRoomEventHub2, "eventHub");
        ILiveRoomController.DefaultImpls.onRoomEventHubAttached(this, iRoomEventHub2);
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

    public final ILiveRoomViewHandler getHandler() {
        return this.handler;
    }

    public final void setHandler(ILiveRoomViewHandler iLiveRoomViewHandler) {
        this.handler = (ILiveRoomViewHandler) ZeusTransformUtils.wrapperContextForParams(iLiveRoomViewHandler, ILiveRoomViewHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Context getContext() {
        return this.context;
    }

    public final void setContext(Context context) {
        this.context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final RoomState getCurrentRoomState() {
        return this.currentRoomState;
    }

    public final void setCurrentRoomState(RoomState roomState) {
        this.currentRoomState = roomState;
    }

    public final UserState getCurrentUserState() {
        return this.currentUserState;
    }

    public final void setCurrentUserState(UserState userState) {
        this.currentUserState = userState;
    }

    public final ILiveRoomFunctionHandler getFunctionHandler() {
        return this.functionHandler;
    }

    public final void setFunctionHandler(ILiveRoomFunctionHandler iLiveRoomFunctionHandler) {
        this.functionHandler = (ILiveRoomFunctionHandler) ZeusTransformUtils.wrapperContextForParams(iLiveRoomFunctionHandler, ILiveRoomFunctionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onViewHandlerAttached(ILiveRoomViewHandler handler) {
        ILiveRoomViewHandler iLiveRoomViewHandler = (ILiveRoomViewHandler) ZeusTransformUtils.wrapperContextForParams(handler, ILiveRoomViewHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveRoomViewHandler, "handler");
        this.handler = iLiveRoomViewHandler;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onContextAttached(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        this.context = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onMessageHandlerAttached(ILiveRoomMessageHandler messageHandler) {
        ILiveRoomMessageHandler iLiveRoomMessageHandler = (ILiveRoomMessageHandler) ZeusTransformUtils.wrapperContextForParams(messageHandler, ILiveRoomMessageHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveRoomMessageHandler, "messageHandler");
        this.messageHandler = iLiveRoomMessageHandler;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onFunctionHandlerAttached(ILiveRoomFunctionHandler functionHandler) {
        ILiveRoomFunctionHandler iLiveRoomFunctionHandler = (ILiveRoomFunctionHandler) ZeusTransformUtils.wrapperContextForParams(functionHandler, ILiveRoomFunctionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveRoomFunctionHandler, "functionHandler");
        this.functionHandler = iLiveRoomFunctionHandler;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onActivityCreated() {
        ILiveRoomController.DefaultImpls.onActivityCreated(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onDestroyView() {
        ILiveRoomController.DefaultImpls.onDestroyView(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onStart() {
        ILiveRoomController.DefaultImpls.onStart(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onStop() {
        ILiveRoomController.DefaultImpls.onStop(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onCreate() {
        ILiveRoomController.DefaultImpls.onCreate(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onDestroy() {
        ILiveRoomController.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onWidgetLoadFinished() {
        ILiveRoomController.DefaultImpls.onWidgetLoadFinished(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onPostExitRoom() {
        ILiveRoomController.DefaultImpls.onPostExitRoom(this);
        this.handler = (ILiveRoomViewHandler) ZeusTransformUtils.preCheckCast((Object) null, ILiveRoomViewHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast((Object) null, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.currentRoomState = (RoomState) ZeusTransformUtils.preCheckCast((Object) null, RoomState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.functionHandler = (ILiveRoomFunctionHandler) ZeusTransformUtils.preCheckCast((Object) null, ILiveRoomFunctionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.messageHandler = (ILiveRoomMessageHandler) ZeusTransformUtils.preCheckCast((Object) null, ILiveRoomMessageHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onLiveFinished() {
        ILiveRoomController.DefaultImpls.onLiveFinished(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onRoomStatusChanged(RoomState state) {
        l.d(state, "state");
        this.currentRoomState = state;
        ILiveRoomController.DefaultImpls.onRoomStatusChanged(this, state);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onUserStatusChanged(UserState state) {
        l.d(state, "state");
        this.currentUserState = state;
        ILiveRoomController.DefaultImpls.onUserStatusChanged(this, state);
    }
}
