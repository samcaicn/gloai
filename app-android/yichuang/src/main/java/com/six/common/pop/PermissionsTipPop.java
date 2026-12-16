package com.six.common.pop;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.six.common.R;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PermissionsTipPop extends BasePopupWindow {
    public FrameLayout k;
    public FrameLayout l;
    public FrameLayout m;
    public FrameLayout n;
    public FrameLayout o;
    public TextView p;
    public TextView q;
    public View.OnClickListener r;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PermissionsTipPop.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PermissionsTipPop.this.r != null) {
                PermissionsTipPop.this.r.onClick(view);
            }
            PermissionsTipPop.this.f();
        }
    }

    public PermissionsTipPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(R.color.pop_bg_color));
    }

    public View b() {
        View e = e(R.layout.pop_permissions_tip);
        this.k = (FrameLayout) e.findViewById(R.id.fl_permissions_storage);
        this.l = (FrameLayout) e.findViewById(R.id.fl_permissions_record);
        this.n = (FrameLayout) e.findViewById(R.id.fl_permissions_phone_info);
        this.m = (FrameLayout) e.findViewById(R.id.fl_permissions_camera);
        this.o = (FrameLayout) e.findViewById(R.id.fl_permissions_location);
        this.p = (TextView) e.findViewById(R.id.tv_cancel);
        this.q = (TextView) e.findViewById(R.id.tv_affirm);
        this.p.setOnClickListener(new a());
        this.q.setOnClickListener(new b());
        return e;
    }

    public void f0(List<String> list) {
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        this.n.setVisibility(8);
        this.m.setVisibility(8);
        this.o.setVisibility(8);
        for (String str : list) {
            if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                this.k.setVisibility(0);
            }
            if (str.equals("android.permission.RECORD_AUDIO")) {
                this.l.setVisibility(0);
            }
            if (str.equals("android.permission.READ_PHONE_STATE")) {
                this.n.setVisibility(0);
            }
            if (str.equals("android.permission.CAMERA")) {
                this.m.setVisibility(0);
            }
            if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                this.o.setVisibility(0);
            }
        }
    }

    public void g0(View.OnClickListener onClickListener) {
        this.r = onClickListener;
    }
}
