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

/* compiled from: DebugRoomController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u00011B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0016J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\b\u0010 \u001a\u00020\u0011H\u0016J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u0011H\u0016J\b\u0010'\u001a\u00020\u0011H\u0016J\u0010\u0010(\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020\u0011H\u0016J\u0010\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u000200H\u0002R\"\u0010\u0003\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u00062"}, d2 = {"Lcom/bytedance/android/livesdk/room/util/DebugRoomStateMachine;", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomController;", "()V", "preCallStack", "Ljava/lang/Exception;", "Lkotlin/Exception;", "getPreCallStack", "()Ljava/lang/Exception;", "setPreCallStack", "(Ljava/lang/Exception;)V", "state", "Lcom/bytedance/android/livesdk/room/util/DebugRoomStateMachine$State;", "getState", "()Lcom/bytedance/android/livesdk/room/util/DebugRoomStateMachine$State;", "setState", "(Lcom/bytedance/android/livesdk/room/util/DebugRoomStateMachine$State;)V", "onActivityCreated", "", "onContextAttached", "context", "Landroid/content/Context;", "onCreate", "onDestroy", "onDestroyView", "onFunctionHandlerAttached", "functionHandler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomFunctionHandler;", "onLiveFinished", "onMessageHandlerAttached", "messageHandler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomMessageHandler;", "onPostExitRoom", "onPreEnterRoom", "onRoomEventHubAttached", "eventHub", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "onRoomStatusChanged", "Lcom/bytedance/android/livesdkapi/room/state/RoomState;", "onStart", "onStop", "onUserStatusChanged", "Lcom/bytedance/android/livesdkapi/room/state/UserState;", "onViewHandlerAttached", "handler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;", "onWidgetLoadFinished", "stateError", "msg", "", "State", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.d.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DebugRoomStateMachine implements ILiveRoomController {
    private a a = a.POST_EXIT_ROOM;
    private Exception b;

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onLiveFinished() {
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onUserStatusChanged(UserState state) {
        l.d(state, "state");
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
    public void onContextAttached(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "context");
        a aVar = a.CONTEXT_ATTACHED;
        this.a = aVar;
        a.a(aVar, a.UI_CREATED, "too early", null, null, 12, null);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onRoomEventHubAttached(IRoomEventHub eventHub) {
        l.d((IRoomEventHub) ZeusTransformUtils.wrapperContextForParams(eventHub, IRoomEventHub.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "eventHub");
        a aVar = a.PLAYER_EVENT_HUB_ATTACHED;
        this.a = aVar;
        a.a(aVar, a.CONTEXT_ATTACHED, "too early", null, null, 12, null);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onMessageHandlerAttached(ILiveRoomMessageHandler messageHandler) {
        l.d((ILiveRoomMessageHandler) ZeusTransformUtils.wrapperContextForParams(messageHandler, ILiveRoomMessageHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "messageHandler");
        a aVar = a.MESSAGE_HANDLER_ATTACHED;
        this.a = aVar;
        a.a(aVar, a.PLAYER_EVENT_HUB_ATTACHED, "too early", null, null, 12, null);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onFunctionHandlerAttached(ILiveRoomFunctionHandler functionHandler) {
        l.d((ILiveRoomFunctionHandler) ZeusTransformUtils.wrapperContextForParams(functionHandler, ILiveRoomFunctionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "functionHandler");
        a aVar = a.FUNCTION_HANDLER_ATTACHED;
        this.a = aVar;
        a.a(aVar, a.MESSAGE_HANDLER_ATTACHED, "too early", null, null, 12, null);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onViewHandlerAttached(ILiveRoomViewHandler handler) {
        l.d((ILiveRoomViewHandler) ZeusTransformUtils.wrapperContextForParams(handler, ILiveRoomViewHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "handler");
        a aVar = a.VIEW_HANDLER_ATTACHED;
        this.a = aVar;
        a.a(aVar, a.FUNCTION_HANDLER_ATTACHED, "too early", null, null, 12, null);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onActivityCreated() {
        a aVar = a.UI_ACTIVITY_CREATED;
        this.a = aVar;
        a.a(aVar, a.UI_CREATED, "too early", null, null, 12, null);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onDestroyView() {
        a aVar = a.UI_DESTROY_VIEW;
        this.a = aVar;
        a.a(aVar, a.UI_STOPPED, "too early", null, null, 12, null);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onStart() {
        a aVar = a.UI_STARTED;
        this.a = aVar;
        a.a(aVar, a.UI_ACTIVITY_CREATED, "too early", null, null, 12, null);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onStop() {
        a aVar = a.UI_STOPPED;
        this.a = aVar;
        a.a(aVar, a.UI_STARTED, "too early", null, null, 12, null);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onCreate() {
        a aVar = a.UI_CREATED;
        this.a = aVar;
        a.a(aVar, a.PRE_ENTER_ROOM, "too early", null, null, 12, null);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onDestroy() {
        a aVar = a.UI_DESTROYED;
        this.a = aVar;
        a.a(aVar, a.UI_DESTROY_VIEW, "too early", null, null, 12, null);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onWidgetLoadFinished() {
        a aVar = a.WIDGET_LOAD_FINISHED;
        this.a = aVar;
        a.a(aVar, a.ROOM_STATUS_CHANGED, "too early", null, null, 12, null);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onPreEnterRoom() {
        if (this.a != a.POST_EXIT_ROOM) {
            a("onPreEnter's preview state expect postExit, but: " + this.a.name());
        }
        this.a = a.PRE_ENTER_ROOM;
        this.b = (Exception) ZeusTransformUtils.preCheckCast((Object) null, Exception.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onPostExitRoom() {
        if (this.a == a.POST_EXIT_ROOM) {
            j.b().a("ttlive_room_controller", "call onPostExitRoom twice,first", (Throwable) ZeusTransformUtils.preCheckCast(this.b, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        a.a(this.a, a.POST_EXIT_ROOM, null, null, "duplicated", 6, null);
        this.a = a.POST_EXIT_ROOM;
        this.b = (Exception) ZeusTransformUtils.preCheckCast(new IllegalStateException("first call"), Exception.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a.a(this.a, a.ROOM_STATUS_CHANGED, "too early", null, null, 12, null);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onRoomStatusChanged(RoomState state) {
        l.d(state, "state");
        a aVar = a.ROOM_STATUS_CHANGED;
        this.a = aVar;
        a.a(aVar, a.VIEW_HANDLER_ATTACHED, "too early", null, null, 12, null);
    }

    private final void a(String str) {
        String str2 = "current " + this.a + ": msg = " + str;
        j.b().a("ttlive_room_controller", str2, (Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(str2), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: DebugRoomController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H\u0002j\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/room/util/DebugRoomStateMachine$State;", "", "(Ljava/lang/String;I)V", "checkState", "", "another", "ifBefore", "", "ifAfter", "ifEqual", "stateError", "msg", "PRE_ENTER_ROOM", "UI_CREATED", "UI_ACTIVITY_CREATED", "CONTEXT_ATTACHED", "UI_STARTED", "UI_STOPPED", "PLAYER_EVENT_HUB_ATTACHED", "MESSAGE_HANDLER_ATTACHED", "FUNCTION_HANDLER_ATTACHED", "VIEW_HANDLER_ATTACHED", "ROOM_STATUS_CHANGED", "WIDGET_LOAD_FINISHED", "LIVE_FINISHED", "UI_DESTROY_VIEW", "UI_DESTROYED", "POST_EXIT_ROOM", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.d.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum a {
        PRE_ENTER_ROOM,
        UI_CREATED,
        UI_ACTIVITY_CREATED,
        CONTEXT_ATTACHED,
        UI_STARTED,
        UI_STOPPED,
        PLAYER_EVENT_HUB_ATTACHED,
        MESSAGE_HANDLER_ATTACHED,
        FUNCTION_HANDLER_ATTACHED,
        VIEW_HANDLER_ATTACHED,
        ROOM_STATUS_CHANGED,
        WIDGET_LOAD_FINISHED,
        LIVE_FINISHED,
        UI_DESTROY_VIEW,
        UI_DESTROYED,
        POST_EXIT_ROOM;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public static /* synthetic */ void a(a aVar, a aVar2, String str, String str2, String str3, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                str2 = "";
            }
            if ((i & 8) != 0) {
                str3 = "";
            }
            aVar.a(aVar2, str, str2, str3);
        }

        public final void a(a aVar, String str, String str2, String str3) {
            l.d(aVar, "another");
            l.d(str, "ifBefore");
            l.d(str2, "ifAfter");
            l.d(str3, "ifEqual");
            if (ordinal() > aVar.ordinal()) {
                if (((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                    a(str2);
                }
            }
            if (ordinal() < aVar.ordinal()) {
                if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                    a(str);
                }
            }
            if (ordinal() == aVar.ordinal()) {
                if (((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                    a(str3);
                }
            }
        }

        private final void a(String str) {
            String str2 = "current " + name() + ": msg = " + str;
            j.b().a("ttlive_room_controller", str2, (Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(str2), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }
}
