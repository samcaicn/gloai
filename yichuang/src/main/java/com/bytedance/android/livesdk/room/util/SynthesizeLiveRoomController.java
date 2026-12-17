package com.bytedance.android.livesdk.room.util;

import android.content.Context;
import android.util.Log;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.RoomContentFilterConfig;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomMessageHandler;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler;
import com.bytedance.android.livesdkapi.room.state.RoomState;
import com.bytedance.android.livesdkapi.room.state.UserState;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: SynthesizeLiveRoomController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0010H\u0016J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0010H\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\rH\u0016J \u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0016J \u0010)\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0016J\u0010\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0003H\u0016J\u0010\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u0003H\u0016J\b\u0010.\u001a\u00020\u0010H\u0016J\b\u0010/\u001a\u00020\u0010H\u0016J\u0010\u00100\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020\u00102\u0006\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020\u0010H\u0016R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/bytedance/android/livesdk/room/util/SynthesizeLiveRoomController;", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomController;", "tag", "", "normalProvider", "", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomControllerProvider;", "superProvider", "(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;)V", "controllers", "", "limitedControllers", "applyFilter", "Lcom/bytedance/android/livesdkapi/room/state/RoomState;", "state", "onActivityCreated", "", "onContextAttached", "context", "Landroid/content/Context;", "onCreate", "onDestroy", "onDestroyView", "onFunctionHandlerAttached", "functionHandler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomFunctionHandler;", "onLiveFinished", "onMessageHandlerAttached", "messageHandler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomMessageHandler;", "onPostExitRoom", "onPreEnterRoom", "onRoomEventHubAttached", "eventHub", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "onRoomStatusChanged", "onSpecificBehaviorLoad", "behaviorClassName", "isFold", "", "isFromMsg", "onSpecificBehaviorUnload", "onSpecificViewAttached", "viewClassName", "onSpecificWidgetLoadFinished", "widgetClassName", "onStart", "onStop", "onUserStatusChanged", "Lcom/bytedance/android/livesdkapi/room/state/UserState;", "onViewHandlerAttached", "handler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;", "onWidgetLoadFinished", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.d.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SynthesizeLiveRoomController implements ILiveRoomController {
    private List<? extends ILiveRoomController> a;
    private List<? extends ILiveRoomController> b;
    private final String c;

    public SynthesizeLiveRoomController(String str, Set<? extends ILiveRoomControllerProvider> set, Set<? extends ILiveRoomControllerProvider> set2) {
        Set set3 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Set set4 = (Set) ZeusTransformUtils.wrapperContextForParams(set2, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "tag");
        l.d(set3, "normalProvider");
        l.d(set4, "superProvider");
        this.c = str;
        this.a = s.a();
        this.b = s.a();
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(set4, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(((ILiveRoomControllerProvider) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomControllerProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getController(this.c));
        }
        this.a = (List) ZeusTransformUtils.preCheckCast(collection, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(set3, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable2, 10)), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            collection2.add(((ILiveRoomControllerProvider) ZeusTransformUtils.preCheckCast(it2.next(), ILiveRoomControllerProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getController(this.c));
        }
        this.b = (List) ZeusTransformUtils.preCheckCast(collection2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onViewHandlerAttached(ILiveRoomViewHandler handler) {
        ILiveRoomViewHandler iLiveRoomViewHandler = (ILiveRoomViewHandler) ZeusTransformUtils.wrapperContextForParams(handler, ILiveRoomViewHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveRoomViewHandler, "handler");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onViewHandlerAttached(iLiveRoomViewHandler);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onContextAttached(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onContextAttached(context2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onMessageHandlerAttached(ILiveRoomMessageHandler messageHandler) {
        ILiveRoomMessageHandler iLiveRoomMessageHandler = (ILiveRoomMessageHandler) ZeusTransformUtils.wrapperContextForParams(messageHandler, ILiveRoomMessageHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveRoomMessageHandler, "messageHandler");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onMessageHandlerAttached(iLiveRoomMessageHandler);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onFunctionHandlerAttached(ILiveRoomFunctionHandler functionHandler) {
        ILiveRoomFunctionHandler iLiveRoomFunctionHandler = (ILiveRoomFunctionHandler) ZeusTransformUtils.wrapperContextForParams(functionHandler, ILiveRoomFunctionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveRoomFunctionHandler, "functionHandler");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onFunctionHandlerAttached(iLiveRoomFunctionHandler);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onActivityCreated() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivityCreated();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onDestroyView() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onDestroyView();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onStart() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onStart();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onStop() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onStop();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onCreate() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onCreate();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onDestroy() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onDestroy();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onWidgetLoadFinished() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onWidgetLoadFinished();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onRoomStatusChanged(RoomState state) {
        l.d(state, "state");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onRoomStatusChanged(state);
        }
        RoomState a = a(state);
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.b, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it2.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it2.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onRoomStatusChanged(a);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onUserStatusChanged(UserState state) {
        l.d(state, "state");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onUserStatusChanged(state);
        }
    }

    private final RoomState a(RoomState roomState) {
        SettingKey settingKey = LiveConfigSettingKeys.ROOM_CONTENT_FILTER_CONFIG;
        l.b(settingKey, "LiveConfigSettingKeys.ROOM_CONTENT_FILTER_CONFIG");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.RO…NTENT_FILTER_CONFIG.value");
        return a.a((be) ZeusTransformUtils.preCheckCast(value, be.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), roomState);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onPostExitRoom() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onPostExitRoom();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onLiveFinished() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onLiveFinished();
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.b, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it2.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it2.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onLiveFinished();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onRoomEventHubAttached(IRoomEventHub eventHub) {
        IRoomEventHub iRoomEventHub = (IRoomEventHub) ZeusTransformUtils.wrapperContextForParams(eventHub, IRoomEventHub.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iRoomEventHub, "eventHub");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onRoomEventHubAttached(iRoomEventHub);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onPreEnterRoom() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onPreEnterRoom();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onSpecificWidgetLoadFinished(String widgetClassName) {
        l.d(widgetClassName, "widgetClassName");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ILiveRoomController iLiveRoomController = (ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                iLiveRoomController.onSpecificWidgetLoadFinished(widgetClassName);
            } catch (Throwable th) {
                Log.e("LiveRoomController", "", (Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException(iLiveRoomController.getClass().getName(), th), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onSpecificViewAttached(String viewClassName) {
        l.d(viewClassName, "viewClassName");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ILiveRoomController iLiveRoomController = (ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                iLiveRoomController.onSpecificViewAttached(viewClassName);
            } catch (Throwable th) {
                Log.e("LiveRoomController", "", (Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException(iLiveRoomController.getClass().getName(), th), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onSpecificBehaviorLoad(String behaviorClassName, boolean isFold, boolean isFromMsg) {
        l.d(behaviorClassName, "behaviorClassName");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ILiveRoomController iLiveRoomController = (ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                iLiveRoomController.onSpecificBehaviorLoad(behaviorClassName, isFold, isFromMsg);
            } catch (Throwable th) {
                Log.e("LiveRoomController", "", (Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException(iLiveRoomController.getClass().getName(), th), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onSpecificBehaviorUnload(String behaviorClassName, boolean isFold, boolean isFromMsg) {
        l.d(behaviorClassName, "behaviorClassName");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ILiveRoomController iLiveRoomController = (ILiveRoomController) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                iLiveRoomController.onSpecificBehaviorUnload(behaviorClassName, isFold, isFromMsg);
            } catch (Throwable th) {
                Log.e("LiveRoomController", "", (Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException(iLiveRoomController.getClass().getName(), th), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }
}
