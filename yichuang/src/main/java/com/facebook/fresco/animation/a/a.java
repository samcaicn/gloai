package com.facebook.fresco.animation.a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import javax.annotation.Nullable;

/* compiled from: AnimationBackend.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface a extends d {
    void a(int i);

    void a(@Nullable ColorFilter colorFilter);

    void a(Rect rect);

    boolean a(Drawable drawable, Canvas canvas, int i);

    int b();

    boolean b(int i);

    int c();

    void d();
}
