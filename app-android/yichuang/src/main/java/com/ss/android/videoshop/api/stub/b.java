package com.ss.android.videoshop.api.stub;

import com.ss.android.videoshop.api.h;
import com.ss.android.videoshop.context.VideoContext;

/* compiled from: SimpleScreenOrientationChangeListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b implements h {
    @Override // com.ss.android.videoshop.api.h
    public void a(VideoContext videoContext, com.ss.android.videoshop.fullscreen.a aVar, int i, int i2, boolean z) {
        if (!aVar.o() && z) {
            aVar.a(i, 300L);
        }
    }
}
