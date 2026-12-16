package sun.security.util;

import java.util.Comparator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ByteArrayTagOrder implements Comparator<byte[]> {
    @Override // java.util.Comparator
    public final int compare(byte[] bytes1, byte[] bytes2) {
        return (bytes1[0] | 32) - (bytes2[0] | 32);
    }
}
