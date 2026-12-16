package com.apmplus.sdk.cloudmessage.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: HttpResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public int f913a;

    /* renamed from: b, reason: collision with root package name */
    public Map<String, String> f914b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f915c;

    public d(int i, byte[] bArr) {
        this.f913a = i;
        this.f915c = bArr;
    }

    public d(int i, Map<String, String> map, byte[] bArr) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        this.f913a = i;
        this.f914b = map2;
        this.f915c = bArr;
    }
}
