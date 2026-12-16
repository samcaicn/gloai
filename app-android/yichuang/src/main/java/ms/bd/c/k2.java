package ms.bd.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.LinkedBlockingQueue;
import ms.bd.c.n2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class k2 {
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
                k2.this.a.put((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite"));
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public k2(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.a = new LinkedBlockingQueue<>(1);
        this.b = new a();
        this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    public void a(n2.a aVar) {
        n2.a aVar2 = (n2.a) ZeusTransformUtils.wrapperContextForParams(aVar, n2.a.class, "com.byted.broadcast.lite");
        try {
            this.c.getPackageManager().getPackageInfo((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "ff57de", new byte[]{116, 107, 75, 13, 90, 97, 112, 84, 42, 106, 100, 101, 8, 112, 78, 98, 117, 75, 97, 106, 114, 106, 82, 66, 73, 107, 65, 110, 64}), String.class, "com.byted.broadcast.lite"), 0);
        } catch (Exception unused) {
        }
        Intent intent = new Intent();
        intent.setAction((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "3dfb41", new byte[]{33, 105, 24, 88, 10, 53, 37, 86, 121, 63, 49, 103, 91, 23, 8, 50, 57, 74, 57, 124, 3, 69, 54, 51, 56, 21, 15, 97, 30, 22}), String.class, "com.byted.broadcast.lite"));
        intent.setComponent(new ComponentName((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "7b78bc", new byte[]{37, 111, 73, 2, 92, 103, 33, 80, 40, 101, 53, 97, 10, Byte.MAX_VALUE, 72, 100, 36, 79, 99, 101, 35, 110, 80, 77, 79, 109, 16, 106, 66}), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "bdbaa1", new byte[]{112, 105, 28, 91, 95, 53, 116, 86, 125, 60, 96, 103, 95, 38, 75, 54, 113, 73, 54, 60, 118, 104, 5, 20, 76, 63, 69, 108, 23, Byte.MAX_VALUE, 64, 115, 1, 5, 82, 35, 108, 64, 61, 37, 114, 116, 8, 49, 119, 2, 82, 64, 33, 39, 122, 101, 20}), String.class, "com.byted.broadcast.lite")));
        if (ZeusTransformUtils.bindService(this.c, intent, this.b, 1, "com.byted.broadcast.lite")) {
            try {
                String a2 = new u2((IBinder) ZeusTransformUtils.preCheckCast(this.a.take(), IBinder.class, "com.byted.broadcast.lite")).a();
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
