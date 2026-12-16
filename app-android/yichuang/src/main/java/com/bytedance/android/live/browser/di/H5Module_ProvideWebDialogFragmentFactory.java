package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class H5Module_ProvideWebDialogFragmentFactory implements Factory<BaseWebDialogFragment> {
    private final H5Module module;

    public H5Module_ProvideWebDialogFragmentFactory(H5Module h5Module) {
        this.module = h5Module;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public BaseWebDialogFragment m53get() {
        return provideInstance(this.module);
    }

    public static BaseWebDialogFragment provideInstance(H5Module h5Module) {
        return proxyProvideWebDialogFragment(h5Module);
    }

    public static H5Module_ProvideWebDialogFragmentFactory create(H5Module h5Module) {
        return new H5Module_ProvideWebDialogFragmentFactory(h5Module);
    }

    public static BaseWebDialogFragment proxyProvideWebDialogFragment(H5Module h5Module) {
        return (BaseWebDialogFragment) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(h5Module.b(), "Cannot return null from a non-@Nullable @Provides method"), BaseWebDialogFragment.class, "com.byted.broadcast.lite");
    }
}
