package glide.w_.a.f.k_;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import androidx.core.content.ContextCompat;
import java.io.UnsupportedEncodingException;
import java.util.UUID;

/* compiled from: DeviceUuidFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {
    public static UUID a;
    public static String b;

    @SuppressLint({"HardwareIds"})
    public c(Context context) {
        if (a == null) {
            synchronized (c.class) {
                if (b == null && ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0 && Build.VERSION.SDK_INT < 29) {
                    b = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
                }
                if (a == null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("device_id.xml", 0);
                    String string = sharedPreferences.getString("device_id", null);
                    if (string != null) {
                        a = UUID.fromString(string);
                    } else {
                        String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                        try {
                            if (!"9774d56d682e549c".equals(string2)) {
                                a = UUID.nameUUIDFromBytes(string2.getBytes("utf8"));
                            } else if (ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0) {
                                String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
                                a = deviceId != null ? UUID.nameUUIDFromBytes(deviceId.getBytes("utf8")) : UUID.randomUUID();
                            } else {
                                a = UUID.randomUUID();
                            }
                        } catch (UnsupportedEncodingException unused) {
                            a = UUID.randomUUID();
                        }
                        sharedPreferences.edit().putString("device_id", a.toString()).apply();
                    }
                }
            }
        }
    }

    public UUID a() {
        return a;
    }
}
