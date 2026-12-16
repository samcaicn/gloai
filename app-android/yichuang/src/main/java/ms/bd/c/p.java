package ms.bd.c;

import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import ms.bd.c.b;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class p extends b.a {
    private static p a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private long a;
        private long b;
        private String c;

        public void a(String str) {
            this.c = str;
            this.a = System.currentTimeMillis();
        }

        public void a(String str, int i) {
            p a = p.a();
            if (a == null) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.a;
            long j2 = currentTimeMillis - j;
            this.b = j2;
            a.a(j2, j, this.c, null, str, i, null);
        }

        public void b(String str, int i) {
            p a = p.a();
            if (a == null) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.a;
            long j2 = currentTimeMillis - j;
            this.b = j2;
            a.b(j2, j, this.c, null, str, i, null);
        }
    }

    public static synchronized p a() {
        p pVar;
        synchronized (p.class) {
            pVar = a;
        }
        return pVar;
    }

    public static synchronized void a(p pVar) {
        synchronized (p.class) {
            a = pVar;
        }
    }

    @Override // ms.bd.c.b.a
    public Object a(int i, int i2, long j, String str, Object obj) throws Throwable {
        if (i == 131073) {
            if (str == null || !a(str)) {
                return null;
            }
            return (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "8c1f67", new byte[]{6, 74}), String.class, "com.byted.broadcast.lite");
        }
        if (i == 131074) {
            String[] strArr = (String[]) obj;
            if (str != null && strArr != null && strArr.length != 0) {
                a(str, new JSONObject(strArr[0]), new JSONObject(strArr[1]), new JSONObject(strArr[2]));
            }
        }
        return null;
    }

    public abstract void a(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject);

    public abstract void a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    public abstract boolean a(String str);

    public abstract void b(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject);
}
