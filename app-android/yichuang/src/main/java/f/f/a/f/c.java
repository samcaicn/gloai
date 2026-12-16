package f.f.a.f;

import android.graphics.Typeface;
import android.view.View;
import com.bigkoo.pickerview.R;
import com.contrarywind.view.WheelView;
import java.util.List;

/* compiled from: WheelOptions.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c<T> {
    public WheelView a;
    public WheelView b;

    /* renamed from: c, reason: collision with root package name */
    public WheelView f1031c;

    /* renamed from: d, reason: collision with root package name */
    public List<T> f1032d;

    /* renamed from: e, reason: collision with root package name */
    public List<List<T>> f1033e;

    /* renamed from: f, reason: collision with root package name */
    public List<List<List<T>>> f1034f;
    public boolean g = true;
    public boolean h;
    public f.j.c.b i;
    public f.j.c.b j;
    public f.f.a.d.c k;

    /* compiled from: WheelOptions.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements f.j.c.b {
        public a() {
        }

        @Override // f.j.c.b
        public void a(int i) {
            int i2;
            if (c.this.f1033e == null) {
                if (c.this.k != null) {
                    c.this.k.a(c.this.a.getCurrentItem(), 0, 0);
                    return;
                }
                return;
            }
            if (c.this.h) {
                i2 = 0;
            } else {
                i2 = c.this.b.getCurrentItem();
                if (i2 >= ((List) c.this.f1033e.get(i)).size() - 1) {
                    i2 = ((List) c.this.f1033e.get(i)).size() - 1;
                }
            }
            c.this.b.setAdapter(new f.f.a.a.a((List) c.this.f1033e.get(i)));
            c.this.b.setCurrentItem(i2);
            if (c.this.f1034f != null) {
                c.this.j.a(i2);
            } else if (c.this.k != null) {
                c.this.k.a(i, i2, 0);
            }
        }
    }

    /* compiled from: WheelOptions.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b implements f.j.c.b {
        public b() {
        }

        @Override // f.j.c.b
        public void a(int i) {
            int i2 = 0;
            if (c.this.f1034f != null) {
                int currentItem = c.this.a.getCurrentItem();
                if (currentItem >= c.this.f1034f.size() - 1) {
                    currentItem = c.this.f1034f.size() - 1;
                }
                if (i >= ((List) c.this.f1033e.get(currentItem)).size() - 1) {
                    i = ((List) c.this.f1033e.get(currentItem)).size() - 1;
                }
                if (!c.this.h) {
                    i2 = c.this.f1031c.getCurrentItem() >= ((List) ((List) c.this.f1034f.get(currentItem)).get(i)).size() + (-1) ? ((List) ((List) c.this.f1034f.get(currentItem)).get(i)).size() - 1 : c.this.f1031c.getCurrentItem();
                }
                c.this.f1031c.setAdapter(new f.f.a.a.a((List) ((List) c.this.f1034f.get(c.this.a.getCurrentItem())).get(i)));
                c.this.f1031c.setCurrentItem(i2);
                if (c.this.k != null) {
                    c.this.k.a(c.this.a.getCurrentItem(), i, i2);
                    return;
                }
                return;
            }
            if (c.this.k != null) {
                c.this.k.a(c.this.a.getCurrentItem(), i, 0);
            }
        }
    }

    /* compiled from: WheelOptions.java */
    /* renamed from: f.f.a.f.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class C0042c implements f.j.c.b {
        public C0042c() {
        }

        @Override // f.j.c.b
        public void a(int i) {
            c.this.k.a(c.this.a.getCurrentItem(), c.this.b.getCurrentItem(), i);
        }
    }

    public c(View view, boolean z) {
        this.h = z;
        this.a = (WheelView) view.findViewById(R.id.options1);
        this.b = (WheelView) view.findViewById(R.id.options2);
        this.f1031c = (WheelView) view.findViewById(R.id.options3);
    }

    public int[] i() {
        int[] iArr = new int[3];
        iArr[0] = this.a.getCurrentItem();
        List<List<T>> list = this.f1033e;
        if (list != null && list.size() > 0) {
            iArr[1] = this.b.getCurrentItem() > this.f1033e.get(iArr[0]).size() - 1 ? 0 : this.b.getCurrentItem();
        } else {
            iArr[1] = this.b.getCurrentItem();
        }
        List<List<List<T>>> list2 = this.f1034f;
        if (list2 != null && list2.size() > 0) {
            iArr[2] = this.f1031c.getCurrentItem() <= this.f1034f.get(iArr[0]).get(iArr[1]).size() - 1 ? this.f1031c.getCurrentItem() : 0;
        } else {
            iArr[2] = this.f1031c.getCurrentItem();
        }
        return iArr;
    }

    public void j(boolean z) {
        this.a.i(z);
        this.b.i(z);
        this.f1031c.i(z);
    }

    public final void k(int i, int i2, int i3) {
        if (this.f1032d != null) {
            this.a.setCurrentItem(i);
        }
        List<List<T>> list = this.f1033e;
        if (list != null) {
            this.b.setAdapter(new f.f.a.a.a(list.get(i)));
            this.b.setCurrentItem(i2);
        }
        List<List<List<T>>> list2 = this.f1034f;
        if (list2 != null) {
            this.f1031c.setAdapter(new f.f.a.a.a(list2.get(i).get(i2)));
            this.f1031c.setCurrentItem(i3);
        }
    }

    public void l(boolean z) {
        this.a.setAlphaGradient(z);
        this.b.setAlphaGradient(z);
        this.f1031c.setAlphaGradient(z);
    }

    public void m(int i, int i2, int i3) {
        if (this.g) {
            k(i, i2, i3);
            return;
        }
        this.a.setCurrentItem(i);
        this.b.setCurrentItem(i2);
        this.f1031c.setCurrentItem(i3);
    }

    public void n(boolean z, boolean z2, boolean z3) {
        this.a.setCyclic(z);
        this.b.setCyclic(z2);
        this.f1031c.setCyclic(z3);
    }

    public void o(int i) {
        this.a.setDividerColor(i);
        this.b.setDividerColor(i);
        this.f1031c.setDividerColor(i);
    }

    public void p(WheelView.DividerType dividerType) {
        this.a.setDividerType(dividerType);
        this.b.setDividerType(dividerType);
        this.f1031c.setDividerType(dividerType);
    }

    public void q(int i) {
        this.a.setItemsVisibleCount(i);
        this.b.setItemsVisibleCount(i);
        this.f1031c.setItemsVisibleCount(i);
    }

    public void r(String str, String str2, String str3) {
        if (str != null) {
            this.a.setLabel(str);
        }
        if (str2 != null) {
            this.b.setLabel(str2);
        }
        if (str3 != null) {
            this.f1031c.setLabel(str3);
        }
    }

    public void s(float f2) {
        this.a.setLineSpacingMultiplier(f2);
        this.b.setLineSpacingMultiplier(f2);
        this.f1031c.setLineSpacingMultiplier(f2);
    }

    public void t(f.f.a.d.c cVar) {
        this.k = cVar;
    }

    public void u(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.f1032d = list;
        this.f1033e = list2;
        this.f1034f = list3;
        this.a.setAdapter(new f.f.a.a.a(list));
        this.a.setCurrentItem(0);
        List<List<T>> list4 = this.f1033e;
        if (list4 != null) {
            this.b.setAdapter(new f.f.a.a.a(list4.get(0)));
        }
        WheelView wheelView = this.b;
        wheelView.setCurrentItem(wheelView.getCurrentItem());
        List<List<List<T>>> list5 = this.f1034f;
        if (list5 != null) {
            this.f1031c.setAdapter(new f.f.a.a.a(list5.get(0).get(0)));
        }
        WheelView wheelView2 = this.f1031c;
        wheelView2.setCurrentItem(wheelView2.getCurrentItem());
        this.a.setIsOptions(true);
        this.b.setIsOptions(true);
        this.f1031c.setIsOptions(true);
        if (this.f1033e == null) {
            this.b.setVisibility(8);
        } else {
            this.b.setVisibility(0);
        }
        if (this.f1034f == null) {
            this.f1031c.setVisibility(8);
        } else {
            this.f1031c.setVisibility(0);
        }
        a aVar = new a();
        this.i = aVar;
        this.j = new b();
        if (list != null && this.g) {
            this.a.setOnItemSelectedListener(aVar);
        }
        if (list2 != null && this.g) {
            this.b.setOnItemSelectedListener(this.j);
        }
        if (list3 == null || !this.g || this.k == null) {
            return;
        }
        this.f1031c.setOnItemSelectedListener(new C0042c());
    }

    public void v(int i) {
        this.a.setTextColorCenter(i);
        this.b.setTextColorCenter(i);
        this.f1031c.setTextColorCenter(i);
    }

    public void w(int i) {
        this.a.setTextColorOut(i);
        this.b.setTextColorOut(i);
        this.f1031c.setTextColorOut(i);
    }

    public void x(int i) {
        float f2 = i;
        this.a.setTextSize(f2);
        this.b.setTextSize(f2);
        this.f1031c.setTextSize(f2);
    }

    public void y(int i, int i2, int i3) {
        this.a.setTextXOffset(i);
        this.b.setTextXOffset(i2);
        this.f1031c.setTextXOffset(i3);
    }

    public void z(Typeface typeface) {
        this.a.setTypeface(typeface);
        this.b.setTypeface(typeface);
        this.f1031c.setTypeface(typeface);
    }
}
