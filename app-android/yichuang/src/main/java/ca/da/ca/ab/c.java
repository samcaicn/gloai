package ca.da.ca.ab;

import ca.da.ca.ab.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UserProfileReporter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f298a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f299b;

    public c(e eVar, int i) {
        this.f299b = eVar;
        this.f298a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = this.f299b.d;
        if (aVar != null) {
            ((b.a) ZeusTransformUtils.preCheckCast(aVar, b.a.class, "com.byted.broadcast.lite")).a(this.f298a);
        }
    }
}
