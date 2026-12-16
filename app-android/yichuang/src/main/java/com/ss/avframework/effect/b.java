package com.ss.avframework.effect;

import android.content.res.AssetManager;
import com.ss.avframework.engine.AudioDeviceModule;

/* compiled from: IVideoEffectProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface b {

    /* compiled from: IVideoEffectProcessor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(int i, int i2, int i3, String str);
    }

    /* compiled from: IVideoEffectProcessor.java */
    /* renamed from: com.ss.avframework.effect.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface InterfaceC0024b {
    }

    /* compiled from: IVideoEffectProcessor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface c {
    }

    int a(AssetManager assetManager);

    int a(Object obj);

    int a(boolean z, String str);

    void a();

    void a(int i, int i2, String str, String str2, boolean z, boolean z2, String str3);

    void a(a aVar);

    void a(c cVar);

    void a(String str);

    void a(boolean z);

    boolean b();

    String c();

    String d();

    AudioDeviceModule.AudioRenderSink e();
}
