package com.bytedance.android.live.emoji;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.widget.EditText;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class EmojiService implements com.bytedance.android.live.emoji.api.a {
    public EmojiService() {
        com.bytedance.android.live.m.e.a(com.bytedance.android.live.emoji.api.a_.class, this);
    }

    @Override // com.bytedance.android.live.emoji.api.a
    public View createEmojiSelectPanel(Context context, boolean z, int i, com.bytedance.android.live.emoji.api.a_.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.emoji.api.a_.a aVar2 = (com.bytedance.android.live.emoji.api.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.emoji.api.a_.a.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.emoji.h.c cVar = new com.bytedance.android.live.emoji.h.c(context2);
        cVar.setOnEmojiSelectListener(aVar2);
        cVar.a(z, i);
        return cVar;
    }

    @Override // com.bytedance.android.live.emoji.api.a
    public EditText createEmojiEditText(Context context, int i) {
        com.bytedance.android.live.emoji.h.b bVar = new com.bytedance.android.live.emoji.h.b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        bVar.setTextEmojiSize(i);
        return bVar;
    }

    @Override // com.bytedance.android.live.emoji.api.a
    public SpannableString parseEmojiWithFontSize(Context context, CharSequence charSequence, float f, boolean z) {
        return a.a().a((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"), f, z);
    }

    @Override // com.bytedance.android.live.emoji.api.a
    public Spannable parseEmoji(Spannable spannable, int i) {
        return a.a().a((Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite"), i);
    }

    @Override // com.bytedance.android.live.emoji.api.a
    public List<com.bytedance.android.live.emoji.api.b.a> parseEmojiIndexList(CharSequence charSequence) {
        return a.a().a((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"));
    }

    public String getStringForMaxLength(String str, int i) {
        Iterator<com.bytedance.android.live.emoji.api.b.a> it = parseEmojiIndexList(str).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.bytedance.android.live.emoji.api.b.a aVar = (com.bytedance.android.live.emoji.api.b.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.emoji.api.b.a.class, "com.byted.broadcast.lite");
            if (aVar.c() > i && i >= aVar.b()) {
                i = aVar.b();
                break;
            }
        }
        return str.substring(0, Math.min(i, str.length()));
    }
}
