package libcore.internal;

import org.w3c.dom.traversal.NodeFilter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class StringPool {
    private final String[] pool = new String[NodeFilter.SHOW_DOCUMENT_TYPE];

    private static boolean contentEquals(String s, char[] chars, int start, int length) {
        if (s.length() != length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (chars[start + i] != s.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public String get(char[] array, int start, int length) {
        int hashCode = 0;
        for (int i = start; i < start + length; i++) {
            hashCode = (hashCode * 31) + array[i];
        }
        int i2 = hashCode >>> 20;
        int hashCode2 = hashCode ^ (i2 ^ (hashCode >>> 12));
        int index = (this.pool.length - 1) & (hashCode2 ^ ((hashCode2 >>> 7) ^ (hashCode2 >>> 4)));
        String pooled = this.pool[index];
        if (pooled != null && contentEquals(pooled, array, start, length)) {
            return pooled;
        }
        String result = new String(array, start, length);
        this.pool[index] = result;
        return result;
    }
}
