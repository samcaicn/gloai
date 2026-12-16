package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ControlButton.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends FrameLayout {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private View g;
    private ImageView h;
    private TextView i;
    private boolean j;

    public a(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.j = false;
        b();
    }

    private void b() {
        inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), getLayoutId(), this);
        this.g = findViewById(ZeusTransformUtils.mapRes(R.id.red_dot, "id", "red_dot"));
        this.h = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_icon, "id", "iv_icon")), ImageView.class, "com.byted.broadcast.lite");
        this.i = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_desc, "id", "tv_desc")), TextView.class, "com.byted.broadcast.lite");
    }

    private void c() {
        if (this.j) {
            this.h.setImageResource(this.b);
            if (this.d != -1) {
                this.i.setTextColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(this.d));
            }
            int i = this.f;
            if (i != -1) {
                this.i.setText(i);
                return;
            }
            return;
        }
        this.h.setImageResource(this.a);
        if (this.c != -1) {
            this.i.setTextColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(this.c));
        }
        int i2 = this.e;
        if (i2 != -1) {
            this.i.setText(i2);
        }
    }

    public void a(int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.j = z;
        c();
    }

    public void setDescVisibility(int i) {
        this.i.setVisibility(i);
    }

    public void setDescText(String str) {
        this.i.setText(str);
    }

    public void setChecked(boolean z) {
        if (z == this.j) {
            return;
        }
        this.j = z;
        c();
    }

    public void a(boolean z) {
        this.g.setVisibility(z ? 0 : 8);
    }

    public boolean a() {
        return this.j;
    }

    private int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_float_window_control_btn, "layout", "ttlive_float_window_control_btn");
    }
}
