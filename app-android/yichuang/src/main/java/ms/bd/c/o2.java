package ms.bd.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.LinkedBlockingQueue;
import ms.bd.c.n2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class o2 {
    public final LinkedBlockingQueue<IBinder> a;
    ServiceConnection b;
    private final Context c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                o2.this.a.put((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite"));
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public o2(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.a = new LinkedBlockingQueue<>(MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION);
        this.b = new a();
        this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    public void a(n2.a aVar) {
        n2.a aVar2 = (n2.a) ZeusTransformUtils.wrapperContextForParams(aVar, n2.a.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        try {
            this.c.getPackageManager().getPackageInfo((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "d44c05", new byte[]{118, 57, 74, 89, 7, 55, 102, 2, 96, 58, 59, 62, 80, 30, 11}), String.class, "com.byted.broadcast.lite"), 0);
        } catch (Exception unused) {
        }
        Intent intent = new Intent((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "f1e286", new byte[]{116, 60, 27, 8, 18, 46, 97, 25, 39, 44, 120, 35, 19, 72, 3, 36, 115, 25, 55, 103, 57, 28, 38, 99, 41, 8, 65, 35, 11, 81, 82, 1, 32, 111, 36, 4}), String.class, "com.byted.broadcast.lite"));
        intent.setPackage((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "13d817", new byte[]{35, 62, 26, 2, 6, 53, 51, 5, 48, 97, 110, 57, 0, 69, 10}), String.class, "com.byted.broadcast.lite"));
        if (ZeusTransformUtils.bindService(this.c, intent, this.b, 1, "com.byted.broadcast.lite")) {
            try {
                String a2 = new v2((IBinder) ZeusTransformUtils.preCheckCast(this.a.take(), IBinder.class, "com.byted.broadcast.lite")).a();
                if (aVar2 != null) {
                    aVar2.a(a2);
                }
            } catch (Exception unused2) {
            } catch (Throwable th) {
                ZeusTransformUtils.unbindService(this.c, this.b, "com.byted.broadcast.lite");
                throw th;
            }
            ZeusTransformUtils.unbindService(this.c, this.b, "com.byted.broadcast.lite");
        }
    }
}
