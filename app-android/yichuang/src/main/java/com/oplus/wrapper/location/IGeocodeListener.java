package com.oplus.wrapper.location;

import android.location.Address;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IGeocodeListener {
    @Deprecated
    void onResults(String str, List<Address> list) throws RemoteException;

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, IGeocodeListener {
        @Deprecated
        public Stub() {
        }

        @Override // android.os.IInterface
        @Deprecated
        public IBinder asBinder() {
            return null;
        }

        @Deprecated
        public static IGeocodeListener asInterface(IBinder obj) {
            return new Proxy();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IGeocodeListener {
            Proxy() {
            }

            @Override // com.oplus.wrapper.location.IGeocodeListener
            public void onResults(String error, List<Address> results) throws RemoteException {
            }
        }
    }
}
