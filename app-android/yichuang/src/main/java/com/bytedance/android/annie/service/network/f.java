package com.bytedance.android.annie.service.network;

import android.util.Pair;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.util.List;

/* compiled from: AnnieResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private String f1833a;

    /* renamed from: b, reason: collision with root package name */
    private int f1834b;

    /* renamed from: c, reason: collision with root package name */
    private List<Pair<String, String>> f1835c;
    private String d;
    private byte[] e;
    private InputStream f;
    private String g;
    private int h;

    public String a() {
        return this.g;
    }

    public f a(String str) {
        this.g = str;
        return this;
    }

    public String b(String str) {
        for (int i = 0; i < this.f1835c.size(); i++) {
            if (str.equalsIgnoreCase((String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.f1835c.get(i), Pair.class, "com.byted.broadcast.lite")).first, String.class, "com.byted.broadcast.lite"))) {
                return (String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.f1835c.get(i), Pair.class, "com.byted.broadcast.lite")).second, String.class, "com.byted.broadcast.lite");
            }
        }
        return null;
    }

    public f c(String str) {
        this.d = str;
        return this;
    }

    public f d(String str) {
        this.f1833a = str;
        return this;
    }

    public int b() {
        return this.f1834b;
    }

    public f a(int i) {
        this.f1834b = i;
        return this;
    }

    public List<Pair<String, String>> c() {
        return this.f1835c;
    }

    public f a(List<Pair<String, String>> list) {
        this.f1835c = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        return this;
    }

    public byte[] d() {
        return this.e;
    }

    public f a(byte[] bArr) {
        this.e = bArr;
        return this;
    }

    public InputStream e() {
        return this.f;
    }

    public f a(InputStream inputStream) {
        this.f = inputStream;
        return this;
    }

    public int f() {
        return this.h;
    }
}
