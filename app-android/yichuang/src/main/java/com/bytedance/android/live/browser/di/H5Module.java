package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.H5Service;
import com.bytedance.android.live.browser.IH5Service;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.browser.webview.fragment.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: H5Module.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010\u0007\u001a\u00020\u0006H\u0007J\b\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/browser/di/H5Module;", "", "()V", "provideH5Service", "Lcom/bytedance/android/live/browser/IH5Service;", "h5Service", "Lcom/bytedance/android/live/browser/H5Service;", "provideInternalService", "provideWebDialogFragment", "Lcom/bytedance/android/live/browser/webview/fragment/BaseWebDialogFragment;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
@Module
/* renamed from: com.bytedance.android.live.browser.di.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class H5Module {
    @Provides
    @Singleton
    public final IH5Service a(H5Service h5Service) {
        l.d(h5Service, "h5Service");
        return (IH5Service) ZeusTransformUtils.preCheckCast(h5Service, IH5Service.class, "com.byted.broadcast.lite");
    }

    @Provides
    @Singleton
    public final H5Service a() {
        return new H5Service();
    }

    @Provides
    public final BaseWebDialogFragment b() {
        return (BaseWebDialogFragment) ZeusTransformUtils.preCheckCast(new r(), BaseWebDialogFragment.class, "com.byted.broadcast.lite");
    }
}
