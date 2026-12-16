package com.bytedance.android.annie.service.xbridge;

import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: XBridgeService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/annie/service/xbridge/XBridgeService;", "Lcom/bytedance/android/annie/service/xbridge/IXBridgeService;", "()V", "registerXBridgeMethods", "", "jsBridgeManager", "Lcom/bytedance/android/annie/bridge/JSBridgeManager;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.t.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class XBridgeService implements IXBridgeService {

    /* renamed from: a, reason: collision with root package name */
    public static final XBridgeService f1899a = new XBridgeService();

    private XBridgeService() {
    }

    @Override // com.bytedance.android.annie.service.xbridge.IXBridgeService
    public void a(JSBridgeManager jSBridgeManager) {
        l.d(jSBridgeManager, "jsBridgeManager");
        ((IXBridgeService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IXBridgeService.class), IXBridgeService.class, "com.byted.broadcast.lite")).a(jSBridgeManager);
    }
}
