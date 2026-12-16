package com.android.internal.inputmethod;

import android.content.Context;
import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IEditableInputConnectionExt {
    default void init(Context context) {
    }

    default void handleSendKeyEvent(TextView textView, KeyEvent keyEvent) {
    }
}
