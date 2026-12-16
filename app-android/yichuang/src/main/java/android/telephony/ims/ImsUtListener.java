package android.telephony.ims;

import android.annotation.SystemApi;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.android.ims.internal.IImsUt;
import com.android.ims.internal.IImsUtListener;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class ImsUtListener {

    @Deprecated
    public static final String BUNDLE_KEY_CLIR = "queryClir";

    @Deprecated
    public static final String BUNDLE_KEY_SSINFO = "imsSsInfo";
    private static final String LOG_TAG = "ImsUtListener";
    private IImsUtListener mServiceInterface;

    public void onUtConfigurationUpdated(int id) {
        try {
            this.mServiceInterface.utConfigurationUpdated((IImsUt) null, id);
        } catch (RemoteException e) {
            Log.w(LOG_TAG, "utConfigurationUpdated: remote exception");
        }
    }

    public void onUtConfigurationUpdateFailed(int id, ImsReasonInfo error) {
        try {
            this.mServiceInterface.utConfigurationUpdateFailed((IImsUt) null, id, error);
        } catch (RemoteException e) {
            Log.w(LOG_TAG, "utConfigurationUpdateFailed: remote exception");
        }
    }

    @Deprecated
    public void onUtConfigurationQueried(int id, Bundle configuration) {
        try {
            this.mServiceInterface.utConfigurationQueried((IImsUt) null, id, configuration);
        } catch (RemoteException e) {
            Log.w(LOG_TAG, "utConfigurationQueried: remote exception");
        }
    }

    public void onLineIdentificationSupplementaryServiceResponse(int id, ImsSsInfo configuration) {
        try {
            this.mServiceInterface.lineIdentificationSupplementaryServiceResponse(id, configuration);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    public void onUtConfigurationQueryFailed(int id, ImsReasonInfo error) {
        try {
            this.mServiceInterface.utConfigurationQueryFailed((IImsUt) null, id, error);
        } catch (RemoteException e) {
            Log.w(LOG_TAG, "utConfigurationQueryFailed: remote exception");
        }
    }

    public void onUtConfigurationCallBarringQueried(int id, ImsSsInfo[] cbInfo) {
        try {
            this.mServiceInterface.utConfigurationCallBarringQueried((IImsUt) null, id, cbInfo);
        } catch (RemoteException e) {
            Log.w(LOG_TAG, "utConfigurationCallBarringQueried: remote exception");
        }
    }

    public void onUtConfigurationCallForwardQueried(int id, ImsCallForwardInfo[] cfInfo) {
        try {
            this.mServiceInterface.utConfigurationCallForwardQueried((IImsUt) null, id, cfInfo);
        } catch (RemoteException e) {
            Log.w(LOG_TAG, "utConfigurationCallForwardQueried: remote exception");
        }
    }

    public void onUtConfigurationCallWaitingQueried(int id, ImsSsInfo[] cwInfo) {
        try {
            this.mServiceInterface.utConfigurationCallWaitingQueried((IImsUt) null, id, cwInfo);
        } catch (RemoteException e) {
            Log.w(LOG_TAG, "utConfigurationCallWaitingQueried: remote exception");
        }
    }

    public void onSupplementaryServiceIndication(ImsSsData ssData) {
        try {
            this.mServiceInterface.onSupplementaryServiceIndication(ssData);
        } catch (RemoteException e) {
            Log.w(LOG_TAG, "onSupplementaryServiceIndication: remote exception");
        }
    }

    public ImsUtListener(IImsUtListener serviceInterface) {
        this.mServiceInterface = serviceInterface;
    }

    public IImsUtListener getListenerInterface() {
        return this.mServiceInterface;
    }
}
