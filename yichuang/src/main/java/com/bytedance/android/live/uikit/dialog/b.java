package com.bytedance.android.live.uikit.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.uikit.dialog.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AlertDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends Dialog implements DialogInterface {
    private static InterfaceC0027b b;
    private com.bytedance.android.live.uikit.dialog.a a;

    /* compiled from: AlertDialog.java */
    /* renamed from: com.bytedance.android.live.uikit.dialog.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0027b {
        boolean isToggled();
    }

    public static void a(InterfaceC0027b interfaceC0027b) {
        b = (InterfaceC0027b) ZeusTransformUtils.wrapperContextForParams(interfaceC0027b, InterfaceC0027b.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(android.content.Context r3, int r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            int r4 = a(r3, r4)
            r2.<init>(r3, r4)
            com.bytedance.android.live.uikit.dialog.a r3 = new com.bytedance.android.live.uikit.dialog.a
            android.content.Context r4 = r2.getContext()
            android.content.Context r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            android.view.Window r0 = r2.getWindow()
            r3.<init>(r4, r2, r0)
            r2.a = r3
            com.bytedance.android.live.uikit.dialog.b$b r3 = com.bytedance.android.live.uikit.dialog.b.b
            if (r3 == 0) goto L31
            return
        L31:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "NightMode is NUll"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.uikit.dialog.b.<init>(android.content.Context, int):void");
    }

    static int a(Context context, int i) {
        if (i == 1) {
            return ZeusTransformUtils.mapRes(R.style.SSTheme_Dialog_Alert, "style", "SSTheme_Dialog_Alert");
        }
        if (i == 2) {
            return ZeusTransformUtils.mapRes(R.style.SSTheme_Dialog_Alert_Night, "style", "SSTheme_Dialog_Alert_Night");
        }
        if (i >= 16777216) {
            return i;
        }
        InterfaceC0027b interfaceC0027b = b;
        return (interfaceC0027b == null || !interfaceC0027b.isToggled()) ? ZeusTransformUtils.mapRes(R.style.SSTheme_Dialog_Alert, "style", "SSTheme_Dialog_Alert") : ZeusTransformUtils.mapRes(R.style.SSTheme_Dialog_Alert_Night, "style", "SSTheme_Dialog_Alert_Night");
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        super.setTitle(charSequence2);
        this.a.a(charSequence2);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.a();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.a.a(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.a.b(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    /* compiled from: AlertDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        private final a.C0025a a;
        private int b;

        public a(Context context) {
            this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), 0);
        }

        public a(Context context, int i) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = new a.C0025a(new ContextThemeWrapper(context2, b.a(context2, i)));
            this.b = i;
        }

        public Context getContext() {
            return this.a.a;
        }

        public a a(CharSequence charSequence) {
            this.a.f = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(int i) {
            a.C0025a c0025a = this.a;
            c0025a.h = c0025a.a.getText(i);
            return this;
        }

        public a b(CharSequence charSequence) {
            this.a.h = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(int i, DialogInterface.OnClickListener onClickListener) {
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            a.C0025a c0025a = this.a;
            c0025a.i = c0025a.a.getText(i);
            this.a.j = onClickListener2;
            return this;
        }

        public a a(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.a.i = charSequence2;
            this.a.j = onClickListener2;
            return this;
        }

        public a b(int i, DialogInterface.OnClickListener onClickListener) {
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            a.C0025a c0025a = this.a;
            c0025a.k = c0025a.a.getText(i);
            this.a.l = onClickListener2;
            return this;
        }

        public a b(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.a.k = charSequence2;
            this.a.l = onClickListener2;
            return this;
        }

        public a a(boolean z) {
            this.a.o = z;
            return this;
        }

        public a a(DialogInterface.OnCancelListener onCancelListener) {
            this.a.p = (DialogInterface.OnCancelListener) ZeusTransformUtils.wrapperContextForParams(onCancelListener, DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(DialogInterface.OnKeyListener onKeyListener) {
            this.a.r = (DialogInterface.OnKeyListener) ZeusTransformUtils.wrapperContextForParams(onKeyListener, DialogInterface.OnKeyListener.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.a.s = charSequenceArr;
            this.a.u = onClickListener2;
            return this;
        }

        public a a(View view) {
            this.a.w = view;
            this.a.v = 0;
            this.a.B = false;
            return this;
        }

        public b a() {
            b bVar = new b(this.a.a, this.b);
            this.a.a(bVar.a);
            bVar.setCancelable(this.a.o);
            if (this.a.o) {
                bVar.setCanceledOnTouchOutside(true);
            }
            bVar.setOnCancelListener(this.a.p);
            bVar.setOnDismissListener(this.a.q);
            if (this.a.r != null) {
                bVar.setOnKeyListener(this.a.r);
            }
            return bVar;
        }

        public b b() {
            b a = a();
            a.show();
            return a;
        }
    }
}
