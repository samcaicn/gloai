package glide.v_.a.c;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.List;

/* compiled from: CommonAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class a<T> extends BaseAdapter {
    public Context a;
    public List<T> b;
    public int c;

    /* compiled from: CommonAdapter.java */
    /* renamed from: glide.v_.a.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class C0229a {
        public final View a;

        public C0229a(a aVar, View view) {
            this.a = view;
            view.setTag(this);
        }

        public <V> V a(int i) {
            return (V) this.a.findViewById(i);
        }
    }

    public a(Context context, List<T> list, int i) {
        this.a = context;
        this.b = list;
        this.c = i;
    }

    public abstract void a(int i, a<T>.C0229a c0229a, T t);

    public void b(List<T> list) {
        this.b = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.b.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C0229a c0229a;
        if (view == null) {
            view = LayoutInflater.from(this.a).inflate(this.c, (ViewGroup) null);
            c0229a = new C0229a(this, view);
        } else {
            c0229a = (C0229a) view.getTag();
        }
        a(i, c0229a, getItem(i));
        return view;
    }
}
