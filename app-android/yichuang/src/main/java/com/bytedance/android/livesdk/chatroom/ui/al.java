package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RoomCenterDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class al extends Dialog {
    private Context a;
    private RelativeLayout b;
    private LiveRoundImageView c;
    private HSImageView d;
    private View e;
    private TextView f;
    private TextView g;
    private Button h;
    private TextView i;
    private LinearLayout j;
    private Button k;
    private Button l;
    private Button m;
    private View n;
    private b o;
    private c p;

    /* compiled from: RoomCenterDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a();
    }

    /* compiled from: RoomCenterDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface c {
        void a();
    }

    public void a() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private al(android.content.Context r5, com.bytedance.android.livesdk.chatroom.ui.al.d r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            int r0 = com.byted.broadcast.lite.R.style.ttlive_live_dialog
            java.lang.String r2 = "style"
            java.lang.String r3 = "ttlive_live_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r4.<init>(r5, r0)
            android.content.Context r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
            r4.a = r5
            int r5 = r6.c
            if (r5 <= 0) goto L24
            int r5 = r6.c
            goto L2e
        L24:
            int r5 = com.byted.broadcast.lite.R.layout.ttlive_dialog_room_center_layout
            java.lang.String r0 = "layout"
            java.lang.String r2 = "ttlive_dialog_room_center_layout"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r2)
        L2e:
            android.content.Context r0 = r4.getContext()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r2 = 0
            android.view.View r5 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r0, r5, r2, r1)
            r4.e = r5
            r4.setContentView(r5)
            int r5 = r6.b
            r4.a(r5)
            r4.a(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.al.<init>(android.content.Context, com.bytedance.android.livesdk.chatroom.ui.al$d):void");
    }

    private void a(int i) {
        this.b = (RelativeLayout) ZeusTransformUtils.preCheckCast(this.e.findViewById(ZeusTransformUtils.mapRes(R.id.top_image_container, "id", "top_image_container")), RelativeLayout.class, "com.byted.broadcast.lite");
        this.c = (LiveRoundImageView) ZeusTransformUtils.preCheckCast(this.e.findViewById(ZeusTransformUtils.mapRes(R.id.top_image, "id", "top_image")), LiveRoundImageView.class, "com.byted.broadcast.lite");
        this.d = (HSImageView) ZeusTransformUtils.preCheckCast(this.e.findViewById(ZeusTransformUtils.mapRes(R.id.top_close, "id", "top_close")), HSImageView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(this.e.findViewById(ZeusTransformUtils.mapRes(R.id.room_center_title, "id", "room_center_title")), TextView.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(this.e.findViewById(ZeusTransformUtils.mapRes(R.id.room_center_content, "id", "room_center_content")), TextView.class, "com.byted.broadcast.lite");
        this.h = (Button) ZeusTransformUtils.preCheckCast(this.e.findViewById(ZeusTransformUtils.mapRes(R.id.room_center_button, "id", "room_center_button")), Button.class, "com.byted.broadcast.lite");
        this.i = (TextView) ZeusTransformUtils.preCheckCast(this.e.findViewById(ZeusTransformUtils.mapRes(R.id.room_center_bottom_tip, "id", "room_center_bottom_tip")), TextView.class, "com.byted.broadcast.lite");
        this.j = (LinearLayout) ZeusTransformUtils.preCheckCast(this.e.findViewById(ZeusTransformUtils.mapRes(R.id.room_center_button_layout, "id", "room_center_button_layout")), LinearLayout.class, "com.byted.broadcast.lite");
        this.k = (Button) ZeusTransformUtils.preCheckCast(this.e.findViewById(ZeusTransformUtils.mapRes(R.id.room_center_button_left, "id", "room_center_button_left")), Button.class, "com.byted.broadcast.lite");
        this.l = (Button) ZeusTransformUtils.preCheckCast(this.e.findViewById(ZeusTransformUtils.mapRes(R.id.room_center_button_right, "id", "room_center_button_right")), Button.class, "com.byted.broadcast.lite");
        this.m = (Button) ZeusTransformUtils.preCheckCast(this.e.findViewById(ZeusTransformUtils.mapRes(R.id.room_center_button_middle, "id", "room_center_button_middle")), Button.class, "com.byted.broadcast.lite");
        this.n = this.e.findViewById(ZeusTransformUtils.mapRes(R.id.middle_btn_line, "id", "middle_btn_line"));
        if (i == 1) {
            this.h.setVisibility(0);
            this.j.setVisibility(8);
            return;
        }
        if (i != 2) {
            if (i == 3) {
                this.h.setVisibility(8);
                this.j.setVisibility(0);
                return;
            }
            return;
        }
        this.h.setVisibility(8);
        this.j.setVisibility(0);
        Button button = this.m;
        if (button != null) {
            button.setVisibility(8);
            this.n.setVisibility(8);
        }
    }

    private void a(final d dVar) {
        this.f.setText(dVar.f);
        if (TextUtils.isEmpty(dVar.f)) {
            this.f.setVisibility(8);
        } else {
            this.f.setVisibility(0);
        }
        this.g.setText(dVar.g);
        this.g.setGravity(dVar.h);
        if (TextUtils.isEmpty(dVar.g)) {
            this.g.setVisibility(8);
        } else {
            this.g.setVisibility(0);
        }
        if (dVar.b == 1) {
            this.h.setVisibility(0);
            this.j.setVisibility(8);
            this.h.setText(dVar.i);
            this.h.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.al.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    dVar.j.onClick(al.this, 0);
                }
            });
        } else if (dVar.b == 2) {
            this.h.setVisibility(8);
            Button button = this.m;
            if (button != null) {
                button.setVisibility(8);
                this.n.setVisibility(8);
            }
            this.j.setVisibility(0);
            this.k.setText(dVar.k);
            if (dVar.l != 0) {
                this.k.setTextColor(dVar.l);
            }
            if (dVar.y != 0) {
                Button button2 = this.k;
                button2.setTextAppearance((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(button2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), dVar.y);
            }
            if (dVar.z != 0) {
                Button button3 = this.l;
                button3.setTextAppearance((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(button3.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), dVar.z);
            }
            this.l.setText(dVar.n);
            this.k.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.al.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    dVar.m.onClick(al.this, 1);
                }
            });
            this.l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.al.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    dVar.o.onClick(al.this, 2);
                }
            });
        } else if (dVar.b == 3) {
            this.h.setVisibility(8);
            this.j.setVisibility(0);
            this.k.setText(dVar.k);
            this.m.setText(dVar.p);
            this.l.setText(dVar.n);
            if (dVar.l != 0) {
                this.k.setTextColor(dVar.l);
            }
            if (dVar.y != 0) {
                Button button4 = this.k;
                button4.setTextAppearance((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(button4.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), dVar.y);
            }
            if (dVar.A != 0) {
                Button button5 = this.m;
                button5.setTextAppearance((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(button5.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), dVar.A);
            }
            if (dVar.z != 0) {
                Button button6 = this.l;
                button6.setTextAppearance((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(button6.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), dVar.z);
            }
            this.k.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.al.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    dVar.m.onClick(al.this, 1);
                }
            });
            this.m.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.al.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    dVar.q.onClick(al.this, 2);
                }
            });
            this.l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.al.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    dVar.o.onClick(al.this, 3);
                }
            });
        }
        if (dVar.d != null) {
            this.b.setVisibility(0);
            this.c.setImageDrawable(dVar.d);
            this.c.setOnClickListener(dVar.s);
            this.d.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.al.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    al.this.dismiss();
                }
            });
        }
        if (!TextUtils.isEmpty(dVar.r)) {
            this.i.setVisibility(0);
            this.i.setText(dVar.r);
            this.i.setOnClickListener(dVar.s);
        }
        setCanceledOnTouchOutside(dVar.x);
        setCancelable(dVar.w);
        setOnCancelListener(dVar.t);
        setOnDismissListener(dVar.u);
        setOnShowListener(dVar.v);
    }

    public void a(String str) {
        this.h.setText(str);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = (int) ZeusTransformUtils.getResources(this.a, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_room_center_dialog_width, "dimen", "ttlive_room_center_dialog_width"));
            layoutParams.height = -2;
            window.setAttributes(layoutParams);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        a();
        super.dismiss();
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        c cVar;
        if (1 == motionEvent.getAction() && a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), motionEvent) && (cVar = this.p) != null) {
            cVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    private boolean a(Context context, MotionEvent motionEvent) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int scaledWindowTouchSlop = ViewConfiguration.get(context2).getScaledWindowTouchSlop();
        if (getWindow() == null || getWindow().getDecorView() == null) {
            return true;
        }
        View decorView = getWindow().getDecorView();
        int i = -scaledWindowTouchSlop;
        return x < i || y < i || x > decorView.getWidth() + scaledWindowTouchSlop || y > decorView.getHeight() + scaledWindowTouchSlop;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        b bVar = this.o;
        if (bVar != null) {
            bVar.a();
        }
        super.onBackPressed();
    }

    /* compiled from: RoomCenterDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        d a;

        public a(Context context, int i) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            d dVar = new d();
            this.a = dVar;
            dVar.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            this.a.b = i;
        }

        public a a(int i) {
            this.a.y = i;
            return this;
        }

        public a b(int i) {
            this.a.z = i;
            return this;
        }

        public a a(boolean z) {
            this.a.w = z;
            return this;
        }

        public a b(boolean z) {
            this.a.x = z;
            return this;
        }

        public a c(int i) {
            this.a.c = i;
            return this;
        }

        public a a(DialogInterface.OnCancelListener onCancelListener) {
            this.a.t = (DialogInterface.OnCancelListener) ZeusTransformUtils.wrapperContextForParams(onCancelListener, DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite");
            return this;
        }

        public a d(int i) {
            return a(this.a.a.getText(i));
        }

        public a a(CharSequence charSequence) {
            this.a.f = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            return this;
        }

        public a e(int i) {
            return b(this.a.a.getText(i));
        }

        public a b(CharSequence charSequence) {
            this.a.g = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            return this;
        }

        public a f(int i) {
            this.a.h = i;
            return this;
        }

        public a a(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.a.i = charSequence2;
            this.a.j = onClickListener2;
            return this;
        }

        public a b(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.a.k = charSequence2;
            this.a.m = onClickListener2;
            return this;
        }

        public a a(int i, DialogInterface.OnClickListener onClickListener) {
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            d dVar = this.a;
            dVar.k = dVar.a.getText(i);
            this.a.m = onClickListener2;
            return this;
        }

        public a c(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.a.n = charSequence2;
            this.a.o = onClickListener2;
            return this;
        }

        public a b(int i, DialogInterface.OnClickListener onClickListener) {
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            d dVar = this.a;
            dVar.n = dVar.a.getText(i);
            this.a.o = onClickListener2;
            return this;
        }

        public a a(Drawable drawable, View.OnClickListener onClickListener) {
            View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
            this.a.d = drawable;
            this.a.e = onClickListener2;
            return this;
        }

        public al a() {
            return new al(this.a.a, this.a);
        }

        public al b() {
            al a = a();
            a.show();
            return a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RoomCenterDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class d {
        int A;
        Context a;
        int b;
        int c;
        Drawable d;
        View.OnClickListener e;
        CharSequence f;
        CharSequence g;
        int h;
        CharSequence i;
        DialogInterface.OnClickListener j;
        CharSequence k;
        int l;
        DialogInterface.OnClickListener m;
        CharSequence n;
        DialogInterface.OnClickListener o;
        CharSequence p;
        DialogInterface.OnClickListener q;
        CharSequence r;
        View.OnClickListener s;
        DialogInterface.OnCancelListener t;
        DialogInterface.OnDismissListener u;
        DialogInterface.OnShowListener v;
        boolean w;
        boolean x;
        int y;
        int z;

        private d() {
            this.w = true;
            this.x = true;
            this.y = 0;
            this.z = 0;
            this.A = 0;
        }
    }
}
