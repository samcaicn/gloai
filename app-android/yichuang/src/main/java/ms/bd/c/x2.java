package ms.bd.c;

import android.os.IBinder;
import android.os.IInterface;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class x2 implements IInterface {
    public IBinder a;

    public x2(IBinder iBinder) {
        this.a = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }
}
