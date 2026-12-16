package ms.bd.c;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class v2 implements IInterface {
    private final IBinder a;

    public v2(IBinder iBinder) {
        this.a = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
    }

    public String a() {
        String str;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "c28aeb", new byte[]{113, 63, 70, 91, 79, 122, 100, 26, 122, Byte.MAX_VALUE, 125, 32, 78, 27, 94, 112, 118, 26, 106, 52, 60, 49, 66, 17, 86, 59, 79, 3, 108, 63, 86, 53, 93, 28, 89, 112, 73, 23, 108, 63, 102, 57, 77, 28, 95, 103, 83, 22, 123, 39, 123, 51, 78}), String.class, "com.byted.broadcast.lite"));
            try {
                this.a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                str = obtain2.readString();
            } catch (Throwable th) {
                th = th;
                obtain.recycle();
                obtain2.recycle();
                th.printStackTrace();
                str = null;
                obtain.recycle();
                obtain2.recycle();
                return str;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        obtain.recycle();
        obtain2.recycle();
        return str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }
}
