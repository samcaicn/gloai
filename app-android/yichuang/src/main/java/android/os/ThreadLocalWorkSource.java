package android.os;

import java.util.function.Supplier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class ThreadLocalWorkSource {
    public static final int UID_NONE = -1;
    private static final ThreadLocal<int[]> sWorkSourceUid = ThreadLocal.withInitial(new Supplier() { // from class: android.os.ThreadLocalWorkSource$$ExternalSyntheticLambda0
        @Override // java.util.function.Supplier
        public final Object get() {
            return ThreadLocalWorkSource.lambda$static$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int[] lambda$static$0() {
        return new int[]{-1};
    }

    public static int getUid() {
        return sWorkSourceUid.get()[0];
    }

    public static long setUid(int uid) {
        long token = getToken();
        sWorkSourceUid.get()[0] = uid;
        return token;
    }

    public static void restore(long token) {
        sWorkSourceUid.get()[0] = parseUidFromToken(token);
    }

    public static long clear() {
        return setUid(-1);
    }

    private static int parseUidFromToken(long token) {
        return (int) token;
    }

    private static long getToken() {
        return sWorkSourceUid.get()[0];
    }

    private ThreadLocalWorkSource() {
    }
}
