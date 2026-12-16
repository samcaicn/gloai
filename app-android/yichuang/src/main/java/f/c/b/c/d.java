package f.c.b.c;

import android.content.Context;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d implements Callable<String> {
    public final /* synthetic */ Context a;
    public final /* synthetic */ HashMap b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f803c;

    public d(c cVar, Context context, HashMap hashMap) {
        this.f803c = cVar;
        this.a = context;
        this.b = hashMap;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String call() {
        String b;
        b = this.f803c.b(this.a, this.b);
        return b;
    }
}
