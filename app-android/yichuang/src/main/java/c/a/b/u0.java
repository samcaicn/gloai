package c.a.b;

import androidx.camera.core.ImageSaver;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class u0 implements Runnable {
    public final /* synthetic */ ImageSaver a;
    public final /* synthetic */ ImageSaver.SaveError b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f51c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Throwable f52d;

    public /* synthetic */ u0(ImageSaver imageSaver, ImageSaver.SaveError saveError, String str, Throwable th) {
        this.a = imageSaver;
        this.b = saveError;
        this.f51c = str;
        this.f52d = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b, this.f51c, this.f52d);
    }
}
