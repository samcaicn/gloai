package com.bytedance.android.livesdk.room.util;

import android.content.Context;
import com.bytedance.android.livesdk.log.j;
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

/* compiled from: LogRoomController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/room/util/LogRoomController;", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomController;", "roomId", "", "(Ljava/lang/String;)V", "getRoomId", "()Ljava/lang/String;", "onActivityCreated", "", "onContextAttached", "context", "Landroid/content/Context;", "onCreate", "onDestroy", "onDestroyView", "onFunctionHandlerAttached", "functionHandler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomFunctionHandler;", "onLiveFinished", "onMessageHandlerAttached", "messageHandler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomMessageHandler;", "onPostExitRoom", "onPreEnterRoom", "onRoomEventHubAttached", "eventHub", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "onRoomStatusChanged", "state", "Lcom/bytedance/android/livesdkapi/room/state/RoomState;", "onStart", "onStop", "onUserStatusChanged", "Lcom/bytedance/android/livesdkapi/room/state/UserState;", "onViewHandlerAttached", "handler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;", "onWidgetLoadFinished", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.d.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LogRoomController implements ILiveRoomController {
    private final String a;

    public LogRoomController(String str) {
        l.d(str, "roomId");
        this.a = str;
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
        l.d((ILiveRoomViewHandler) ZeusTransformUtils.wrapperContextForParams(handler, ILiveRoomViewHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "handler");
        j.b().a("ttlive_room_controller", "call onViewHandlerAttached on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onContextAttached(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "context");
        j.b().a("ttlive_room_controller", "call onContextAttached on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onMessageHandlerAttached(ILiveRoomMessageHandler messageHandler) {
        l.d((ILiveRoomMessageHandler) ZeusTransformUtils.wrapperContextForParams(messageHandler, ILiveRoomMessageHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "messageHandler");
        j.b().a("ttlive_room_controller", "call onMessageHandlerAttached on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onFunctionHandlerAttached(ILiveRoomFunctionHandler functionHandler) {
        l.d((ILiveRoomFunctionHandler) ZeusTransformUtils.wrapperContextForParams(functionHandler, ILiveRoomFunctionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "functionHandler");
        j.b().a("ttlive_room_controller", "call onFunctionHandlerAttached on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onRoomEventHubAttached(IRoomEventHub eventHub) {
        l.d((IRoomEventHub) ZeusTransformUtils.wrapperContextForParams(eventHub, IRoomEventHub.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "eventHub");
        j.b().a("ttlive_room_controller", "call onRoomEventHubAttached on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onActivityCreated() {
        j.b().a("ttlive_room_controller", "call onActivityCreated on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onDestroyView() {
        j.b().a("ttlive_room_controller", "call onDestroyView on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onStart() {
        j.b().a("ttlive_room_controller", "call onStart on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onStop() {
        j.b().a("ttlive_room_controller", "call onStop on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onCreate() {
        j.b().a("ttlive_room_controller", "call onCreate on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onDestroy() {
        j.b().a("ttlive_room_controller", "call onDestroy on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onWidgetLoadFinished() {
        j.b().a("ttlive_room_controller", "call onWidgetLoadFinished on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onLiveFinished() {
        j.b().a("ttlive_room_controller", "call onLiveFinished on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onRoomStatusChanged(RoomState state) {
        l.d(state, "state");
        j.b().a("ttlive_room_controller", "call onRoomStatusChanged on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onUserStatusChanged(UserState state) {
        l.d(state, "state");
        j.b().a("ttlive_room_controller", "call onUserStatusChanged on roomId:" + this.a + ',' + state);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onPreEnterRoom() {
        j.b().a("ttlive_room_controller", "call onPreEnterRoom on roomId:" + this.a);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onPostExitRoom() {
        j.b().a("ttlive_room_controller", "call onPostExitRoom on roomId:" + this.a);
    }
}
