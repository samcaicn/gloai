package com.bytedance.android.annie.bridge;

import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;

/* compiled from: AsyncRegisterMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0096\u0001¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/bridge/AsyncRegisterMethodService;", "Lcom/bytedance/android/annie/bridge/IAsyncRegisterMethodService;", "()V", "setupEnvironment", "", "env", "Lcom/bytedance/ies/web/jsbridge2/Environment;", "block", "Lkotlin/Function0;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AsyncRegisterMethodService implements IAsyncRegisterMethodService {

    /* renamed from: a, reason: collision with root package name */
    public static final AsyncRegisterMethodService f989a = new AsyncRegisterMethodService();

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ IAsyncRegisterMethodService f990b = (IAsyncRegisterMethodService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAsyncRegisterMethodService.class), IAsyncRegisterMethodService.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.annie.bridge.IAsyncRegisterMethodService
    public void a(com.bytedance.ies.web.jsbridge2.l lVar, Function0<ab> function0) {
        Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(lVar, "env");
        kotlin.jvm.internal.l.d(function02, "block");
        this.f990b.a(lVar, function02);
    }

    private AsyncRegisterMethodService() {
    }
}
