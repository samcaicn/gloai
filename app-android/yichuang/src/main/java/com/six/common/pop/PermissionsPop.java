package com.six.common.pop;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.six.common.R;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PermissionsPop extends BasePopupWindow {
    public TextView k;
    public FrameLayout l;
    public FrameLayout m;
    public FrameLayout n;
    public FrameLayout o;
    public FrameLayout p;
    public TextView q;
    public glide.w_.a.i.b.a r;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PermissionsPop.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PermissionsPop.this.r != null) {
                PermissionsPop.this.r.affirm();
            }
            PermissionsPop.this.f();
        }
    }

    public PermissionsPop(Context context) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(R.color.black_40));
    }

    public View b() {
        View e = e(R.layout.pop_permissions);
        this.k = (TextView) e.findViewById(R.id.tv_affirm);
        this.l = (FrameLayout) e.findViewById(R.id.fl_permissions_storage);
        this.m = (FrameLayout) e.findViewById(R.id.fl_permissions_record);
        this.n = (FrameLayout) e.findViewById(R.id.fl_permissions_phone_info);
        this.o = (FrameLayout) e.findViewById(R.id.fl_permissions_camera);
        this.p = (FrameLayout) e.findViewById(R.id.fl_permissions_location);
        TextView textView = (TextView) e.findViewById(R.id.tv_cancel);
        this.q = textView;
        textView.setOnClickListener(new a());
        this.k.setOnClickListener(new b());
        return e;
    }

    public void f0(List<String> list) {
        this.l.setVisibility(8);
        this.m.setVisibility(8);
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        this.p.setVisibility(8);
        for (String str : list) {
            if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                this.l.setVisibility(0);
            }
            if (str.equals("android.permission.RECORD_AUDIO")) {
                this.m.setVisibility(0);
            }
            if (str.equals("android.permission.READ_PHONE_STATE")) {
                this.n.setVisibility(0);
            }
            if (str.equals("android.permission.CAMERA")) {
                this.o.setVisibility(0);
            }
            if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                this.p.setVisibility(0);
            }
        }
    }

    public PermissionsPop g0(glide.w_.a.i.b.a aVar) {
        this.r = aVar;
        return this;
    }
}
