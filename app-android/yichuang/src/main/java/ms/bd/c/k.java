package ms.bd.c;

import android.content.Context;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class k {
    public static void a() {
        b.a(65537, new c());
        b.a(65544, new d());
        b.a(65538, new e());
        b.a(65539, new f());
        b.a(65540, new g());
        b.a(65541, new h());
        b.a(65542, new i());
        b.a(65543, new j());
        b.a tVar = b0.a() ? new t() : new s();
        b.a(196609, tVar);
        b.a(196610, tVar);
        b.a(196611, tVar);
        p qVar = b0.b() ? new q() : new o();
        p.a(qVar);
        b.a(131073, qVar);
        b.a(131074, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Context context, String str, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            String[] list = context2.getAssets().list(str);
            if (list.length <= 0) {
                InputStream open = context2.getAssets().open(str);
                FileOutputStream fileOutputStream = new FileOutputStream(str2);
                try {
                    d0.a(open, fileOutputStream);
                } catch (IOException unused) {
                } catch (Throwable th) {
                    d0.a(fileOutputStream);
                    d0.a(open);
                    throw th;
                }
                d0.a(fileOutputStream);
                d0.a(open);
                return true;
            }
            new File(str2).mkdirs();
            for (String str3 : list) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "a84e94", new byte[]{63}), String.class, "com.byted.broadcast.lite"));
                sb.append(str3);
                String sb2 = sb.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str2);
                sb3.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "8ce5af", new byte[]{102}), String.class, "com.byted.broadcast.lite"));
                sb3.append(str3);
                b(context2, sb2, sb3.toString());
            }
            return true;
        } catch (Exception unused2) {
            return false;
        }
    }
}
