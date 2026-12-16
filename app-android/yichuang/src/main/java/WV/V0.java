package WV;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class V0 {
    public final /* synthetic */ C0550Vf a;
    public final /* synthetic */ String b;

    public V0(C0550Vf c0550Vf, String str, S0 s0) {
        this.a = c0550Vf;
        this.b = str;
    }

    public final void a() {
        Object parcelable;
        Integer num;
        C0550Vf c0550Vf = this.a;
        ArrayList arrayList = c0550Vf.d;
        String str = this.b;
        if (!arrayList.contains(str) && (num = (Integer) c0550Vf.b.remove(str)) != null) {
            c0550Vf.a.remove(num);
        }
        c0550Vf.e.remove(str);
        LinkedHashMap linkedHashMap = c0550Vf.f;
        if (linkedHashMap.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + linkedHashMap.get(str));
            linkedHashMap.remove(str);
        }
        Bundle bundle = c0550Vf.g;
        if (bundle.containsKey(str)) {
            if (Build.VERSION.SDK_INT >= 34) {
                parcelable = AbstractC0520Ub.a(str, bundle);
            } else {
                parcelable = bundle.getParcelable(str);
                if (!ActivityResult.class.isInstance(parcelable)) {
                    parcelable = null;
                }
            }
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((ActivityResult) parcelable));
            bundle.remove(str);
        }
        if (c0550Vf.c.get(str) == null) {
        } else {
            throw new ClassCastException();
        }
    }
}
