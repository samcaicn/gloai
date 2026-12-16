package com.bytedance.android.livesdkapi.room.controller;

import com.bytedance.android.livesdkapi.message.IExternalMessageInject;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ILiveRoomControllerProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomControllerProvider;", "", "getController", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomController;", "roomTag", "", "getInjectionLicense", "getStartLivePreviewController", "Lcom/bytedance/android/livesdkapi/room/controller/IStartLivePreviewController;", "onInjectFinished", "", "success", "", "errMsg", "onMessageInjectionAllow", "injectionStub", "Lcom/bytedance/android/livesdkapi/message/IExternalMessageInject;", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveRoomControllerProvider {
    ILiveRoomController getController(String roomTag);

    String getInjectionLicense();

    IStartLivePreviewController getStartLivePreviewController();

    void onInjectFinished(boolean success, String errMsg);

    void onMessageInjectionAllow(IExternalMessageInject injectionStub);

    /* compiled from: ILiveRoomControllerProvider.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static String getInjectionLicense(ILiveRoomControllerProvider iLiveRoomControllerProvider) {
            return null;
        }

        public static void onInjectFinished(ILiveRoomControllerProvider iLiveRoomControllerProvider, boolean z, String str) {
        }

        public static void onMessageInjectionAllow(ILiveRoomControllerProvider iLiveRoomControllerProvider, IExternalMessageInject iExternalMessageInject) {
            l.d((IExternalMessageInject) ZeusTransformUtils.wrapperContextForParams(iExternalMessageInject, IExternalMessageInject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "injectionStub");
        }

        public static IStartLivePreviewController getStartLivePreviewController(ILiveRoomControllerProvider iLiveRoomControllerProvider) {
            return (IStartLivePreviewController) ZeusTransformUtils.preCheckCast(new DefaultStartLiveController(), IStartLivePreviewController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
