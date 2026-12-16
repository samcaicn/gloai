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
import java.util.List;
import java.util.Map;

/* compiled from: SelectorPickerView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends a implements View.OnClickListener {
    private f e;
    private com.bytedance.ies.xelement.picker.c.b f;

    @Override // com.bytedance.ies.xelement.picker.view.a
    public com.bytedance.ies.xelement.picker.c.a a() {
        return this.f;
    }

    public c(com.bytedance.ies.xelement.picker.c.b bVar) {
        super(bVar.f);
        this.f = bVar;
        a(bVar.f);
    }

    private void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        i();
        b();
        c();
        d();
        if (this.f.b == null) {
            ZeusTransformUtils.inflate(LayoutInflater.from(context2), this.f.c, this.a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tvTitle, "id", "tvTitle")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rv_topbar, "id", "rv_topbar")), RelativeLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Button button = (Button) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.btnSubmit, "id", "btnSubmit")), Button.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Button button2 = (Button) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.btnCancel, "id", "btnCancel")), Button.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            button.setTag("submit");
            button2.setTag("cancel");
            button.setOnClickListener(this);
            button2.setOnClickListener(this);
            Map<String, String> a = this.f.L.a();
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
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.optionspicker, "id", "optionspicker")), LinearLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        linearLayout.setBackgroundColor(this.f.m);
        f fVar = new f(linearLayout);
        this.e = fVar;
        fVar.a(this.f);
        if (this.f.D != null) {
            this.e.a(this.f.D);
        }
        b(this.f.F);
        a(this.f.H);
    }

    private void o() {
        this.e.a(this.f.q);
        this.e.b(this.f.B);
        this.e.b(this.f.C);
        this.e.c(this.f.G);
        this.e.d(this.f.I);
        if (this.f.K == null && this.f.J != null) {
            this.e.a(this.f.J.booleanValue());
        } else {
            this.e.e(this.f.K);
        }
        this.e.a(this.f.z);
        b(this.f.x);
        this.e.c(this.f.t);
        this.e.a(this.f.A);
        this.e.a(this.f.v);
        this.e.e(this.f.r);
        this.e.d(this.f.s);
        this.e.c(this.f.y);
    }

    public void a(List<Integer> list) {
        List<Integer> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        f fVar = this.e;
        if (fVar != null) {
            fVar.b(list2);
        }
    }

    public void b(List<List<String>> list) {
        a((List<List<String>>) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true);
    }

    public void a(List<List<String>> list, boolean z) {
        List<List<String>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        f fVar = this.e;
        if (fVar != null) {
            fVar.a(list2);
        }
        if (z) {
            o();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str = (String) ZeusTransformUtils.preCheckCast(view.getTag(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str.equals("submit")) {
            n();
            this.d = true;
        } else if (str.equals("cancel")) {
            if (this.f.a != null) {
                this.f.a.a();
            }
            this.d = true;
        }
        g();
    }

    public void n() {
        if (this.f.E != null) {
            this.f.E.a(this.e.a());
        }
    }

    @Override // com.bytedance.ies.xelement.picker.view.a
    public boolean m() {
        return this.f.w;
    }
}
