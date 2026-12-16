package sun.security.util;

import java.util.Comparator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ByteArrayLexOrder implements Comparator<byte[]> {
    @Override // java.util.Comparator
    public final int compare(byte[] bytes1, byte[] bytes2) {
        for (int i = 0; i < bytes1.length && i < bytes2.length; i++) {
            int diff = (bytes1[i] & Character.DIRECTIONALITY_UNDEFINED) - (bytes2[i] & Character.DIRECTIONALITY_UNDEFINED);
            if (diff != 0) {
                return diff;
            }
        }
        int i2 = bytes1.length;
        return i2 - bytes2.length;
    }
}
