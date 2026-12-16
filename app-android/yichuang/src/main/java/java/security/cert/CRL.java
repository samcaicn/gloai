package java.security.cert;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class CRL {
    private String type;

    public abstract boolean isRevoked(Certificate certificate);

    public abstract String toString();

    /* JADX INFO: Access modifiers changed from: protected */
    public CRL(String type) {
        this.type = type;
    }

    public final String getType() {
        return this.type;
    }
}
