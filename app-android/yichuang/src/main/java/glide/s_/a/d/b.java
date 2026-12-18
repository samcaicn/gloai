package glide.s_.a.d;

import java.util.HashMap;

/* compiled from: NveEffectItem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public boolean f81098a;

    /* renamed from: b, reason: collision with root package name */
    public HashMap<String, Object> f81099b = new HashMap<>();

    public HashMap<String, Object> a() {
        return this.f81099b;
    }

    public boolean b() {
        return this.f81098a;
    }

    public void c() {
        HashMap<String, Object> hashMap = this.f81099b;
        if (hashMap != null) {
            hashMap.clear();
            this.f81099b = null;
        }
    }

    public void d(boolean z) {
        this.f81098a = z;
    }

    public void e(String str, Object obj) {
        this.f81099b.put(str, obj);
    }
}
