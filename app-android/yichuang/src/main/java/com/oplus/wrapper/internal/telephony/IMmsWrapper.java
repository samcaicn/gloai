package com.oplus.wrapper.internal.telephony;

import android.app.PendingIntent;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.android.internal.telephony.IMms;
import com.oplus.wrapper.os.ServiceManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class IMmsWrapper {
    private static final String TAG = "IMmsWrapper";
    private ImMmsCallback mWrapper = null;
    private IMms.Stub mStub = new IMms.Stub() { // from class: com.oplus.wrapper.internal.telephony.IMmsWrapper.1
        public void sendMessage(int i, int callingUser, String s, Uri uri, String s1, Bundle bundle, PendingIntent pendingIntent, long l, String s2) throws RemoteException {
            if (IMmsWrapper.this.mWrapper != null) {
                IMmsWrapper.this.mWrapper.sendMessage(i, s, uri, s1, bundle, pendingIntent, l, s2);
            } else {
                Log.e(IMmsWrapper.TAG, "mWrapper is null");
            }
        }

        public void downloadMessage(int i, int callingUser, String s, String s1, Uri uri, Bundle bundle, PendingIntent pendingIntent, long l, String s2) throws RemoteException {
            if (IMmsWrapper.this.mWrapper != null) {
                IMmsWrapper.this.mWrapper.downloadMessage(i, s, s1, uri, bundle, pendingIntent, l, s2);
            } else {
                Log.e(IMmsWrapper.TAG, "mWrapper is null or message content is empty");
            }
        }

        public Uri importTextMessage(String s, String s1, int i, String s2, long l, boolean b, boolean b1) throws RemoteException {
            if (IMmsWrapper.this.mWrapper != null) {
                return IMmsWrapper.this.mWrapper.importTextMessage(s, s1, i, s2, l, b, b1);
            }
            Log.e(IMmsWrapper.TAG, "mWrapper is null or message content is empty");
            return null;
        }

        public Uri importMultimediaMessage(int callingUser, String s, Uri uri, String s1, long l, boolean b, boolean b1) throws RemoteException {
            if (IMmsWrapper.this.mWrapper != null) {
                return IMmsWrapper.this.mWrapper.importMultimediaMessage(s, uri, s1, l, b, b1);
            }
            Log.e(IMmsWrapper.TAG, "mWrapper is null or message content is empty");
            return null;
        }

        public boolean deleteStoredMessage(String s, Uri uri) throws RemoteException {
            if (IMmsWrapper.this.mWrapper != null) {
                return IMmsWrapper.this.mWrapper.deleteStoredMessage(s, uri);
            }
            Log.e(IMmsWrapper.TAG, "mWrapper is null or message id is empty");
            return false;
        }

        public boolean deleteStoredConversation(String s, long l) throws RemoteException {
            if (IMmsWrapper.this.mWrapper != null) {
                return IMmsWrapper.this.mWrapper.deleteStoredConversation(s, l);
            }
            Log.e(IMmsWrapper.TAG, "mWrapper is null or message id is empty");
            return false;
        }

        public boolean updateStoredMessageStatus(String s, Uri uri, ContentValues contentValues) throws RemoteException {
            if (IMmsWrapper.this.mWrapper != null) {
                return IMmsWrapper.this.mWrapper.updateStoredMessageStatus(s, uri, contentValues);
            }
            Log.e(IMmsWrapper.TAG, "mWrapper is null or message id is empty");
            return false;
        }

        public boolean archiveStoredConversation(String s, long l, boolean b) throws RemoteException {
            if (IMmsWrapper.this.mWrapper != null) {
                return IMmsWrapper.this.mWrapper.archiveStoredConversation(s, l, b);
            }
            Log.e(IMmsWrapper.TAG, "mWrapper is null or message id is empty");
            return false;
        }

        public Uri addTextMessageDraft(String s, String s1, String s2) throws RemoteException {
            if (IMmsWrapper.this.mWrapper != null) {
                return IMmsWrapper.this.mWrapper.addTextMessageDraft(s, s1, s2);
            }
            Log.e(IMmsWrapper.TAG, "mWrapper is null or message id is empty");
            return null;
        }

        public Uri addMultimediaMessageDraft(int callingUser, String s, Uri uri) throws RemoteException {
            if (IMmsWrapper.this.mWrapper != null) {
                return IMmsWrapper.this.mWrapper.addMultimediaMessageDraft(s, uri);
            }
            Log.e(IMmsWrapper.TAG, "mWrapper is null or message id is empty");
            return null;
        }

        public void sendStoredMessage(int i, String s, Uri uri, Bundle bundle, PendingIntent pendingIntent) throws RemoteException {
            if (IMmsWrapper.this.mWrapper != null) {
                IMmsWrapper.this.mWrapper.sendStoredMessage(i, s, uri, bundle, pendingIntent);
            } else {
                Log.e(IMmsWrapper.TAG, "mWrapper is null or message id is empty");
            }
        }

        public void setAutoPersisting(String s, boolean b) throws RemoteException {
            if (IMmsWrapper.this.mWrapper != null) {
                IMmsWrapper.this.mWrapper.setAutoPersisting(s, b);
            } else {
                Log.e(IMmsWrapper.TAG, "mWrapper is null or message id is empty");
            }
        }

        public boolean getAutoPersisting() throws RemoteException {
            if (IMmsWrapper.this.mWrapper != null) {
                return IMmsWrapper.this.mWrapper.getAutoPersisting();
            }
            Log.e(IMmsWrapper.TAG, "mWrapper is null or message id is empty");
            return false;
        }
    };

    public void addService(String serviceName, ImMmsCallback callback) {
        IMms iMms = IMms.Stub.asInterface(ServiceManager.getService("imms"));
        if (iMms == null) {
            Log.i(TAG, "add Virtual mms Service");
            ServiceManager.addService(serviceName, this.mStub);
            this.mWrapper = callback;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ImMmsCallback {
        default void sendMessage(int i, String s, Uri uri, String s1, Bundle bundle, PendingIntent pendingIntent, long l, String s2) {
        }

        default void downloadMessage(int i, String s, String s1, Uri uri, Bundle bundle, PendingIntent pendingIntent, long l, String s2) {
        }

        default Uri importTextMessage(String s, String s1, int i, String s2, long l, boolean b, boolean b1) {
            return null;
        }

        default Uri importMultimediaMessage(String s, Uri uri, String s1, long l, boolean b, boolean b1) {
            return null;
        }

        default boolean deleteStoredMessage(String s, Uri uri) {
            return false;
        }

        default boolean deleteStoredConversation(String s, long l) {
            return false;
        }

        default boolean updateStoredMessageStatus(String s, Uri uri, ContentValues contentValues) {
            return false;
        }

        default boolean archiveStoredConversation(String s, long l, boolean b) {
            return false;
        }

        default Uri addTextMessageDraft(String s, String s1, String s2) {
            return null;
        }

        default Uri addMultimediaMessageDraft(String s, Uri uri) {
            return null;
        }

        default void sendStoredMessage(int i, String s, Uri uri, Bundle bundle, PendingIntent pendingIntent) {
        }

        default void setAutoPersisting(String s, boolean b) {
        }

        default boolean getAutoPersisting() {
            return false;
        }
    }
}
