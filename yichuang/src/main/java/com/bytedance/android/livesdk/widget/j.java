package com.bytedance.android.livesdk.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.widget.k;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j extends Dialog {
    private HSImageView a;
    private TextView b;
    private TextView c;
    private Button d;
    private Button e;
    private Button f;
    private View g;
    private Animation h;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        int a;
        CharSequence b;
        DialogInterface.OnClickListener c;

        private b() {
        }
    }

    private j(Context context, c cVar) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.style.ttlive_live_dialog, "style", "ttlive_live_dialog"));
        if (cVar.f != null) {
            setContentView(cVar.f);
            return;
        }
        if (2 == cVar.a) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_common_loading, "layout", "ttlive_dialog_common_loading"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            setContentView(inflate);
            b(cVar);
            int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 80.0f);
            ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
            layoutParams.width = dip2Px;
            layoutParams.height = dip2Px;
            inflate.setLayoutParams(layoutParams);
            return;
        }
        if (1 == cVar.a) {
            setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_common_vertical, "layout", "ttlive_dialog_common_vertical"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            a(cVar);
            return;
        }
        if (3 == cVar.a) {
            View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_pk_xt, "layout", "ttlive_dialog_pk_xt"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            setContentView(inflate2);
            int dip2Px2 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 280.0f);
            ViewGroup.LayoutParams layoutParams2 = inflate2.getLayoutParams();
            layoutParams2.width = dip2Px2;
            inflate2.setLayoutParams(layoutParams2);
            a(cVar);
            return;
        }
        if (cVar.a == 4) {
            setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_common_horizontal_new, "layout", "ttlive_dialog_common_horizontal_new"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            a(cVar);
            return;
        }
        if (cVar.a == 5) {
            setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_common_horizontal_compact, "layout", "ttlive_dialog_common_horizontal_compact"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            a(cVar);
            return;
        }
        if (cVar.a == 6) {
            View inflate3 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_common_horizontal_new, "layout", "ttlive_dialog_common_horizontal_new"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            setContentView(inflate3);
            a(cVar);
            int dip2Px3 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 280.0f);
            ViewGroup.LayoutParams layoutParams3 = inflate3.getLayoutParams();
            layoutParams3.width = dip2Px3;
            layoutParams3.height = -2;
            inflate3.setLayoutParams(layoutParams3);
            return;
        }
        if (cVar.a == 7) {
            View inflate4 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_common_horizontal_v2, "layout", "ttlive_dialog_common_horizontal_v2"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            setContentView(inflate4);
            a(cVar);
            int dip2Px4 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 280.0f);
            ViewGroup.LayoutParams layoutParams4 = inflate4.getLayoutParams();
            layoutParams4.width = dip2Px4;
            layoutParams4.height = -2;
            inflate4.setLayoutParams(layoutParams4);
            return;
        }
        setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_common_horizontal, "layout", "ttlive_dialog_common_horizontal"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a(cVar);
    }

    private void a(c cVar) {
        ViewGroup viewGroup;
        View childAt;
        this.a = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_image, "id", "live_dialog_image")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_title, "id", "live_dialog_title")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_message, "id", "live_dialog_message")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar.g != null) {
            this.a.setVisibility(8);
            this.b.setVisibility(8);
            this.c.setVisibility(8);
            findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_top_block, "id", "live_dialog_top_block")).setVisibility(8);
            findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_title_message_block, "id", "live_dialog_title_message_block")).setVisibility(8);
            findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_bottom_block, "id", "live_dialog_bottom_block")).setVisibility(8);
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_frame, "id", "live_dialog_frame")), FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            frameLayout.addView(cVar.g);
            frameLayout.setVisibility(0);
        } else {
            if (cVar.c == null) {
                this.a.setVisibility(8);
                findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_image_block, "id", "live_dialog_image_block")).setVisibility(8);
            } else {
                a(cVar.c);
            }
            if (cVar.d != null) {
                this.b.setText(cVar.d);
                this.b.setVisibility(0);
            } else {
                this.b.setVisibility(8);
                findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_title_message_block, "id", "live_dialog_title_message_block")).setVisibility(8);
            }
            if (cVar.e != null) {
                this.c.setText(cVar.e);
            } else {
                this.c.setVisibility(8);
                findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_title_message_block, "id", "live_dialog_title_message_block")).setVisibility(8);
            }
        }
        if (cVar.n != null && (viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(android.R.id.content), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && (childAt = viewGroup.getChildAt(0)) != null && ZeusTransformUtils.instanceOf(childAt.getBackground(), GradientDrawable.class)) {
            GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(childAt.getBackground().mutate(), GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            gradientDrawable.setCornerRadius(UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), cVar.n.floatValue()));
            childAt.setBackground(gradientDrawable);
        }
        if (!(cVar.a == 0 || 4 == cVar.a || 5 == cVar.a || 6 == cVar.a || 7 == cVar.a ? !(cVar.h[0] == null && cVar.h[1] == null) : 1 != cVar.a ? 3 == cVar.a : !(cVar.h[2] == null && cVar.h[3] == null && cVar.h[4] == null))) {
            findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_container, "id", "live_dialog_container")).setVisibility(8);
        } else if (cVar.a == 0 || 3 == cVar.a || 4 == cVar.a || 5 == cVar.a || 6 == cVar.a || 7 == cVar.a) {
            Button button = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_btn_1, "id", "live_dialog_btn_1")), Button.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.d = button;
            a(button, 0, null, cVar);
            Button button2 = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_btn_2, "id", "live_dialog_btn_2")), Button.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.e = button2;
            a(button2, 1, findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_divider_vertical, "id", "live_dialog_divider_vertical")), cVar);
            this.g = findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_title_message_block, "id", "live_dialog_title_message_block"));
        } else {
            Button button3 = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_btn_1, "id", "live_dialog_btn_1")), Button.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.d = button3;
            a(button3, 2, findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_divider_1, "id", "live_dialog_divider_1")), cVar);
            Button button4 = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_btn_2, "id", "live_dialog_btn_2")), Button.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.e = button4;
            a(button4, 3, findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_divider_2, "id", "live_dialog_divider_2")), cVar);
            Button button5 = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_btn_3, "id", "live_dialog_btn_3")), Button.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.f = button5;
            a(button5, 4, findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_divider_3, "id", "live_dialog_divider_3")), cVar);
        }
        setCancelable(cVar.l);
        setCanceledOnTouchOutside(cVar.m);
        setOnCancelListener(cVar.i);
        setOnDismissListener(cVar.j);
        setOnShowListener(cVar.k);
    }

    private void b(final c cVar) {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_message, "id", "live_dialog_message")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = textView;
        if (textView != null && cVar.e != null) {
            this.c.setText(cVar.e);
        }
        setCancelable(cVar.l);
        setCanceledOnTouchOutside(cVar.m);
        setOnCancelListener(cVar.i);
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.livesdk.widget.j.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (cVar.j != null) {
                    cVar.j.onDismiss(dialogInterface2);
                }
                if (j.this.h == null || j.this.h.hasEnded()) {
                    return;
                }
                j.this.h.cancel();
            }
        });
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.bytedance.android.livesdk.widget.j.2
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (cVar.k != null) {
                    cVar.k.onShow(dialogInterface2);
                }
                View findViewById = j.this.findViewById(ZeusTransformUtils.mapRes(R.id.live_dialog_loading, "id", "live_dialog_loading"));
                if (findViewById == null) {
                    return;
                }
                j.this.h = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                j.this.h.setInterpolator(new LinearInterpolator());
                j.this.h.setRepeatMode(1);
                j.this.h.setRepeatCount(-1);
                j.this.h.setDuration(1000L);
                findViewById.startAnimation(j.this.h);
            }
        });
    }

    private void a(Button button, final int i, View view, c cVar) {
        final b bVar = cVar.h[i];
        if (bVar != null) {
            button.setText(bVar.b);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.widget.j.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (bVar.c == null) {
                        return;
                    }
                    bVar.c.onClick(j.this, i);
                }
            });
        } else {
            button.setVisibility(8);
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    public void a(Uri uri) {
        HSImageView hSImageView = this.a;
        if (hSImageView != null) {
            hSImageView.setImageURI(uri);
        }
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        setTitle(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getText(i));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(charSequence2);
        }
    }

    public void a(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(charSequence2);
        }
    }

    public TextView a() {
        return this.b;
    }

    public TextView b() {
        return this.c;
    }

    /* compiled from: LiveDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements k.a {
        private c a;

        @Override // com.bytedance.android.livesdk.widget.k.a
        public /* synthetic */ k.a b(int i, int i2, DialogInterface.OnClickListener onClickListener) {
            return a(i, i2, (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // com.bytedance.android.livesdk.widget.k.a
        public /* synthetic */ k.a b(DialogInterface.OnCancelListener onCancelListener) {
            return a((DialogInterface.OnCancelListener) ZeusTransformUtils.wrapperContextForParams(onCancelListener, DialogInterface.OnCancelListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // com.bytedance.android.livesdk.widget.k.a
        public /* synthetic */ k.a c(CharSequence charSequence) {
            return b((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public a(Context context) {
            this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
        }

        public a(Context context, int i) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            c cVar = new c();
            this.a = cVar;
            cVar.b = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a.a = i;
        }

        public a a(int i) {
            this.a.a = i;
            return this;
        }

        @Override // com.bytedance.android.livesdk.widget.k.a
        public Context getContext() {
            return this.a.b;
        }

        public a b(int i) {
            return a(this.a.b.getText(i));
        }

        public a a(CharSequence charSequence) {
            this.a.d = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        @Override // com.bytedance.android.livesdk.widget.k.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a d(int i) {
            return b(this.a.b.getText(i));
        }

        public a b(CharSequence charSequence) {
            this.a.e = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public a a(int i, int i2, DialogInterface.OnClickListener onClickListener) {
            return a(i, this.a.b.getText(i2), (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public a a(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (i > 4) {
                return this;
            }
            b bVar = this.a.h[i];
            if (bVar == null) {
                bVar = new b();
                this.a.h[i] = bVar;
            }
            bVar.a = i;
            bVar.b = charSequence2;
            bVar.c = onClickListener2;
            return this;
        }

        public k.a a(float f) {
            this.a.n = Float.valueOf(f);
            return this;
        }

        @Override // com.bytedance.android.livesdk.widget.k.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a d(boolean z) {
            this.a.l = z;
            return this;
        }

        public a b(boolean z) {
            this.a.m = z;
            return this;
        }

        public a a(DialogInterface.OnCancelListener onCancelListener) {
            this.a.i = (DialogInterface.OnCancelListener) ZeusTransformUtils.wrapperContextForParams(onCancelListener, DialogInterface.OnCancelListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public a a(DialogInterface.OnDismissListener onDismissListener) {
            this.a.j = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public a a(View view) {
            this.a.f = view;
            return this;
        }

        public a b(View view) {
            this.a.g = view;
            return this;
        }

        public j a() {
            return new j(this.a.b, this.a);
        }

        @Override // com.bytedance.android.livesdk.widget.k.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public j c() {
            j a = a();
            a.show();
            return a;
        }

        public j c(boolean z) {
            if (z) {
                j a = a();
                if (Build.VERSION.SDK_INT >= 26) {
                    a.getWindow().setType(2038);
                } else {
                    a.getWindow().setType(2002);
                }
                a.show();
                return a;
            }
            return c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c {
        int a;
        Context b;
        Uri c;
        CharSequence d;
        CharSequence e;
        View f;
        View g;
        b[] h;
        DialogInterface.OnCancelListener i;
        DialogInterface.OnDismissListener j;
        DialogInterface.OnShowListener k;
        boolean l;
        boolean m;
        Float n;

        private c() {
            this.a = 0;
            this.h = new b[5];
            this.l = true;
            this.m = true;
            this.n = null;
        }
    }
}
