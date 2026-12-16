package com.six.meishelibrary.ui.beautybox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.example.faceunitytest.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MsBaseBeautyBox extends LinearLayout implements Checkable {
    public boolean a;
    public boolean b;
    public boolean c;
    public b d;
    public d e;

    /* renamed from: f, reason: collision with root package name */
    public c f312f;
    public int g;
    public Drawable h;
    public Drawable i;
    public Drawable j;
    public Drawable k;
    public ImageView l;
    public boolean m;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a(MsBaseBeautyBox msBaseBeautyBox) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(MsBaseBeautyBox msBaseBeautyBox, boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(MsBaseBeautyBox msBaseBeautyBox, boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void a(MsBaseBeautyBox msBaseBeautyBox, boolean z);
    }

    public MsBaseBeautyBox(Context context) {
        this(context, null);
    }

    public void a(Context context) {
    }

    public void b(Context context, AttributeSet attributeSet, int i) {
        setOnClickListener(new a(this));
        a(context);
        c(context, attributeSet, i);
    }

    public void c(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BeautyBox, i, 0);
        this.h = obtainStyledAttributes.getDrawable(R.styleable.BeautyBox_drawable_open_normal);
        this.i = obtainStyledAttributes.getDrawable(R.styleable.BeautyBox_drawable_open_checked);
        this.j = obtainStyledAttributes.getDrawable(R.styleable.BeautyBox_drawable_close_normal);
        this.k = obtainStyledAttributes.getDrawable(R.styleable.BeautyBox_drawable_close_checked);
        this.g = obtainStyledAttributes.getInt(R.styleable.BeautyBox_checked_model, 1);
        setChecked(obtainStyledAttributes.getBoolean(R.styleable.BeautyBox_checked, false));
        obtainStyledAttributes.recycle();
    }

    public void d(boolean z, boolean z2) {
        if (z2) {
            this.l.setImageDrawable(z ? this.i : this.h);
        } else {
            this.l.setImageDrawable(z ? this.k : this.j);
        }
    }

    public void e() {
    }

    public void f(boolean z) {
        d(z, this.a);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.b;
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        boolean performClick = super.performClick();
        if (!performClick) {
            playSoundEffect(0);
        }
        return performClick;
    }

    public void setBackgroundImg(int i) {
        this.l.setBackgroundResource(i);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        f(z);
        if (this.m) {
            return;
        }
        this.m = true;
        b bVar = this.d;
        if (bVar != null) {
            bVar.a(this, this.b);
        }
        this.m = false;
    }

    public void setOnCheckedChangeListener(b bVar) {
        this.d = bVar;
    }

    public void setOnDoubleChangeListener(c cVar) {
        this.f312f = cVar;
    }

    public void setOnOpenChangeListener(d dVar) {
        this.e = dVar;
    }

    public void setOpen(boolean z) {
        boolean z2 = this.b;
        this.a = z;
        d(z2, z);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        int i = this.g;
        if (i == 1) {
            setChecked(true);
            return;
        }
        if (i == 2) {
            if (this.b) {
                setOpen(!this.a);
                d dVar = this.e;
                if (dVar != null) {
                    dVar.a(this, this.a);
                    return;
                }
                return;
            }
            setChecked(true);
            return;
        }
        if (i == 3) {
            if (this.b) {
                this.c = !this.c;
                e();
                c cVar = this.f312f;
                if (cVar != null) {
                    cVar.a(this, this.c);
                    return;
                }
                return;
            }
            setChecked(true);
        }
    }

    public MsBaseBeautyBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MsBaseBeautyBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = false;
        this.b = false;
        this.c = false;
        b(context, attributeSet, i);
    }
}
