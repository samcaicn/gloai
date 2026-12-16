package com.bytedance.android.livesdk.room.service;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdkapi.room.IExternalFunctionInjector;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ExternalFunctionInjectorService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/room/service/ExternalFunctionInjectorService;", "Lcom/bytedance/android/livesdkapi/room/IExternalFunctionInjector;", "()V", "realService", "Lcom/bytedance/android/livesdk/room/service/ExternalFunctionInjectorRealService;", "getLiveRoomController", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomController;", "roomTag", "", "getStartLivePreviewController", "Lcom/bytedance/android/livesdkapi/room/controller/IStartLivePreviewController;", "injectRoomControllerProvider", "", "provider", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomControllerProvider;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ExternalFunctionInjectorService implements IExternalFunctionInjector {
    private final ExternalFunctionInjectorRealService realService;

    public ExternalFunctionInjectorService() {
        e.a(IExternalFunctionInjector.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.realService = new ExternalFunctionInjectorRealService();
    }

    @Override // com.bytedance.android.livesdkapi.room.IExternalFunctionInjector
    public void injectRoomControllerProvider(ILiveRoomControllerProvider provider) {
        ILiveRoomControllerProvider iLiveRoomControllerProvider = (ILiveRoomControllerProvider) ZeusTransformUtils.wrapperContextForParams(provider, ILiveRoomControllerProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveRoomControllerProvider, "provider");
        this.realService.injectRoomControllerProvider(iLiveRoomControllerProvider);
    }

    @Override // com.bytedance.android.livesdkapi.room.IExternalFunctionInjector
    public ILiveRoomController getLiveRoomController(String roomTag) {
        l.d(roomTag, "roomTag");
        return this.realService.getLiveRoomController(roomTag);
    }

    @Override // com.bytedance.android.livesdkapi.room.IExternalFunctionInjector
    public IStartLivePreviewController getStartLivePreviewController() {
        return this.realService.getStartLivePreviewController();
    }
}
