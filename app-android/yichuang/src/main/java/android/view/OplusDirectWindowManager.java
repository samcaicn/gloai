package android.view;

import android.os.RemoteException;
import com.oplus.direct.OplusDirectFindCmd;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusDirectWindowManager implements IOplusDirectWindowManager {
    private static final String TAG = "OplusDirectWindowManager";

    @Override // android.view.IOplusDirectWindowManager
    public void directFindCmd(OplusDirectFindCmd findCmd) throws RemoteException {
        OplusWindowManager.getInstance().directFindCmd(findCmd);
    }
}
