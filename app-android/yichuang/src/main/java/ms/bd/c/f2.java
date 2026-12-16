package ms.bd.c;

import android.content.Context;
import android.location.LocationManager;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f2 {
    public static g2 a(Context context, String str) {
        try {
            return b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str);
        } catch (Throwable th) {
            return g2.a(-100, th);
        }
    }

    private static g2 b(Context context, String str) {
        int i;
        LocationManager locationManager;
        Object obj;
        Field field;
        Class<?>[] interfaces;
        try {
            locationManager = (LocationManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "0ba778", new byte[]{45, 111, 17, 66, 28, 38, 60, 77}), String.class, "com.byted.broadcast.lite")), LocationManager.class, "com.byted.broadcast.lite");
        } catch (Throwable unused) {
            i = -11;
        }
        if (locationManager == null) {
            return g2.a(-10);
        }
        Field[] declaredFields = locationManager.getClass().getDeclaredFields();
        if (declaredFields == null) {
            i = -20;
        } else {
            int length = declaredFields.length;
            int i2 = 0;
            while (true) {
                obj = null;
                if (i2 >= length) {
                    field = null;
                    break;
                }
                Field field2 = declaredFields[i2];
                field2.setAccessible(true);
                try {
                    Object obj2 = field2.get(locationManager);
                    if (obj2 != null && !ZeusTransformUtils.instanceOf(obj2, String.class) && (interfaces = obj2.getClass().getInterfaces()) != null && interfaces.length != 0 && str.equals(interfaces[0].getName())) {
                        field = field2;
                        obj = obj2;
                        break;
                    }
                    i2++;
                } catch (IllegalAccessException unused2) {
                    i = -21;
                }
            }
            if (obj != null) {
                return new g2(ZeusTransformUtils.instanceOf(obj, Proxy.class) ? 1 : 0, field.getName(), obj.getClass().getName());
            }
            i = -22;
        }
        return g2.a(i);
    }
}
