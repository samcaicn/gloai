package WV;

import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class V9 implements InterfaceC0223Ip {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;
    public int i;
    public CharSequence j;
    public int k;
    public CharSequence l;
    public ArrayList m;
    public ArrayList n;
    public boolean o;
    public ArrayList p;
    public final C0301Lp q;
    public boolean r;
    public int s;

    public V9(C0301Lp c0301Lp) {
        c0301Lp.E();
        C1374kp c1374kp = c0301Lp.w;
        if (c1374kp != null) {
            c1374kp.b.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.s = -1;
        this.q = c0301Lp;
    }

    @Override // WV.InterfaceC0223Ip
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.g) {
            this.q.d.add(this);
            return true;
        }
        return true;
    }

    public final void b(C0612Xp c0612Xp) {
        this.a.add(c0612Xp);
        c0612Xp.d = this.b;
        c0612Xp.e = this.c;
        c0612Xp.f = this.d;
        c0612Xp.g = this.e;
    }

    public final void c(int i) {
        if (this.g) {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = ((C0612Xp) arrayList.get(i2)).b;
                if (abstractComponentCallbacksC1117gp != null) {
                    abstractComponentCallbacksC1117gp.s += i;
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            C0612Xp c0612Xp = (C0612Xp) arrayList.get(size);
            if (c0612Xp.c) {
                if (c0612Xp.a == 8) {
                    c0612Xp.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = c0612Xp.b.y;
                    c0612Xp.a = 2;
                    c0612Xp.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        C0612Xp c0612Xp2 = (C0612Xp) arrayList.get(i2);
                        if (c0612Xp2.c && c0612Xp2.b.y == i) {
                            arrayList.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int e(boolean z, boolean z2) {
        if (!this.r) {
            this.r = true;
            boolean z3 = this.g;
            C0301Lp c0301Lp = this.q;
            if (z3) {
                this.s = c0301Lp.k.getAndIncrement();
            } else {
                this.s = -1;
            }
            if (z2) {
                c0301Lp.w(this, z);
            }
            return this.s;
        }
        throw new IllegalStateException("commit already called");
    }

    public final void f(int i, AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp, String str, int i2) {
        String str2 = abstractComponentCallbacksC1117gp.O;
        if (str2 != null) {
            AbstractC0586Wp.b(abstractComponentCallbacksC1117gp, str2);
        }
        Class<?> cls = abstractComponentCallbacksC1117gp.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str3 = abstractComponentCallbacksC1117gp.z;
                if (str3 != null && !str.equals(str3)) {
                    throw new IllegalStateException("Can't change tag of fragment " + abstractComponentCallbacksC1117gp + ": was " + abstractComponentCallbacksC1117gp.z + " now " + str);
                }
                abstractComponentCallbacksC1117gp.z = str;
            }
            if (i != 0) {
                if (i != -1) {
                    int i3 = abstractComponentCallbacksC1117gp.x;
                    if (i3 != 0 && i3 != i) {
                        throw new IllegalStateException("Can't change container ID of fragment " + abstractComponentCallbacksC1117gp + ": was " + abstractComponentCallbacksC1117gp.x + " now " + i);
                    }
                    abstractComponentCallbacksC1117gp.x = i;
                    abstractComponentCallbacksC1117gp.y = i;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + abstractComponentCallbacksC1117gp + " with tag " + str + " to container view with no id");
                }
            }
            b(new C0612Xp(i2, abstractComponentCallbacksC1117gp));
            abstractComponentCallbacksC1117gp.t = this.q;
            return;
        }
        throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.s >= 0) {
            sb.append(" #");
            sb.append(this.s);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }
}
