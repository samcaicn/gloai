package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PmBjColorAdapter;
import com.luxin.yichuang.view.AnnotationDrawingView;
import com.luxin.yichuang.view.AnnotationToolbar;
import f.i.a.a.a.g.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AnnotationToolbar extends FrameLayout {
    public RecyclerView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f162f;
    public TextView g;
    public TextView h;
    public TextView i;
    public TextView j;
    public PmBjColorAdapter k;
    public c l;
    public AnnotationDrawingView.DrawMode m;
    public int n;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (TextUtils.equals((CharSequence) this.a.get(i), AnnotationToolbar.this.k.b())) {
                return;
            }
            AnnotationToolbar.this.k.c((String) this.a.get(i));
            AnnotationToolbar.this.k.notifyDataSetChanged();
            AnnotationToolbar.this.setColor(Color.parseColor((String) this.a.get(i)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AnnotationDrawingView.DrawMode.values().length];
            a = iArr;
            try {
                iArr[AnnotationDrawingView.DrawMode.FREE_HAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AnnotationDrawingView.DrawMode.RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AnnotationDrawingView.DrawMode.CIRCLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(AnnotationDrawingView.DrawMode drawMode);

        void b();

        void c();

        void d();

        void e();

        void f(int i);
    }

    public AnnotationToolbar(@NonNull Context context) {
        super(context);
        this.m = AnnotationDrawingView.DrawMode.FREE_HAND;
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void f(View view) {
        c cVar = this.l;
        if (cVar != null) {
            cVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void h(View view) {
        c cVar = this.l;
        if (cVar != null) {
            cVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void j(View view) {
        setDrawMode(AnnotationDrawingView.DrawMode.FREE_HAND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void l(View view) {
        setDrawMode(AnnotationDrawingView.DrawMode.RECTANGLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void n(View view) {
        setDrawMode(AnnotationDrawingView.DrawMode.CIRCLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void p(View view) {
        c cVar = this.l;
        if (cVar != null) {
            cVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void r(View view) {
        c cVar = this.l;
        if (cVar != null) {
            cVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColor(int i) {
        if (this.n != i) {
            this.n = i;
            c cVar = this.l;
            if (cVar != null) {
                cVar.f(i);
            }
        }
    }

    public final void c() {
        RecyclerView findViewById = findViewById(R.id.rv_color);
        this.a = findViewById;
        findViewById.setLayoutManager(new GridLayoutManager(getContext(), 9));
        ArrayList arrayList = new ArrayList();
        arrayList.add("#FF003E");
        arrayList.add("#00FF09");
        arrayList.add("#261FFF");
        arrayList.add("#FFCC00");
        arrayList.add("#FF00C8");
        arrayList.add("#FF6200");
        arrayList.add("#00EEFF");
        arrayList.add("#FFFFFF");
        arrayList.add("#000000");
        this.n = Color.parseColor((String) arrayList.get(0));
        PmBjColorAdapter pmBjColorAdapter = new PmBjColorAdapter(arrayList);
        this.k = pmBjColorAdapter;
        pmBjColorAdapter.c((String) arrayList.get(0));
        this.k.setOnItemClickListener(new a(arrayList));
        this.a.setAdapter(this.k);
        this.b = (TextView) findViewById(R.id.btn_undo);
        this.c = (TextView) findViewById(R.id.btn_redo);
        this.d = (TextView) findViewById(R.id.btn_free_hand);
        this.e = (TextView) findViewById(R.id.btn_rectangle);
        this.f162f = (TextView) findViewById(R.id.btn_circle);
        this.g = (TextView) findViewById(R.id.btn_screenshot);
        this.h = (TextView) findViewById(R.id.btn_clear);
        this.i = (TextView) findViewById(R.id.btn_close);
        this.j = (TextView) findViewById(R.id.btn_sq);
    }

    public final void d() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_annotation_toolbar, (ViewGroup) this, true);
        c();
        v();
        x(false, false);
        w();
    }

    public int getCurrentColor() {
        return this.n;
    }

    public AnnotationDrawingView.DrawMode getCurrentMode() {
        return this.m;
    }

    public void setDrawMode(AnnotationDrawingView.DrawMode drawMode) {
        if (this.m != drawMode) {
            this.m = drawMode;
            w();
            c cVar = this.l;
            if (cVar != null) {
                cVar.a(drawMode);
            }
        }
    }

    public void setToolbarListener(c cVar) {
        this.l = cVar;
    }

    public final void u(TextView textView, int i) {
        Drawable drawable = getResources().getDrawable(i);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(null, drawable, null, null);
    }

    public final void v() {
        this.b.setOnClickListener(new View.OnClickListener() { // from class: f.r.a.q.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnotationToolbar.this.f(view);
            }
        });
        this.c.setOnClickListener(new View.OnClickListener() { // from class: f.r.a.q.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnotationToolbar.this.h(view);
            }
        });
        this.d.setOnClickListener(new View.OnClickListener() { // from class: f.r.a.q.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnotationToolbar.this.j(view);
            }
        });
        this.e.setOnClickListener(new View.OnClickListener() { // from class: f.r.a.q.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnotationToolbar.this.l(view);
            }
        });
        this.f162f.setOnClickListener(new View.OnClickListener() { // from class: f.r.a.q.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnotationToolbar.this.n(view);
            }
        });
        this.g.setOnClickListener(new View.OnClickListener() { // from class: f.r.a.q.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnotationToolbar.this.p(view);
            }
        });
        this.h.setOnClickListener(new View.OnClickListener() { // from class: f.r.a.q.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnotationToolbar.this.r(view);
            }
        });
        this.i.setOnClickListener(new View.OnClickListener() { // from class: f.r.a.q.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.r.a.p.o.s().o();
            }
        });
        this.j.setOnClickListener(new View.OnClickListener() { // from class: f.r.a.q.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.r.a.p.o.s().q();
            }
        });
    }

    public final void w() {
        int i = b.a[this.m.ordinal()];
        if (i == 1) {
            this.d.setSelected(true);
            u(this.d, R.drawable.ic_pm_bj_line);
            u(this.e, R.drawable.ic_pm_bj_fram_un);
        } else {
            if (i != 2) {
                return;
            }
            u(this.d, R.drawable.ic_pm_bj_line_un);
            u(this.e, R.drawable.ic_pm_bj_fram);
        }
    }

    public void x(boolean z, boolean z2) {
        this.b.setEnabled(z);
        this.c.setEnabled(z2);
        this.b.setAlpha(z ? 1.0f : 0.6f);
        this.c.setAlpha(z2 ? 1.0f : 0.6f);
    }

    public AnnotationToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = AnnotationDrawingView.DrawMode.FREE_HAND;
        d();
    }

    public AnnotationToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = AnnotationDrawingView.DrawMode.FREE_HAND;
        d();
    }
}
