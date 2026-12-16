package ms.bd.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import ms.bd.c.n2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class p2 {
    w2 a;
    ServiceConnection b;
    private final Context c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            p2.this.a = new w2(iBinder2);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public p2(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = new a();
        this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    public void a(n2.a aVar) {
        n2.a aVar2 = (n2.a) ZeusTransformUtils.wrapperContextForParams(aVar, n2.a.class, "com.byted.broadcast.lite");
        Intent intent = new Intent();
        intent.setClassName((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "312132", new byte[]{33, 60, 76, 11, 22, 48, 57, 94, 103, 100, 52, 58, 66, 64, 5, 33, 35, 21, 113, 119, 43, 48, 68}), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "5a0d94", new byte[]{39, 108, 78, 94, 28, 54, 63, 14, 101, 49, 50, 106, 64, 21, 15, 39, 37, 69, 115, 34, 45, 96, 70, 94, 34, 38, 32, 73, 98, 49, 45, 103, 112, 21, 20, 53, 63, 67, 100}), String.class, "com.byted.broadcast.lite"));
        if (ZeusTransformUtils.bindService(this.c, intent, this.b, 1, "com.byted.broadcast.lite")) {
            try {
                w2 w2Var = this.a;
                if (w2Var != null) {
                    String a2 = w2Var.a();
                    if (aVar2 != null) {
                        aVar2.a(a2);
                    }
                }
            } catch (Throwable unused) {
            }
            ZeusTransformUtils.unbindService(this.c, this.b, "com.byted.broadcast.lite");
        }
    }
}
