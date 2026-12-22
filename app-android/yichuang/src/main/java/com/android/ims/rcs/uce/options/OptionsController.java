package com.android.ims.rcs.uce.options;

import android.net.Uri;
import android.os.RemoteException;
import android.telephony.ims.aidl.IOptionsResponseCallback;
import com.android.ims.rcs.uce.ControllerBase;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_27_039.dex */
public interface OptionsController extends ControllerBase {
    void sendCapabilitiesRequest(Uri uri, Set<String> set, IOptionsResponseCallback iOptionsResponseCallback) throws RemoteException;
}
