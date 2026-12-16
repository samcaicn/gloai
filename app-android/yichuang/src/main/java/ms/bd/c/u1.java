package ms.bd.c;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class u1 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        String str2 = m3.a;
        if (str2 != null) {
            return str2;
        }
        SensorManager sensorManager = (SensorManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "36dca9", new byte[]{49, 49, 25, 4, 81, 60}), String.class, "com.byted.broadcast.lite")), SensorManager.class, "com.byted.broadcast.lite");
        if (sensorManager != null) {
            StringBuilder sb = new StringBuilder();
            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
            if (defaultSensor != null) {
                sb.append(1);
                sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "501f39", new byte[]{27}), String.class, "com.byted.broadcast.lite"));
                sb.append(defaultSensor.getName());
                sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "434fe4", new byte[]{26}), String.class, "com.byted.broadcast.lite"));
                sb.append(defaultSensor.getVendor());
                sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "bb9694", new byte[]{111}), String.class, "com.byted.broadcast.lite"));
            }
            Sensor defaultSensor2 = sensorManager.getDefaultSensor(5);
            if (defaultSensor2 != null) {
                sb.append(5);
                sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "97e264", new byte[]{23}), String.class, "com.byted.broadcast.lite"));
                sb.append(defaultSensor2.getName());
                sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "c05153", new byte[]{77}), String.class, "com.byted.broadcast.lite"));
                sb.append(defaultSensor2.getVendor());
                sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "72d4f4", new byte[]{58}), String.class, "com.byted.broadcast.lite"));
            }
            Sensor defaultSensor3 = sensorManager.getDefaultSensor(9);
            if (defaultSensor3 != null) {
                sb.append(9);
                sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "9cd06f", new byte[]{23}), String.class, "com.byted.broadcast.lite"));
                sb.append(defaultSensor3.getName());
                sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "5e9b57", new byte[]{27}), String.class, "com.byted.broadcast.lite"));
                sb.append(defaultSensor3.getVendor());
            }
            m3.a = sb.toString();
        }
        if (m3.a == null) {
            m3.a = m3.b;
        }
        return m3.a;
    }
}
