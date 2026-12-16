package com.bytedance.android.live.textmessage.ui;

import android.os.SystemClock;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.TextView;
import com.bytedance.android.livesdk.chatroom.ui.af;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LongClickLinkMovementMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends LinkMovementMethod {
    private static a c;
    private final long a = ViewConfiguration.getLongPressTimeout();
    private long b;

    private a() {
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
        int action = motionEvent.getAction();
        if (action == 1 || action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int totalPaddingLeft = x - textView.getTotalPaddingLeft();
            int totalPaddingTop = y - textView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + textView.getScrollX();
            int scrollY = totalPaddingTop + textView.getScrollY();
            Layout layout = textView.getLayout();
            try {
                int lineForVertical = layout.getLineForVertical(scrollY);
                if (lineForVertical >= layout.getLineCount()) {
                    Logger.e("LongClickLinkMovementMethod", "line is out of bounds! line=" + lineForVertical + "lineCount =" + layout.getLineCount());
                    return false;
                }
                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, scrollX);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable2.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    if (action == 1) {
                        if (!ZeusTransformUtils.instanceOf(clickableSpanArr[0], af.class)) {
                            clickableSpanArr[0].onClick(textView);
                        } else if (this.b > 0 && SystemClock.elapsedRealtime() - this.b >= this.a) {
                            ((af) ZeusTransformUtils.preCheckCast(clickableSpanArr[0], af.class, "com.byted.broadcast.lite")).a(textView);
                        } else {
                            clickableSpanArr[0].onClick(textView);
                        }
                        this.b = 0L;
                    } else if (action == 0) {
                        Selection.setSelection(spannable2, spannable2.getSpanStart(clickableSpanArr[0]), spannable2.getSpanEnd(clickableSpanArr[0]));
                        this.b = SystemClock.elapsedRealtime();
                    }
                    return true;
                }
                Selection.removeSelection(spannable2);
            } catch (Exception e) {
                e.printStackTrace();
                Logger.e("LongClickLinkMovementMethod", e.getMessage());
                return false;
            }
        }
        return super.onTouchEvent(textView, spannable2, motionEvent);
    }

    public static a a() {
        if (c == null) {
            c = new a();
        }
        return c;
    }
}
