package com.bytedance.android.live.emoji.b_;

import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import com.bytedance.android.live.emoji.api.IAwemeEmojiProxy;
import com.bytedance.android.live.emoji.utils.c;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.business.IHostEmoji;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: HostParseEngine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements b {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f4181a = Pattern.compile("\\[[a-zA-Z0-9\\u4e00-\\u9fa5]+\\]");

    @Override // com.bytedance.android.live.emoji.b_.b
    public List<com.bytedance.android.live.emoji.api.b.a> a(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        Matcher matcher = f4181a.matcher(charSequence2);
        while (matcher.find()) {
            String group = matcher.group();
            int start = matcher.start();
            int end = matcher.end();
            Drawable realDrawable = e.a(IAwemeEmojiProxy.class) != null ? ((IAwemeEmojiProxy) ZeusTransformUtils.preCheckCast(e.a(IAwemeEmojiProxy.class), IAwemeEmojiProxy.class, "com.byted.broadcast.lite")).getRealDrawable(group) : null;
            if (realDrawable != null) {
                arrayList.add(new com.bytedance.android.live.emoji.api.b.a(realDrawable, start, end));
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.live.emoji.b_.b
    public Spannable a(Spannable spannable, int i) {
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        Iterator<com.bytedance.android.live.emoji.api.b.a> it = a(spannable2).iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.emoji.api.b.a aVar = (com.bytedance.android.live.emoji.api.b.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.emoji.api.b.a.class, "com.byted.broadcast.lite");
            Drawable a2 = aVar.a();
            if (a2 != null) {
                a(spannable2, a2, aVar.b(), aVar.c(), i, i, null);
            }
        }
        return spannable2;
    }

    @Override // com.bytedance.android.live.emoji.b_.b
    public SpannableString a(CharSequence charSequence, float f, boolean z) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence2 == null) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(charSequence2, Spannable.class)) {
            Spannable spannable = (Spannable) ZeusTransformUtils.preCheckCast(charSequence2, Spannable.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.emoji.h.a[] aVarArr = (com.bytedance.android.live.emoji.h.a[]) spannable.getSpans(0, charSequence2.length(), com.bytedance.android.live.emoji.h.a.class);
            if (aVarArr != null && aVarArr.length > 0) {
                for (com.bytedance.android.live.emoji.h.a aVar : aVarArr) {
                    spannable.removeSpan(aVar);
                }
            }
        }
        SpannableString valueOf = SpannableString.valueOf(charSequence2);
        Matcher matcher = f4181a.matcher(charSequence2);
        while (matcher.find()) {
            String group = matcher.group();
            int start = matcher.start();
            int end = matcher.end();
            Drawable realDrawable = ((IHostEmoji) ZeusTransformUtils.preCheckCast(e.a(IHostEmoji.class), IHostEmoji.class, "com.byted.broadcast.lite")).getRealDrawable(group);
            if (realDrawable != null) {
                a(valueOf, realDrawable, start, end, (int) (c.a(f, realDrawable, z) + 0.5f), (int) (c.a(f, z) + 0.5f), String.valueOf(charSequence2.subSequence(start, end)));
            }
        }
        return valueOf;
    }

    private Spannable a(Spannable spannable, Drawable drawable, int i, int i2, int i3, int i4, String str) {
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        if (drawable != null && spannable2 != null && spannable2.length() != 0 && i >= 0 && i <= spannable2.length() && i <= i2) {
            drawable.setBounds(0, 0, i3, i4);
            com.bytedance.android.live.emoji.h.a aVar = new com.bytedance.android.live.emoji.h.a(drawable);
            aVar.a(2);
            aVar.b(2);
            aVar.a(i, i2);
            aVar.a(str);
            spannable2.setSpan(aVar, i, i2, 33);
        }
        return spannable2;
    }
}
