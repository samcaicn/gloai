package WV;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import org.chromium.content.browser.GestureListenerManagerImpl;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Wj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0580Wj implements FR, InterfaceC1989uR {
    public final C0372Oj a = new C0372Oj();
    public final C0450Rj b;
    public boolean c;
    public final Handler d;
    public Object e;
    public Object f;
    public boolean g;
    public C1508mv h;
    public BinderC0424Qj i;
    public MotionEvent j;
    public MotionEvent k;
    public Rect l;
    public boolean m;
    public boolean n;
    public boolean o;

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.Rj, java.lang.Object] */
    public C0580Wj() {
        ?? obj = new Object();
        obj.a = 1000L;
        obj.b = 1000L;
        this.b = obj;
        this.d = new Handler();
    }

    @Override // WV.FR
    public final void a(boolean z) {
        if (!z) {
            p();
            C1508mv c1508mv = this.h;
            if (c1508mv != null) {
                r(null, null, c1508mv.a.g.b);
            }
        }
    }

    @Override // WV.FR
    public final boolean b() {
        if (this.g && this.a.a()) {
            this.m = true;
            return true;
        }
        return false;
    }

    @Override // WV.InterfaceC1989uR
    public final void c(C1299je c1299je, boolean z) {
        if (z) {
            s(c1299je);
        } else {
            p();
        }
        if (this.g) {
            C0372Oj c0372Oj = this.a;
            if (z) {
                c0372Oj.b();
                return;
            }
            c0372Oj.getClass();
            if (c1299je.getPackageName().equals(c0372Oj.b)) {
                String packageName = c1299je.getPackageName();
                if (c0372Oj.a()) {
                    try {
                        ((C2017ut) c0372Oj.a).N(packageName);
                    } catch (DeadObjectException e) {
                        Log.e("cr_DWServiceBinder", "onWindowFocusLost failed due to DeadObjectException.", e);
                        c0372Oj.c();
                    } catch (Exception e2) {
                        Log.e("cr_DWServiceBinder", "onWindowFocusLost failed.", e2);
                    }
                }
            }
        }
    }

    @Override // WV.InterfaceC1989uR
    public final void d(C1299je c1299je, WebContents webContents) {
        s(c1299je);
        webContents.n(this);
        C1508mv x = webContents.x();
        this.h = x;
        this.i.g = x;
    }

    @Override // WV.FR
    public final void e(Context context) {
        if (this.g) {
            C0372Oj c0372Oj = this.a;
            if (c0372Oj.a()) {
                c0372Oj.d(context);
            }
        }
    }

    @Override // WV.FR
    public final void f(EditorInfo editorInfo) {
        if (this.g) {
            C0372Oj c0372Oj = this.a;
            if (c0372Oj.a()) {
                this.i.a = editorInfo;
                if (c0372Oj.a()) {
                    try {
                        ((C2017ut) c0372Oj.a).M(editorInfo.imeOptions);
                    } catch (DeadObjectException e) {
                        Log.e("cr_DWServiceBinder", "updateEditorInfo failed due to DeadObjectException.", e);
                        c0372Oj.c();
                    } catch (Exception e2) {
                        Log.e("cr_DWServiceBinder", "updateEditorInfo failed.", e2);
                    }
                }
            }
        }
    }

    @Override // WV.InterfaceC1989uR
    public final int g() {
        return 20024;
    }

    @Override // WV.FR
    public final boolean h(MotionEvent motionEvent, ViewGroup viewGroup) {
        if (this.g) {
            if (motionEvent.isButtonPressed(32)) {
                if (motionEvent.getAction() == 0) {
                    this.o = true;
                    return false;
                }
            } else if (this.o) {
                if (motionEvent.getAction() == 1) {
                    this.o = false;
                    return false;
                }
            } else if (motionEvent.getToolType(0) != 2 && motionEvent.getToolType(0) != 4) {
                if (motionEvent.getActionMasked() == 0) {
                    p();
                }
            } else {
                return o(motionEvent, viewGroup);
            }
        }
        return false;
    }

    @Override // WV.FR
    public final void i() {
        this.h = null;
        this.i.g = null;
    }

    @Override // WV.FR
    public final boolean j() {
        return false;
    }

    @Override // WV.FR
    public final void k(Rect rect, boolean z, View view, float f, int i) {
        if (this.g) {
            C0372Oj c0372Oj = this.a;
            if (c0372Oj.a()) {
                Rect rect2 = new Rect(Math.round(rect.left * f), Math.round(rect.top * f), Math.round(rect.right * f), Math.round(rect.bottom * f));
                rect2.offset(0, i);
                if (z) {
                    if (!this.m && this.n && this.k != null) {
                        c0372Oj.e(view, rect2, true);
                        r(this.k, rect2, view);
                        this.n = false;
                    }
                } else {
                    p();
                    r(null, null, view);
                }
                this.l = rect2;
                BinderC0424Qj binderC0424Qj = this.i;
                Point point = new Point();
                binderC0424Qj.e = rect2;
                binderC0424Qj.f = point;
            }
        }
    }

    @Override // WV.FR
    public final void l(MotionEvent motionEvent, ViewGroup viewGroup) {
        if (this.g) {
            if (motionEvent.getToolType(0) != 2 && motionEvent.getToolType(0) != 4) {
                return;
            }
            C0372Oj c0372Oj = this.a;
            if (!c0372Oj.a() && motionEvent.getAction() == 9) {
                Context context = viewGroup.getContext();
                C0554Vj c0554Vj = new C0554Vj(this);
                if (!c0372Oj.a() && !context.getPackageName().equals(c0372Oj.b)) {
                    PackageInfo b = AbstractC1468mH.b(64, "com.samsung.android.honeyboard");
                    ArrayList arrayList = null;
                    if (b != null) {
                        ArrayList arrayList2 = new ArrayList(b.signatures.length);
                        for (Signature signature : b.signatures) {
                            try {
                                arrayList2.add(AbstractC1468mH.a(MessageDigest.getInstance("SHA256").digest(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()))).getEncoded())));
                            } catch (NoSuchAlgorithmException | CertificateException e) {
                                Log.w("cr_PackageUtils", "Exception", e);
                            }
                        }
                        arrayList = arrayList2;
                    }
                    if (arrayList != null && arrayList.size() <= 1 && (((String) arrayList.get(0)).equals("34:DF:0E:7A:9F:1C:F1:89:2E:45:C0:56:B4:97:3C:D8:1C:CF:14:8A:40:50:D1:1A:EA:4A:C5:A6:5F:90:0A:42") || ((String) arrayList.get(0)).equals("C8:A2:E9:BC:CF:59:7C:2F:B6:DC:66:BE:E2:93:FC:13:F2:FC:47:EC:77:BC:6B:2B:0D:52:C1:1F:51:19:2A:B8"))) {
                        try {
                            Intent intent = new Intent();
                            intent.setComponent(new ComponentName("com.samsung.android.honeyboard", "com.samsung.android.directwriting.service.DirectWritingService"));
                            context.bindService(intent, c0372Oj.c, 1);
                            c0372Oj.b = context.getPackageName();
                            c0372Oj.d = c0554Vj;
                            c0372Oj.e = context;
                        } catch (RuntimeException e2) {
                            Log.e("cr_DWServiceBinder", "bindService failed,".concat(String.valueOf(e2)));
                        }
                    } else {
                        Log.e("cr_DWServiceBinder", "Don't connect to service due to package fingerprint mismatch");
                    }
                }
            }
            o(motionEvent, viewGroup);
        }
    }

    @Override // WV.FR
    public final void m(Rect rect, Point point, int i, View view) {
        C1508mv c1508mv;
        if (!rect.isEmpty() && this.m && this.h != null) {
            rect.offset(0, i);
            AbstractC1663pK.h(1, 2, "InputMethod.StylusHandwriting.Triggered");
            MotionEvent motionEvent = this.j;
            C0372Oj c0372Oj = this.a;
            if (motionEvent != null && (c1508mv = this.h) != null) {
                ViewGroup viewGroup = c1508mv.a.g.b;
                if (!c0372Oj.a()) {
                    Log.e("cr_DWServiceBinder", "startRecognition failed, not bounded");
                } else {
                    try {
                        ((C2017ut) c0372Oj.a).K(AbstractC0320Mj.a(motionEvent, rect, viewGroup));
                        this.c = true;
                        q(this.j, viewGroup);
                        GestureListenerManagerImpl c = GestureListenerManagerImpl.c(this.h.a.f);
                        if (c != null) {
                            long j = c.j;
                            if (j != 0) {
                                J.N.VJO(77, j, c);
                            }
                        }
                    } catch (DeadObjectException e) {
                        Log.e("cr_DWServiceBinder", "startRecognition failed due to DeadObjectException.", e);
                        c0372Oj.c();
                    } catch (Exception e2) {
                        Log.e("cr_DWServiceBinder", "startRecognition failed with exception.", e2);
                    }
                }
            }
            BinderC0424Qj binderC0424Qj = this.i;
            binderC0424Qj.e = rect;
            binderC0424Qj.f = point;
            c0372Oj.e(view, rect, false);
        }
    }

    @Override // WV.FR
    public final void n(int i, int i2, String str) {
        if (this.g && this.a.a()) {
            BinderC0424Qj binderC0424Qj = this.i;
            binderC0424Qj.d = str;
            binderC0424Qj.b = i;
            binderC0424Qj.c = i2;
        }
    }

    public final boolean o(MotionEvent motionEvent, final ViewGroup viewGroup) {
        MotionEvent motionEvent2;
        int action = motionEvent.getAction();
        Handler handler = this.d;
        if (action != 0) {
            C0450Rj c0450Rj = this.b;
            if (action != 1) {
                if (action != 2) {
                    if (action != 9) {
                        if (action == 10 && this.c) {
                            Object obj = new Object();
                            this.f = obj;
                            handler.postDelayed(new Runnable() { // from class: WV.Uj
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ViewGroup viewGroup2 = viewGroup;
                                    C0580Wj c0580Wj = C0580Wj.this;
                                    c0580Wj.r(null, null, viewGroup2);
                                    c0580Wj.f = null;
                                }
                            }, obj, c0450Rj.a);
                            return false;
                        }
                    } else {
                        Object obj2 = this.f;
                        if (obj2 != null) {
                            handler.removeCallbacksAndMessages(obj2);
                            this.f = null;
                            return false;
                        }
                    }
                } else if (this.c) {
                    q(motionEvent, viewGroup);
                    return true;
                }
                return false;
            }
            if (this.c) {
                q(motionEvent, viewGroup);
                Object obj3 = new Object();
                this.e = obj3;
                handler.postDelayed(new Runnable() { // from class: WV.Tj
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0580Wj c0580Wj = C0580Wj.this;
                        c0580Wj.c = false;
                        c0580Wj.j = null;
                        c0580Wj.k = null;
                        c0580Wj.e = null;
                    }
                }, obj3, c0450Rj.b);
                return true;
            }
            Rect rect = this.l;
            if (rect != null && !rect.isEmpty() && (motionEvent2 = this.j) != null && this.l.contains((int) motionEvent2.getX(), (int) this.j.getY())) {
                r(motionEvent, this.l, viewGroup);
                return false;
            }
            this.k = MotionEvent.obtain(motionEvent);
            this.n = true;
            return false;
        }
        Object obj4 = this.f;
        if (obj4 != null) {
            handler.removeCallbacksAndMessages(obj4);
            this.f = null;
        }
        this.j = MotionEvent.obtain(motionEvent);
        this.n = false;
        Object obj5 = this.e;
        if (obj5 != null) {
            handler.removeCallbacksAndMessages(obj5);
            this.e = null;
            q(motionEvent, viewGroup);
            return true;
        }
        this.m = false;
        this.c = false;
        return false;
    }

    public final void p() {
        if (this.g) {
            C0372Oj c0372Oj = this.a;
            if (c0372Oj.a()) {
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("hostSource", "webview");
                    ((C2017ut) c0372Oj.a).J(bundle);
                } catch (DeadObjectException e) {
                    Log.e("cr_DWServiceBinder", "hideDwToolbar failed due to DeadObjectException.", e);
                    c0372Oj.c();
                } catch (Exception e2) {
                    Log.e("cr_DWServiceBinder", "hideDwToolbar failed.", e2);
                }
            }
        }
    }

    public final void q(MotionEvent motionEvent, ViewGroup viewGroup) {
        C0372Oj c0372Oj = this.a;
        if (c0372Oj.a()) {
            try {
                InterfaceC2145wt interfaceC2145wt = c0372Oj.a;
                Bundle bundle = new Bundle();
                bundle.putParcelable("event", motionEvent);
                bundle.putParcelable("rootViewRect", AbstractC0320Mj.c(viewGroup));
                ((C2017ut) interfaceC2145wt).w(bundle);
            } catch (DeadObjectException e) {
                Log.e("cr_DWServiceBinder", "onDispatchEvent failed due to DeadObjectException.", e);
                c0372Oj.c();
            } catch (Exception e2) {
                Log.e("cr_DWServiceBinder", "onDispatchEvent failed.", e2);
            }
        }
    }

    public final void r(MotionEvent motionEvent, Rect rect, View view) {
        if (this.g) {
            C0372Oj c0372Oj = this.a;
            if (c0372Oj.a()) {
                try {
                    ((C2017ut) c0372Oj.a).L(AbstractC0320Mj.a(motionEvent, rect, view));
                } catch (DeadObjectException e) {
                    Log.e("cr_DWServiceBinder", "onStopRecognition failed due to DeadObjectException.", e);
                    c0372Oj.c();
                } catch (Exception e2) {
                    Log.e("cr_DWServiceBinder", "onStopRecognition failed.", e2);
                }
            }
            this.c = false;
            this.j = null;
            this.k = null;
        }
    }

    public final void s(C1299je c1299je) {
        boolean z = this.g;
        boolean a = AbstractC0476Sj.a(c1299je);
        this.g = a;
        Log.i("cr_DwTrigger", "updateDwServiceStatus() : isEnabled = " + a);
        if (!z && this.g && this.i == null) {
            BinderC0424Qj binderC0424Qj = new BinderC0424Qj();
            this.i = binderC0424Qj;
            binderC0424Qj.h = new C0554Vj(this);
        }
    }
}
