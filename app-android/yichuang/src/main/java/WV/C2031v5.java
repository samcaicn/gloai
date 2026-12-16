package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.v5, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2031v5 {
    public static final C2031v5 c;
    public final int a;
    public final double b;

    static {
        a(1, Double.valueOf(0.0d));
        a(3, null);
        a(4, null);
        c = a(5, null);
    }

    public C2031v5(int i, double d) {
        if (i != 0) {
            this.a = i;
            this.b = d;
            return;
        }
        throw new NullPointerException("Null samplingDecision");
    }

    public static C2031v5 a(int i, Double d) {
        if (d == null) {
            d = Double.valueOf(0.0d);
        }
        return new C2031v5(i, d.doubleValue());
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C2031v5) {
                C2031v5 c2031v5 = (C2031v5) obj;
                if (AbstractC2244yQ.b(this.a, c2031v5.a) && Double.doubleToLongBits(this.b) == Double.doubleToLongBits(c2031v5.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int c2 = (AbstractC2244yQ.c(this.a) ^ 1000003) * 1000003;
        double d = this.b;
        return ((int) (Double.doubleToLongBits(d) ^ (Double.doubleToLongBits(d) >>> 32))) ^ c2;
    }

    public final String toString() {
        String str;
        int i = this.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            str = "null";
                        } else {
                            str = "ALWAYS_UPLOAD_NO_SAMPLER";
                        }
                    } else {
                        str = "SAMPLING_NOT_SUPPORTED_FOR_LOG_EVENT";
                    }
                } else {
                    str = "ALWAYS_UPLOAD_DUE_TO_ERROR";
                }
            } else {
                str = "UPLOAD";
            }
        } else {
            str = "NO_UPLOAD";
        }
        return "LogSamplerResult{samplingDecision=" + str + ", overallEffectiveSamplingRate=" + this.b + "}";
    }
}
