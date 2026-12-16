package com.bytedance.android.live.network.a;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializer;

/* compiled from: AbsJsonDeserializer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a<T> implements JsonDeserializer<T> {
    protected Gson a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Gson gson) {
        this.a = gson;
    }
}
