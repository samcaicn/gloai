package com.faceunity.fulivedemo.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class TouchStateTextView extends AppCompatTextView {
    private OnTouchStateListener mOnTouchStateListener;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface OnTouchStateListener {
        boolean onTouch(View view, MotionEvent motionEvent);
    }

    public TouchStateTextView(Context context) {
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
        OnTouchStateListener onTouchStateListener = this.mOnTouchStateListener;
        if (onTouchStateListener != null) {
            return onTouchStateListener.onTouch(this, motionEvent);
        }
        return super/*android.widget.TextView*/.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOnTouchListener(final View.OnTouchListener onTouchListener) {
        super/*android.widget.TextView*/.setOnTouchListener(new View.OnTouchListener() { // from class: com.faceunity.fulivedemo.ui.TouchStateTextView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                TouchStateTextView.this.setState(motionEvent);
                boolean onTouch = onTouchListener.onTouch(view, motionEvent);
                return (onTouch || TouchStateTextView.this.mOnTouchStateListener == null) ? onTouch : TouchStateTextView.this.mOnTouchStateListener.onTouch(view, motionEvent);
            }
        });
    }

    public void setOnTouchStateListener(OnTouchStateListener onTouchStateListener) {
        this.mOnTouchStateListener = onTouchStateListener;
    }

    public TouchStateTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TouchStateTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
