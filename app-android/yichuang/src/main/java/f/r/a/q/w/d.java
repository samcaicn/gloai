package f.r.a.q.w;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.luxin.yichuang.R;

/* compiled from: Utils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {

    /* compiled from: Utils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a {
        public int a() {
            throw null;
        }

        public String b() {
            throw null;
        }
    }

    public static void a(View view, a aVar) {
        ((TextView) view.findViewById(R.id.txt_item)).setText(aVar.b());
        ((ImageView) view.findViewById(R.id.img_item)).setImageResource(aVar.a());
    }
}
