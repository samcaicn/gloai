package android.view;

import android.common.IOplusCommonFeature;
import android.os.RemoteException;
import com.oplus.direct.OplusDirectFindCmd;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusDirectWindow extends IOplusCommonFeature {
    default void directFindCmd(OplusDirectFindCmd findCmd) throws RemoteException {
    }
}
