package ms.bd.c;

import android.content.Context;
import android.content.res.AssetManager;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class h extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        String str2 = str;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        AssetManager assets = context.getAssets();
        if (!str2.startsWith((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "26181d", new byte[]{109}), String.class, "com.byted.broadcast.lite"))) {
            str2 = ((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "407f20", new byte[]{107}), String.class, "com.byted.broadcast.lite")) + str2;
        }
        String str3 = str2;
        String[] list = assets.list("");
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.length; i2++) {
            if (list[i2].endsWith(str3)) {
                String str4 = list[i2];
                String absolutePath = File.createTempFile((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "bb837e", new byte[]{126, 115, 78, 95, 28}), String.class, "com.byted.broadcast.lite"), "").getAbsolutePath();
                FileOutputStream fileOutputStream2 = null;
                try {
                    inputStream = assets.open(str4);
                    try {
                        try {
                            fileOutputStream = new FileOutputStream(absolutePath);
                        } catch (IOException e2) {
                            e = e2;
                        }
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    inputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = null;
                }
                try {
                    if (d0.a(inputStream, fileOutputStream) > 0) {
                        arrayList.add(absolutePath);
                    }
                } catch (IOException e4) {
                    e = e4;
                    fileOutputStream2 = fileOutputStream;
                    e.printStackTrace();
                    fileOutputStream = fileOutputStream2;
                    d0.a(inputStream);
                    d0.a(fileOutputStream);
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream2 = fileOutputStream;
                    d0.a(inputStream);
                    d0.a(fileOutputStream2);
                    throw th;
                }
                d0.a(inputStream);
                d0.a(fileOutputStream);
            }
        }
        File[] listFiles = new File(context.getFilesDir(), (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "81eeaa", new byte[]{103, 62, 5, 21, 95, 98, 58, 47, 56, 54}), String.class, "com.byted.broadcast.lite")).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (file.isFile() && file.getName().endsWith(str3)) {
                    arrayList.add(file.getAbsolutePath());
                }
            }
        }
        return arrayList.toArray(new String[0]);
    }
}
