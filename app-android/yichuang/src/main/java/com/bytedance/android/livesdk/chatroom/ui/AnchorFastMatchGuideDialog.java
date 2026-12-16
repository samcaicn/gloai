package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: AnchorFastMatchGuideDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 *2\u00020\u0001:\u0005)*+,-B\u0019\b\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0017\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\u001aH\u0016J\u0010\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0006\u0010#\u001a\u00020\u001aJ\u0010\u0010$\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010&\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010\u0012J\u0010\u0010'\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010(\u001a\u00020\u001aH\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "parameter", "Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$Parameter;", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$Parameter;)V", "type", "", "(Landroid/content/Context;I)V", "mBackPressedListener", "Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$OnBackPressedListener;", "mContentText", "Landroid/widget/TextView;", "mContext", "mLeftButton", "Landroid/widget/Button;", "mOutsideTouchListener", "Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$OnDialogOutsideTouchListener;", "mRightButton", "mRootView", "Landroid/view/View;", "mTitleText", "mTwoButtonLayout", "Landroid/widget/LinearLayout;", "dismiss", "", "initEvents", "param", "isOutOfBounds", "", "event", "Landroid/view/MotionEvent;", "onBackPressed", "onTouchEvent", "reset", "setOnBackPressedListener", "listener", "setOnDialogOutsideTouchListener", "setupViews", "show", "Builder", "Companion", "OnBackPressedListener", "OnDialogOutsideTouchListener", "Parameter", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AnchorFastMatchGuideDialog extends Dialog {
    public static final b a = new b(null);
    private Context b;
    private View c;
    private TextView d;
    private TextView e;
    private LinearLayout f;
    private Button g;
    private Button h;
    private c i;
    private d j;

    /* compiled from: AnchorFastMatchGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$OnBackPressedListener;", "", "onBackPressed", "", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface c {
        void a();
    }

    /* compiled from: AnchorFastMatchGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$OnDialogOutsideTouchListener;", "", "onOutsideTouch", "", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface d {
        void a();
    }

    public final void a() {
    }

    public /* synthetic */ AnchorFastMatchGuideDialog(Context context, e eVar, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), eVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private AnchorFastMatchGuideDialog(android.content.Context r5, com.bytedance.android.livesdk.chatroom.ui.AnchorFastMatchGuideDialog.e r6) {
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
            r4.b = r5
            int r5 = r6.getC()
            if (r5 <= 0) goto L28
            int r5 = r6.getC()
            goto L32
        L28:
            int r5 = com.byted.broadcast.lite.R.layout.ttlive_dialog_zero_link_room_close_layout
            java.lang.String r0 = "layout"
            java.lang.String r2 = "ttlive_dialog_zero_link_room_close_layout"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r2)
        L32:
            android.content.Context r0 = r4.getContext()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r2 = 0
            android.view.View r5 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r0, r5, r2, r1)
            java.lang.String r0 = "LayoutInflater.from(getC…).inflate(layoutId, null)"
            kotlin.jvm.internal.l.b(r5, r0)
            r4.c = r5
            r4.setContentView(r5)
            int r5 = r6.getB()
            r4.a(r5)
            r4.a(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.AnchorFastMatchGuideDialog.<init>(android.content.Context, com.bytedance.android.livesdk.chatroom.ui.c$e):void");
    }

    private final void a(int i) {
        Resources resources;
        Resources resources2;
        Resources resources3;
        this.d = (TextView) ZeusTransformUtils.preCheckCast(this.c.findViewById(ZeusTransformUtils.mapRes(R.id.room_center_title, "id", "room_center_title")), TextView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(this.c.findViewById(ZeusTransformUtils.mapRes(R.id.room_center_content, "id", "room_center_content")), TextView.class, "com.byted.broadcast.lite");
        this.f = (LinearLayout) ZeusTransformUtils.preCheckCast(this.c.findViewById(ZeusTransformUtils.mapRes(R.id.room_center_button_layout, "id", "room_center_button_layout")), LinearLayout.class, "com.byted.broadcast.lite");
        this.g = (Button) ZeusTransformUtils.preCheckCast(this.c.findViewById(ZeusTransformUtils.mapRes(R.id.room_center_button_left, "id", "room_center_button_left")), Button.class, "com.byted.broadcast.lite");
        this.h = (Button) ZeusTransformUtils.preCheckCast(this.c.findViewById(ZeusTransformUtils.mapRes(R.id.room_center_button_right, "id", "room_center_button_right")), Button.class, "com.byted.broadcast.lite");
        int i2 = 0;
        if (i == 1) {
            TextView textView = this.e;
            if (textView != null) {
                Context context = this.b;
                if (context != null && (resources3 = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite")) != null) {
                    i2 = resources3.getColor(ZeusTransformUtils.mapRes(R.color.ttlive_room_notice_dialog_details_color, "color", "ttlive_room_notice_dialog_details_color"));
                }
                textView.setTextColor(i2);
            }
            Context context2 = this.b;
            Drawable drawable = (context2 == null || (resources2 = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite")) == null) ? null : resources2.getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_arrow_blue, "drawable", "ttlive_icon_arrow_blue"));
            TextView textView2 = this.e;
            if (textView2 != null) {
                textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
            }
            TextView textView3 = this.e;
            if (textView3 != null) {
                Resources system = Resources.getSystem();
                kotlin.jvm.internal.l.b(system, "Resources.getSystem()");
                textView3.setCompoundDrawablePadding((int) ((system.getDisplayMetrics().density * 3.6f) + 0.5f));
                return;
            }
            return;
        }
        TextView textView4 = this.e;
        if (textView4 != null) {
            Context context3 = this.b;
            if (context3 != null && (resources = ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite")) != null) {
                i2 = resources.getColor(ZeusTransformUtils.mapRes(R.color.ttlive_room_notice_dialog_minor_textcolor, "color", "ttlive_room_notice_dialog_minor_textcolor"));
            }
            textView4.setTextColor(i2);
        }
    }

    private final void a(e eVar) {
        TextView textView;
        TextView textView2 = this.d;
        if (textView2 == null) {
            kotlin.jvm.internal.l.a();
        }
        textView2.setText(eVar.getD());
        TextView textView3 = this.e;
        if (textView3 == null) {
            kotlin.jvm.internal.l.a();
        }
        textView3.setText(eVar.getE());
        TextView textView4 = this.e;
        if (textView4 == null) {
            kotlin.jvm.internal.l.a();
        }
        textView4.setGravity(eVar.getF());
        Button button = this.g;
        if (button == null) {
            kotlin.jvm.internal.l.a();
        }
        button.setText(eVar.getG());
        Button button2 = this.h;
        if (button2 == null) {
            kotlin.jvm.internal.l.a();
        }
        button2.setText(eVar.getI());
        TextView textView5 = this.e;
        if (textView5 == null) {
            kotlin.jvm.internal.l.a();
        }
        textView5.setText(eVar.getE());
        TextView textView6 = this.e;
        if (textView6 == null) {
            kotlin.jvm.internal.l.a();
        }
        textView6.setGravity(eVar.getF());
        if (TextUtils.isEmpty(eVar.getE())) {
            TextView textView7 = this.e;
            if (textView7 == null) {
                kotlin.jvm.internal.l.a();
            }
            textView7.setVisibility(8);
        } else {
            TextView textView8 = this.e;
            if (textView8 == null) {
                kotlin.jvm.internal.l.a();
            }
            textView8.setVisibility(0);
        }
        if (eVar.getB() == 1 && (textView = this.e) != null) {
            textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(eVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        Button button3 = this.g;
        if (button3 != null) {
            button3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(eVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        Button button4 = this.h;
        if (button4 != null) {
            button4.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(eVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        setCanceledOnTouchOutside(eVar.getO());
        setCancelable(eVar.getP());
        setOnCancelListener(eVar.getL());
        setOnDismissListener(eVar.getM());
        setOnShowListener(eVar.getN());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorFastMatchGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements View.OnClickListener {
        final /* synthetic */ e b;

        f(e eVar) {
            this.b = eVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogInterface.OnClickListener k = this.b.getK();
            if (k != null) {
                k.onClick((DialogInterface) ZeusTransformUtils.preCheckCast(AnchorFastMatchGuideDialog.this, DialogInterface.class, "com.byted.broadcast.lite"), 3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorFastMatchGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements View.OnClickListener {
        final /* synthetic */ e b;

        g(e eVar) {
            this.b = eVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogInterface.OnClickListener h = this.b.getH();
            if (h != null) {
                h.onClick((DialogInterface) ZeusTransformUtils.preCheckCast(AnchorFastMatchGuideDialog.this, DialogInterface.class, "com.byted.broadcast.lite"), 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorFastMatchGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements View.OnClickListener {
        final /* synthetic */ e b;

        h(e eVar) {
            this.b = eVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogInterface.OnClickListener j = this.b.getJ();
            if (j != null) {
                j.onClick((DialogInterface) ZeusTransformUtils.preCheckCast(AnchorFastMatchGuideDialog.this, DialogInterface.class, "com.byted.broadcast.lite"), 2);
            }
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            Context context = this.b;
            if (context == null) {
                kotlin.jvm.internal.l.a();
            }
            layoutParams.width = (int) ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_room_center_dialog_width, "dimen", "ttlive_room_center_dialog_width"));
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
    public boolean onTouchEvent(MotionEvent event) {
        d dVar;
        kotlin.jvm.internal.l.d(event, "event");
        if (1 == event.getAction()) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "context");
            if (a(context, event) && (dVar = this.j) != null) {
                if (dVar == null) {
                    kotlin.jvm.internal.l.a();
                }
                dVar.a();
            }
        }
        return super.onTouchEvent(event);
    }

    private final boolean a(Context context, MotionEvent motionEvent) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        kotlin.jvm.internal.l.b(viewConfiguration, "ViewConfiguration.get(context)");
        int scaledWindowTouchSlop = viewConfiguration.getScaledWindowTouchSlop();
        if (getWindow() == null) {
            return true;
        }
        Window window = getWindow();
        kotlin.jvm.internal.l.b(window, "window");
        if (window.getDecorView() == null) {
            return true;
        }
        Window window2 = getWindow();
        kotlin.jvm.internal.l.b(window2, "window");
        View decorView = window2.getDecorView();
        int i = -scaledWindowTouchSlop;
        if (x < i || y < i) {
            return true;
        }
        kotlin.jvm.internal.l.b(decorView, "decorView");
        return x > decorView.getWidth() + scaledWindowTouchSlop || y > decorView.getHeight() + scaledWindowTouchSlop;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        c cVar = this.i;
        if (cVar != null) {
            if (cVar == null) {
                kotlin.jvm.internal.l.a();
            }
            cVar.a();
        }
        super.onBackPressed();
    }

    /* compiled from: AnchorFastMatchGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0005J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0005J\u001a\u0010\u001c\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010!J\u0010\u0010\"\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010#J\u0010\u0010$\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010&J\u0010\u0010'\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010)J\u001a\u0010*\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010+\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010-J\u0010\u0010.\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0014J\u0006\u00100\u001a\u00020\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u00061"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$Builder;", "", "context", "Landroid/content/Context;", "type", "", "(Landroid/content/Context;I)V", "mParam", "Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$Parameter;", "getMParam", "()Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$Parameter;", "setMParam", "(Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$Parameter;)V", "create", "Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog;", "setCanceledOnTouchOutside", "cancelable", "", "setContent", "text", "", "setContentGravity", "gravity", "setContentListener", "listener", "Landroid/content/DialogInterface$OnClickListener;", "setLayouId", "layoutId", "setLeftButton", "setOnBackPressedListener", "Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$OnBackPressedListener;", "setOnCancelListener", "onCancelListener", "Landroid/content/DialogInterface$OnCancelListener;", "setOnDialogOutsideTouchListener", "Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$OnDialogOutsideTouchListener;", "setOnDismissListener", "onDismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "setOnShowListener", "onShowListener", "Landroid/content/DialogInterface$OnShowListener;", "setRightButton", "setRoom", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setTitle", IHostAction.BUNDLE_TITLE, "show", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private e a;

        public a(Context context, int i) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            e eVar = new e();
            this.a = eVar;
            eVar.a(context2);
            this.a.a(i);
        }

        public final a a(int i) {
            this.a.b(i);
            return this;
        }

        public final a a(boolean z) {
            this.a.a(z);
            return this;
        }

        public final a a(CharSequence charSequence) {
            this.a.a((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"));
            return this;
        }

        public final a b(CharSequence charSequence) {
            this.a.b((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"));
            return this;
        }

        public final a b(int i) {
            this.a.c(i);
            return this;
        }

        public final a a(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.a.c(charSequence2);
            this.a.a(onClickListener2);
            return this;
        }

        public final a b(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.a.d(charSequence2);
            this.a.b(onClickListener2);
            return this;
        }

        public final a a(DialogInterface.OnClickListener onClickListener) {
            this.a.c((DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
            return this;
        }

        public final AnchorFastMatchGuideDialog a() {
            return new AnchorFastMatchGuideDialog((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.a, null);
        }
    }

    /* compiled from: AnchorFastMatchGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010\u001dR\u001c\u0010-\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u001c\u00100\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010!\"\u0004\b2\u0010#R\u001c\u00103\u001a\u0004\u0018\u000104X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u00109\u001a\u0004\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010?\u001a\u0004\u0018\u00010@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010E\u001a\u0004\u0018\u00010FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001c\u0010K\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u0015\"\u0004\bM\u0010\u0017R\u001c\u0010N\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010!\"\u0004\bP\u0010#R\u001c\u0010Q\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u0015\"\u0004\bS\u0010\u0017R\u001a\u0010T\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\u001b\"\u0004\bV\u0010\u001dR\u001c\u0010W\u001a\u0004\u0018\u00010XX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\¨\u0006]"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$Parameter;", "", "()V", "mBackPressedListener", "Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$OnBackPressedListener;", "getMBackPressedListener", "()Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$OnBackPressedListener;", "setMBackPressedListener", "(Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$OnBackPressedListener;)V", "mCancelable", "", "getMCancelable", "()Z", "setMCancelable", "(Z)V", "mCanceledOnTouchOutside", "getMCanceledOnTouchOutside", "setMCanceledOnTouchOutside", "mContent", "", "getMContent", "()Ljava/lang/CharSequence;", "setMContent", "(Ljava/lang/CharSequence;)V", "mContentGravity", "", "getMContentGravity", "()I", "setMContentGravity", "(I)V", "mContentListener", "Landroid/content/DialogInterface$OnClickListener;", "getMContentListener", "()Landroid/content/DialogInterface$OnClickListener;", "setMContentListener", "(Landroid/content/DialogInterface$OnClickListener;)V", "mContext", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mLayoutId", "getMLayoutId", "setMLayoutId", "mLeftButtonText", "getMLeftButtonText", "setMLeftButtonText", "mLeftListener", "getMLeftListener", "setMLeftListener", "mOnCancelListener", "Landroid/content/DialogInterface$OnCancelListener;", "getMOnCancelListener", "()Landroid/content/DialogInterface$OnCancelListener;", "setMOnCancelListener", "(Landroid/content/DialogInterface$OnCancelListener;)V", "mOnDismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "getMOnDismissListener", "()Landroid/content/DialogInterface$OnDismissListener;", "setMOnDismissListener", "(Landroid/content/DialogInterface$OnDismissListener;)V", "mOnShowListener", "Landroid/content/DialogInterface$OnShowListener;", "getMOnShowListener", "()Landroid/content/DialogInterface$OnShowListener;", "setMOnShowListener", "(Landroid/content/DialogInterface$OnShowListener;)V", "mOutsideTouchListener", "Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$OnDialogOutsideTouchListener;", "getMOutsideTouchListener", "()Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$OnDialogOutsideTouchListener;", "setMOutsideTouchListener", "(Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$OnDialogOutsideTouchListener;)V", "mRightButtonText", "getMRightButtonText", "setMRightButtonText", "mRightListener", "getMRightListener", "setMRightListener", "mTitle", "getMTitle", "setMTitle", "mType", "getMType", "setMType", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e {
        private Context a;
        private int b;
        private int c;
        private CharSequence d;
        private CharSequence e;
        private int f;
        private CharSequence g;
        private DialogInterface.OnClickListener h;
        private CharSequence i;
        private DialogInterface.OnClickListener j;
        private DialogInterface.OnClickListener k;
        private DialogInterface.OnCancelListener l;
        private DialogInterface.OnDismissListener m;
        private DialogInterface.OnShowListener n;
        private boolean o = true;
        private boolean p = true;

        /* renamed from: a, reason: from getter */
        public final Context getA() {
            return this.a;
        }

        public final void a(Context context) {
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        public final void a(int i) {
            this.b = i;
        }

        /* renamed from: b, reason: from getter */
        public final int getB() {
            return this.b;
        }

        public final void b(int i) {
            this.c = i;
        }

        /* renamed from: c, reason: from getter */
        public final int getC() {
            return this.c;
        }

        public final void a(CharSequence charSequence) {
            this.d = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        }

        /* renamed from: d, reason: from getter */
        public final CharSequence getD() {
            return this.d;
        }

        public final void b(CharSequence charSequence) {
            this.e = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        }

        /* renamed from: e, reason: from getter */
        public final CharSequence getE() {
            return this.e;
        }

        public final void c(int i) {
            this.f = i;
        }

        /* renamed from: f, reason: from getter */
        public final int getF() {
            return this.f;
        }

        public final void c(CharSequence charSequence) {
            this.g = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        }

        /* renamed from: g, reason: from getter */
        public final CharSequence getG() {
            return this.g;
        }

        public final void a(DialogInterface.OnClickListener onClickListener) {
            this.h = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        }

        /* renamed from: h, reason: from getter */
        public final DialogInterface.OnClickListener getH() {
            return this.h;
        }

        public final void d(CharSequence charSequence) {
            this.i = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        }

        /* renamed from: i, reason: from getter */
        public final CharSequence getI() {
            return this.i;
        }

        public final void b(DialogInterface.OnClickListener onClickListener) {
            this.j = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        }

        /* renamed from: j, reason: from getter */
        public final DialogInterface.OnClickListener getJ() {
            return this.j;
        }

        public final void c(DialogInterface.OnClickListener onClickListener) {
            this.k = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        }

        /* renamed from: k, reason: from getter */
        public final DialogInterface.OnClickListener getK() {
            return this.k;
        }

        /* renamed from: l, reason: from getter */
        public final DialogInterface.OnCancelListener getL() {
            return this.l;
        }

        /* renamed from: m, reason: from getter */
        public final DialogInterface.OnDismissListener getM() {
            return this.m;
        }

        /* renamed from: n, reason: from getter */
        public final DialogInterface.OnShowListener getN() {
            return this.n;
        }

        public final void a(boolean z) {
            this.o = z;
        }

        /* renamed from: o, reason: from getter */
        public final boolean getO() {
            return this.o;
        }

        /* renamed from: p, reason: from getter */
        public final boolean getP() {
            return this.p;
        }
    }

    /* compiled from: AnchorFastMatchGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog$Companion;", "", "()V", "DIALOG_TYPE_CONTENT_BUTTON", "", "DIALOG_TYPE_CONTENT_TIPS", "newInstance", "Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog;", "context", "Landroid/content/Context;", "type", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
