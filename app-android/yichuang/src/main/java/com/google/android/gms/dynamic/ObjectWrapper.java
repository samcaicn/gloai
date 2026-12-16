package com.google.android.gms.dynamic;

import WV.AbstractBinderC0176Gu;
import WV.AbstractC0657Zi;
import WV.InterfaceC0202Hu;
import android.os.IBinder;
import java.lang.reflect.Field;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ObjectWrapper extends AbstractBinderC0176Gu {
    public final Object wrappedObject;

    public ObjectWrapper(Object obj) {
        super(AbstractBinderC0176Gu.DESCRIPTOR);
        this.wrappedObject = obj;
    }

    public static Object L(InterfaceC0202Hu interfaceC0202Hu) {
        if (interfaceC0202Hu instanceof ObjectWrapper) {
            return ((ObjectWrapper) interfaceC0202Hu).wrappedObject;
        }
        IBinder asBinder = interfaceC0202Hu.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i == 1) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
                try {
                    return field.get(asBinder);
                } catch (IllegalAccessException e) {
                    throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
                } catch (NullPointerException e2) {
                    throw new IllegalArgumentException("Binder object is null.", e2);
                }
            }
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        throw new IllegalArgumentException(AbstractC0657Zi.a(declaredFields.length, "Unexpected number of IObjectWrapper declared fields: "));
    }
}
