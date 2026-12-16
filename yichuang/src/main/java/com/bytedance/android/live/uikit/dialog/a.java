package com.bytedance.android.live.uikit.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* compiled from: AlertController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private TextView A;
    private TextView B;
    private View C;
    private boolean D;
    private ListAdapter E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private int K;
    private int L;
    private int M;
    private Handler N;
    private final View.OnClickListener O;
    private final Context a;
    private final DialogInterface b;
    private final Window c;
    private CharSequence d;
    private CharSequence e;
    private ListView f;
    private View g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private boolean m;
    private Button n;
    private CharSequence o;
    private Message p;
    private Button q;
    private CharSequence r;
    private Message s;
    private Button t;
    private CharSequence u;
    private Message v;
    private ScrollView w;
    private int x;
    private Drawable y;
    private ImageView z;

    private static boolean a(Context context) {
        return false;
    }

    static /* synthetic */ ListAdapter a(a aVar, ListAdapter listAdapter) {
        ListAdapter listAdapter2 = (ListAdapter) ZeusTransformUtils.wrapperContextForParams(listAdapter, ListAdapter.class, "com.byted.broadcast.lite");
        aVar.E = listAdapter2;
        return listAdapter2;
    }

    /* compiled from: AlertController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class b extends Handler {
        private WeakReference<DialogInterface> a;

        public b(DialogInterface dialogInterface) {
            this.a = new WeakReference<>((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite"));
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == -3 || i == -2 || i == -1) {
                ((DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(message.obj, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).onClick((DialogInterface) ZeusTransformUtils.preCheckCast(this.a.get(), DialogInterface.class, "com.byted.broadcast.lite"), message.what);
            } else {
                if (i != 1) {
                    return;
                }
                ((DialogInterface) ZeusTransformUtils.preCheckCast(message.obj, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            }
        }
    }

    public a(Context context, DialogInterface dialogInterface, Window window) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        this.m = false;
        this.x = 0;
        this.F = -1;
        this.M = 0;
        this.O = new View.OnClickListener() { // from class: com.bytedance.android.live.uikit.dialog.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Message obtain = (view != a.this.n || a.this.p == null) ? (view != a.this.q || a.this.s == null) ? (view != a.this.t || a.this.v == null) ? null : Message.obtain(a.this.v) : Message.obtain(a.this.s) : Message.obtain(a.this.p);
                if (obtain != null) {
                    obtain.sendToTarget();
                }
                a.this.N.obtainMessage(1, a.this.b).sendToTarget();
            }
        };
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.b = dialogInterface2;
        this.c = window;
        this.N = new b(dialogInterface2);
        this.G = ZeusTransformUtils.mapRes(R.layout.liveuikit_ss_alert_dialog, "layout", "liveuikit_ss_alert_dialog");
        this.H = 0;
        this.I = ZeusTransformUtils.mapRes(R.layout.liveuikit_ss_select_dialog, "layout", "liveuikit_ss_select_dialog");
        this.J = ZeusTransformUtils.mapRes(R.layout.liveuikit_ss_select_dialog_multichoice, "layout", "liveuikit_ss_select_dialog_multichoice");
        this.K = ZeusTransformUtils.mapRes(R.layout.liveuikit_ss_select_dialog_singlechoice, "layout", "liveuikit_ss_select_dialog_singlechoice");
        this.L = ZeusTransformUtils.mapRes(R.layout.liveuikit_ss_select_dialog_item, "layout", "liveuikit_ss_select_dialog_item");
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite");
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public void a() {
        this.c.requestFeature(1);
        this.c.setContentView(b());
        d();
        c();
    }

    private int b() {
        int i = this.H;
        if (i == 0) {
            return this.G;
        }
        return this.M == 1 ? i : this.G;
    }

    public void a(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        this.d = charSequence2;
        TextView textView = this.A;
        if (textView != null) {
            textView.setText(charSequence2);
        }
    }

    public void b(View view) {
        this.C = view;
    }

    public void b(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        this.e = charSequence2;
        TextView textView = this.B;
        if (textView != null) {
            textView.setText(charSequence2);
        }
    }

    public void a(int i) {
        this.g = null;
        this.h = i;
        this.m = false;
    }

    public void c(View view) {
        this.g = view;
        this.h = 0;
        this.m = false;
    }

    public void a(View view, int i, int i2, int i3, int i4) {
        this.g = view;
        this.h = 0;
        this.m = true;
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.l = i4;
    }

    public void a(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        if (message == null && onClickListener2 != null) {
            message = this.N.obtainMessage(i, onClickListener2);
        }
        if (i == -3) {
            this.u = charSequence2;
            this.v = message;
        } else if (i == -2) {
            this.r = charSequence2;
            this.s = message;
        } else {
            if (i == -1) {
                this.o = charSequence2;
                this.p = message;
                return;
            }
            throw new IllegalArgumentException("Button does not exist");
        }
    }

    public void b(int i) {
        this.y = null;
        this.x = i;
        ImageView imageView = this.z;
        if (imageView != null) {
            if (i != 0) {
                imageView.setImageResource(i);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void a(Drawable drawable) {
        this.y = drawable;
        this.x = 0;
        ImageView imageView = this.z;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public int c(int i) {
        TypedValue typedValue = new TypedValue();
        this.a.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId;
    }

    public void a(boolean z) {
        this.D = z;
    }

    public boolean a(int i, KeyEvent keyEvent) {
        ScrollView scrollView = this.w;
        return scrollView != null && scrollView.executeKeyEvent(keyEvent);
    }

    public boolean b(int i, KeyEvent keyEvent) {
        ScrollView scrollView = this.w;
        return scrollView != null && scrollView.executeKeyEvent(keyEvent);
    }

    private void c() {
        if (Build.VERSION.SDK_INT < 20) {
            return;
        }
        View decorView = this.c.getDecorView();
        final View findViewById = this.c.findViewById(ZeusTransformUtils.mapRes(R.id.parentPanel, "id", "parentPanel"));
        if (findViewById == null || decorView == null) {
            return;
        }
        decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.android.live.uikit.dialog.a.2
            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (windowInsets.isRound()) {
                    int dimensionPixelOffset = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.a, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimensionPixelOffset(ZeusTransformUtils.mapRes(R.dimen.alert_dialog_round_padding, "dimen", "alert_dialog_round_padding"));
                    findViewById.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
                }
                return windowInsets.consumeSystemWindowInsets();
            }
        });
        decorView.setFitsSystemWindows(true);
        decorView.requestApplyInsets();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d() {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.uikit.dialog.a.d():void");
    }

    private boolean a(ViewGroup viewGroup) {
        if (this.C != null) {
            viewGroup.addView(this.C, 0, new ViewGroup.LayoutParams(-1, -2));
            this.c.findViewById(ZeusTransformUtils.mapRes(R.id.title_template, "id", "title_template")).setVisibility(8);
        } else {
            this.z = (ImageView) ZeusTransformUtils.preCheckCast(this.c.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon")), ImageView.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(this.d)) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.c.findViewById(ZeusTransformUtils.mapRes(R.id.alertTitle, "id", "alertTitle")), TextView.class, "com.byted.broadcast.lite");
                this.A = textView;
                textView.setText(this.d);
                int i = this.x;
                if (i != 0) {
                    this.z.setImageResource(i);
                } else {
                    Drawable drawable = this.y;
                    if (drawable != null) {
                        this.z.setImageDrawable(drawable);
                    } else {
                        this.A.setPadding(this.z.getPaddingLeft(), this.z.getPaddingTop(), this.z.getPaddingRight(), this.z.getPaddingBottom());
                        this.z.setVisibility(8);
                    }
                }
            } else {
                this.c.findViewById(ZeusTransformUtils.mapRes(R.id.title_template, "id", "title_template")).setVisibility(8);
                this.z.setVisibility(8);
                viewGroup.setVisibility(8);
                return false;
            }
        }
        return true;
    }

    private void b(ViewGroup viewGroup) {
        ScrollView scrollView = (ScrollView) ZeusTransformUtils.preCheckCast(this.c.findViewById(ZeusTransformUtils.mapRes(R.id.scrollView, "id", "scrollView")), ScrollView.class, "com.byted.broadcast.lite");
        this.w = scrollView;
        scrollView.setFocusable(false);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.c.findViewById(ZeusTransformUtils.mapRes(R.id.message, "id", "message")), TextView.class, "com.byted.broadcast.lite");
        this.B = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.e;
        if (charSequence != null) {
            textView.setText(charSequence);
        } else {
            textView.setVisibility(8);
            this.w.removeView(this.B);
            if (this.f != null) {
                ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(this.w.getParent(), ViewGroup.class, "com.byted.broadcast.lite");
                int indexOfChild = viewGroup2.indexOfChild(this.w);
                viewGroup2.removeViewAt(indexOfChild);
                viewGroup2.addView(this.f, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroup.setVisibility(8);
            }
        }
        final View findViewById = this.c.findViewById(ZeusTransformUtils.mapRes(R.id.scrollIndicatorUp, "id", "scrollIndicatorUp"));
        final View findViewById2 = this.c.findViewById(ZeusTransformUtils.mapRes(R.id.scrollIndicatorDown, "id", "scrollIndicatorDown"));
        if (findViewById == null && findViewById2 == null) {
            return;
        }
        if (this.e != null) {
            this.w.post(new Runnable() { // from class: com.bytedance.android.live.uikit.dialog.a.3
                @Override // java.lang.Runnable
                public void run() {
                    a.b(a.this.w, findViewById, findViewById2);
                }
            });
            return;
        }
        ListView listView = this.f;
        if (listView != null) {
            listView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.bytedance.android.live.uikit.dialog.a.4
                @Override // android.widget.AbsListView.OnScrollListener
                public void onScrollStateChanged(AbsListView absListView, int i) {
                }

                @Override // android.widget.AbsListView.OnScrollListener
                public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                    a.b(absListView, findViewById, findViewById2);
                }
            });
            this.f.post(new Runnable() { // from class: com.bytedance.android.live.uikit.dialog.a.5
                @Override // java.lang.Runnable
                public void run() {
                    a.b(a.this.f, findViewById, findViewById2);
                }
            });
            return;
        }
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
        }
        if (findViewById2 != null) {
            viewGroup.removeView(findViewById2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(View view, View view2, View view3) {
        if (Build.VERSION.SDK_INT < 14) {
            return;
        }
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    private boolean e() {
        int i;
        Button button = (Button) ZeusTransformUtils.preCheckCast(this.c.findViewById(ZeusTransformUtils.mapRes(R.id.button1, "id", "button1")), Button.class, "com.byted.broadcast.lite");
        this.n = button;
        button.setOnClickListener(this.O);
        if (TextUtils.isEmpty(this.o)) {
            this.n.setVisibility(8);
            i = 0;
        } else {
            this.n.setText(this.o);
            this.n.setVisibility(0);
            i = 1;
        }
        Button button2 = (Button) ZeusTransformUtils.preCheckCast(this.c.findViewById(ZeusTransformUtils.mapRes(R.id.button2, "id", "button2")), Button.class, "com.byted.broadcast.lite");
        this.q = button2;
        button2.setOnClickListener(this.O);
        if (TextUtils.isEmpty(this.r)) {
            this.q.setVisibility(8);
        } else {
            this.q.setText(this.r);
            this.q.setVisibility(0);
            i |= 2;
        }
        Button button3 = (Button) ZeusTransformUtils.preCheckCast(this.c.findViewById(ZeusTransformUtils.mapRes(R.id.button3, "id", "button3")), Button.class, "com.byted.broadcast.lite");
        this.t = button3;
        button3.setOnClickListener(this.O);
        if (TextUtils.isEmpty(this.u)) {
            this.t.setVisibility(8);
        } else {
            this.t.setText(this.u);
            this.t.setVisibility(0);
            i |= 4;
        }
        if (a(this.a)) {
            if (i == 1) {
                a(this.n);
            } else if (i == 2) {
                a(this.q);
            } else if (i == 4) {
                a(this.t);
            }
        }
        return i != 0;
    }

    private void a(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(button.getLayoutParams(), LinearLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
        View findViewById = this.c.findViewById(ZeusTransformUtils.mapRes(R.id.leftSpacer, "id", "leftSpacer"));
        if (findViewById != null) {
            findViewById.setVisibility(0);
        }
        View findViewById2 = this.c.findViewById(ZeusTransformUtils.mapRes(R.id.rightSpacer, "id", "rightSpacer"));
        if (findViewById2 != null) {
            findViewById2.setVisibility(0);
        }
    }

    private void a(TypedArray typedArray, View view, View view2, View view3, View view4, boolean z, boolean z2, boolean z3) {
        ListAdapter listAdapter;
        ListView listView = this.f;
        if (listView == null || (listAdapter = this.E) == null) {
            return;
        }
        listView.setAdapter(listAdapter);
        int i = this.F;
        if (i > -1) {
            listView.setItemChecked(i, true);
            listView.setSelection(i);
        }
    }

    /* compiled from: AlertController.java */
    /* renamed from: com.bytedance.android.live.uikit.dialog.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class C0025a {
        public int A;
        public boolean B;
        public boolean[] C;
        public boolean D;
        public boolean E;
        public int F;
        public DialogInterface.OnMultiChoiceClickListener G;
        public Cursor H;
        public String I;
        public String J;
        public boolean K;
        public AdapterView.OnItemSelectedListener L;
        public InterfaceC0026a M;
        public boolean N;
        public final Context a;
        public final LayoutInflater b;
        public int c;
        public Drawable d;
        public int e;
        public CharSequence f;
        public View g;
        public CharSequence h;
        public CharSequence i;
        public DialogInterface.OnClickListener j;
        public CharSequence k;
        public DialogInterface.OnClickListener l;
        public CharSequence m;
        public DialogInterface.OnClickListener n;
        public boolean o;
        public DialogInterface.OnCancelListener p;
        public DialogInterface.OnDismissListener q;
        public DialogInterface.OnKeyListener r;
        public CharSequence[] s;
        public ListAdapter t;
        public DialogInterface.OnClickListener u;
        public int v;
        public View w;
        public int x;
        public int y;
        public int z;

        /* compiled from: AlertController.java */
        /* renamed from: com.bytedance.android.live.uikit.dialog.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public interface InterfaceC0026a {
            void a(ListView listView);
        }

        public C0025a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.c = 0;
            this.e = 0;
            this.B = false;
            this.F = -1;
            this.N = true;
            this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            this.o = true;
            this.b = (LayoutInflater) ZeusTransformUtils.preCheckCast(context2.getSystemService("layout_inflater"), LayoutInflater.class, "com.byted.broadcast.lite");
        }

        public void a(a aVar) {
            View view = this.g;
            if (view != null) {
                aVar.b(view);
            } else {
                CharSequence charSequence = this.f;
                if (charSequence != null) {
                    aVar.a(charSequence);
                }
                Drawable drawable = this.d;
                if (drawable != null) {
                    aVar.a(drawable);
                }
                int i = this.c;
                if (i != 0) {
                    aVar.b(i);
                }
                int i2 = this.e;
                if (i2 != 0) {
                    aVar.b(aVar.c(i2));
                }
            }
            CharSequence charSequence2 = this.h;
            if (charSequence2 != null) {
                aVar.b(charSequence2);
            }
            CharSequence charSequence3 = this.i;
            if (charSequence3 != null) {
                aVar.a(-1, charSequence3, this.j, null);
            }
            CharSequence charSequence4 = this.k;
            if (charSequence4 != null) {
                aVar.a(-2, charSequence4, this.l, null);
            }
            CharSequence charSequence5 = this.m;
            if (charSequence5 != null) {
                aVar.a(-3, charSequence5, this.n, null);
            }
            if (this.K) {
                aVar.a(true);
            }
            if (this.s != null || this.H != null || this.t != null) {
                b(aVar);
            }
            View view2 = this.w;
            if (view2 != null) {
                if (this.B) {
                    aVar.a(view2, this.x, this.y, this.z, this.A);
                    return;
                } else {
                    aVar.c(view2);
                    return;
                }
            }
            int i3 = this.v;
            if (i3 != 0) {
                aVar.a(i3);
            }
        }

        private void b(final a aVar) {
            ListAdapter simpleCursorAdapter;
            final RecycleListView recycleListView = (RecycleListView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(this.b, aVar.I, (ViewGroup) null, "com.byted.broadcast.lite"), RecycleListView.class, "com.byted.broadcast.lite");
            if (this.D) {
                if (this.H == null) {
                    simpleCursorAdapter = new ArrayAdapter<CharSequence>(this, this.a, aVar.J, ZeusTransformUtils.mapRes(R.id.text1, "id", "text1"), this.s, recycleListView) { // from class: com.bytedance.android.live.uikit.dialog.a.a.1
                        final /* synthetic */ RecycleListView a;
                        final /* synthetic */ C0025a b;

                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            /*
                                r2 = this;
                                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                                java.lang.String r1 = "com.byted.broadcast.lite"
                                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                                android.content.Context r4 = (android.content.Context) r4
                                r2.b = r3
                                r2.a = r8
                                r2.<init>(r4, r5, r6, r7)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.uikit.dialog.a.C0025a.AnonymousClass1.<init>(com.bytedance.android.live.uikit.dialog.a$a, android.content.Context, int, int, java.lang.CharSequence[], com.bytedance.android.live.uikit.dialog.RecycleListView):void");
                        }

                        @Override // android.widget.ArrayAdapter, android.widget.Adapter
                        public View getView(int i, View view, ViewGroup viewGroup) {
                            View view2 = super.getView(i, view, viewGroup);
                            if (this.b.C != null && this.b.C[i]) {
                                this.a.setItemChecked(i, true);
                            }
                            return view2;
                        }
                    };
                } else {
                    simpleCursorAdapter = new CursorAdapter(this, this.a, this.H, false, recycleListView, aVar) { // from class: com.bytedance.android.live.uikit.dialog.a.a.2
                        final /* synthetic */ RecycleListView a;
                        final /* synthetic */ a b;
                        final /* synthetic */ C0025a c;
                        private final int d;
                        private final int e;

                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            /*
                                r2 = this;
                                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                                java.lang.String r1 = "com.byted.broadcast.lite"
                                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                                android.content.Context r4 = (android.content.Context) r4
                                java.lang.Class<android.database.Cursor> r0 = android.database.Cursor.class
                                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                                android.database.Cursor r5 = (android.database.Cursor) r5
                                r2.c = r3
                                r2.a = r7
                                r2.b = r8
                                r2.<init>(r4, r5, r6)
                                android.database.Cursor r4 = r2.getCursor()
                                java.lang.String r5 = r3.I
                                int r5 = r4.getColumnIndexOrThrow(r5)
                                r2.d = r5
                                java.lang.String r3 = r3.J
                                int r3 = r4.getColumnIndexOrThrow(r3)
                                r2.e = r3
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.uikit.dialog.a.C0025a.AnonymousClass2.<init>(com.bytedance.android.live.uikit.dialog.a$a, android.content.Context, android.database.Cursor, boolean, com.bytedance.android.live.uikit.dialog.RecycleListView, com.bytedance.android.live.uikit.dialog.a):void");
                        }

                        @Override // android.widget.CursorAdapter
                        public void bindView(View view, Context context, Cursor cursor) {
                            Cursor cursor2 = (Cursor) ZeusTransformUtils.wrapperContextForParams(cursor, Cursor.class, "com.byted.broadcast.lite");
                            ((CheckedTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.text1, "id", "text1")), CheckedTextView.class, "com.byted.broadcast.lite")).setText(cursor2.getString(this.d));
                            this.a.setItemChecked(cursor2.getPosition(), cursor2.getInt(this.e) == 1);
                        }

                        @Override // android.widget.CursorAdapter
                        public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                            return ZeusTransformUtils.inflate(this.c.b, this.b.J, viewGroup, false, "com.byted.broadcast.lite");
                        }
                    };
                }
            } else {
                int i = this.E ? aVar.K : aVar.L;
                if (this.H == null) {
                    ListAdapter listAdapter = this.t;
                    if (listAdapter == null) {
                        listAdapter = new c(this.a, i, ZeusTransformUtils.mapRes(R.id.text1, "id", "text1"), this.s);
                    }
                    simpleCursorAdapter = listAdapter;
                } else {
                    simpleCursorAdapter = new SimpleCursorAdapter(this.a, i, this.H, new String[]{this.I}, new int[]{ZeusTransformUtils.mapRes(R.id.text1, "id", "text1")});
                }
            }
            InterfaceC0026a interfaceC0026a = this.M;
            if (interfaceC0026a != null) {
                interfaceC0026a.a(recycleListView);
            }
            a.a(aVar, simpleCursorAdapter);
            aVar.F = this.F;
            if (this.u != null) {
                recycleListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bytedance.android.live.uikit.dialog.a.a.3
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                        C0025a.this.u.onClick(aVar.b, i2);
                        if (C0025a.this.E) {
                            return;
                        }
                        aVar.b.dismiss();
                    }
                });
            } else if (this.G != null) {
                recycleListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bytedance.android.live.uikit.dialog.a.a.4
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                        if (C0025a.this.C != null) {
                            C0025a.this.C[i2] = recycleListView.isItemChecked(i2);
                        }
                        C0025a.this.G.onClick(aVar.b, i2, recycleListView.isItemChecked(i2));
                    }
                });
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.L;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.E) {
                recycleListView.setChoiceMode(1);
            } else if (this.D) {
                recycleListView.setChoiceMode(2);
            }
            recycleListView.a = this.N;
            aVar.f = recycleListView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AlertController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class c extends ArrayAdapter<CharSequence> {
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }

        public c(Context context, int i, int i2, CharSequence[] charSequenceArr) {
            super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), i, i2, charSequenceArr);
        }
    }
}
