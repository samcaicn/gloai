package android.net.connectivity.org.chromium.net.impl;

import android.content.Context;
import android.net.connectivity.org.chromium.net.CronetEngine;
import android.net.connectivity.org.chromium.net.CronetProvider;
import android.net.connectivity.org.chromium.net.ExperimentalCronetEngine;
import android.net.connectivity.org.chromium.net.ICronetEngineBuilder;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class NativeCronetProvider extends CronetProvider {
    public NativeCronetProvider(Context context) {
        super(context);
    }

    @Override // android.net.connectivity.org.chromium.net.CronetProvider
    public CronetEngine.Builder createBuilder() {
        ICronetEngineBuilder impl = new NativeCronetEngineBuilderWithLibraryLoaderImpl(this.mContext);
        return new ExperimentalCronetEngine.Builder(impl);
    }

    @Override // android.net.connectivity.org.chromium.net.CronetProvider
    public String getName() {
        return CronetProvider.PROVIDER_NAME_APP_PACKAGED;
    }

    @Override // android.net.connectivity.org.chromium.net.CronetProvider
    public String getVersion() {
        return ImplVersion.getCronetVersion();
    }

    @Override // android.net.connectivity.org.chromium.net.CronetProvider
    public boolean isEnabled() {
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{NativeCronetProvider.class, this.mContext});
    }

    public boolean equals(Object other) {
        return other == this || ((other instanceof NativeCronetProvider) && this.mContext.equals(((NativeCronetProvider) other).mContext));
    }
}
