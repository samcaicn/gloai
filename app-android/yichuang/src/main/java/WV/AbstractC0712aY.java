package WV;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.aY, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0712aY {
    public final C2243yP a;
    public final C2243yP b;
    public final C2243yP c;

    public AbstractC0712aY(C2243yP c2243yP, C2243yP c2243yP2, C2243yP c2243yP3) {
        this.a = c2243yP;
        this.b = c2243yP2;
        this.c = c2243yP3;
    }

    public abstract C0777bY a();

    public final Class b(Class cls) {
        String name = cls.getName();
        C2243yP c2243yP = this.c;
        Class cls2 = (Class) c2243yP.get(name);
        if (cls2 == null) {
            Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
            c2243yP.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    public final Method c(String str) {
        C2243yP c2243yP = this.a;
        Method method = (Method) c2243yP.get(str);
        if (method == null) {
            Method declaredMethod = Class.forName(str, false, AbstractC0712aY.class.getClassLoader()).getDeclaredMethod("read", AbstractC0712aY.class);
            c2243yP.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        C2243yP c2243yP = this.b;
        Method method = (Method) c2243yP.get(name);
        if (method == null) {
            Method declaredMethod = b(cls).getDeclaredMethod("write", cls, AbstractC0712aY.class);
            c2243yP.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public abstract boolean e(int i);

    public final Parcelable f(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((C0777bY) this).e.readParcelable(C0777bY.class.getClassLoader());
    }

    public final InterfaceC0841cY g() {
        String readString = ((C0777bY) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (InterfaceC0841cY) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException(e4);
            }
            throw ((RuntimeException) cause);
        }
    }

    public abstract void h(int i);

    public final void i(InterfaceC0841cY interfaceC0841cY) {
        if (interfaceC0841cY == null) {
            ((C0777bY) this).e.writeString(null);
            return;
        }
        try {
            ((C0777bY) this).e.writeString(b(interfaceC0841cY.getClass()).getName());
            C0777bY a = a();
            try {
                d(interfaceC0841cY.getClass()).invoke(null, interfaceC0841cY, a);
                int i = a.i;
                if (i >= 0) {
                    int i2 = a.d.get(i);
                    Parcel parcel = a.e;
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(dataPosition - i2);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException(e3);
            } catch (InvocationTargetException e4) {
                Throwable cause = e4.getCause();
                if (!(cause instanceof RuntimeException)) {
                    if (cause instanceof Error) {
                        throw ((Error) cause);
                    }
                    throw new RuntimeException(e4);
                }
                throw ((RuntimeException) cause);
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(interfaceC0841cY.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
