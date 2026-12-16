package com.ss.avframework.codec;

import com.ss.avframework.engine.VideoEncoderFactory;
import com.ss.avframework.utils.g;

/* compiled from: HardwareVideoEncoderFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends VideoEncoderFactory {
    private com.ss.avframework.opengl.b a;

    @Override // com.ss.avframework.engine.VideoEncoderFactory
    public String b() {
        return "video_type=video/avc,video_enable_accelera=true,oes_texture_frame=true:video_type=video/bytevc1,video_enable_accelera=true,oes_texture_frame=true";
    }

    @Override // com.ss.avframework.engine.VideoEncoderFactory, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        com.ss.avframework.opengl.b bVar = this.a;
        this.a = null;
        g.a(bVar);
        super.a();
    }

    @Override // com.ss.avframework.engine.NativeObject
    public void finalize() throws Throwable {
        a();
        super.finalize();
    }
}
