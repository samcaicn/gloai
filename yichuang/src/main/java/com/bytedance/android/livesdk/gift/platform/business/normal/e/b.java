package com.bytedance.android.livesdk.gift.platform.business.normal.e;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.bb;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: NormalGiftMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends com.bytedance.android.livesdk.gift.platform.business.normal.e.a {
    private int a;
    private long b;
    private int c;
    private int d;
    private ImageModel e;
    private boolean f;
    private String g;
    private String h;
    private Map<String, Long> i;
    private bb j;
    private a k;
    private boolean l;

    /* compiled from: NormalGiftMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        normal,
        group;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public b(long j, long j2) {
        super(j, j2);
        this.a = 1;
        this.b = 0L;
        this.d = 0;
    }

    public int a() {
        return this.a;
    }

    public void a(int i) {
        this.a = i;
    }

    public long b() {
        return this.b;
    }

    public void a(long j) {
        this.b = j;
    }

    public int c() {
        return this.c;
    }

    public void c(int i) {
        this.c = i;
    }

    public int d() {
        return this.d;
    }

    public ImageModel e() {
        return this.e;
    }

    public void a(ImageModel imageModel) {
        this.e = imageModel;
    }

    public boolean f() {
        return this.f;
    }

    public void b(boolean z) {
        this.f = z;
    }

    public String g() {
        return this.g;
    }

    public void b(String str) {
        this.g = str;
    }

    public void c(String str) {
        this.h = str;
    }

    public Map<String, Long> p() {
        return this.i;
    }

    public void a(Map<String, Long> map) {
        this.i = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public bb q() {
        return this.j;
    }

    public void a(bb bbVar) {
        this.j = bbVar;
    }

    public void a(a aVar) {
        this.k = aVar;
    }

    public boolean r() {
        return this.l;
    }

    public void c(boolean z) {
        this.l = z;
    }

    public String s() {
        return l() + "-" + String.valueOf(i()) + "-" + String.valueOf(a());
    }

    public boolean a(b bVar) {
        return (bVar.b() != 0 && bVar.b() == b()) || bVar.c() == (this.c + this.d) + 1 || bVar.r();
    }

    public void b(b bVar) {
        int c = (bVar.c() - c()) - d();
        if (c > 0) {
            this.d += c;
        }
    }

    public void t() {
        if (this.l) {
            this.c += this.d;
            this.d = 0;
        } else {
            this.c++;
            this.d--;
        }
    }
}
