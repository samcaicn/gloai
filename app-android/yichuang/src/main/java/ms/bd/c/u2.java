package ms.bd.c;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class u2 implements IInterface {
    private final IBinder a;

    public u2(IBinder iBinder) {
        this.a = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
    }

    public String a() {
        String str;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "bb1d54", new byte[]{112, 111, 79, 94, 11, 48, 116, 80, 46, 57, 96, 97, 12, 35, 31, 51, 113, 79, 101, 57, 118, 110, 86, 17, 24, 58, 69, 106, 68, 122, 90, 68, 75, 20, 43, 42, 101, 79, 73, 58, 103, 101, 80, 22, 11, 32, 100}), String.class, "com.byted.broadcast.lite"));
        } catch (Throwable unused) {
        }
        try {
            this.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            str = obtain2.readString();
        } catch (Throwable unused2) {
            obtain.recycle();
            obtain2.recycle();
            str = null;
            obtain.recycle();
            obtain2.recycle();
            return str;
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
