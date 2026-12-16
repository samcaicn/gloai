package ca.da.ca.ab;

import ca.da.ca.ab.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UserProfileReporter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f300a;

    public d(e eVar) {
        this.f300a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((b.a) ZeusTransformUtils.preCheckCast(this.f300a.d, b.a.class, "com.byted.broadcast.lite")).a();
    }
}
