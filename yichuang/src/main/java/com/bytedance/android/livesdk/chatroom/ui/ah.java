package com.bytedance.android.livesdk.chatroom.ui;

import android.text.TextPaint;
import android.view.View;
import com.bytedance.android.live.base.model.user.User;

/* compiled from: NameClickSpan.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ah extends af {
    private final int a;
    private final User b;
    private final boolean c;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
    }

    public ah(User user, int i, boolean z) {
        this.b = user;
        this.a = i;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.a);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.af
    public void a(View view) {
        if (this.c) {
            onClick(view);
        }
    }
}
