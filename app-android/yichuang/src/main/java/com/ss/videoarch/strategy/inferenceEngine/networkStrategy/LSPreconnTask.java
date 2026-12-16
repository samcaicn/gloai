package com.ss.videoarch.strategy.inferenceEngine.networkStrategy;

import com.ss.videoarch.strategy.utils.JNINamespace;
import com.volcengine.zeus.transform.ZeusTransformUtils;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class LSPreconnTask implements Runnable {
    private String a;
    private String b;
    private String c;

    /* renamed from: d, reason: collision with root package name */
    private int f1375d;

    /* renamed from: e, reason: collision with root package name */
    private a f1376e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(String str, String str2, int i);
    }

    private native int nativeConnect(String str, String str2, int i, String str3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public LSPreconnTask(a aVar, String str, String str2, int i, String str3) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.a = "";
        this.b = "";
        this.c = "";
        this.f1375d = -1;
        this.f1376e = null;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.f1375d = i;
        this.f1376e = aVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        int nativeConnect = nativeConnect(this.a, this.b, this.f1375d, this.c);
        a aVar = this.f1376e;
        if (aVar != null) {
            aVar.a(this.a, this.b, nativeConnect);
        }
    }
}
