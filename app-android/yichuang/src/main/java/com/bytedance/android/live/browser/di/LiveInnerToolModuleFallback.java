package com.bytedance.android.live.browser.di;

import com.bytedance.android.brick.runtime.FallbackModuleBase;
import com.bytedance.android.live.browser.IInnerToolService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;

/* compiled from: ModuleFallbacks.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/browser/di/LiveInnerToolModuleFallback;", "Lcom/bytedance/android/brick/runtime/FallbackModuleBase;", "()V", "provideLynxService", "Lcom/bytedance/android/live/browser/IInnerToolService;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
@Module
/* renamed from: com.bytedance.android.live.browser.di.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveInnerToolModuleFallback extends FallbackModuleBase {
    @Provides
    @Singleton
    public final IInnerToolService a() {
        return (IInnerToolService) ZeusTransformUtils.preCheckCast(((FallbackModuleBase) ZeusTransformUtils.preCheckCast(this, FallbackModuleBase.class, "com.byted.broadcast.lite")).a(IInnerToolService.class), IInnerToolService.class, "com.byted.broadcast.lite");
    }
}
