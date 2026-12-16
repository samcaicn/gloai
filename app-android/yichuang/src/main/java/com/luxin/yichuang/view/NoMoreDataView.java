package com.luxin.yichuang.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NoMoreDataView extends FrameLayout {
    public TextView a;

    public NoMoreDataView(@NonNull Context context) {
        super(context);
        this.a = (TextView) LayoutInflater.from(context).inflate(2131558832, this).findViewById(2131365076);
    }

    public void setNoMoreTip(String str) {
        this.a.setText(str);
    }
}
