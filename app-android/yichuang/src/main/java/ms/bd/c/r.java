package ms.bd.c;

import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class r extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, int i2, long j, String str, Object obj) throws Throwable {
        if (!d0.a((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "cb427c", new byte[]{115, 110, 67, 84, 7, 125, 100, 13, 117, 103, 96, 109, 78, 85, 27, 125, 111, 77, 43, 75, 92, 84, 98, 116, 38, 81, 84}), String.class, "com.byted.broadcast.lite"))) {
            return null;
        }
        switch (i) {
            case 196609:
                Object[] objArr = (Object[]) obj;
                return a(str, (byte[]) objArr[0], (String) ZeusTransformUtils.preCheckCast(objArr[1], String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(objArr[2], String.class, "com.byted.broadcast.lite"));
            case 196610:
                Object[] objArr2 = (Object[]) obj;
                return a(str, (String) ZeusTransformUtils.preCheckCast(objArr2[0], String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(objArr2[1], String.class, "com.byted.broadcast.lite"));
            case 196611:
                Object[] objArr3 = (Object[]) obj;
                return b(str, (String) ZeusTransformUtils.preCheckCast(objArr3[0], String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(objArr3[1], String.class, "com.byted.broadcast.lite"));
            default:
                return super.a(i, i2, j, str, obj);
        }
    }

    public void a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public void a(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public abstract Object[] a(String str, String str2, String str3);

    public abstract Object[] a(String str, byte[] bArr, String str2, String str3);

    public abstract Object[] b(String str, String str2, String str3);
}
