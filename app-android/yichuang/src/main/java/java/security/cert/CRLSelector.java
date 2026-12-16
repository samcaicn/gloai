package java.security.cert;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface CRLSelector extends Cloneable {
    Object clone();

    boolean match(CRL crl);
}
