package com.six.meishelibrary.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MsTouchStateTextView extends AppCompatTextView {
    public b a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnTouchListener {
        public final /* synthetic */ View.OnTouchListener a;

        public a(View.OnTouchListener onTouchListener) {
            this.a = onTouchListener;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            MsTouchStateTextView.this.setState(motionEvent);
            boolean onTouch = this.a.onTouch(view, motionEvent);
            return (onTouch || MsTouchStateTextView.this.a == null) ? onTouch : MsTouchStateTextView.this.a.onTouch(view, motionEvent);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        boolean onTouch(View view, MotionEvent motionEvent);
    }

    public MsTouchStateTextView(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setState(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            setSelected(true);
        } else if (action == 1 || action == 3) {
            setSelected(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        setState(motionEvent);
        b bVar = this.a;
        if (bVar != null) {
            return bVar.onTouch(this, motionEvent);
        }
        return super/*android.widget.TextView*/.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        super/*android.widget.TextView*/.setOnTouchListener(new a(onTouchListener));
    }

    public void setOnTouchStateListener(b bVar) {
        this.a = bVar;
    }

    public MsTouchStateTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MsTouchStateTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
