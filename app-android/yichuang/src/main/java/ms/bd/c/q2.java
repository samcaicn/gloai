package ms.bd.c;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class q2 {
    private final Context a;

    public q2(Context context) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public String a() {
        int i;
        int i2;
        Bundle call;
        Uri parse = Uri.parse((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "ef1a51", new byte[]{119, 107, 76, 1, 15, 40, 114, 29, 47, 126, 119, 106, 12, 27, 31, 36, 111, 70, 46, 56, 112, 97, 76, 1, 3, 50, Byte.MAX_VALUE, 8, 105, 53, 113, 106, 86, 28, 30, 63}), String.class, "com.byted.broadcast.lite"));
        try {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 > 17) {
                ContentProviderClient acquireContentProviderClient = this.a.getContentResolver().acquireContentProviderClient(parse);
                call = acquireContentProviderClient.call((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "ee4722", new byte[]{115, 98, 83, 108, 44, 12, 66}), String.class, "com.byted.broadcast.lite"), null, null);
                if (i3 >= 24) {
                    acquireContentProviderClient.close();
                } else {
                    acquireContentProviderClient.release();
                }
                i = 2;
                i2 = 4;
            } else {
                i = 2;
                i2 = 4;
                try {
                    call = ZeusProviderTransform.call(this.a.getContentResolver(), parse, (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "af81d0", new byte[]{119, 97, 95, 106, 122, 14, 70}), String.class, "com.byted.broadcast.lite"), (String) null, (Bundle) null, "com.byted.broadcast.lite");
                } catch (Exception unused) {
                    return null;
                }
            }
            byte[] bArr = new byte[i2];
            bArr[0] = 112;
            bArr[1] = 52;
            bArr[i] = 71;
            bArr[3] = 70;
            if (call.getInt((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "b907e0", bArr), String.class, "com.byted.broadcast.lite"), -1) == 0) {
                byte[] bArr2 = new byte[i];
                bArr2[0] = 43;
                bArr2[1] = 62;
                return call.getString((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "386831", bArr2), String.class, "com.byted.broadcast.lite"));
            }
            byte[] bArr3 = new byte[7];
            bArr3[0] = 44;
            bArr3[1] = 99;
            bArr3[i] = 85;
            bArr3[3] = 83;
            bArr3[i2] = 11;
            bArr3[5] = 113;
            bArr3[6] = 54;
            call.getString((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "0d545a", bArr3), String.class, "com.byted.broadcast.lite"));
            return null;
        } catch (Exception unused2) {
            return null;
        }
    }
}
