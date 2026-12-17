package com.bytedance.android.livesdk.chatroom.utils;

import android.content.Context;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController;
import com.bytedance.android.livesdkapi.room.handler.ILiveRoomViewHandler;
import com.bytedance.android.livesdkapi.room.state.UserState;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SynthesizeStartLivePreviewController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/utils/SynthesizeStartLivePreviewController;", "Lcom/bytedance/android/livesdkapi/room/controller/IStartLivePreviewController;", "controllers", "", "(Ljava/util/List;)V", "onContextAttached", "", "context", "Landroid/content/Context;", "onCreate", "onDestroy", "onDestroyView", "onStart", "onStop", "onUserInfoChanged", "userState", "Lcom/bytedance/android/livesdkapi/room/state/UserState;", "onViewCreated", "onViewHandlerAttached", "handler", "Lcom/bytedance/android/livesdkapi/room/handler/ILiveRoomViewHandler;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.utils.SynthesizeStartLivePreviewController, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SynthesizeStartLivePreviewController implements IStartLivePreviewController {
    private final List<IStartLivePreviewController> a;

    public SynthesizeStartLivePreviewController(List<? extends IStartLivePreviewController> list) {
        List<IStartLivePreviewController> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "controllers");
        this.a = list2;
    }

    public void onViewHandlerAttached(ILiveRoomViewHandler handler) {
        ILiveRoomViewHandler iLiveRoomViewHandler = (ILiveRoomViewHandler) ZeusTransformUtils.wrapperContextForParams(handler, ILiveRoomViewHandler.class, "com.byted.broadcast.lite");
        l.d(iLiveRoomViewHandler, "handler");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IStartLivePreviewController) ZeusTransformUtils.preCheckCast(it.next(), IStartLivePreviewController.class, "com.byted.broadcast.lite")).onViewHandlerAttached(iLiveRoomViewHandler);
        }
    }

    public void onContextAttached(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IStartLivePreviewController) ZeusTransformUtils.preCheckCast(it.next(), IStartLivePreviewController.class, "com.byted.broadcast.lite")).onContextAttached(context2);
        }
    }

    public void onCreate() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IStartLivePreviewController) ZeusTransformUtils.preCheckCast(it.next(), IStartLivePreviewController.class, "com.byted.broadcast.lite")).onCreate();
        }
    }

    public void onViewCreated() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IStartLivePreviewController) ZeusTransformUtils.preCheckCast(it.next(), IStartLivePreviewController.class, "com.byted.broadcast.lite")).onViewCreated();
        }
    }

    public void onStart() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IStartLivePreviewController) ZeusTransformUtils.preCheckCast(it.next(), IStartLivePreviewController.class, "com.byted.broadcast.lite")).onStart();
        }
    }

    public void onStop() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IStartLivePreviewController) ZeusTransformUtils.preCheckCast(it.next(), IStartLivePreviewController.class, "com.byted.broadcast.lite")).onStop();
        }
    }

    public void onDestroyView() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IStartLivePreviewController) ZeusTransformUtils.preCheckCast(it.next(), IStartLivePreviewController.class, "com.byted.broadcast.lite")).onDestroyView();
        }
    }

    public void onDestroy() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IStartLivePreviewController) ZeusTransformUtils.preCheckCast(it.next(), IStartLivePreviewController.class, "com.byted.broadcast.lite")).onDestroy();
        }
    }

    public void onUserInfoChanged(UserState userState) {
        l.d(userState, "userState");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IStartLivePreviewController) ZeusTransformUtils.preCheckCast(it.next(), IStartLivePreviewController.class, "com.byted.broadcast.lite")).onUserInfoChanged(userState);
        }
    }
}
