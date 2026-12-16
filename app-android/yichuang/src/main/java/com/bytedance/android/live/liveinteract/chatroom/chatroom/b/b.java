package com.bytedance.android.live.liveinteract.chatroom.chatroom.b;

import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VideoTalkLayoutManagerV2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    private float f4585b;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private boolean i;

    /* renamed from: a, reason: collision with root package name */
    private float f4584a = 0.2388f;

    /* renamed from: c, reason: collision with root package name */
    private float f4586c = an.c(48.0f);

    public b(int i, int i2, int i3, boolean z) {
        this.f4585b = an.c(((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.VIDEO_TALK_MARGIN_TOP.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
        this.i = z;
        this.g = i3;
        this.f = i2;
        if (z) {
            int b2 = (int) (this.f4584a * an.b());
            this.e = (int) (this.f4584a * 6.0f * an.b());
            this.d = an.b() - b2;
            this.h = i;
            float f = this.e;
            float f2 = i;
            float f3 = this.f4585b;
            float f4 = this.f4586c;
            if (f > (f2 - f3) - f4) {
                int i4 = (int) ((f2 - f3) - f4);
                this.e = i4;
                this.d = (i4 * 9) / 16;
                return;
            }
            return;
        }
        float c2 = an.c(((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.VIDEO_TALK_MARGIN_TOP.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() - 17);
        this.f4585b = c2;
        int i5 = (int) (((i - this.f4586c) - c2) / 0.7375f);
        this.e = i5;
        this.d = (i5 * this.f) / this.g;
    }

    public int a() {
        if (this.i) {
            return this.e / 6;
        }
        return (int) (this.d * 0.21850002f);
    }

    public int b() {
        if (this.i) {
            return this.e / 6;
        }
        return (int) (this.e * 0.12291667f);
    }

    public int c() {
        if (this.i) {
            return this.e;
        }
        return (int) (this.e * 0.7375f);
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.d;
    }

    public int f() {
        int min = Math.min(an.b(), an.a());
        if (this.i) {
            min -= a();
        }
        int i = this.d;
        if (min <= i) {
            return 0;
        }
        return (min - i) / 2;
    }

    public int g() {
        if (this.i) {
            return (this.h - this.e) - ((int) this.f4585b);
        }
        return an.a(48.0f);
    }
}
