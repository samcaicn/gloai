package android.drm;

import android.content.integrity.InstallerAllowedByManifestFormula;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class ProcessedData {
    private String mAccountId;
    private final byte[] mData;
    private String mSubscriptionId;

    ProcessedData(byte[] data, String accountId) {
        this.mAccountId = "_NO_USER";
        this.mSubscriptionId = InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED;
        this.mData = data;
        this.mAccountId = accountId;
    }

    ProcessedData(byte[] data, String accountId, String subscriptionId) {
        this.mAccountId = "_NO_USER";
        this.mSubscriptionId = InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED;
        this.mData = data;
        this.mAccountId = accountId;
        this.mSubscriptionId = subscriptionId;
    }

    public byte[] getData() {
        return this.mData;
    }

    public String getAccountId() {
        return this.mAccountId;
    }

    public String getSubscriptionId() {
        return this.mSubscriptionId;
    }
}
