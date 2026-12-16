package sun.security.x509;

import java.util.Comparator;

/* compiled from: RDN.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class AVAComparator implements Comparator<AVA> {
    private static final Comparator<AVA> INSTANCE = new AVAComparator();

    private AVAComparator() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Comparator<AVA> getInstance() {
        return INSTANCE;
    }

    @Override // java.util.Comparator
    public int compare(AVA a1, AVA a2) {
        boolean a1Has2253 = a1.hasRFC2253Keyword();
        boolean a2Has2253 = a2.hasRFC2253Keyword();
        if (a1Has2253) {
            if (a2Has2253) {
                return a1.toRFC2253CanonicalString().compareTo(a2.toRFC2253CanonicalString());
            }
            return -1;
        }
        if (a2Has2253) {
            return 1;
        }
        int[] a1Oid = a1.getObjectIdentifier().toIntArray();
        int[] a2Oid = a2.getObjectIdentifier().toIntArray();
        int pos = 0;
        int len = a1Oid.length > a2Oid.length ? a2Oid.length : a1Oid.length;
        while (pos < len && a1Oid[pos] == a2Oid[pos]) {
            pos++;
        }
        return pos == len ? a1Oid.length - a2Oid.length : a1Oid[pos] - a2Oid[pos];
    }
}
