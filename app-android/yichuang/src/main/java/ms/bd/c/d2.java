package ms.bd.c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d2 {
    public static final /* synthetic */ int a = 0;
    private static volatile boolean b;
    private static final Map<String, g0> c = new ConcurrentHashMap();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        Map<String, String> frameSign(String str, int i);

        Map<String, String> getFeatureHash(String str, byte[] bArr);

        Map<String, String> getReportRaw(String str, int i, Map<String, String> map);

        String getToken();

        void postEventMessage(MSManagerUtils.MSBusinessHelper mSBusinessHelper);

        void report(String str);

        void setBDDeviceID(String str);

        void setCollectMode(int i);

        void setDeviceID(String str);

        void setInstallID(String str);

        void setMsSettingConfig(String str);

        void setSessionID(String str);
    }

    public static synchronized a a(String str) {
        synchronized (d2.class) {
            if (str == null) {
                throw new NullPointerException("appID must be set");
            }
            if (!b) {
                return null;
            }
            Object a2 = b.a(67108866, str);
            if (a2 == null) {
                return null;
            }
            g0 g0Var = (g0) ZeusTransformUtils.preCheckCast(c.get(str), g0.class, "com.byted.broadcast.lite");
            if (g0Var == null) {
                return null;
            }
            return new c2(g0Var, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ms.bd.c.a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ((Long) ZeusTransformUtils.preCheckCast(a2, Long.class, "com.byted.broadcast.lite")).longValue());
        }
    }

    public static synchronized boolean a(Context context, final g0 g0Var, String str, String str2) {
        String jSONArray;
        synchronized (d2.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (context2 == null) {
                throw new NullPointerException("context could not be null");
            }
            if (g0Var == null) {
                throw new NullPointerException("config could not be null");
            }
            String str3 = g0Var.a;
            final String str4 = (str3 == null || str3.length() <= 0) ? g0Var.f1775g : g0Var.a;
            if (str4 == null || str4.length() <= 0) {
                throw new NullPointerException("appID must be set");
            }
            String str5 = (String) ZeusTransformUtils.preCheckCast(g0Var.n.get("kSt"), String.class, "com.byted.broadcast.lite");
            a(context2, str, (String) null, str5 != null && str5.equals("1"));
            if (c.containsKey(str4)) {
                return false;
            }
            synchronized (g0Var) {
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put(g0Var.a(g0Var.a));
                jSONArray2.put(g0Var.a(g0Var.h));
                jSONArray2.put(g0Var.a(g0Var.f1775g));
                jSONArray2.put(g0Var.a(g0Var.i));
                jSONArray2.put(g0Var.a(l3.a()));
                jSONArray2.put(g0Var.a(g0Var.b));
                jSONArray2.put(g0Var.a(g0Var.c));
                jSONArray2.put(g0Var.a(g0Var.f1772d));
                jSONArray2.put(g0Var.a(g0Var.f1773e));
                jSONArray2.put(g0Var.a(g0Var.f1774f));
                jSONArray2.put(String.valueOf(g0Var.j));
                jSONArray2.put(String.valueOf(g0Var.k));
                jSONArray2.put(String.valueOf(g0Var.l));
                jSONArray2.put(g0Var.a(g0Var.p));
                jSONArray2.put(String.valueOf(g0Var.q));
                JSONArray jSONArray3 = new JSONArray();
                Iterator<Map.Entry<String, String>> it = g0Var.m.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entry.getKey(), CharSequence.class, "com.byted.broadcast.lite"))) {
                        jSONArray3.put(g0Var.a(entry.getKey()));
                        jSONArray3.put(g0Var.a(entry.getValue()));
                    }
                }
                jSONArray2.put(jSONArray3);
                JSONArray jSONArray4 = new JSONArray();
                Iterator<Map.Entry<String, String>> it2 = g0Var.n.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entry2.getKey(), CharSequence.class, "com.byted.broadcast.lite"))) {
                        jSONArray4.put(g0Var.a(entry2.getKey()));
                        jSONArray4.put(g0Var.a(entry2.getValue()));
                    }
                }
                jSONArray2.put(jSONArray4);
                jSONArray = jSONArray2.toString();
            }
            if (!((Boolean) ZeusTransformUtils.preCheckCast(b.a(67108865, jSONArray), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return false;
            }
            c.put(str4, g0Var);
            new Thread(new Runnable() { // from class: ms.bd.c.-$$Lambda$d2$qNs6NLCuWVJ9iVFHwPzfMdAMwOo
                @Override // java.lang.Runnable
                public final void run() {
                    d2.a(g0.this, str4);
                }
            }).start();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(g0 g0Var, String str) {
        while (g0Var.o != null) {
            String str2 = g0Var.c;
            if (str2 != null && !str2.isEmpty()) {
                return;
            }
            String a2 = g0Var.o.a();
            if (a2 == null || a2.isEmpty()) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused) {
                }
            } else {
                Object a3 = b.a(67108866, str);
                if (a3 != null) {
                    String str3 = g0Var.c;
                    if (str3 == null || str3.isEmpty()) {
                        g0Var.setFetchedDid(a2);
                        l.a(33554446, 0, ((Long) ZeusTransformUtils.preCheckCast(a3, Long.class, "com.byted.broadcast.lite")).longValue(), a2, 0);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void a(Context context, String str, String str2, boolean z) {
        synchronized (d2.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (!b) {
                Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                ms.bd.c.a.a().a(context3);
                try {
                    ZeusTransformUtils.forName("com.bytedance.mobsec.sensor.ml.MSB", "com.byted.broadcast.lite");
                    x.a(context3, str2);
                } catch (Throwable unused) {
                }
                x.a(context3, str);
                b.a(16777218, new r0());
                b.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, new c1());
                b.a(16777219, new n1());
                b.a(16777221, new w1());
                b.a(16777222, new x1());
                b.a(16777262, new y1());
                b.a(16777223, new z1());
                b.a(16777224, new a2());
                b.a(16777225, new b2());
                b.a(16777226, new h0());
                b.a(16777228, new i0());
                b.a(16777232, new j0());
                b.a(16777233, new k0());
                b.a(16777234, new l0());
                b.a(16777235, new m0());
                b.a(16777238, new n0());
                b.a(16777239, new o0());
                b.a(16777241, new p0());
                b.a(16777242, new q0());
                b.a(16777243, new s0());
                b.a(16777244, new t0());
                b.a(16777245, new u0());
                b.a(16777246, new v0());
                b.a(16777247, new w0());
                b.a(16777248, new x0());
                b.a(16777249, new y0());
                b.a(16777260, new z0());
                b.a(16777250, new a1());
                b.a(16777251, new b1());
                b.a(16777240, new d1());
                b.a(16777252, new e1());
                b.a(16777253, new f1());
                b.a(16777254, new g1());
                b.a(16777255, new h1());
                b.a(16777256, new i1());
                b.a(16777257, new j1());
                b.a(16777258, new k1());
                b.a(16777259, new l1());
                b.a(16777261, new m1());
                b.a(16777263, new o1());
                b.a(16777264, new p1());
                b.a(16777265, new q1());
                b.a(16777266, new r1());
                b.a(16777268, new s1());
                b.a(16777270, new t1());
                b.a(16777269, new u1());
                b.a(16777267, new v1());
                b.a(33554433, b0.a() ? new b3() : new y2());
                b.a(33554434, (z || !b0.a()) ? new y2() : new l2());
                k.a();
                com.bytedance.mobsec.metasec.ml.a.a();
                l.a(16777219, 0, 0L, null, context3);
                b.a(16777220);
                s3.a(context3).a();
                c3.d();
                b = true;
            }
        }
    }
}
