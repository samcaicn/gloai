package ms.bd.c;

import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c0 {
    private static final String a = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "6bf971", new byte[]{6, 66, 54, 105, 45, 0, 18, 107, 30, 67, 12, 76, 56, 99, 39, 22, 4, 113, 4, 93, 18, 86, 34, 117, 49, 28, 52, 65, 52, 109, 34, 102, 18, 69, 1, 44, 62, 79, 58, 103, 40, 112, 4, 95, 27, 50, 32, 85, 32, 113, 62, 122, 69, 28, 90, 117, 97, 22, 97, 62, Byte.MAX_VALUE, 57, 94, 2}), String.class, "com.byted.broadcast.lite");
    private static final String b = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "1cf7db", new byte[]{125}), String.class, "com.byted.broadcast.lite");

    public static String a(String str) {
        return (str == null || str.length() <= 0) ? str : str.replaceAll((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "542bda", new byte[]{24, 125}), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "dfd920", new byte[]{56}), String.class, "com.byted.broadcast.lite")).replaceAll((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "b5497f", new byte[]{60}), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "e28ddf", new byte[]{75}), String.class, "com.byted.broadcast.lite")).replaceAll(b, "");
    }

    public static String a(byte[] bArr) {
        String str;
        try {
            StringBuilder sb = new StringBuilder();
            int length = bArr.length % 3;
            if (length > 0) {
                bArr = Arrays.copyOf(bArr, (bArr.length + 3) - length);
                str = "";
                while (length < 3) {
                    str = str + b;
                    length++;
                }
            } else {
                str = "";
            }
            for (int i = 0; i < bArr.length; i += 3) {
                byte b2 = bArr[i];
                byte b3 = bArr[i + 1];
                byte b4 = bArr[i + 2];
                int i2 = (b2 >> 2) & 63;
                String str2 = a;
                sb.append(str2.charAt(i2));
                sb.append(str2.charAt(((b2 << 4) | (b3 >> 4)) & 63));
                sb.append(str2.charAt(((b3 << 2) | (b4 >> 6)) & 63));
                sb.append(str2.charAt(b4 & 63));
            }
            String sb2 = sb.toString();
            return sb2.substring(0, sb2.length() - str.length()) + str;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String b(String str) {
        if (str == null || str.length() <= 0) {
            return str;
        }
        int length = 4 - (str.length() % 4);
        return str.replaceAll((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "7681ec", new byte[]{107}), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "f15396", new byte[]{60}), String.class, "com.byted.broadcast.lite")).replaceAll((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "32cfda", new byte[]{29}), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "beb150", new byte[]{60}), String.class, "com.byted.broadcast.lite")) + (length != 1 ? length != 2 ? "" : (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "efe43a", new byte[]{41, 57}), String.class, "com.byted.broadcast.lite") : b);
    }

    public static byte[] c(String str) {
        try {
            int length = (str.length() * 3) / 4;
            byte[] bArr = new byte[length];
            int length2 = str.length();
            String str2 = "";
            for (int i = 0; i < 2; i++) {
                if (str.charAt((length2 - 1) - i) == b.charAt(0)) {
                    str2 = str2 + a.charAt(0);
                }
            }
            String str3 = str.substring(0, length2 - str2.length()) + str2;
            int i2 = 0;
            int i3 = 0;
            while (i2 < str3.length()) {
                String str4 = a;
                int indexOf = str4.indexOf(str3.charAt(i2));
                int indexOf2 = str4.indexOf(str3.charAt(i2 + 1));
                int indexOf3 = str4.indexOf(str3.charAt(i2 + 2));
                int indexOf4 = str4.indexOf(str3.charAt(i2 + 3));
                bArr[i3] = (byte) (((indexOf << 2) | (indexOf2 >> 4)) & 255);
                bArr[i3 + 1] = (byte) (((indexOf2 << 4) | (indexOf3 >> 2)) & 255);
                bArr[i3 + 2] = (byte) ((indexOf4 | (indexOf3 << 6)) & 255);
                i2 += 4;
                i3 += 3;
            }
            return Arrays.copyOfRange(bArr, 0, length - str2.length());
        } catch (Throwable unused) {
            return new byte[0];
        }
    }
}
