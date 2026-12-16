package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.producers.s;
import java.util.Map;
import javax.annotation.Nullable;

/* compiled from: BaseNetworkFetcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class c<FETCH_STATE extends s> implements af<FETCH_STATE> {
    @Override // com.facebook.imagepipeline.producers.af
    @Nullable
    public Map<String, String> a(FETCH_STATE fetch_state, int i) {
        return null;
    }

    @Override // com.facebook.imagepipeline.producers.af
    public boolean a(FETCH_STATE fetch_state) {
        return true;
    }

    @Override // com.facebook.imagepipeline.producers.af
    public void b(FETCH_STATE fetch_state, int i) {
    }
}
