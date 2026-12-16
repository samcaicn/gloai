package f.w.c;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.six.nicevideoplayer.R;
import java.util.List;

/* compiled from: ChangeClarityDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a extends Dialog {
    public LinearLayout a;
    public int b;
    public c c;

    /* compiled from: ChangeClarityDialog.java */
    /* renamed from: f.w.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class ViewOnClickListenerC0240a implements View.OnClickListener {
        public ViewOnClickListenerC0240a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a.this.c != null) {
                a.this.c.a();
            }
            a.this.dismiss();
        }
    }

    /* compiled from: ChangeClarityDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a.this.c != null) {
                int intValue = ((Integer) view.getTag()).intValue();
                if (intValue != a.this.b) {
                    int i = 0;
                    while (i < a.this.a.getChildCount()) {
                        a.this.a.getChildAt(i).setSelected(intValue == i);
                        i++;
                    }
                    a.this.c.b(intValue);
                    a.this.b = intValue;
                } else {
                    a.this.c.a();
                }
            }
            a.this.dismiss();
        }
    }

    /* compiled from: ChangeClarityDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a();

        void b(int i);
    }

    public a(Context context) {
        super(context, R.style.dialog_change_clarity);
        e(context);
    }

    public final void e(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setGravity(17);
        this.a.setOrientation(1);
        this.a.setOnClickListener(new ViewOnClickListenerC0240a());
        setContentView(this.a, new ViewGroup.LayoutParams(-1, -1));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = e.e(context);
        attributes.height = e.f(context);
        getWindow().setAttributes(attributes);
    }

    public void f(List<String> list, int i) {
        this.b = i;
        int i2 = 0;
        while (i2 < list.size()) {
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.item_change_clarity, (ViewGroup) this.a, false);
            textView.setTag(Integer.valueOf(i2));
            textView.setOnClickListener(new b());
            textView.setText(list.get(i2));
            textView.setSelected(i2 == i);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
            marginLayoutParams.topMargin = i2 == 0 ? 0 : e.a(getContext(), 16.0f);
            this.a.addView(textView, marginLayoutParams);
            i2++;
        }
    }

    public void g(c cVar) {
        this.c = cVar;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        c cVar = this.c;
        if (cVar != null) {
            cVar.a();
        }
        super.onBackPressed();
    }
}
