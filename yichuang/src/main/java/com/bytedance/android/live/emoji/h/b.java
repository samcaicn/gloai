package com.bytedance.android.live.emoji.h;

import android.content.ClipboardManager;
import android.content.Context;
import android.widget.TextView;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.LiveEditText;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: EmojiEditView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends LiveEditText {

    /* renamed from: c, reason: collision with root package name */
    private int f4206c;

    public b(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.f4206c = an.a(16.0f);
    }

    public void setTextEmojiSize(int i) {
        this.f4206c = i;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(com.bytedance.android.live.emoji.a_.a().a((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"), this.f4206c, false), bufferType);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        ClipboardManager clipboardManager;
        if (i == 16908322 && (clipboardManager = (ClipboardManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("clipboard"), ClipboardManager.class, "com.byted.broadcast.lite")) != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemAt(0) != null && clipboardManager.getPrimaryClip().getItemAt(0).getText() != null) {
            getText().insert(getSelectionStart(), com.bytedance.android.live.emoji.a_.a().a(clipboardManager.getPrimaryClip().getItemAt(0).getText().toString(), this.f4206c, false));
            return true;
        }
        return super.onTextContextMenuItem(i);
    }
}
