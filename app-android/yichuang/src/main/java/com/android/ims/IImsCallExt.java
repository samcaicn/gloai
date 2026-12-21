package com.android.ims;

import com.android.ims.internal.ConferenceParticipant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_27_039.dex */
public interface IImsCallExt {
    default void removeParticipants(ImsCall imsCall, String[] participants) {
    }

    default void setShowConfListWithoutCep(boolean showConfListWithoutCep) {
    }

    default void setCepPresent(boolean b) {
    }

    default void clearRestorMap() {
    }

    default HashMap<String, String> getRestorMap() {
        return new HashMap<>();
    }

    default void putParticipants(String key, String user) {
    }

    default void updateConferenceParticipantsList(ImsCall curCall, ImsCall bgCall) {
    }

    default void removeLocalParticipants(ImsCall mergeHost, ImsCall mergePeer) {
    }

    default void clearLocalParticipants() {
    }

    default boolean isCEPPresent() {
        return false;
    }

    default List<ConferenceParticipant> getLocalParticipants() {
        return new ArrayList();
    }
}
