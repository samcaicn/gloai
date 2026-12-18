package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import glide.r_.a.d.i;
import glide.r_.a.d.k;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.c;
import q.a.a.l;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class BgVoicePop extends BasePopupWindow {

    @BindView(R.id.fl_voice_add)
    public FrameLayout flVoiceAdd;

    @BindView(R.id.fl_voice_sub)
    public FrameLayout flVoiceSub;
    public BgBean k;

    @BindView(R.id.s_bg_voice_open)
    public Switch sBgVoiceOpen;

    @BindView(R.id.seek_bar_bg_voice)
    public SeekBar seekBarBgVoice;

    @BindView(R.id.tv_btn_comfire)
    public TextView tvBtnComfire;

    @BindView(2131365215)
    public TextView tvProgress;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements CompoundButton.OnCheckedChangeListener {
        public a(BgVoicePop bgVoicePop) {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                c.c().l(new k(110));
                c.c().l("sel_pop_bgbean_refresh");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ BgBean a;

        public b(BgBean bgBean) {
            this.a = bgBean;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                BgVoicePop.this.tvProgress.setText(i + "");
                this.a.setBgVolume(i);
                c.c().l(new i(this.a, 0));
                c.c().l("sel_pop_bgbean_refresh");
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public BgVoicePop(Context context, BgBean bgBean) {
        super(context);
        W(17);
        P(true);
        T(true);
        if (!c.c().j(this)) {
            c.c().p(this);
        }
        this.k = bgBean;
        e0(bgBean);
    }

    public View b() {
        View e = e(R.layout.pop_bg_voice);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(BgBean bgBean) {
        this.sBgVoiceOpen.setChecked(bgBean.isBgVoiceOpen());
        this.sBgVoiceOpen.setOnCheckedChangeListener(new a(this));
        if (bgBean.isBgVoiceOpen()) {
            this.sBgVoiceOpen.setChecked(true);
        } else {
            this.sBgVoiceOpen.setChecked(false);
        }
        this.tvProgress.setText(bgBean.getBgVolume() + "");
        this.seekBarBgVoice.setProgress(bgBean.getBgVolume());
        this.seekBarBgVoice.setOnSeekBarChangeListener(new b(bgBean));
    }

    @OnClick({R.id.fl_voice_sub, R.id.fl_voice_add, R.id.tv_btn_comfire})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362295) {
            int bgVolume = this.k.getBgVolume();
            if (this.k.getBgVolume() < 100) {
                this.k.setBgVolume(bgVolume + 1);
                c.c().l(new i(this.k, 0));
                return;
            }
            return;
        }
        if (id != 2131362298) {
            if (id != 2131364441) {
                return;
            }
            f();
        } else {
            int bgVolume2 = this.k.getBgVolume();
            if (this.k.getBgVolume() > 0) {
                this.k.setBgVolume(bgVolume2 - 1);
                c.c().l(new i(this.k, 0));
            }
        }
    }

    public void onDismiss() {
        super.onDismiss();
        c.c().r(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void refreshBgBean(i iVar) {
        if (iVar.a() == null || iVar.b() != 1) {
            return;
        }
        this.k = iVar.a();
        e0(iVar.a());
    }
}
