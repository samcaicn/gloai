package android.view;

import android.os.RemoteException;
import com.oplus.direct.OplusDirectFindCmd;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusDirectWindowManager extends IOplusBaseWindowManager {
    public static final int DIRECT_FIND_CMD = 10402;
    public static final int IOPLUSDIRECTWINDOWMANAGER_INDEX = 10401;
    public static final int SECTION_INDEX = 200;

    void directFindCmd(OplusDirectFindCmd oplusDirectFindCmd) throws RemoteException;
}
