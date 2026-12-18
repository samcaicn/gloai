package com.luxin.yichuang.view.controller;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import glide.r_.a.p.e0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerCjJpView extends LinearLayout {

    @BindView(R.id.ll_jp_view)
    public LinearLayout llJpView;

    @BindView(R.id.rl_pop_save_tc)
    public RelativeLayout rlPopSaveTc;

    public ControllerCjJpView(@NonNull Context context) {
        this(context, null);
    }

    public final void a(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    @OnClick({R.id.tv_th_cur_cj, R.id.tv_th_cur_cjz, R.id.tv_set_new_cj, R.id.tv_set_new_cj_copy, R.id.tv_close_jp, R.id.tv_use_to, R.id.tv_no_use_to})
    public void onClick(View view) {
        e0.a(getContext(), 90);
        switch (view.getId()) {
            case R.id.tv_close_jp /* 2131364619 */:
                setVisibility(8);
                return;
            case R.id.tv_no_use_to /* 2131365089 */:
                this.llJpView.setVisibility(0);
                this.rlPopSaveTc.setVisibility(8);
                return;
            case R.id.tv_set_new_cj /* 2131365346 */:
                a(926);
                return;
            case R.id.tv_set_new_cj_copy /* 2131365347 */:
                a(925);
                return;
            case R.id.tv_th_cur_cj /* 2131365497 */:
                a(924);
                return;
            case R.id.tv_th_cur_cjz /* 2131365498 */:
                this.llJpView.setVisibility(8);
                this.rlPopSaveTc.setVisibility(0);
                return;
            case R.id.tv_use_to /* 2131365579 */:
                this.llJpView.setVisibility(0);
                this.rlPopSaveTc.setVisibility(8);
                a(928);
                return;
            default:
                return;
        }
    }

    public ControllerCjJpView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerCjJpView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_cj_jp, (ViewGroup) this, true));
    }
}
