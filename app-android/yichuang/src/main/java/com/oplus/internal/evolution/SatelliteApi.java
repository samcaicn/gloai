package com.oplus.internal.evolution;

import android.content.Context;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.telephony.Rlog;
import com.oplus.evolution.EvolutionException;
import com.oplus.internal.evolution.IEvolution;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SatelliteApi {
    private static final String TAG = "SatelliteApi";

    public int getSatelliteSignalClassification(Context context) throws EvolutionException {
        IEvolution binder = getEvolution();
        if (binder == null) {
            throw new EvolutionException("getSatelliteSignalClassification server not avalible", 4);
        }
        try {
            return binder.getSatelliteSignalClassification(context.getPackageName());
        } catch (RemoteException e) {
            Rlog.d(TAG, "getSatelliteSignalClassification e = " + e.getMessage());
            return 0;
        }
    }

    private IEvolution getEvolution() {
        return IEvolution.Stub.asInterface(ServiceManager.getService(EvolutionConstant.SERVICE_NAME));
    }

    private void logd(String s) {
        Rlog.d(TAG, s);
    }
}
