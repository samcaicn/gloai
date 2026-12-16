package android.security.identity;

import java.security.cert.X509Certificate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class AccessControlProfile {
    private AccessControlProfileId mAccessControlProfileId;
    private X509Certificate mReaderCertificate;
    private boolean mUserAuthenticationRequired;
    private long mUserAuthenticationTimeout;

    private AccessControlProfile() {
        this.mAccessControlProfileId = new AccessControlProfileId(0);
        this.mReaderCertificate = null;
        this.mUserAuthenticationRequired = true;
        this.mUserAuthenticationTimeout = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AccessControlProfileId getAccessControlProfileId() {
        return this.mAccessControlProfileId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getUserAuthenticationTimeout() {
        return this.mUserAuthenticationTimeout;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isUserAuthenticationRequired() {
        return this.mUserAuthenticationRequired;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public X509Certificate getReaderCertificate() {
        return this.mReaderCertificate;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public static final class Builder {
        private AccessControlProfile mProfile = new AccessControlProfile();

        public Builder(AccessControlProfileId accessControlProfileId) {
            this.mProfile.mAccessControlProfileId = accessControlProfileId;
        }

        public Builder setUserAuthenticationRequired(boolean userAuthenticationRequired) {
            this.mProfile.mUserAuthenticationRequired = userAuthenticationRequired;
            return this;
        }

        public Builder setUserAuthenticationTimeout(long userAuthenticationTimeoutMillis) {
            this.mProfile.mUserAuthenticationTimeout = userAuthenticationTimeoutMillis;
            return this;
        }

        public Builder setReaderCertificate(X509Certificate readerCertificate) {
            this.mProfile.mReaderCertificate = readerCertificate;
            return this;
        }

        public AccessControlProfile build() {
            return this.mProfile;
        }
    }
}
