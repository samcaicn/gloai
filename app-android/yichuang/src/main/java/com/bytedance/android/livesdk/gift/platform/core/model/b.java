package com.bytedance.android.livesdk.gift.platform.core.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GiftGroupCount.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {

    @SerializedName("group_count")
    public int a;

    @SerializedName("group_text")
    public String b;
    private boolean c;

    public int a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public boolean c() {
        return this.c;
    }

    public void a(boolean z) {
        this.c = z;
    }

    public boolean equals(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, b.class)) {
            return false;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite");
        return bVar.a() == a() && TextUtils.equals(bVar.b(), b());
    }
}
