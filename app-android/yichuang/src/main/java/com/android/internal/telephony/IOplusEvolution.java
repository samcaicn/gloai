package com.android.internal.telephony;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.android.internal.telephony.IOplusEvoAudio;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusEvolution extends IOplusCommonFeature {
    public static final IOplusEvolution DEFAULT = new IOplusEvolution() { // from class: com.android.internal.telephony.IOplusEvolution.1
    };

    default android.telecom.Connection getEvolutionConnection(Bundle bundle) {
        return null;
    }

    default android.telecom.Connection placeEvolutionCall(Uri uri, Bundle bundle) {
        return null;
    }

    default void publishService() {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusEvolution;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default IOplusEvoAudio createEvoAudioEngine(Context context, IOplusEvoAudio.AudioDataListener audioDataListener) {
        return IOplusEvoAudio.DEFAULT;
    }
}
