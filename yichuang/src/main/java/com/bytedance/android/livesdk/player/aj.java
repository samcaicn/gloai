package com.bytedance.android.livesdk.player;

import javax.annotation.Nullable;
import org.json.JSONObject;

/* compiled from: RoomExitReasonEntity.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class aj {
    public int a;

    @Nullable
    public String b;

    @Nullable
    public JSONObject c;
    public long d;
    public int e = 0;

    public aj(int i, @Nullable String str, @Nullable JSONObject jSONObject, long j) {
        this.a = i;
        this.b = str;
        this.c = jSONObject;
        this.d = j;
    }

    public aj(int i, @Nullable String str, long j) {
        this.a = i;
        this.b = str;
        this.d = j;
    }

    public boolean a() {
        int i = this.a;
        return i == 102 || i == 122 || i == 124 || i == 105 || i == 106 || i == 108 || i == 109;
    }
}
