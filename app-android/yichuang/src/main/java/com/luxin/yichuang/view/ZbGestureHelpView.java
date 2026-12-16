package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import f.r.a.p.g;
import f.w.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbGestureHelpView extends RelativeLayout {
    public b a;

    @BindView(R.id.tv_foreground)
    public TextView tvForeground;

    @BindView(R.id.tv_help)
    public TextView tvHelp;

    @BindView(R.id.view_state)
    public View viewState;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ZbGestureHelpView.this.a.a();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a();
    }

    public ZbGestureHelpView(Context context) {
        this(context, null);
    }

    @OnClick({R.id.tv_know, R.id.tv_help})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364870) {
            f.r.a.p.h0.a.b(getContext(), "gesture_use_course");
        } else {
            if (id != 2131364940) {
                return;
            }
            setVisibility(8);
            if (this.a != null) {
                postDelayed(new a(), 200L);
            }
        }
    }

    public void setIKnowCallBack(b bVar) {
        this.a = bVar;
    }

    public ZbGestureHelpView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZbGestureHelpView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_zb_gesture_help, (ViewGroup) this, true));
        this.viewState.getLayoutParams().height = c.z();
        g.a(this.tvHelp);
        this.tvHelp.setText(f.r.a.b.a.a("gesture_use_course"));
    }
}
