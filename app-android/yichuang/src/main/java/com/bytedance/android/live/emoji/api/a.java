package com.bytedance.android.live.emoji.api;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.widget.EditText;
import com.bytedance.android.live.base.IService;
import java.util.List;

/* compiled from: IEmojiService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface a extends IService {
    EditText createEmojiEditText(Context context, int i);

    View createEmojiSelectPanel(Context context, boolean z, int i, com.bytedance.android.live.emoji.api.a_.a aVar);

    Spannable parseEmoji(Spannable spannable, int i);

    List<com.bytedance.android.live.emoji.api.b.a> parseEmojiIndexList(CharSequence charSequence);

    SpannableString parseEmojiWithFontSize(Context context, CharSequence charSequence, float f, boolean z);
}
