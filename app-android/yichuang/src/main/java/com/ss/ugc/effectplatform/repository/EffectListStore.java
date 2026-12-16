package com.ss.ugc.effectplatform.repository;

import c.a.b.b;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.effectplatform.model.EffectChannelResponse;
import kotlin.Metadata;

/* compiled from: EffectListStore.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/ss/ugc/effectplatform/repository/EffectListStore;", "", "()V", "currentEffectList", "Lbytekn/foundation/concurrent/SharedReference;", "Lcom/ss/ugc/effectplatform/model/EffectChannelResponse;", "getCurrentEffectList", "()Lbytekn/foundation/concurrent/SharedReference;", "setCurrentEffectList", "(Lbytekn/foundation/concurrent/SharedReference;)V", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.i.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectListStore {
    private b<EffectChannelResponse> a = new b<>(new EffectChannelResponse(null, null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, null));

    public final b<EffectChannelResponse> a() {
        return this.a;
    }
}
