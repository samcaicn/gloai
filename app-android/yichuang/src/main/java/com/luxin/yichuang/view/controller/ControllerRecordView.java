package com.luxin.yichuang.view.controller;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.RecordAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.view.langsong.MyStartShootView;
import glide.r_.a.d.j;
import glide.r_.a.d.w;
import glide.r_.a.p.e0;
import glide.r_.a.p.n;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerRecordView extends LinearLayout {
    public RecordAdapter a;
    public Timer b;

    @BindView(R.id.fl_no_record)
    public FrameLayout flNoRecord;

    @BindView(R.id.iv_btn_rx_switch)
    public ImageView ivBtnRxSwitch;

    @BindView(R.id.iv_record_state)
    public ImageView ivRecordState;

    @BindView(R.id.ll_start_shoot)
    public LinearLayout llStartShoot;

    @BindView(R.id.ll_yes_record)
    public LinearLayout llYesRecord;

    @BindView(R.id.rv_record)
    public RecyclerView rvRecord;

    @BindView(R.id.startShoot_view)
    public MyStartShootView startShootView;

    @BindView(R.id.switch_cjz_loop)
    public Switch switchCjzLoop;

    @BindView(R.id.tv_btn_blue_live)
    public TextView tvBtnBlueLive;

    @BindView(R.id.tv_btn_green_live)
    public TextView tvBtnGreenLive;

    @BindView(R.id.tv_btn_no_green_live)
    public TextView tvBtnNoGreenLive;

    @BindView(R.id.tv_btn_original_live)
    public TextView tvBtnOriginalLive;

    @BindView(R.id.tv_btn_rx_switch)
    public TextView tvBtnRxSwitch;

    @BindView(R.id.tv_no_record)
    public TextView tvNoRecord;

    @BindView(R.id.tv_record_lp)
    public TextView tvRecordLp;

    @BindView(R.id.tv_record_ps)
    public TextView tvRecordPs;

    @BindView(R.id.tv_record_time)
    public TextView tvRecordTime;

    @BindView(R.id.tv_record_type)
    public TextView tvRecordType;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!ControllerRecordView.this.startShootView.i()) {
                String str = (String) ControllerRecordView.this.a.getItem(i);
                if (str.contains(ControllerRecordView.this.a.b())) {
                    return;
                }
                if (str.contains("素材")) {
                    ControllerRecordView.this.setRecord("素材");
                } else {
                    ControllerRecordView controllerRecordView = ControllerRecordView.this;
                    controllerRecordView.setRecord((String) controllerRecordView.a.getItem(i));
                }
                ControllerRecordView controllerRecordView2 = ControllerRecordView.this;
                controllerRecordView2.e(controllerRecordView2.startShootView.getCmd());
                return;
            }
            q.a.a.c.c().l(new j("拍照或者录制结束后才能切换"));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ControllerRecordView.this.e(806);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements CompoundButton.OnCheckedChangeListener {
        public c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                ControllerRecordView.this.e(z ? 816 : 817);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TimerTask {
        public final /* synthetic */ long a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ControllerRecordView.this.tvRecordTime.setText(glide.w_.a.m.j.j(System.currentTimeMillis() - d.this.a));
            }
        }

        public d(long j) {
            this.a = j;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ControllerRecordView.this.tvRecordTime.post(new a());
        }
    }

    public ControllerRecordView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecord(String str) {
        glide.w_.a.m.a.b("aaat", "text:" + str);
        this.a.c(str);
        this.startShootView.e(str);
        this.tvRecordTime.setVisibility(4);
        if (str.contains("拍照")) {
            this.tvRecordType.setText("拍照");
            this.ivRecordState.setImageResource(R.drawable.icon_record_pz);
        } else {
            this.tvRecordType.setText("录制");
            this.ivRecordState.setImageResource(R.drawable.icon_record_init);
        }
        this.startShootView.setStartRecord(false);
    }

    public final void d() {
        Timer timer = this.b;
        if (timer != null) {
            timer.cancel();
            this.b = null;
        }
    }

    public final void e(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    public final void f(long j) {
        d();
        this.tvRecordTime.setVisibility(0);
        Timer timer = new Timer();
        this.b = timer;
        timer.schedule(new d(j), 0L, 500L);
    }

    @OnClick({R.id.tv_record_ps, R.id.tv_record_lp, R.id.ll_record_last_bg, R.id.ll_start_shoot, R.id.ll_record_next_bg, R.id.ll_hm_db, R.id.ll_btn_last_theme, R.id.ll_btn_next_theme, R.id.ll_btn_goto_position1, R.id.ll_btn_goto_position2, R.id.ll_pm_ql, R.id.ll_btn_rx_switch, R.id.ll_btn_use_record, R.id.ll_btn_bg_sound_change, R.id.ll_btn_rx_jx, R.id.tv_btn_original_live, R.id.tv_btn_green_live, R.id.tv_btn_blue_live, R.id.tv_btn_no_green_live, R.id.tv_btn_change_rx2, R.id.tv_btn_change_bg2, R.id.tv_pendant_adjust2})
    public void onClick(View view) {
        e0.a(view.getContext(), 90);
        switch (view.getId()) {
            case R.id.ll_btn_bg_sound_change /* 2131362992 */:
                n.W().Y0();
                return;
            case R.id.ll_btn_goto_position1 /* 2131363007 */:
                n.W().s0();
                return;
            case R.id.ll_btn_goto_position2 /* 2131363008 */:
                n.W().u0();
                return;
            case R.id.ll_btn_last_theme /* 2131363021 */:
                n.W().t0();
                return;
            case R.id.ll_btn_next_theme /* 2131363031 */:
                n.W().v0();
                return;
            case R.id.ll_btn_rx_jx /* 2131363040 */:
                e(234);
                return;
            case R.id.ll_btn_rx_switch /* 2131363044 */:
                e(212);
                return;
            case R.id.ll_btn_use_record /* 2131363054 */:
                e(617);
                return;
            case R.id.ll_hm_db /* 2131363168 */:
                e(233);
                return;
            case R.id.ll_pm_ql /* 2131363316 */:
                e(100);
                return;
            case R.id.ll_record_last_bg /* 2131363364 */:
                n.W().s0();
                return;
            case R.id.ll_record_next_bg /* 2131363365 */:
                n.W().u0();
                return;
            case R.id.ll_start_shoot /* 2131363462 */:
                e(806);
                return;
            case R.id.tv_btn_blue_live /* 2131364423 */:
                e(116);
                return;
            case R.id.tv_btn_change_bg2 /* 2131364425 */:
                n.W().V0("换场景");
                return;
            case R.id.tv_btn_change_rx2 /* 2131364433 */:
                n.W().V0("人像\n调整");
                return;
            case R.id.tv_btn_green_live /* 2131364465 */:
                e(113);
                return;
            case R.id.tv_btn_no_green_live /* 2131364485 */:
                e(112);
                return;
            case R.id.tv_btn_original_live /* 2131364488 */:
                e(114);
                return;
            case R.id.tv_pendant_adjust2 /* 2131365140 */:
                n.W().V0("场景\n调整");
                return;
            case R.id.tv_record_lp /* 2131365239 */:
                this.tvRecordLp.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                this.tvRecordPs.setBackgroundResource(0);
                e(815);
                return;
            case R.id.tv_record_ps /* 2131365240 */:
                this.tvRecordLp.setBackgroundResource(0);
                this.tvRecordPs.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                e(814);
                return;
            default:
                return;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
    }

    public void setLiveCmdEvent(w wVar) {
        String c2 = wVar.c();
        if (wVar.d() != 0 && !TextUtils.isEmpty(c2) && wVar.d() == 17) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("拍照");
            arrayList.add("自定义时长");
            arrayList.add("拍15秒");
            arrayList.add("拍30秒");
            arrayList.add("拍60秒");
            arrayList.add("拍3分钟");
            arrayList.add("拍15分钟");
            arrayList.add("拍60分钟");
            this.a.setList(arrayList);
        }
        int a2 = wVar.a();
        if (a2 == 116) {
            this.tvBtnOriginalLive.setBackgroundResource(0);
            this.tvBtnGreenLive.setBackgroundResource(0);
            this.tvBtnBlueLive.setBackgroundResource(R.drawable.shape_4eb_r3);
            this.tvBtnNoGreenLive.setBackgroundResource(0);
            return;
        }
        if (a2 == 306) {
            this.tvBtnRxSwitch.setText("人像显示");
            this.ivBtnRxSwitch.setImageResource(R.drawable.ic_float_btn_rx_open);
            return;
        }
        if (a2 == 307) {
            this.tvBtnRxSwitch.setText("人像隐藏");
            this.ivBtnRxSwitch.setImageResource(R.drawable.ic_float_btn_rx_close);
            return;
        }
        if (a2 == 400) {
            this.llYesRecord.setVisibility(8);
            this.flNoRecord.setVisibility(0);
            return;
        }
        if (a2 != 401) {
            switch (a2) {
                case 112:
                    this.tvBtnOriginalLive.setBackgroundResource(0);
                    this.tvBtnGreenLive.setBackgroundResource(0);
                    this.tvBtnBlueLive.setBackgroundResource(0);
                    this.tvBtnNoGreenLive.setBackgroundResource(R.drawable.shape_4eb_r3);
                    return;
                case 113:
                    this.tvBtnOriginalLive.setBackgroundResource(0);
                    this.tvBtnGreenLive.setBackgroundResource(R.drawable.shape_4eb_r3);
                    this.tvBtnBlueLive.setBackgroundResource(0);
                    this.tvBtnNoGreenLive.setBackgroundResource(0);
                    return;
                case 114:
                    this.tvBtnOriginalLive.setBackgroundResource(R.drawable.shape_4eb_r3);
                    this.tvBtnGreenLive.setBackgroundResource(0);
                    this.tvBtnBlueLive.setBackgroundResource(0);
                    this.tvBtnNoGreenLive.setBackgroundResource(0);
                    return;
                default:
                    switch (a2) {
                        case 800:
                            setRecord("拍照");
                            return;
                        case 801:
                            setRecord("拍15秒");
                            return;
                        case 802:
                            setRecord("拍60秒");
                            return;
                        case 803:
                            setRecord("拍3分钟");
                            return;
                        case 804:
                            setRecord("拍15分钟");
                            return;
                        case 805:
                            setRecord("拍60分钟");
                            return;
                        default:
                            switch (a2) {
                                case 807:
                                    this.startShootView.setStartRecord(true);
                                    if (this.startShootView.g()) {
                                        f(System.currentTimeMillis());
                                        this.startShootView.f();
                                        this.ivRecordState.setImageResource(R.drawable.icon_record_ing);
                                        this.tvRecordType.setText("结束");
                                        return;
                                    }
                                    return;
                                case 808:
                                    this.tvRecordTime.setText("00:00");
                                    this.tvRecordTime.setVisibility(4);
                                    this.startShootView.setStartRecord(false);
                                    if (this.startShootView.g()) {
                                        d();
                                        this.tvRecordType.setText("录制");
                                        this.startShootView.f();
                                        this.ivRecordState.setImageResource(R.drawable.icon_record_init);
                                        return;
                                    }
                                    return;
                                case 809:
                                    d();
                                    f(System.currentTimeMillis() - Long.parseLong(wVar.b()));
                                    return;
                                case 810:
                                    setRecord("素材");
                                    return;
                                case 811:
                                    setRecord("拍30秒");
                                    return;
                                default:
                                    switch (a2) {
                                        case 813:
                                            setRecord("自定义时长");
                                            return;
                                        case 814:
                                            this.tvRecordLp.setBackgroundResource(0);
                                            this.tvRecordPs.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                                            return;
                                        case 815:
                                            this.tvRecordLp.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                                            this.tvRecordPs.setBackgroundResource(0);
                                            return;
                                        case 816:
                                            this.switchCjzLoop.setChecked(true);
                                            return;
                                        case 817:
                                            this.switchCjzLoop.setChecked(false);
                                            return;
                                        default:
                                            return;
                                    }
                            }
                    }
            }
        }
        this.llYesRecord.setVisibility(0);
        this.flNoRecord.setVisibility(8);
    }

    public ControllerRecordView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerRecordView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.layout_controller_record, (ViewGroup) this, true));
        this.tvNoRecord.setText("直播手机打开\"拍视频”选定拍摄素材后，\n遥控面板才会展示“录制”功能。");
        this.startShootView.setCirWidthMax(70);
        this.startShootView.setCirWidthMin(50);
        this.startShootView.f();
        this.rvRecord.setLayoutManager(new GridLayoutManager(MyApp.q(), 3));
        RecordAdapter recordAdapter = new RecordAdapter(new ArrayList());
        this.a = recordAdapter;
        recordAdapter.setOnItemClickListener(new a());
        this.rvRecord.setAdapter(this.a);
        this.startShootView.setOnClickListener(new b());
        this.switchCjzLoop.setOnCheckedChangeListener(new c());
    }
}
