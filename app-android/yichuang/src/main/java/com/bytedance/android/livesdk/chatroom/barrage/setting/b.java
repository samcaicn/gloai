package com.bytedance.android.livesdk.chatroom.barrage.setting;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveUIUtils;
import com.bytedance.android.livesdk.c_;
import com.bytedance.android.livesdk.chatroom.event.ToolbarLandscapeBlockEvent;
import com.bytedance.android.livesdk.model.BarrageSettingArea;
import com.bytedance.android.livesdk.model.BarrageSettingFont;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LandscapeBarrageSettingDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends Dialog {
    private float A;
    private float B;
    private View a;
    private int b;
    private RadioGroup c;
    private RadioGroup d;
    private RadioButton e;
    private RadioButton f;
    private RadioButton g;
    private RadioButton h;
    private RadioButton i;
    private RadioButton j;
    private RadioButton k;
    private TextView l;
    private TextView m;
    private TextView n;
    private TextView o;
    private TextView p;
    private Button q;
    private SeekBar r;
    private ToggleButton s;
    private InterceptLinearLayout t;
    private com.bytedance.android.livesdk.model.a u;
    private BarrageSettingArea v;
    private com.bytedance.android.livesdk.model.a w;
    private boolean x;
    private final int y;
    private float z;

    public b(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.style.ttlive_barrage_setting_dialog, "style", "ttlive_barrage_setting_dialog"));
        this.b = 340;
        this.x = false;
        this.y = 20;
        this.z = 0.5f;
        this.A = 0.34f;
        this.B = 1.0f;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_setting_dialog, "layout", "ttlive_layout_barrage_setting_dialog"), (ViewGroup) null, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT > 23) {
            this.a.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_barrage_setting_bg, "drawable", "ttlive_barrage_setting_bg"));
        } else {
            this.a.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_more_many_icon_dialog_gradient, "drawable", "ttlive_bg_more_many_icon_dialog_gradient"));
        }
        setContentView(this.a);
        getWindow().setLayout((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.b), -1);
        getWindow().setGravity(8388613);
        this.c = (RadioGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_font_radiobutton, "id", "live_font_radiobutton")), RadioGroup.class, "com.byted.broadcast.lite");
        this.d = (RadioGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_area_radiobutton, "id", "live_area_radiobutton")), RadioGroup.class, "com.byted.broadcast.lite");
        this.q = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_barrage_setting_default, "id", "live_barrage_setting_default")), Button.class, "com.byted.broadcast.lite");
        this.r = (SeekBar) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_barrage_alpha_seekbar, "id", "live_barrage_alpha_seekbar")), SeekBar.class, "com.byted.broadcast.lite");
        this.s = (ToggleButton) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_barrage_giftmessage, "id", "live_barrage_giftmessage")), ToggleButton.class, "com.byted.broadcast.lite");
        this.e = (RadioButton) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_barrage_font_big, "id", "live_barrage_font_big")), RadioButton.class, "com.byted.broadcast.lite");
        this.f = (RadioButton) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_barrage_font_mid, "id", "live_barrage_font_mid")), RadioButton.class, "com.byted.broadcast.lite");
        this.g = (RadioButton) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_barrage_font_small, "id", "live_barrage_font_small")), RadioButton.class, "com.byted.broadcast.lite");
        this.h = (RadioButton) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_barrage_setting_close, "id", "live_barrage_setting_close")), RadioButton.class, "com.byted.broadcast.lite");
        this.j = (RadioButton) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_barrage_setting_top, "id", "live_barrage_setting_top")), RadioButton.class, "com.byted.broadcast.lite");
        this.i = (RadioButton) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_barrage_setting_half, "id", "live_barrage_setting_half")), RadioButton.class, "com.byted.broadcast.lite");
        this.k = (RadioButton) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_barrage_setting_full, "id", "live_barrage_setting_full")), RadioButton.class, "com.byted.broadcast.lite");
        this.t = (InterceptLinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_half_panel, "id", "ttlive_half_panel")), InterceptLinearLayout.class, "com.byted.broadcast.lite");
        this.l = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_barrage_setting_blank_area, "id", "ttlive_barrage_setting_blank_area")), TextView.class, "com.byted.broadcast.lite");
        this.p = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_barrage_alpha_seekbar_process, "id", "live_barrage_alpha_seekbar_process")), TextView.class, "com.byted.broadcast.lite");
        this.m = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_barrage_setting_fontsize_text, "id", "ttlive_barrage_setting_fontsize_text")), TextView.class, "com.byted.broadcast.lite");
        this.n = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_barrage_setting_alpha_text, "id", "ttlive_barrage_setting_alpha_text")), TextView.class, "com.byted.broadcast.lite");
        this.o = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_barrage_setting_gift_text, "id", "ttlive_barrage_setting_gift_text")), TextView.class, "com.byted.broadcast.lite");
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.barrage.setting.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.this.dismiss();
            }
        });
        LiveUIUtils.a(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        c.a().c();
    }

    @Override // android.app.Dialog
    public void show() {
        c.a().b();
        super.show();
        a();
        e();
    }

    private void a() {
        com.bytedance.android.livesdk.model.a aVar = (com.bytedance.android.livesdk.model.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.aW.getValue(), com.bytedance.android.livesdk.model.a.class, "com.byted.broadcast.lite");
        this.u = aVar;
        if (aVar == null || aVar.a() == null || this.u.b() == null) {
            this.u = b();
        }
        this.w = a(this.u);
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.du.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.v = this.u.a();
            this.u.a(BarrageSettingArea.CLOSE);
        } else if (this.u.a().equals(BarrageSettingArea.CLOSE)) {
            this.u.a(BarrageSettingArea.HALF);
        }
        c(this.u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.android.livesdk.model.a b() {
        com.bytedance.android.livesdk.model.a aVar = new com.bytedance.android.livesdk.model.a();
        aVar.a(BarrageSettingArea.HALF);
        aVar.a(BarrageSettingFont.MID);
        aVar.a(75);
        aVar.a(true);
        return aVar;
    }

    private com.bytedance.android.livesdk.model.a a(com.bytedance.android.livesdk.model.a aVar) {
        com.bytedance.android.livesdk.model.a aVar2 = new com.bytedance.android.livesdk.model.a();
        aVar2.a(aVar.a());
        aVar2.a(aVar.b());
        aVar2.a(aVar.c());
        aVar2.a(aVar.d());
        aVar2.b(aVar.e());
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.bytedance.android.livesdk.model.a aVar) {
        BarrageSettingArea barrageSettingArea;
        if (aVar.e() && (barrageSettingArea = this.v) != null) {
            aVar.a(barrageSettingArea);
        }
        com.bytedance.android.livesdk.ao.b.aW.setValue(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(com.bytedance.android.livesdk.model.a aVar) {
        BarrageSettingArea a = aVar.a();
        int i = AnonymousClass7.a[a.ordinal()];
        if (i == 1) {
            this.h.setChecked(true);
        } else if (i == 2) {
            this.j.setChecked(true);
        } else if (i == 3) {
            this.i.setChecked(true);
        } else if (i == 4) {
            this.k.setChecked(true);
        }
        int i2 = AnonymousClass7.b[aVar.b().ordinal()];
        if (i2 == 1) {
            this.g.setChecked(true);
        } else if (i2 == 2) {
            this.f.setChecked(true);
        } else if (i2 == 3) {
            this.e.setChecked(true);
        }
        int c = aVar.c();
        this.r.setProgress(c);
        this.p.setText(c + "%");
        this.s.setChecked(aVar.d());
        if (a.equals(BarrageSettingArea.CLOSE)) {
            c();
        } else {
            d();
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.barrage.c.a(aVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LandscapeBarrageSettingDialog.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.setting.b$7, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[BarrageSettingFont.values().length];
            b = iArr;
            try {
                iArr[BarrageSettingFont.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[BarrageSettingFont.MID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[BarrageSettingFont.BIG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[BarrageSettingArea.values().length];
            a = iArr2;
            try {
                iArr2[BarrageSettingArea.CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[BarrageSettingArea.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[BarrageSettingArea.HALF.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[BarrageSettingArea.FULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.u.a(BarrageSettingArea.CLOSE);
        this.t.a(true);
        this.c.clearCheck();
        this.m.setAlpha(this.A);
        this.n.setAlpha(this.A);
        this.o.setAlpha(this.A);
        this.p.setAlpha(this.A);
        this.r.setAlpha(this.z);
        this.c.setEnabled(false);
        this.s.setAlpha(this.z);
        for (int i = 0; i < this.c.getChildCount(); i++) {
            this.c.getChildAt(i).setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.t.a(false);
        this.m.setAlpha(this.B);
        this.n.setAlpha(this.B);
        this.o.setAlpha(this.B);
        this.p.setAlpha(this.B);
        this.r.setAlpha(this.B);
        this.c.setEnabled(true);
        this.s.setAlpha(this.B);
        for (int i = 0; i < this.c.getChildCount(); i++) {
            this.c.getChildAt(i).setEnabled(true);
        }
    }

    private void e() {
        this.q.setOnClickListener(new com.bytedance.android.livesdk.chatroom.utils.b() { // from class: com.bytedance.android.livesdk.chatroom.barrage.setting.b.2
            @Override // com.bytedance.android.livesdk.chatroom.utils.b
            public void a(View view) {
                b bVar = b.this;
                bVar.u = bVar.b();
                b bVar2 = b.this;
                bVar2.b(bVar2.u);
                b bVar3 = b.this;
                bVar3.c(bVar3.u);
                b.this.f();
                au.a("已恢复默认设置");
            }
        });
        this.d.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.bytedance.android.livesdk.chatroom.barrage.setting.b.3
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (i == ZeusTransformUtils.mapRes(R.id.live_barrage_setting_close, "id", "live_barrage_setting_close")) {
                    b.this.c();
                    com.bytedance.android.livesdk.ao.b.du.setValue(true);
                    com.bytedance.android.livesdk.ak.a.a().a(new ToolbarLandscapeBlockEvent(true));
                } else {
                    b.this.d();
                    com.bytedance.android.livesdk.ao.b.du.setValue(false);
                    com.bytedance.android.livesdk.ak.a.a().a(new ToolbarLandscapeBlockEvent(false));
                    b.this.u.b(false);
                    if (i == ZeusTransformUtils.mapRes(R.id.live_barrage_setting_top, "id", "live_barrage_setting_top")) {
                        b.this.u.a(BarrageSettingArea.TOP);
                    } else if (i == ZeusTransformUtils.mapRes(R.id.live_barrage_setting_half, "id", "live_barrage_setting_half")) {
                        b.this.u.a(BarrageSettingArea.HALF);
                    } else if (i == ZeusTransformUtils.mapRes(R.id.live_barrage_setting_full, "id", "live_barrage_setting_full")) {
                        b.this.u.a(BarrageSettingArea.FULL);
                    }
                    b bVar = b.this;
                    bVar.c(bVar.u);
                }
                b bVar2 = b.this;
                bVar2.b(bVar2.u);
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.barrage.c.a(b.this.u));
            }
        });
        this.c.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.bytedance.android.livesdk.chatroom.barrage.setting.b.4
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (i == ZeusTransformUtils.mapRes(R.id.live_barrage_font_small, "id", "live_barrage_font_small")) {
                    b.this.u.a(BarrageSettingFont.SMALL);
                } else if (i == ZeusTransformUtils.mapRes(R.id.live_barrage_font_mid, "id", "live_barrage_font_mid")) {
                    b.this.u.a(BarrageSettingFont.MID);
                } else if (i == ZeusTransformUtils.mapRes(R.id.live_barrage_font_big, "id", "live_barrage_font_big")) {
                    b.this.u.a(BarrageSettingFont.BIG);
                }
                b bVar = b.this;
                bVar.b(bVar.u);
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.barrage.c.a(b.this.u));
            }
        });
        this.r.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.android.livesdk.chatroom.barrage.setting.b.5
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                b.this.p.setText(i + "%");
                b.this.u.a(i);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                b bVar = b.this;
                bVar.b(bVar.u);
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.barrage.c.a(b.this.u));
            }
        });
        this.s.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.livesdk.chatroom.barrage.setting.b.6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                b.this.u.a(z);
                b bVar = b.this;
                bVar.b(bVar.u);
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.barrage.c.a(b.this.u));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        h.a().a("livesdk_landscape_barrage_settings_default_setting_click", (Map) null, new Object[]{new s(), Room.class});
    }

    @Override // android.app.Dialog
    public void onStop() {
        if (this.u.a() != this.w.a() || this.u.b() != this.w.b() || this.u.c() != this.w.c() || this.u.d() != this.w.d() || this.u.e() != this.w.e()) {
            this.x = true;
        } else {
            this.x = false;
        }
        d(this.u);
        b(this.u);
        super.onStop();
    }

    private void d(com.bytedance.android.livesdk.model.a aVar) {
        HashMap hashMap = new HashMap();
        int i = AnonymousClass7.a[aVar.a().ordinal()];
        String str = "null";
        hashMap.put("barrage_position", i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "full_screen" : "half" : "top" : "close");
        int i2 = AnonymousClass7.b[aVar.b().ordinal()];
        if (i2 == 1) {
            str = "small";
        } else if (i2 == 2) {
            str = "medium";
        } else if (i2 == 3) {
            str = "large";
        }
        hashMap.put("barrage_size", str);
        hashMap.put("opacity", aVar.c() + "");
        hashMap.put("gift_message", aVar.d() ? "open" : "close");
        hashMap.put("is_change", this.x ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        h.a().a("livesdk_landscape_barrage_settings_change", hashMap, new Object[]{new s(), Room.class});
    }
}
