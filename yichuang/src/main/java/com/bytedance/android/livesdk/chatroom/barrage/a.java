package com.bytedance.android.livesdk.chatroom.barrage;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: BarrageSettingDialog.java */
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends Dialog implements CompoundButton.OnCheckedChangeListener, SeekBar.OnSeekBarChangeListener {
    private final com.bytedance.android.livesdk.official.a a;
    private View b;
    private View c;
    private TextView d;
    private View e;
    private TextView f;
    private View g;
    private TextView h;
    private ToggleButton i;
    private SeekBar j;
    private SeekBar k;
    private TextView l;
    private TextView m;
    private TextView n;
    private View o;
    private View.OnClickListener p;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(View view) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r4, com.bytedance.android.livesdk.official.a r5) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<com.bytedance.android.livesdk.official.a> r0 = com.bytedance.android.livesdk.official.a.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.bytedance.android.livesdk.official.a r5 = (com.bytedance.android.livesdk.official.a) r5
            int r0 = com.byted.broadcast.lite.R.style.ttlive_barrage_setting_dialog
            java.lang.String r1 = "style"
            java.lang.String r2 = "ttlive_barrage_setting_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            r3.<init>(r4, r0)
            com.bytedance.android.livesdk.chatroom.barrage.-$$Lambda$a$rxzaC8RpJ8D6OwVNoMVi0puS1CU r4 = new com.bytedance.android.livesdk.chatroom.barrage.-$$Lambda$a$rxzaC8RpJ8D6OwVNoMVi0puS1CU
            r4.<init>()
            r3.p = r4
            r3.a = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.barrage.a.<init>(android.content.Context, com.bytedance.android.livesdk.official.a):void");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_barrage_setting, "layout", "ttlive_dialog_barrage_setting"), (ViewGroup) null, "com.byted.broadcast.lite");
            this.b = inflate;
            setContentView(inflate);
            if (getWindow() != null) {
                getWindow().setLayout((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 248), -1);
                getWindow().setGravity(8388613);
                getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }
            a();
        } catch (Exception e) {
            j.b().a(6, e.getStackTrace());
        }
    }

    private void a() {
        this.c = this.b.findViewById(ZeusTransformUtils.mapRes(R.id.iv_barrage_top, "id", "iv_barrage_top"));
        this.d = (TextView) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_barrage_top, "id", "tv_barrage_top")), TextView.class, "com.byted.broadcast.lite");
        this.e = this.b.findViewById(ZeusTransformUtils.mapRes(R.id.iv_barrage_bottom, "id", "iv_barrage_bottom"));
        this.f = (TextView) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_barrage_bottom, "id", "tv_barrage_bottom")), TextView.class, "com.byted.broadcast.lite");
        this.g = this.b.findViewById(ZeusTransformUtils.mapRes(R.id.iv_barrage_all, "id", "iv_barrage_all"));
        this.h = (TextView) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_barrage_all, "id", "tv_barrage_all")), TextView.class, "com.byted.broadcast.lite");
        this.j = (SeekBar) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.alpha_seek_bar, "id", "alpha_seek_bar")), SeekBar.class, "com.byted.broadcast.lite");
        this.k = (SeekBar) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.size_seek_bar, "id", "size_seek_bar")), SeekBar.class, "com.byted.broadcast.lite");
        this.j.setOnSeekBarChangeListener(this);
        this.k.setOnSeekBarChangeListener(this);
        this.n = (TextView) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_alpha_tip, "id", "tv_alpha_tip")), TextView.class, "com.byted.broadcast.lite");
        this.m = (TextView) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_size_tip, "id", "tv_size_tip")), TextView.class, "com.byted.broadcast.lite");
        this.l = (TextView) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.tv_position_tip, "id", "tv_position_tip")), TextView.class, "com.byted.broadcast.lite");
        View findViewById = this.b.findViewById(ZeusTransformUtils.mapRes(R.id.mongolian_view, "id", "mongolian_view"));
        this.o = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.barrage.-$$Lambda$a$yJ33IIXclr_y-wwnczMWB31CpUE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.b(view);
            }
        });
        this.i = (ToggleButton) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.toggle_barrage, "id", "toggle_barrage")), ToggleButton.class, "com.byted.broadcast.lite");
        this.c.setOnClickListener(this.p);
        this.d.setOnClickListener(this.p);
        this.e.setOnClickListener(this.p);
        this.f.setOnClickListener(this.p);
        this.g.setOnClickListener(this.p);
        this.h.setOnClickListener(this.p);
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ap.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.i.setChecked(booleanValue);
        this.o.setVisibility(booleanValue ? 8 : 0);
        this.k.setProgress((int) (((Float) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.an.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() * 100.0f));
        this.j.setProgress((int) (((Float) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.am.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() * 100.0f));
        a(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ao.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
        this.i.setOnCheckedChangeListener(this);
        if (booleanValue) {
            b();
        } else {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        int i;
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.iv_barrage_top, "id", "iv_barrage_top") || id == ZeusTransformUtils.mapRes(R.id.tv_barrage_top, "id", "tv_barrage_top")) {
            i = 0;
        } else if (id == ZeusTransformUtils.mapRes(R.id.iv_barrage_bottom, "id", "iv_barrage_bottom") || id == ZeusTransformUtils.mapRes(R.id.tv_barrage_bottom, "id", "tv_barrage_bottom")) {
            i = 1;
        } else if (id != ZeusTransformUtils.mapRes(R.id.iv_barrage_all, "id", "iv_barrage_all") && id != ZeusTransformUtils.mapRes(R.id.tv_barrage_all, "id", "tv_barrage_all")) {
            return;
        } else {
            i = 2;
        }
        a(i);
        com.bytedance.android.livesdk.ao.b.ao.setValue(Integer.valueOf(i));
    }

    private void a(int i) {
        int i2;
        String str;
        int i3;
        String str2;
        int i4;
        String str3;
        View view = this.c;
        if (i == 0) {
            i2 = R.drawable.ttlive_ic_barrage_top_selected;
            str = "ttlive_ic_barrage_top_selected";
        } else {
            i2 = R.drawable.ttlive_ic_barrage_top_unselected;
            str = "ttlive_ic_barrage_top_unselected";
        }
        view.setBackgroundResource(ZeusTransformUtils.mapRes(i2, "drawable", str));
        this.d.setTextColor(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(i == 0 ? ZeusTransformUtils.mapRes(R.color.ttlive_barrage_text_selected, "color", "ttlive_barrage_text_selected") : ZeusTransformUtils.mapRes(R.color.ttlive_barrage_text_unselected, "color", "ttlive_barrage_text_unselected")));
        View view2 = this.e;
        if (i == 1) {
            i3 = R.drawable.ttlive_ic_barrage_bottom_selected;
            str2 = "ttlive_ic_barrage_bottom_selected";
        } else {
            i3 = R.drawable.ttlive_ic_barrage_bottom_unselected;
            str2 = "ttlive_ic_barrage_bottom_unselected";
        }
        view2.setBackgroundResource(ZeusTransformUtils.mapRes(i3, "drawable", str2));
        this.f.setTextColor(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(i == 1 ? ZeusTransformUtils.mapRes(R.color.ttlive_barrage_text_selected, "color", "ttlive_barrage_text_selected") : ZeusTransformUtils.mapRes(R.color.ttlive_barrage_text_unselected, "color", "ttlive_barrage_text_unselected")));
        View view3 = this.g;
        if (i == 2) {
            i4 = R.drawable.ttlive_ic_barrage_all_selected;
            str3 = "ttlive_ic_barrage_all_selected";
        } else {
            i4 = R.drawable.ttlive_ic_barrage_all_unselected;
            str3 = "ttlive_ic_barrage_all_unselected";
        }
        view3.setBackgroundResource(ZeusTransformUtils.mapRes(i4, "drawable", str3));
        this.h.setTextColor(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(i == 2 ? ZeusTransformUtils.mapRes(R.color.ttlive_barrage_text_selected, "color", "ttlive_barrage_text_selected") : ZeusTransformUtils.mapRes(R.color.ttlive_barrage_text_unselected, "color", "ttlive_barrage_text_unselected")));
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.toggle_barrage, "id", "toggle_barrage")) {
            if (z) {
                b();
            } else {
                c();
            }
            com.bytedance.android.livesdk.ao.b.ap.setValue(Boolean.valueOf(z));
            this.a.onCheckedChanged(z);
            HashMap hashMap = new HashMap();
            hashMap.put("room_orientation", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            hashMap.put("barrage_status", z ? "open" : "close");
            h.a().a("landscape_barrage_settings_change", hashMap, new Object[]{new s().b("live").f("click").a("live_detail"), Room.class});
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (seekBar.getId() == ZeusTransformUtils.mapRes(R.id.alpha_seek_bar, "id", "alpha_seek_bar")) {
            com.bytedance.android.livesdk.ao.b.am.setValue(Float.valueOf(i / 100.0f));
        } else if (seekBar.getId() == ZeusTransformUtils.mapRes(R.id.size_seek_bar, "id", "size_seek_bar")) {
            com.bytedance.android.livesdk.ao.b.an.setValue(Float.valueOf(i / 100.0f));
        }
    }

    private void b() {
        this.c.setAlpha(1.0f);
        this.d.setAlpha(1.0f);
        this.e.setAlpha(1.0f);
        this.f.setAlpha(1.0f);
        this.g.setAlpha(1.0f);
        this.h.setAlpha(1.0f);
        this.i.setAlpha(1.0f);
        this.j.setAlpha(1.0f);
        this.k.setAlpha(1.0f);
        this.l.setAlpha(1.0f);
        this.m.setAlpha(1.0f);
        this.n.setAlpha(1.0f);
        this.o.setVisibility(8);
    }

    private void c() {
        this.c.setAlpha(0.64f);
        this.d.setAlpha(0.64f);
        this.e.setAlpha(0.64f);
        this.f.setAlpha(0.64f);
        this.g.setAlpha(0.64f);
        this.h.setAlpha(0.64f);
        this.i.setAlpha(0.64f);
        this.j.setAlpha(0.64f);
        this.k.setAlpha(0.64f);
        this.l.setAlpha(0.64f);
        this.m.setAlpha(0.64f);
        this.n.setAlpha(0.64f);
        this.o.setVisibility(0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ao.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        String str = intValue == 0 ? "top" : intValue == 1 ? "bottom" : "all";
        HashMap hashMap = new HashMap();
        hashMap.put("room_orientation", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        hashMap.put("barrage_position", str);
        h.a().a("landscape_barrage_settings_change", hashMap, new Object[]{new s().b("live").f("other").a("live_detail"), Room.class});
        super.onDetachedFromWindow();
    }
}
