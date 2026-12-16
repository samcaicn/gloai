package android.telephony.ims.aidl;

import android.os.RemoteException;
import android.telephony.ims.ImsException;
import android.telephony.ims.stub.RcsCapabilityExchangeImplBase;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public class RcsOptionsResponseAidlWrapper implements RcsCapabilityExchangeImplBase.OptionsResponseCallback {
    private final IOptionsResponseCallback mResponseBinder;

    public RcsOptionsResponseAidlWrapper(IOptionsResponseCallback responseBinder) {
        this.mResponseBinder = responseBinder;
    }

    public void onCommandError(int code) {
        try {
            this.mResponseBinder.onCommandError(code);
        } catch (RemoteException e) {
        }
    }

    public void onNetworkResponse(int code, String reason, List<String> theirCaps) throws ImsException {
        try {
            this.mResponseBinder.onNetworkResponse(code, reason, theirCaps);
        } catch (RemoteException e) {
        }
    }
}
