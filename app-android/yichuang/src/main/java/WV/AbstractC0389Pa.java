package WV;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Pa, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0389Pa {
    public final Context a;
    public final String c;
    public final String d;
    public Object g;
    public final Object b = new Object();
    public boolean e = false;
    public boolean f = false;

    public AbstractC0389Pa(Context context, String str, String str2) {
        this.a = context;
        this.c = str;
        this.d = str2;
    }

    public static C0477Sk f(Context context, String str) {
        try {
            return C0477Sk.h(context, C0477Sk.m, "com.google.android.gms.vision.dynamite.".concat(str));
        } catch (DynamiteModule$LoadingException unused) {
            String concat = "com.google.android.gms.vision.".concat(str);
            try {
                return C0477Sk.h(context, C0477Sk.l, concat);
            } catch (DynamiteModule$LoadingException e) {
                if (Log.isLoggable("Vision", 5)) {
                    Log.w("Vision", "Error loading optional module ".concat(concat) + ": " + String.valueOf(e));
                }
                return null;
            }
        }
    }

    public abstract Object a(C0477Sk c0477Sk, Context context);

    public final void b() {
        synchronized (this.b) {
            if (this.g == null) {
                return;
            }
            try {
                c();
            } catch (RemoteException e) {
                Log.e(this.c, "Could not finalize native handle", e);
            }
        }
    }

    public abstract void c();

    public final Object d() {
        BroadcastOptions makeBasic;
        BroadcastOptions shareIdentityEnabled;
        Bundle bundle;
        synchronized (this.b) {
            try {
                Object obj = this.g;
                if (obj != null) {
                    return obj;
                }
                C0477Sk f = f(this.a, this.d);
                if (f == null && !this.e) {
                    String str = this.d;
                    Intent intent = new Intent();
                    intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
                    intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", str);
                    intent.setAction("com.google.android.gms.vision.DEPENDENCY");
                    Context context = this.a;
                    if (Build.VERSION.SDK_INT >= 34) {
                        makeBasic = BroadcastOptions.makeBasic();
                        shareIdentityEnabled = makeBasic.setShareIdentityEnabled(true);
                        bundle = shareIdentityEnabled.toBundle();
                        context.sendBroadcast(intent, null, bundle);
                    } else {
                        context.sendBroadcast(intent);
                    }
                    this.e = true;
                }
                if (f != null) {
                    try {
                        this.g = a(f, this.a);
                    } catch (RemoteException | DynamiteModule$LoadingException e) {
                        Log.e(this.c, "Error creating remote native handle", e);
                    }
                }
                boolean z = this.f;
                if (!z && this.g == null) {
                    Log.w(this.c, "Native handle not yet available. Reverting to no-op handle.");
                    this.f = true;
                } else if (z && this.g != null) {
                    Log.w(this.c, "Native handle is now available.");
                }
                return this.g;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e() {
        if (d() != null) {
            return true;
        }
        return false;
    }
}
