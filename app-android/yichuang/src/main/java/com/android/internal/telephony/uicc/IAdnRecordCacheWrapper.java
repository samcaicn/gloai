package com.android.internal.telephony.uicc;

import android.os.Message;
import android.util.SparseArray;
import com.android.internal.telephony.gsm.UsimPhoneBookManager;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IAdnRecordCacheWrapper {
    default SparseArray<ArrayList<AdnRecord>> getAdnLikeFiles() {
        return null;
    }

    default SparseArray<ArrayList<Message>> getAdnLikeWaiters() {
        return null;
    }

    default IccFileHandler getIccFileHandler() {
        return null;
    }

    default int getPhoneId() {
        return -1;
    }

    default SparseArray<Message> getUserWriteResponse() {
        return null;
    }

    default UsimPhoneBookManager getUsimPhoneBookManager() {
        return null;
    }

    default void sendErrorResponse(Message message, String str) {
    }

    default void sendErrorResponse(Message message, String str, int i) {
    }

    default void sendToTarget(Message message) {
    }
}
