package com.bytedance.android.livesdk.room.util;

import com.bytedance.android.livesdkapi.message.IExternalMessageInject;
import com.bytedance.android.livesdkapi.room.controller.DefaultStartLiveController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.m;

/* compiled from: LogRoomController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/room/util/LogRoomControllerProvider;", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomControllerProvider;", "()V", "currentRoomController", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomController;", "currentRoomId", "", "getController", "roomTag", "getInjectionLicense", "getStartLivePreviewController", "Lcom/bytedance/android/livesdkapi/room/controller/IStartLivePreviewController;", "onInjectFinished", "", "success", "", "errMsg", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.d.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LogRoomControllerProvider implements ILiveRoomControllerProvider {
    public static final LogRoomControllerProvider a = new LogRoomControllerProvider();
    private static String b = "";
    private static ILiveRoomController c = (ILiveRoomController) ZeusTransformUtils.preCheckCast(new LogRoomController(""), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    private LogRoomControllerProvider() {
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public void onMessageInjectionAllow(IExternalMessageInject iExternalMessageInject) {
        IExternalMessageInject iExternalMessageInject2 = (IExternalMessageInject) ZeusTransformUtils.wrapperContextForParams(iExternalMessageInject, IExternalMessageInject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iExternalMessageInject2, "injectionStub");
        ILiveRoomControllerProvider.DefaultImpls.onMessageInjectionAllow(this, iExternalMessageInject2);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public ILiveRoomController getController(String roomTag) {
        l.d(roomTag, "roomTag");
        if (!l.a(b, roomTag)) {
            b = roomTag;
            c = (ILiveRoomController) ZeusTransformUtils.preCheckCast(new LogRoomController(roomTag), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return c;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public String getInjectionLicense() {
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("An operation is not implemented: Not yet implemented"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public void onInjectFinished(boolean success, String errMsg) {
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("An operation is not implemented: Not yet implemented"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public IStartLivePreviewController getStartLivePreviewController() {
        return (IStartLivePreviewController) ZeusTransformUtils.preCheckCast(new DefaultStartLiveController(), IStartLivePreviewController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
