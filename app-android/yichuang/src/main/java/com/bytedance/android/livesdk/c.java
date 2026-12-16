package com.bytedance.android.livesdk;

import android.app.Dialog;
import androidx.lifecycle.MutableLiveData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DialogManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    private static volatile c c;
    private static volatile int d;
    public MutableLiveData<Boolean> a = new MutableLiveData<>();
    public Map<String, WeakReference<Dialog>> b = new HashMap();

    public static c a() {
        if (c == null) {
            synchronized (c.class) {
                if (c == null) {
                    c = new c();
                }
            }
        }
        return c;
    }

    public void b() {
        d++;
        this.a.postValue(true);
    }

    public void a(String str, Dialog dialog) {
        this.b.put(str, new WeakReference<>(dialog));
    }

    public void a(String str) {
        this.b.remove(str);
    }

    public Dialog b(String str) {
        WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(this.b.get(str), WeakReference.class, "com.byted.broadcast.lite");
        if (weakReference != null) {
            return (Dialog) ZeusTransformUtils.preCheckCast(weakReference.get(), Dialog.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public void c() {
        d--;
        if (d < 0) {
            d = 0;
        }
        if (d == 0) {
            this.a.postValue(false);
        }
    }

    public boolean d() {
        return d > 0;
    }

    public void e() {
        d = 0;
    }

    public MutableLiveData<Boolean> f() {
        return this.a;
    }
}
