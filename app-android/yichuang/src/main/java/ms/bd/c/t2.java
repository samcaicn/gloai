package ms.bd.c;

import android.content.Context;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class t2 {
    private final Context a;
    private Class b;
    private Object c;

    /* renamed from: d, reason: collision with root package name */
    private Method f1792d;

    public t2(Context context) {
        int i;
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        try {
            i = 1;
            try {
                Class forName = ZeusTransformUtils.forName((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "a03b0c", new byte[]{115, 61, 77, 88, 14, 122, 102, 3, 109, 59, 116, 124, 73, 18, 65, 125, 111, 1, 110, 124, 89, 54, 112, 4, 0, 98, 107, 21, 103, 32, 89, 63, 80, 26}), String.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
                this.b = forName;
                this.c = forName.newInstance();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            i = 1;
        }
        try {
            Class cls = this.b;
            byte[] bArr = new byte[7];
            bArr[0] = 47;
            bArr[i] = 51;
            bArr[2] = 95;
            bArr[3] = 108;
            bArr[4] = 39;
            bArr[5] = 90;
            bArr[6] = 30;
            String str = (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "94879d", bArr), String.class, "com.byted.broadcast.lite");
            Class<?>[] clsArr = new Class[i];
            clsArr[0] = Context.class;
            this.f1792d = cls.getMethod(str, clsArr);
        } catch (Exception unused3) {
        }
    }

    public String a() {
        Context context = this.a;
        Method method = this.f1792d;
        Object obj = this.c;
        if (obj != null && method != null) {
            try {
                return (String) ZeusTransformUtils.preCheckCast(method.invoke(obj, context), String.class, "com.byted.broadcast.lite");
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
