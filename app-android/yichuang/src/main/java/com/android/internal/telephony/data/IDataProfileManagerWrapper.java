package com.android.internal.telephony.data;

import android.telephony.data.DataProfile;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IDataProfileManagerWrapper {
    default boolean isPreferredDataProfileEmpty() {
        return false;
    }

    default void reset() {
    }

    default void updateDataProfilesExt() {
    }

    default List<DataProfile> getAllDataProfiles() {
        return new ArrayList();
    }
}
