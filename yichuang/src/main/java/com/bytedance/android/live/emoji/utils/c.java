package com.bytedance.android.live.emoji.utils;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: EmojiUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static float f4195a;

    /* renamed from: b, reason: collision with root package name */
    private static float f4196b;

    /* renamed from: c, reason: collision with root package name */
    private static int f4197c;

    public static float a() {
        if (f4195a == 0.0f) {
            f4195a = a(16.0f);
        }
        return f4195a;
    }

    public static float b() {
        if (f4196b == 0.0f) {
            f4196b = a(23.0f);
        }
        return f4196b;
    }

    public static int a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static float a(float f, boolean z) {
        return z ? b() + (f - a()) : f;
    }

    public static float a(float f, Drawable drawable, boolean z) {
        return (drawable.getIntrinsicWidth() / (drawable.getIntrinsicHeight() + 0.0f)) * a(f, z);
    }
}
