package com.bytedance.android.livesdk.room.service;

import android.util.Base64;
import com.bytedance.android.livesdk.chatroom.utils.SynthesizeStartLivePreviewController;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.room.util.DebugRoomControllerProvider;
import com.bytedance.android.livesdk.room.util.LogRoomControllerProvider;
import com.bytedance.android.livesdk.room.util.SynthesizeLiveRoomController;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.message.ExternalMessageInject;
import com.bytedance.android.livesdkapi.message.IExternalMessageInject;
import com.bytedance.android.livesdkapi.room.IExternalFunctionInjectCallback;
import com.bytedance.android.livesdkapi.room.IExternalFunctionInjector;
import com.bytedance.android.livesdkapi.room.controller.DefaultStartLiveController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewController;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringEncryptUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.collections.s;
import kotlin.e.d;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: ExternalFunctionInjectorRealService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\bH\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/room/service/ExternalFunctionInjectorRealService;", "Lcom/bytedance/android/livesdkapi/room/IExternalFunctionInjector;", "()V", "normalProvider", "", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomControllerProvider;", "superProvider", "usedRandom", "", "checkLicense", "license", "getLiveRoomController", "Lcom/bytedance/android/livesdkapi/room/controller/ILiveRoomController;", "roomTag", "getStartLivePreviewController", "Lcom/bytedance/android/livesdkapi/room/controller/IStartLivePreviewController;", "injectRoomControllerProvider", "", "provider", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.room.service.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ExternalFunctionInjectorRealService implements IExternalFunctionInjector {
    private Set<? extends ILiveRoomControllerProvider> b;
    private Set<? extends ILiveRoomControllerProvider> a = SetsKt.emptySet();
    private Set<String> c = SetsKt.emptySet();

    public ExternalFunctionInjectorRealService() {
        this.b = SetsKt.emptySet();
        if (k.a()) {
            this.b = SetsKt.plus(this.b, LogRoomControllerProvider.a);
            if (LiveInitSettingKeys.get_ROOM_INJECT_FRAMEWORK_DEBUG()) {
                this.b = SetsKt.plus(this.b, DebugRoomControllerProvider.a);
            }
        }
    }

    /* compiled from: ExternalFunctionInjectorRealService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/room/service/ExternalFunctionInjectorRealService$injectRoomControllerProvider$callback$1", "Lcom/bytedance/android/livesdkapi/room/IExternalFunctionInjectCallback;", "onFailed", "", "err", "", "onSuccess", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.service.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements IExternalFunctionInjectCallback {
        final /* synthetic */ ILiveRoomControllerProvider a;

        a(ILiveRoomControllerProvider iLiveRoomControllerProvider) {
            this.a = (ILiveRoomControllerProvider) ZeusTransformUtils.wrapperContextForParams(iLiveRoomControllerProvider, ILiveRoomControllerProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.android.livesdkapi.room.IExternalFunctionInjectCallback
        public void onSuccess() {
            this.a.onInjectFinished(true, null);
        }

        @Override // com.bytedance.android.livesdkapi.room.IExternalFunctionInjectCallback
        public void onFailed(String err) {
            this.a.onInjectFinished(false, err);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.IExternalFunctionInjector
    public void injectRoomControllerProvider(ILiveRoomControllerProvider provider) {
        ILiveRoomControllerProvider iLiveRoomControllerProvider = (ILiveRoomControllerProvider) ZeusTransformUtils.wrapperContextForParams(provider, ILiveRoomControllerProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveRoomControllerProvider, "provider");
        String injectionLicense = iLiveRoomControllerProvider.getInjectionLicense();
        a aVar = new a(iLiveRoomControllerProvider);
        if (injectionLicense != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(injectionLicense, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                String a2 = a(injectionLicense);
                if (a2 != null) {
                    aVar.onFailed(a2);
                    return;
                }
                this.b = SetsKt.plus(this.b, iLiveRoomControllerProvider);
                aVar.onSuccess();
                ExternalMessageInject externalMessageInject = ExternalMessageInject.getInstance();
                l.b(externalMessageInject, "ExternalMessageInject.getInstance()");
                iLiveRoomControllerProvider.onMessageInjectionAllow((IExternalMessageInject) ZeusTransformUtils.preCheckCast(externalMessageInject, IExternalMessageInject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
        }
        this.a = SetsKt.plus(this.a, iLiveRoomControllerProvider);
        aVar.onSuccess();
    }

    private final String a(String str) {
        List b = n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{"::"}, false, 0, 6, (Object) null);
        String str2 = (String) ZeusTransformUtils.preCheckCast(b.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str3 = (String) ZeusTransformUtils.preCheckCast(b.get(1), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str4 = (String) ZeusTransformUtils.preCheckCast(b.get(2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Math.abs(System.currentTimeMillis() - Long.parseLong(str2)) > 5000) {
            return "time expire";
        }
        if (this.c.contains(str3)) {
            return "random used";
        }
        String str5 = str2 + "::" + str3 + "::" + (Long.parseLong(str2) % 256);
        MessageDigest messageDigest = MessageDigest.getInstance(StringEncryptUtils.MD5);
        l.b(messageDigest, "MessageDigest.getInstance(\"MD5\")");
        Charset charset = d.b;
        Objects.requireNonNull(str5, "null cannot be cast to non-null type java.lang.String");
        byte[] bytes = str5.getBytes(charset);
        l.c(bytes, "(this as java.lang.String).getBytes(charset)");
        l.b(messageDigest.digest(bytes), "instance.digest(content.toByteArray())");
        if (!l.a(Base64.encodeToString(r11, 0), str4)) {
            return "error digest";
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.room.IExternalFunctionInjector
    public ILiveRoomController getLiveRoomController(String roomTag) {
        l.d(roomTag, "roomTag");
        return (ILiveRoomController) ZeusTransformUtils.preCheckCast(new SynthesizeLiveRoomController(roomTag, this.a, this.b), ILiveRoomController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.room.IExternalFunctionInjector
    public IStartLivePreviewController getStartLivePreviewController() {
        IStartLivePreviewController iStartLivePreviewController;
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.b, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            try {
                iStartLivePreviewController = ((ILiveRoomControllerProvider) ZeusTransformUtils.preCheckCast(it.next(), ILiveRoomControllerProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getStartLivePreviewController();
            } catch (Error unused) {
                iStartLivePreviewController = (IStartLivePreviewController) ZeusTransformUtils.preCheckCast(new DefaultStartLiveController(), IStartLivePreviewController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            collection.add(iStartLivePreviewController);
        }
        return (IStartLivePreviewController) ZeusTransformUtils.preCheckCast(new y((List) ZeusTransformUtils.preCheckCast(collection, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), IStartLivePreviewController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
