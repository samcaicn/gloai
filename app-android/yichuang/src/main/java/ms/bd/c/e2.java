package ms.bd.c;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class e2 implements SensorEventListener {
    private static volatile e2 a;
    private SensorManager b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private int f1765d;

    /* renamed from: e, reason: collision with root package name */
    private float[] f1766e;

    /* renamed from: f, reason: collision with root package name */
    private List<JSONArray> f1767f;

    static {
        new DecimalFormat((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "4d943b", new byte[]{117, 40, 26}), String.class, "com.byted.broadcast.lite"));
        a = null;
    }

    private e2(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = null;
        this.f1765d = 0;
        this.f1766e = new float[3];
        this.f1767f = new ArrayList();
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context3 != null) {
            this.b = (SensorManager) ZeusTransformUtils.preCheckCast(context3.getSystemService((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "13962e", new byte[]{51, 52, 68, 81, 2, 96}), String.class, "com.byted.broadcast.lite")), SensorManager.class, "com.byted.broadcast.lite");
        }
    }

    public static e2 a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (a == null) {
            synchronized (e2.class) {
                if (a == null) {
                    a = new e2(context2);
                }
            }
        }
        return a;
    }

    private synchronized void c() {
        try {
            SensorManager sensorManager = this.b;
            if (sensorManager != null) {
                int i = this.c - 1;
                this.c = i;
                if (i == 0) {
                    sensorManager.unregisterListener(this);
                }
            }
        } catch (Exception unused) {
        }
    }

    public synchronized void a() {
        JSONArray jSONArray = null;
        if (c3.c() == 1) {
            synchronized (this) {
                try {
                    SensorManager sensorManager = this.b;
                    if (sensorManager != null && (this.c != 0 || this.b.registerListener(this, sensorManager.getDefaultSensor(1), 3))) {
                        this.c++;
                    }
                } catch (Exception unused) {
                }
                try {
                    try {
                        synchronized (this) {
                            int i = 0;
                            while (this.f1765d == 0 && i < 10) {
                                i++;
                                wait(1000L);
                            }
                        }
                    } catch (Throwable th) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(new BigDecimal(this.f1766e[0]).setScale(2, 4));
                        jSONArray2.put(new BigDecimal(this.f1766e[1]).setScale(2, 4));
                        jSONArray2.put(new BigDecimal(this.f1766e[2]).setScale(2, 4));
                        c();
                        this.f1765d = 0;
                        throw th;
                    }
                } catch (Exception unused2) {
                    jSONArray = new JSONArray();
                    jSONArray.put(new BigDecimal(this.f1766e[0]).setScale(2, 4));
                    jSONArray.put(new BigDecimal(this.f1766e[1]).setScale(2, 4));
                    jSONArray.put(new BigDecimal(this.f1766e[2]).setScale(2, 4));
                    c();
                }
            }
            jSONArray = new JSONArray();
            jSONArray.put(new BigDecimal(this.f1766e[0]).setScale(2, 4));
            jSONArray.put(new BigDecimal(this.f1766e[1]).setScale(2, 4));
            jSONArray.put(new BigDecimal(this.f1766e[2]).setScale(2, 4));
            c();
            this.f1765d = 0;
        }
        if (jSONArray == null) {
            return;
        }
        this.f1767f.add(jSONArray);
        try {
            int size = this.f1767f.size();
            if (size > 100) {
                ArrayList arrayList = new ArrayList(this.f1767f.subList(size - 50, size));
                this.f1767f.clear();
                this.f1767f = arrayList;
            }
        } catch (Throwable unused3) {
        }
    }

    public synchronized String b() {
        StringBuilder sb = new StringBuilder();
        int size = this.f1767f.size();
        if (size <= 0) {
            return null;
        }
        try {
            List<JSONArray> list = this.f1767f;
            int i = size - 50;
            if (i <= 0) {
                i = 0;
            }
            List<JSONArray> subList = list.subList(i, size);
            if (subList.size() > 0) {
                Iterator<JSONArray> it = subList.iterator();
                while (it.hasNext()) {
                    JSONArray jSONArray = (JSONArray) ZeusTransformUtils.preCheckCast(it.next(), JSONArray.class, "com.byted.broadcast.lite");
                    if (jSONArray != null) {
                        sb.append(jSONArray.get(0).toString());
                        sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "f823a9", new byte[]{59}), String.class, "com.byted.broadcast.lite"));
                        sb.append(jSONArray.get(1).toString());
                        sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "c82f83", new byte[]{62}), String.class, "com.byted.broadcast.lite"));
                        sb.append(jSONArray.get(2).toString());
                        sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "0f225d", new byte[]{61}), String.class, "com.byted.broadcast.lite"));
                    }
                }
            }
            if (sb.length() > 0) {
                sb.delete(sb.length() - 1, sb.length());
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.f1766e = sensorEvent.values;
        this.f1765d = 1;
    }
}
