package com.android.ims;

import com.android.ims.internal.ConferenceParticipant;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_27_039.dex */
public interface IImsCallWrapper {
    default HashMap<String, String> getRestorMap() {
        return new HashMap<>();
    }

    default CopyOnWriteArrayList<ConferenceParticipant> getConferenceParticipants() {
        return new CopyOnWriteArrayList<>();
    }

    default void setShowConfListWithoutCep(boolean showConfListWithoutCep) {
    }
}
