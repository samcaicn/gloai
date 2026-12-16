package WV;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import org.chromium.content.browser.input.ImeAdapterImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Pj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HandlerC0398Pj extends Handler {
    public final /* synthetic */ BinderC0424Qj a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0398Pj(BinderC0424Qj binderC0424Qj, Looper looper) {
        super(looper);
        this.a = binderC0424Qj;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        float[] floatArray;
        BinderC0424Qj binderC0424Qj = this.a;
        C1508mv c1508mv = binderC0424Qj.g;
        if (c1508mv != null) {
            int i = message.what;
            String str = "";
            ImeAdapterImpl imeAdapterImpl = c1508mv.a;
            if (i != 101) {
                if (i != 401) {
                    if (i != 201) {
                        if (i != 202) {
                            if (i != 301) {
                                if (i == 302) {
                                    imeAdapterImpl.b();
                                    return;
                                }
                                return;
                            } else {
                                imeAdapterImpl.A = true;
                                imeAdapterImpl.p();
                                imeAdapterImpl.A = false;
                                return;
                            }
                        }
                        C0580Wj c0580Wj = binderC0424Qj.h.a;
                        C1508mv c1508mv2 = c0580Wj.h;
                        if (c1508mv2 != null) {
                            c0580Wj.a.e(c1508mv2.a.g.b, c0580Wj.l, true);
                            return;
                        }
                        return;
                    }
                    imeAdapterImpl.g(message.arg1);
                    return;
                }
                if (((String) message.obj).equals("recognition_info")) {
                    Bundle data = message.getData();
                    if (binderC0424Qj.g != null) {
                        String string = data.getString("gesture_type", "");
                        if (!TextUtils.isEmpty(string)) {
                            String string2 = data.getString("text_alternative", "");
                            ER er = new ER();
                            er.c = 0;
                            if (!string.equals("backspace") && !string.equals("zigzag")) {
                                String str2 = " ";
                                if (string.equals("v_space")) {
                                    floatArray = data.getFloatArray("lowest_point");
                                    String string3 = data.getString("text_insertion", "");
                                    if (!TextUtils.isEmpty(string3)) {
                                        str2 = string3;
                                    }
                                    int length = str2.length();
                                    short[] sArr = new short[length];
                                    for (int i2 = 0; i2 < length; i2++) {
                                        sArr[i2] = (short) str2.charAt(i2);
                                    }
                                    C1797rR c1797rR = new C1797rR();
                                    c1797rR.b = sArr;
                                    er.g = c1797rR;
                                    er.b = 1;
                                } else if (string.equals("wedge_space")) {
                                    floatArray = data.getFloatArray("highest_point");
                                    String string4 = data.getString("text_insertion", "");
                                    if (!TextUtils.isEmpty(string4)) {
                                        str2 = string4;
                                    }
                                    int length2 = str2.length();
                                    short[] sArr2 = new short[length2];
                                    for (int i3 = 0; i3 < length2; i3++) {
                                        sArr2[i3] = (short) str2.charAt(i3);
                                    }
                                    C1797rR c1797rR2 = new C1797rR();
                                    c1797rR2.b = sArr2;
                                    er.g = c1797rR2;
                                    er.b = 1;
                                } else if (!string.equals("u_type_remove_space") && !string.equals("arch_type_remove_space")) {
                                    if (string.equals("i_type_functional")) {
                                        floatArray = data.getFloatArray("center_point");
                                        er.b = 3;
                                    } else {
                                        if (!TextUtils.isEmpty(string2)) {
                                            binderC0424Qj.g.a.k(string2, string2.length(), true, 0);
                                            return;
                                        }
                                        Log.w("cr_DwCallbackImpl", "Skip handling unsupported gesture: ".concat(string));
                                        return;
                                    }
                                } else {
                                    floatArray = data.getFloatArray("start_point");
                                    er.e = binderC0424Qj.n(data.getFloatArray("end_point"));
                                    er.b = 2;
                                }
                            } else {
                                floatArray = data.getFloatArray("start_point");
                                er.e = binderC0424Qj.n(data.getFloatArray("end_point"));
                                er.b = 0;
                            }
                            int i4 = er.b;
                            if (i4 != 0) {
                                if (i4 != 1) {
                                    if (i4 != 2) {
                                        if (i4 == 3) {
                                            AbstractC2181xR.a(3);
                                        }
                                    } else {
                                        AbstractC2181xR.a(2);
                                    }
                                } else {
                                    AbstractC2181xR.a(1);
                                }
                            } else {
                                AbstractC2181xR.a(0);
                            }
                            er.d = binderC0424Qj.n(floatArray);
                            int length3 = string2.length();
                            short[] sArr3 = new short[length3];
                            for (int i5 = 0; i5 < length3; i5++) {
                                sArr3[i5] = (short) string2.charAt(i5);
                            }
                            C1797rR c1797rR3 = new C1797rR();
                            c1797rR3.b = sArr3;
                            er.f = c1797rR3;
                            binderC0424Qj.g.a(-1, er);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (imeAdapterImpl.c()) {
                J.N.VJO(105, imeAdapterImpl.a, imeAdapterImpl);
            }
            C1508mv c1508mv3 = binderC0424Qj.g;
            String str3 = binderC0424Qj.d;
            if (str3 != null) {
                str = str3;
            }
            int length4 = str.length();
            ImeAdapterImpl imeAdapterImpl2 = c1508mv3.a;
            if (imeAdapterImpl2.c()) {
                J.N.VIIJO(4, 0, length4, imeAdapterImpl2.a, imeAdapterImpl2);
            }
            binderC0424Qj.g.a.k((CharSequence) message.obj, message.arg1, true, 0);
            C1508mv c1508mv4 = binderC0424Qj.g;
            int i6 = message.arg1;
            ImeAdapterImpl imeAdapterImpl3 = c1508mv4.a;
            if (!imeAdapterImpl3.c()) {
                return;
            }
            J.N.VIIJO(4, i6, i6, imeAdapterImpl3.a, imeAdapterImpl3);
        }
    }
}
