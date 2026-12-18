package glide.n_.a;

import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import com.gyf.immersionbar.BarHide;
import java.util.HashMap;
import java.util.Map;

/* compiled from: BarParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b implements Cloneable {

    @ColorInt
    public int A;
    public n I;
    public o J;
    public m K;
    public View w;
    public View x;

    @ColorInt
    public int z;

    @ColorInt
    public int a = 0;

    @ColorInt
    public int b = -16777216;
    public int c = -16777216;

    @FloatRange(from = 0.0d, to = 1.0d)
    public float d = 0.0f;

    @FloatRange(from = 0.0d, to = 1.0d)
    public float e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    @FloatRange(from = 0.0d, to = 1.0d)
    public float f339f = 0.0f;

    @FloatRange(from = 0.0d, to = 1.0d)
    public float g = 0.0f;
    public boolean h = false;
    public boolean i = false;
    public BarHide j = BarHide.FLAG_SHOW_BAR;
    public boolean k = false;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;

    @FloatRange(from = 0.0d, to = 1.0d)
    public float o = 0.0f;

    @FloatRange(from = 0.0d, to = 1.0d)
    public float p = 0.0f;
    public boolean q = true;

    @ColorInt
    public int r = -16777216;

    @ColorInt
    public int s = -16777216;
    public Map<View, Map<Integer, Integer>> t = new HashMap();

    @FloatRange(from = 0.0d, to = 1.0d)
    public float u = 0.0f;
    public boolean v = false;
    public boolean y = true;
    public boolean B = false;
    public boolean C = false;
    public int D = 18;
    public boolean E = true;
    public boolean F = true;
    public boolean G = true;
    public boolean H = true;

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b clone() {
        try {
            return (b) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}
