package com.bytedance.android.livesdk.provideservices;

import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdkapi.sti.ISTIService;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.android.livesdkapi.sti.framework.IShortTermIconFramework;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: STIServiceImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/provideservices/STIServiceImpl;", "Lcom/bytedance/android/livesdkapi/sti/ISTIService;", "()V", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "getRoomContext", "()Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "getSTIFramework", "Lcom/bytedance/android/livesdkapi/sti/framework/IShortTermIconFramework;", "getSTIManager", "Lcom/bytedance/android/livesdkapi/sti/IShortTermIndicatorManager;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.provideservices.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class STIServiceImpl implements ISTIService {
    public static final STIServiceImpl a = new STIServiceImpl();

    private STIServiceImpl() {
    }

    private final i a() {
        return i.a.a(i.b, (com.bytedance.ies.sdk.widgets.a) null, 0L, 3, (Object) null);
    }

    @Override // com.bytedance.android.livesdkapi.sti.ISTIService
    public IShortTermIndicatorManager getSTIManager() {
        IConstantNullable k;
        i a2 = a();
        if (a2 == null || (k = a2.k()) == null) {
            return null;
        }
        return (IShortTermIndicatorManager) ZeusTransformUtils.preCheckCast(k.c(), IShortTermIndicatorManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.sti.ISTIService
    public IShortTermIconFramework getSTIFramework() {
        IConstantNullable l;
        i a2 = a();
        if (a2 == null || (l = a2.l()) == null) {
            return null;
        }
        return (IShortTermIconFramework) ZeusTransformUtils.preCheckCast(l.c(), IShortTermIconFramework.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
