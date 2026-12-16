package f.r.a.p;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.Toast;
import com.luxin.yichuang.app.MyApp;

/* compiled from: MaxTextLengthFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class v implements InputFilter {
    public int a;

    public v(int i) {
        this.a = i;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int length = this.a - (spanned.length() - (i4 - i3));
        int i5 = i2 - i;
        if (length < i5) {
            Toast.makeText(MyApp.q(), "最多只能输入" + this.a + "个字", 0).show();
        }
        if (length <= 0) {
            return "";
        }
        if (length >= i5) {
            return null;
        }
        return charSequence.subSequence(i, length + i);
    }
}
