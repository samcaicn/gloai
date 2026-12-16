package WV;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JY extends IY {
    public static JY c;
    public static final IY d = new Object();
    public final Application b;

    public JY(Application application) {
        this.b = application;
    }

    public static GY d(Class cls, Application application) {
        if (AbstractC1964u2.class.isAssignableFrom(cls)) {
            try {
                return (GY) cls.getConstructor(Application.class).newInstance(application);
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("Cannot create an instance of " + cls, e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Cannot create an instance of " + cls, e4);
            }
        }
        return AbstractC1447ly.a(cls);
    }

    @Override // WV.IY, WV.KY
    public final GY a(Class cls) {
        Application application = this.b;
        if (application != null) {
            return d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // WV.IY, WV.KY
    public final GY c(Class cls, C1080gE c1080gE) {
        if (this.b != null) {
            return a(cls);
        }
        Application application = (Application) c1080gE.a.get(d);
        if (application != null) {
            return d(cls, application);
        }
        if (!AbstractC1964u2.class.isAssignableFrom(cls)) {
            return AbstractC1447ly.a(cls);
        }
        throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
    }
}
