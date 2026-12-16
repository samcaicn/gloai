package com.android.internal.telephony.data;

import com.android.internal.telephony.data.AccessNetworksManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IAccessNetworksManagerWrapper {
    default void notifyRemoteQualifiedNetworksChanged(List<AccessNetworksManager.QualifiedNetworks> list) {
    }

    default List<AccessNetworksManager.QualifiedNetworks> getQualifiedNetworksList() {
        return new ArrayList();
    }
}
