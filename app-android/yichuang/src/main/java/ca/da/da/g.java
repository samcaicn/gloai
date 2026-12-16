package ca.da.da;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DrUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f409a;

    public g(Runnable runnable, String str) {
        this.f409a = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f409a.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
