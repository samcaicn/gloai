package com.android.internal.telephony;

import android.net.Uri;
import android.telecom.ConnectionRequest;
import android.telecom.ConnectionService;
import android.telecom.DisconnectCause;
import android.telecom.PhoneAccountHandle;
import android.text.TextUtils;
import com.android.telephony.Rlog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class SatelliteConnectionService extends ConnectionService {
    private IOplusCallManager mCallManagerImpl;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mCallManagerImpl = (IOplusCallManager) OplusTelephonyFactory.getInstance().getFeature(IOplusCallManager.DEFAULT, new Object[0]);
    }

    @Override // android.telecom.ConnectionService
    public android.telecom.Connection onCreateIncomingConnection(PhoneAccountHandle phoneAccountHandle, ConnectionRequest connectionRequest) {
        Rlog.d("SatelliteConnectionService", "onCreateIncomingConnection");
        return this.mCallManagerImpl.getConnection(connectionRequest.getExtras());
    }

    @Override // android.telecom.ConnectionService
    public android.telecom.Connection onCreateOutgoingConnection(PhoneAccountHandle phoneAccountHandle, ConnectionRequest connectionRequest) {
        Rlog.d("SatelliteConnectionService", "onCreateOutgoingConnection");
        Uri address = connectionRequest.getAddress();
        if (address == null) {
            Rlog.d("SatelliteConnectionService", "onCreateOutgoingConnection, handle is null");
            return android.telecom.Connection.createFailedConnection(new DisconnectCause(9, "No phone handle supplied"));
        }
        if (!"tel".equals(address.getScheme())) {
            Rlog.d("SatelliteConnectionService", "onCreateOutgoingConnection, handle is null");
            return android.telecom.Connection.createFailedConnection(new DisconnectCause(9, "scheme not supported"));
        }
        if (TextUtils.isEmpty(address.getSchemeSpecificPart())) {
            Rlog.d("SatelliteConnectionService", "onCreateOutgoingConnection, handle is null");
            return android.telecom.Connection.createFailedConnection(new DisconnectCause(9, "No phone number supplied"));
        }
        return this.mCallManagerImpl.placeCall(connectionRequest.getAddress(), connectionRequest.getExtras());
    }

    public android.telecom.Connection onCreateUnknownConnection(PhoneAccountHandle phoneAccountHandle, ConnectionRequest connectionRequest) {
        Rlog.d("SatelliteConnectionService", "onCreateUnknownConnection");
        return this.mCallManagerImpl.getConnection(connectionRequest.getExtras());
    }
}
