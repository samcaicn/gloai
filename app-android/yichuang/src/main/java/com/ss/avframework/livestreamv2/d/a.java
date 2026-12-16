package com.ss.avframework.livestreamv2.d;

import android.text.TextUtils;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.engine.AudioDeviceModule;

/* compiled from: AudioStrangeVoice.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class a extends com.ss.avframework.effect.a {

    /* renamed from: d, reason: collision with root package name */
    private EffectWrapper f710d;

    /* renamed from: e, reason: collision with root package name */
    private AudioDeviceModule.AudioRenderSink f711e;

    public a(AudioDeviceModule.AudioRenderSink audioRenderSink, EffectWrapper effectWrapper, int i, int i2) {
        this.f710d = effectWrapper;
        this.f711e = audioRenderSink;
    }

    @Override // com.ss.avframework.effect.a
    public void b() {
        super.b();
        if (this.c) {
            this.f711e.a((Boolean) true);
        }
        this.f710d = null;
        this.f711e = null;
    }

    @Override // com.ss.avframework.effect.a
    public int a(String str) {
        EffectWrapper effectWrapper = this.f710d;
        if (effectWrapper == null) {
            return -1;
        }
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        return effectWrapper.b(str);
    }
}
