package com.bytedance.android.live.emoji;

import android.text.Spannable;
import android.text.SpannableString;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: EmojiManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static a f4171a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.android.live.emoji.d.b f4172b = new com.bytedance.android.live.emoji.d.a();

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.android.live.emoji.b_.b f4173c = new com.bytedance.android.live.emoji.b_.a();

    private a() {
    }

    public static a a() {
        if (f4171a == null) {
            f4171a = new a();
        }
        return f4171a;
    }

    public List<com.bytedance.android.live.base.model.d_.a> b() {
        return this.f4172b.a();
    }

    public Spannable a(Spannable spannable, int i) {
        return this.f4173c.a((Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite"), i);
    }

    public List<com.bytedance.android.live.emoji.api.b.a> a(CharSequence charSequence) {
        return this.f4173c.a((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"));
    }

    public SpannableString a(CharSequence charSequence, float f, boolean z) {
        return this.f4173c.a((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"), f, z);
    }
}
