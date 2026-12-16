package android.ss.com.vboost.b;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VibratorManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static final String f77a = "j";

    /* renamed from: b, reason: collision with root package name */
    private static Vibrator f78b = null;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f79c = false;

    public static boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT < 24) {
            android.ss.com.vboost.e.c.d(f77a, "device sdk is below BuildVersion, not support vibrator!");
            return false;
        }
        Vibrator vibrator = (Vibrator) ZeusTransformUtils.preCheckCast(context2.getSystemService("vibrator"), Vibrator.class, "com.byted.broadcast.lite");
        f78b = vibrator;
        if (vibrator == null) {
            android.ss.com.vboost.e.c.d(f77a, "get VIBRATOR_SERVICE fail!");
            return false;
        }
        boolean hasVibrator = vibrator.hasVibrator();
        if (!hasVibrator) {
            android.ss.com.vboost.e.c.d(f77a, "detect not has vibrator !");
            f78b = null;
        }
        return hasVibrator;
    }

    public static void a(float f, float f2) {
        if (f78b == null) {
            android.ss.com.vboost.e.c.d(f77a, "Vibrator is null !");
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            if (Build.VERSION.SDK_INT >= 24) {
                long j = f * 90.0f;
                f78b.vibrate(new long[]{5, j, 5, j}, 2);
                new PthreadTimer("VibratorManager").schedule(new TimerTask() { // from class: android.ss.com.vboost.b.j.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        j.f78b.cancel();
                    }
                }, 300L);
                return;
            }
            return;
        }
        int i = (int) (255.0f * f);
        long j2 = f * 300.0f;
        if (i < 1) {
            return;
        }
        if (i > 255) {
            i = 255;
        }
        f78b.vibrate(VibrationEffect.createOneShot(j2, i));
    }

    public static void a(float f, float f2, float f3) {
        if (f78b == null) {
            android.ss.com.vboost.e.c.d(f77a, "Vibrator is null  !");
            return;
        }
        Log.e(f77a, "requestContinuousHaptic: " + f);
        int i = (int) f3;
        if (Build.VERSION.SDK_INT < 26) {
            if (Build.VERSION.SDK_INT >= 24) {
                long j = f * 90.0f;
                f78b.vibrate(new long[]{5, j, 5, j}, 2);
                new PthreadTimer("VibratorManager").schedule(new TimerTask() { // from class: android.ss.com.vboost.b.j.2
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        j.f78b.cancel();
                    }
                }, i);
                return;
            }
            return;
        }
        int i2 = (int) (f * 255.0f);
        if (i2 < 1) {
            return;
        }
        if (i2 > 255) {
            i2 = 255;
        }
        f78b.vibrate(VibrationEffect.createOneShot(i, i2));
    }

    public static void a(String str) {
        char c2;
        String str2 = f77a;
        android.ss.com.vboost.e.c.a(str2, "play a Json file Pattern");
        if (f78b == null) {
            android.ss.com.vboost.e.c.d(str2, "not register yet !");
            return;
        }
        try {
            String b2 = b(str);
            if (b2 != null) {
                android.ss.com.vboost.e.c.a(str2, "start to parse json file");
                JSONArray jSONArray = new JSONObject(b2).getJSONArray("Pattern");
                f79c = false;
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (!jSONArray.getJSONObject(i).optString("Event").equals("")) {
                        long j = (long) (jSONArray.getJSONObject(i).getJSONObject("Event").getDouble("Time") * 1000.0d);
                        JSONArray jSONArray2 = jSONArray.getJSONObject(i).getJSONObject("Event").getJSONArray("EventParameters");
                        final float f = 0.0f;
                        final float f2 = 0.0f;
                        int i2 = 0;
                        while (true) {
                            c2 = 65535;
                            if (i2 >= jSONArray2.length()) {
                                break;
                            }
                            String string = jSONArray2.getJSONObject(i2).getString("ParameterID");
                            int hashCode = string.hashCode();
                            if (hashCode != -805677252) {
                                if (hashCode == 1418859594 && string.equals("HapticSharpness")) {
                                    c2 = 0;
                                }
                            } else if (string.equals("HapticIntensity")) {
                                c2 = 1;
                            }
                            if (c2 == 0) {
                                f2 = (float) jSONArray2.getJSONObject(i2).getDouble("ParameterValue");
                            } else if (c2 == 1) {
                                f = (float) jSONArray2.getJSONObject(i2).getDouble("ParameterValue");
                            }
                            i2++;
                        }
                        String string2 = jSONArray.getJSONObject(i).getJSONObject("Event").getString("EventType");
                        int hashCode2 = string2.hashCode();
                        if (hashCode2 != -1421249242) {
                            if (hashCode2 == -252255853 && string2.equals("HapticTransient")) {
                                c2 = 0;
                            }
                        } else if (string2.equals("HapticContinuous")) {
                            c2 = 1;
                        }
                        if (c2 == 0) {
                            new PthreadTimer("VibratorManager").schedule(new TimerTask() { // from class: android.ss.com.vboost.b.j.3
                                @Override // java.util.TimerTask, java.lang.Runnable
                                public void run() {
                                    if (j.f79c) {
                                        return;
                                    }
                                    j.a(f, f2);
                                }
                            }, j);
                        } else if (c2 == 1) {
                            final float f3 = ((float) jSONArray.getJSONObject(i).getJSONObject("Event").getDouble("EventDuration")) * 1000.0f;
                            new PthreadTimer("VibratorManager").schedule(new TimerTask() { // from class: android.ss.com.vboost.b.j.4
                                @Override // java.util.TimerTask, java.lang.Runnable
                                public void run() {
                                    if (j.f79c) {
                                        return;
                                    }
                                    j.a(f, f2, f3);
                                }
                            }, j);
                        }
                    }
                }
                return;
            }
            android.ss.com.vboost.e.c.d(str2, "read json data null,please check permisson or file path!");
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static void a() {
        String str = f77a;
        android.ss.com.vboost.e.c.a(str, "stop Haptic immediately");
        Vibrator vibrator = f78b;
        if (vibrator == null) {
            android.ss.com.vboost.e.c.d(str, "Vibrator is null !");
        } else {
            f79c = true;
            vibrator.cancel();
        }
    }

    public static void b() {
        if (f78b != null) {
            f78b = null;
        }
    }

    private static String b(String str) {
        try {
            File file = new File(str);
            FileReader fileReader = new FileReader(file);
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), "utf-8");
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                int read = inputStreamReader.read();
                if (read != -1) {
                    stringBuffer.append((char) read);
                } else {
                    fileReader.close();
                    inputStreamReader.close();
                    return stringBuffer.toString();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
