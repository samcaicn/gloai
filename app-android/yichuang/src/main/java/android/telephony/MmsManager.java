package android.telephony;

import android.app.ActivityThread;
import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ServiceManager;
import com.android.internal.telephony.IMms;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class MmsManager {
    private static final String TAG = "MmsManager";
    private final Context mContext;

    public MmsManager(Context context) {
        this.mContext = context;
    }

    public void sendMultimediaMessage(int subId, Uri contentUri, String locationUrl, Bundle configOverrides, PendingIntent sentIntent, long messageId) {
        IMms iMms;
        try {
            if (IMms.Stub.asInterface(ServiceManager.getService("imms")) != null) {
                iMms = IMms.Stub.asInterface(ServiceManager.getService("imms"));
            } else {
                iMms = IMms.Stub.asInterface(ServiceManager.getService("vimms"));
            }
            if (iMms == null) {
                return;
            }
            String currentPackageName = ActivityThread.currentPackageName();
            try {
                iMms.sendMessage(subId, -10000, currentPackageName, contentUri, locationUrl, configOverrides, sentIntent, messageId, this.mContext.getAttributionTag());
            } catch (RemoteException e) {
            }
        } catch (RemoteException e2) {
        }
    }

    public void downloadMultimediaMessage(int subId, String locationUrl, Uri contentUri, Bundle configOverrides, PendingIntent downloadedIntent, long messageId) {
        try {
            IMms iMms = IMms.Stub.asInterface(ServiceManager.getService("imms"));
            if (iMms == null) {
                return;
            }
            try {
                iMms.downloadMessage(subId, -10000, ActivityThread.currentPackageName(), locationUrl, contentUri, configOverrides, downloadedIntent, messageId, this.mContext.getAttributionTag());
            } catch (RemoteException e) {
            }
        } catch (RemoteException e2) {
        }
    }
}
