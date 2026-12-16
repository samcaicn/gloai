package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.pop.SelPreViewPop;
import f.w.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbPreviewView extends RelativeLayout {
    public SelPreViewPop a;

    @BindView(R.id.iv_bottom)
    public ImageView ivBottom;

    @BindView(R.id.iv_top)
    public ImageView ivTop;

    @BindView(R.id.tv_sel_dy_or_ks)
    public TextView tvSelDyOrKs;

    @BindView(R.id.view_state)
    public View viewState;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements SelPreViewPop.a {
        public a() {
        }

        @Override // com.luxin.yichuang.pop.SelPreViewPop.a
        public void a(String str) {
            ZbPreviewView.this.tvSelDyOrKs.setText(str);
            ZbPreviewView.this.a.f0(str);
            str.hashCode();
            if (str.equals("快手")) {
                ZbPreviewView.this.ivTop.setImageResource(R.drawable.img_zb_preview_ks_top);
                ZbPreviewView.this.ivBottom.setImageResource(R.drawable.img_zb_preview_ks_bottom);
            } else if (str.equals("抖音")) {
                ZbPreviewView.this.ivTop.setImageResource(R.drawable.img_zb_preview_dy_top);
                ZbPreviewView.this.ivBottom.setImageResource(R.drawable.img_zb_preview_dy_bottom);
            }
        }
    }

    public ZbPreviewView(Context context) {
        this(context, null);
    }

    @OnClick({R.id.tv_sel_dy_or_ks, R.id.iv_close_preview})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362407) {
            setVisibility(8);
            return;
        }
        if (id != 2131365319) {
            return;
        }
        if (this.a == null) {
            SelPreViewPop selPreViewPop = new SelPreViewPop(getContext());
            this.a = selPreViewPop;
            selPreViewPop.f0(this.tvSelDyOrKs.getText().toString());
        }
        this.a.e0(new a());
        this.a.a0();
    }

    public ZbPreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZbPreviewView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_zb_preview_layout, (ViewGroup) this, true));
        this.viewState.getLayoutParams().height = c.z();
    }
}
