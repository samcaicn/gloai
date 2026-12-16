package android.security.identity;

import java.time.Instant;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class AuthenticationKeyMetadata {
    private Instant mExpirationDate;
    private int mUsageCount;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AuthenticationKeyMetadata(int usageCount, Instant expirationDate) {
        this.mUsageCount = usageCount;
        this.mExpirationDate = expirationDate;
    }

    public int getUsageCount() {
        return this.mUsageCount;
    }

    public Instant getExpirationDate() {
        return this.mExpirationDate;
    }
}
