package glide.f_.a_.f;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bigkoo.pickerview.R;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import java.util.List;

/* compiled from: OptionsPickerView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b<T> extends a implements View.OnClickListener {

    /* renamed from: q, reason: collision with root package name */
    public c<T> f77884q;

    public b(glide.f_.a_.c_.a aVar) {
        super(aVar.f77861t);
        this.f77866e = aVar;
        w(aVar.f77861t);
    }

    @Override // glide.f_.a_.f.a
    public boolean o() {
        return this.f77866e.K;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        String str = (String) view.getTag();
        if (str.equals("submit")) {
            y();
        } else if (str.equals(CommonNetImpl.CANCEL) && (onClickListener = this.f77866e.f77843b) != null) {
            onClickListener.onClick(view);
        }
        f();
    }

    public final void w(Context context) {
        r();
        n();
        l();
        m();
        glide.f_.a_.d.a aVar = this.f77866e.f77845d;
        if (aVar == null) {
            LayoutInflater.from(context).inflate(this.f77866e.f77859r, this.f77863b);
            TextView textView = (TextView) i(R.id.tvTitle);
            RelativeLayout relativeLayout = (RelativeLayout) i(R.id.rv_topbar);
            Button button = (Button) i(R.id.btnSubmit);
            Button button2 = (Button) i(R.id.btnCancel);
            button.setTag("submit");
            button2.setTag(CommonNetImpl.CANCEL);
            button.setOnClickListener(this);
            button2.setOnClickListener(this);
            button.lambda$setTextAsync$0(TextUtils.isEmpty(this.f77866e.u) ? context.getResources().getString(R.string.pickerview_submit) : this.f77866e.u);
            button2.lambda$setTextAsync$0(TextUtils.isEmpty(this.f77866e.v) ? context.getResources().getString(R.string.pickerview_cancel) : this.f77866e.v);
            textView.lambda$setTextAsync$0(TextUtils.isEmpty(this.f77866e.w) ? "" : this.f77866e.w);
            button.setTextColor(this.f77866e.x);
            button2.setTextColor(this.f77866e.y);
            textView.setTextColor(this.f77866e.z);
            relativeLayout.setBackgroundColor(this.f77866e.B);
            button.setTextSize(this.f77866e.C);
            button2.setTextSize(this.f77866e.C);
            textView.setTextSize(this.f77866e.D);
        } else {
            aVar.a(LayoutInflater.from(context).inflate(this.f77866e.f77859r, this.f77863b));
        }
        LinearLayout linearLayout = (LinearLayout) i(R.id.optionspicker);
        linearLayout.setBackgroundColor(this.f77866e.A);
        c<T> cVar = new c<>(linearLayout, this.f77866e.f77858q);
        this.f77884q = cVar;
        glide.f_.a_.d.c cVar2 = this.f77866e.f77844c;
        if (cVar2 != null) {
            cVar.t(cVar2);
        }
        this.f77884q.x(this.f77866e.E);
        this.f77884q.q(this.f77866e.P);
        this.f77884q.l(this.f77866e.Q);
        c<T> cVar3 = this.f77884q;
        glide.f_.a_.c_.a aVar2 = this.f77866e;
        cVar3.r(aVar2.f77846e, aVar2.f77847f, aVar2.f77848g);
        c<T> cVar4 = this.f77884q;
        glide.f_.a_.c_.a aVar3 = this.f77866e;
        cVar4.y(aVar3.f77852k, aVar3.f77853l, aVar3.f77854m);
        c<T> cVar5 = this.f77884q;
        glide.f_.a_.c_.a aVar4 = this.f77866e;
        cVar5.n(aVar4.f77855n, aVar4.f77856o, aVar4.f77857p);
        this.f77884q.z(this.f77866e.N);
        t(this.f77866e.L);
        this.f77884q.o(this.f77866e.H);
        this.f77884q.p(this.f77866e.O);
        this.f77884q.s(this.f77866e.f77841J);
        this.f77884q.w(this.f77866e.F);
        this.f77884q.v(this.f77866e.G);
        this.f77884q.j(this.f77866e.M);
    }

    public final void x() {
        c<T> cVar = this.f77884q;
        if (cVar != null) {
            glide.f_.a_.c_.a aVar = this.f77866e;
            cVar.m(aVar.f77849h, aVar.f77850i, aVar.f77851j);
        }
    }

    public void y() {
        if (this.f77866e.f77842a != null) {
            int[] i2 = this.f77884q.i();
            this.f77866e.f77842a.a(i2[0], i2[1], i2[2], this.f77874m);
        }
    }

    public void z(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.f77884q.u(list, list2, list3);
        x();
    }
}
