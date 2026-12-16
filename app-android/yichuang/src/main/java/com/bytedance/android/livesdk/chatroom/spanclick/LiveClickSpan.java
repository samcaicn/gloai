package com.bytedance.android.livesdk.chatroom.spanclick;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveClickSpan.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0017B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/spanclick/LiveClickSpan;", "Landroid/text/style/ClickableSpan;", "payload", "", "(Ljava/lang/Object;)V", "listener", "Lcom/bytedance/android/livesdk/chatroom/spanclick/LiveClickSpan$OnClickListener;", "getListener", "()Lcom/bytedance/android/livesdk/chatroom/spanclick/LiveClickSpan$OnClickListener;", "setListener", "(Lcom/bytedance/android/livesdk/chatroom/spanclick/LiveClickSpan$OnClickListener;)V", "getPayload", "()Ljava/lang/Object;", "onClick", "", "widget", "Landroid/view/View;", "performClick", "", "view", "updateDrawState", "ds", "Landroid/text/TextPaint;", "OnClickListener", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.k.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveClickSpan extends ClickableSpan {
    private final Object a;

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        l.d(widget, "widget");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds) {
        l.d(ds, "ds");
    }

    public LiveClickSpan(Object obj) {
        this.a = obj;
    }
}
