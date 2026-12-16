package com.bytedance.ies.xelement.picker.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;

/* compiled from: TimePickerView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d extends a implements View.OnClickListener {
    private g e;
    private com.bytedance.ies.xelement.picker.c.c f;

    @Override // com.bytedance.ies.xelement.picker.view.a
    public com.bytedance.ies.xelement.picker.c.a a() {
        return this.f;
    }

    public d(com.bytedance.ies.xelement.picker.c.c cVar) {
        super(cVar.f);
        this.f = cVar;
        a(cVar.f);
    }

    private void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        i();
        b();
        c();
        if (this.f.b == null) {
            ZeusTransformUtils.inflate(LayoutInflater.from(context2), ZeusTransformUtils.mapRes(R.layout.lynx_picker_time, "layout", "lynx_picker_time"), this.a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tvTitle, "id", "tvTitle")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rv_topbar, "id", "rv_topbar")), RelativeLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Button button = (Button) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.btnSubmit, "id", "btnSubmit")), Button.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Button button2 = (Button) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.btnCancel, "id", "btnCancel")), Button.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            button.setTag("submit");
            button2.setTag("cancel");
            button.setOnClickListener(this);
            button2.setOnClickListener(this);
            Map<String, String> a = this.f.X.a();
            button.setText(TextUtils.isEmpty(this.f.g) ? (String) ZeusTransformUtils.preCheckCast(a.get("confirm"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : this.f.g);
            button2.setText(TextUtils.isEmpty(this.f.h) ? (String) ZeusTransformUtils.preCheckCast(a.get("cancel"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : this.f.h);
            textView.setText(TextUtils.isEmpty(this.f.i) ? "" : this.f.i);
            button.setTextColor(this.f.j);
            button2.setTextColor(this.f.k);
            textView.setTextColor(this.f.l);
            relativeLayout.setBackgroundColor(this.f.n);
            button.setTextSize(this.f.o);
            button2.setTextSize(this.f.o);
            textView.setTextSize(this.f.p);
        } else {
            this.f.b.a(ZeusTransformUtils.inflate(LayoutInflater.from(context2), this.f.c, this.a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.timepicker, "id", "timepicker")), LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        linearLayout.setBackgroundColor(this.f.m);
        a(linearLayout);
    }

    private void a(LinearLayout linearLayout) {
        this.e = new g(linearLayout, this.f.G, this.f.e, this.f.q, this.f.X);
        if (this.f.E != null) {
            this.e.a(new com.bytedance.ies.xelement.picker.e.c() { // from class: com.bytedance.ies.xelement.picker.view.d.1
                @Override // com.bytedance.ies.xelement.picker.e.c
                public void a() {
                    d.this.f.E.a(d.this.n());
                }
            });
        }
        a(this.f.I, this.f.J);
        a(this.f.H);
        this.e.a(this.f.O, this.f.P, this.f.Q);
        this.e.a(this.f.U, this.f.V, this.f.W);
        this.e.d(this.f.B);
        this.e.c(this.f.C);
        b(this.f.x);
        this.e.a(this.f.K);
        this.e.a(this.f.t);
        this.e.a(this.f.A);
        this.e.a(this.f.v);
        this.e.c(this.f.r);
        this.e.b(this.f.s);
        this.e.b(this.f.y);
    }

    private void a(Calendar calendar, Calendar calendar2) {
        this.e.a(calendar, calendar2);
    }

    private void a(Calendar calendar) {
        this.e.a(calendar);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str = (String) ZeusTransformUtils.preCheckCast(view.getTag(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str.equals("submit")) {
            if (this.f.D != null) {
                this.f.D.a(n(), this.c);
            }
            this.d = true;
        } else if (str.equals("cancel")) {
            if (this.f.a != null) {
                this.f.a.a();
            }
            this.d = true;
        }
        g();
    }

    public String n() {
        String str = this.f.Y != null ? this.f.Y : ":";
        boolean[] zArr = this.f.G;
        Calendar a = this.e.a();
        int i = a.get(11);
        int i2 = a.get(12);
        int i3 = a.get(13);
        if (zArr == null || zArr.length != 3) {
            return String.format(Locale.getDefault(), "%02d%s%02d%s%02d", Integer.valueOf(i), str, Integer.valueOf(i2), str, Integer.valueOf(i3));
        }
        if (zArr[2]) {
            return String.format(Locale.getDefault(), "%02d%s%02d%s%02d", Integer.valueOf(i), str, Integer.valueOf(i2), str, Integer.valueOf(i3));
        }
        if (zArr[1]) {
            return String.format(Locale.getDefault(), "%02d%s%02d", Integer.valueOf(i), str, Integer.valueOf(i2));
        }
        return String.format(Locale.getDefault(), "%02d", Integer.valueOf(i));
    }

    @Override // com.bytedance.ies.xelement.picker.view.a
    public boolean m() {
        return this.f.w;
    }
}
