package com.bytedance.android.livesdkapi.room.controller;

import android.content.Context;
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

/* compiled from: ILiveRoomController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J \u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J \u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u001bH\u0016J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u001bH\u0016J\b\u0010$\u001a\u00020\u0003H\u0016J\b\u0010%\u001a\u00020\u0003H\u0016J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*H&J\b\u0010+\u001a\u00020\u0003H\u0016¨\u0006,"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomController;", "", "onActivityCreated", "", "onContextAttached", "context", "Landroid/content/Context;", "onCreate", "onDestroy", "onDestroyView", "onFunctionHandlerAttached", "functionHandler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomFunctionHandler;", "onLiveFinished", "onMessageHandlerAttached", "messageHandler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomMessageHandler;", "onPostExitRoom", "onPreEnterRoom", "onRoomEventHubAttached", "eventHub", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "onRoomStatusChanged", "state", "Lcom/bytedance/android/livesdkapi/room/state/RoomState;", "onSpecificBehaviorLoad", "behaviorClassName", "", "isFold", "", "isFromMsg", "onSpecificBehaviorUnload", "onSpecificViewAttached", "viewClassName", "onSpecificWidgetLoadFinished", "widgetClassName", "onStart", "onStop", "onUserStatusChanged", "Lcom/bytedance/android/livesdkapi/room/state/UserState;", "onViewHandlerAttached", "handler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;", "onWidgetLoadFinished", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveRoomController {

    /* compiled from: ILiveRoomController.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static void onActivityCreated(ILiveRoomController iLiveRoomController) {
        }

        public static void onCreate(ILiveRoomController iLiveRoomController) {
        }

        public static void onDestroy(ILiveRoomController iLiveRoomController) {
        }

        public static void onDestroyView(ILiveRoomController iLiveRoomController) {
        }

        public static void onLiveFinished(ILiveRoomController iLiveRoomController) {
        }

        public static void onPostExitRoom(ILiveRoomController iLiveRoomController) {
        }

        public static void onPreEnterRoom(ILiveRoomController iLiveRoomController) {
        }

        public static void onRoomEventHubAttached(ILiveRoomController iLiveRoomController, IRoomEventHub iRoomEventHub) {
            l.d((IRoomEventHub) ZeusTransformUtils.wrapperContextForParams(iRoomEventHub, IRoomEventHub.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "eventHub");
        }

        public static void onRoomStatusChanged(ILiveRoomController iLiveRoomController, RoomState roomState) {
            l.d(roomState, "state");
        }

        public static void onSpecificBehaviorLoad(ILiveRoomController iLiveRoomController, String str, boolean z, boolean z2) {
            l.d(str, "behaviorClassName");
        }

        public static void onSpecificBehaviorUnload(ILiveRoomController iLiveRoomController, String str, boolean z, boolean z2) {
            l.d(str, "behaviorClassName");
        }

        public static void onSpecificViewAttached(ILiveRoomController iLiveRoomController, String str) {
            l.d(str, "viewClassName");
        }

        public static void onSpecificWidgetLoadFinished(ILiveRoomController iLiveRoomController, String str) {
            l.d(str, "widgetClassName");
        }

        public static void onStart(ILiveRoomController iLiveRoomController) {
        }

        public static void onStop(ILiveRoomController iLiveRoomController) {
        }

        public static void onUserStatusChanged(ILiveRoomController iLiveRoomController, UserState userState) {
            l.d(userState, "state");
        }

        public static void onWidgetLoadFinished(ILiveRoomController iLiveRoomController) {
        }
    }

    void onActivityCreated();

    void onContextAttached(Context context);

    void onCreate();

    void onDestroy();

    void onDestroyView();

    void onFunctionHandlerAttached(ILiveRoomFunctionHandler functionHandler);

    void onLiveFinished();

    void onMessageHandlerAttached(ILiveRoomMessageHandler messageHandler);

    void onPostExitRoom();

    void onPreEnterRoom();

    void onRoomEventHubAttached(IRoomEventHub eventHub);

    void onRoomStatusChanged(RoomState state);

    void onSpecificBehaviorLoad(String behaviorClassName, boolean isFold, boolean isFromMsg);

    void onSpecificBehaviorUnload(String behaviorClassName, boolean isFold, boolean isFromMsg);

    void onSpecificViewAttached(String viewClassName);

    void onSpecificWidgetLoadFinished(String widgetClassName);

    void onStart();

    void onStop();

    void onUserStatusChanged(UserState state);

    void onViewHandlerAttached(ILiveRoomViewHandler handler);

    void onWidgetLoadFinished();
}
