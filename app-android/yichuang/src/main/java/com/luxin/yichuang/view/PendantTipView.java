package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import f.w.a.m.i;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantTipView extends RelativeLayout {
    public PendantTipView(Context context) {
        this(context, null);
    }

    @OnClick({R.id.tv_know, R.id.tv_know_no_tip})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_know /* 2131364940 */:
                setVisibility(8);
                return;
            case R.id.tv_know_no_tip /* 2131364941 */:
                i.k("key_show_pendant_tip_num", 3);
                setVisibility(8);
                return;
            default:
                return;
        }
    }

    public PendantTipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PendantTipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_pendant_tip, (ViewGroup) this, true));
    }
}
