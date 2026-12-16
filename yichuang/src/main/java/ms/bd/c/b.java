package ms.bd.c;

import android.util.SparseArray;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b {
    public static final /* synthetic */ int a = 0;
    private static final SparseArray<a> b = new SparseArray<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static abstract class a {
        public Object a(int i, int i2, long j, String str, Object obj) throws Throwable {
            return a(i2, j, str, obj);
        }

        public Object a(int i, long j, String str, Object obj) throws Throwable {
            return null;
        }
    }

    public static Object a(int i) {
        return l.a(i, 0, 0L, null, null);
    }

    public static Object a(int i, int i2, long j, String str, Object obj) {
        return l.a(i, i2, j, null, null);
    }

    public static void a(int i, a aVar) {
        SparseArray<a> sparseArray = b;
        a aVar2 = (a) ZeusTransformUtils.preCheckCast(sparseArray.get(i), a.class, "com.byted.broadcast.lite");
        if (aVar2 != null) {
            throw new RuntimeException(String.format((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "781645", new byte[]{99, 41, 2, 74, 10, 38, 116, 27, 101, 99, 40, 122, 80, 71, 12, 43, 39, 13, 101, 116, 104}), String.class, "com.byted.broadcast.lite"), aVar2.toString()));
        }
        sparseArray.put(i, aVar);
    }

    public static Object b(int i, int i2, long j, String str, Object obj) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(b.get(i), a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            throw new RuntimeException(String.format((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "d33086", new byte[]{122, 33, 0, 71, 8, 37, 98, 82, 39, 100, 53, 56, 83, 4, 14, 47, 113, 19, 110, 105, 113}), String.class, "com.byted.broadcast.lite"), Integer.valueOf(i)));
        }
        try {
            return aVar.a(i, i2, j, str, obj);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    public static Object a(int i, String str) {
        return l.a(i, 0, 0L, str, null);
    }
}
