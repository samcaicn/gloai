package com.bytedance.android.livesdk.chatroom.miniapp.views;

import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: RoundedLayoutOutlineProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends ViewOutlineProvider {
    private float a;
    private int b;
    private int c;

    public a(float f, int i, int i2) {
        this.a = f;
        this.b = i;
        this.c = i2;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        outline.setRoundRect(new Rect(0, 0, this.b, this.c), this.a);
    }
}
