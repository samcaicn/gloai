package libcore.net;

import android.annotation.SystemApi;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public abstract class NetworkSecurityPolicy {
    private static volatile NetworkSecurityPolicy instance = new DefaultNetworkSecurityPolicy();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public abstract boolean isCertificateTransparencyVerificationRequired(String str);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public abstract boolean isCleartextTrafficPermitted();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public abstract boolean isCleartextTrafficPermitted(String str);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public NetworkSecurityPolicy() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static NetworkSecurityPolicy getInstance() {
        return instance;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setInstance(NetworkSecurityPolicy policy) {
        if (policy == null) {
            throw new NullPointerException("policy == null");
        }
        instance = policy;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static final class DefaultNetworkSecurityPolicy extends NetworkSecurityPolicy {
        @Override // libcore.net.NetworkSecurityPolicy
        public boolean isCleartextTrafficPermitted() {
            return true;
        }

        @Override // libcore.net.NetworkSecurityPolicy
        public boolean isCleartextTrafficPermitted(String hostname) {
            return isCleartextTrafficPermitted();
        }

        @Override // libcore.net.NetworkSecurityPolicy
        public boolean isCertificateTransparencyVerificationRequired(String hostname) {
            return false;
        }
    }
}
