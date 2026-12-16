package sun.nio.fs;

import java.nio.charset.Charset;
import java.nio.file.LinkOption;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class Util {
    private static final Charset jnuEncoding = Charset.forName("UTF-8");

    private Util() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Charset jnuEncoding() {
        return jnuEncoding;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] toBytes(String s) {
        return s.getBytes(jnuEncoding);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String toString(byte[] bytes) {
        return new String(bytes, jnuEncoding);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] split(String s, char c) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) {
                count++;
            }
        }
        int i2 = count + 1;
        String[] result = new String[i2];
        int n = 0;
        int last = 0;
        for (int i3 = 0; i3 < s.length(); i3++) {
            if (s.charAt(i3) == c) {
                result[n] = s.substring(last, i3);
                last = i3 + 1;
                n++;
            }
        }
        int i4 = s.length();
        result[n] = s.substring(last, i4);
        return result;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeVarargs
    public static <E> Set<E> newSet(E... elements) {
        HashSet<E> set = new HashSet<>();
        for (E e : elements) {
            set.add(e);
        }
        return set;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeVarargs
    public static <E> Set<E> newSet(Set<E> other, E... elements) {
        HashSet<E> set = new HashSet<>(other);
        for (E e : elements) {
            set.add(e);
        }
        return set;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean followLinks(LinkOption... options) {
        boolean followLinks = true;
        for (LinkOption option : options) {
            if (option == LinkOption.NOFOLLOW_LINKS) {
                followLinks = false;
            } else {
                if (option == null) {
                    throw new NullPointerException();
                }
                throw new AssertionError((Object) "Should not get here");
            }
        }
        return followLinks;
    }
}
