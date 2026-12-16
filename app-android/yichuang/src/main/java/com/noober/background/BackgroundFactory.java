package com.noober.background;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class BackgroundFactory implements LayoutInflater.Factory2 {
    private LayoutInflater.Factory mViewCreateFactory;
    private LayoutInflater.Factory2 mViewCreateFactory2;
    private static final Class<?>[] sConstructorSignature = {Context.class, AttributeSet.class};
    private static final Object[] mConstructorArgs = new Object[2];
    private static final Map<String, Constructor<? extends View>> sConstructorMap = new ArrayMap();
    private static final HashMap<String, HashMap<String, Method>> methodMap = new HashMap<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a implements View.OnClickListener {
        public final /* synthetic */ Method a;
        public final /* synthetic */ Context b;

        public a(Method method, Context context) {
            this.a = method;
            this.b = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                this.a.invoke(this.b, new Object[0]);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        }
    }

    private static View createView(Context context, String str, String str2) {
        String str3;
        Map<String, Constructor<? extends View>> map = sConstructorMap;
        Constructor<? extends View> constructor = map.get(str);
        if (constructor == null) {
            try {
                ClassLoader classLoader = context.getClassLoader();
                if (str2 != null) {
                    str3 = str2 + str;
                } else {
                    str3 = str;
                }
                constructor = classLoader.loadClass(str3).asSubclass(View.class).getConstructor(sConstructorSignature);
                map.put(str, constructor);
            } catch (Exception unused) {
                Log.w("BackgroundLibrary", "cannot create 【" + str + "】 : ");
                return null;
            }
        }
        constructor.setAccessible(true);
        return constructor.newInstance(mConstructorArgs);
    }

    private static View createViewFromTag(Context context, String str, AttributeSet attributeSet) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            try {
                Object[] objArr = mConstructorArgs;
                objArr[0] = context;
                objArr[1] = attributeSet;
                if (-1 != str.indexOf(46)) {
                    View createView = createView(context, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    return createView;
                }
                View createView2 = "View".equals(str) ? createView(context, str, "android.view.") : null;
                if (createView2 == null) {
                    createView2 = createView(context, str, "android.widget.");
                }
                if (createView2 == null) {
                    createView2 = createView(context, str, "android.webkit.");
                }
                objArr[0] = null;
                objArr[1] = null;
                return createView2;
            } catch (Exception unused) {
                Log.w("BackgroundLibrary", "cannot create 【" + str + "】 : ");
                Object[] objArr2 = mConstructorArgs;
                objArr2[0] = null;
                objArr2[1] = null;
                return null;
            }
        } catch (Throwable th) {
            Object[] objArr3 = mConstructorArgs;
            objArr3[0] = null;
            objArr3[1] = null;
            throw th;
        }
    }

    private static Method findDeclaredMethod(Class cls, String str) {
        Method method = null;
        try {
            method = cls.getDeclaredMethod(str, new Class[0]);
            method.setAccessible(true);
            return method;
        } catch (NoSuchMethodException unused) {
            return cls.getSuperclass() != null ? findDeclaredMethod(cls.getSuperclass(), str) : method;
        }
    }

    private static Method findMethod(Class cls, String str) {
        try {
            return cls.getMethod(str, new Class[0]);
        } catch (NoSuchMethodException unused) {
            return findDeclaredMethod(cls, str);
        }
    }

    private static Method getMethod(Class cls, String str) {
        Method method;
        HashMap<String, HashMap<String, Method>> hashMap = methodMap;
        HashMap<String, Method> hashMap2 = hashMap.get(cls.getCanonicalName());
        if (hashMap2 != null) {
            method = hashMap.get(cls.getCanonicalName()).get(str);
        } else {
            hashMap2 = new HashMap<>();
            hashMap.put(cls.getCanonicalName(), hashMap2);
            method = null;
        }
        if (method == null && (method = findMethod(cls, str)) != null) {
            hashMap2.put(str, method);
        }
        return method;
    }

    private static boolean hasStatus(int i, int i2) {
        return (i & i2) == i2;
    }

    private static void setBackground(Drawable drawable, View view, TypedArray typedArray) {
        int i = R.styleable.background_bl_stroke_width;
        if (typedArray.hasValue(i)) {
            int i2 = R.styleable.background_bl_stroke_position;
            if (typedArray.hasValue(i2)) {
                float dimension = typedArray.getDimension(i, 0.0f);
                int i3 = typedArray.getInt(i2, 0);
                float f2 = hasStatus(i3, 2) ? dimension : -dimension;
                float f3 = hasStatus(i3, 4) ? dimension : -dimension;
                float f4 = hasStatus(i3, 8) ? dimension : -dimension;
                if (!hasStatus(i3, 16)) {
                    dimension = -dimension;
                }
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable});
                layerDrawable.setLayerInset(0, (int) f2, (int) f3, (int) f4, (int) dimension);
                drawable = layerDrawable;
            }
        }
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    private static void setDrawable(Drawable drawable, View view, TypedArray typedArray, TypedArray typedArray2) {
        if (!(view instanceof TextView)) {
            setBackground(drawable, view, typedArray2);
            return;
        }
        int i = R.styleable.bl_other_bl_position;
        if (!typedArray.hasValue(i)) {
            setBackground(drawable, view, typedArray2);
            return;
        }
        if (typedArray.getInt(i, 0) == 1) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            ((TextView) view).setCompoundDrawables(drawable, null, null, null);
            return;
        }
        if (typedArray.getInt(i, 0) == 2) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            ((TextView) view).setCompoundDrawables(null, drawable, null, null);
        } else if (typedArray.getInt(i, 0) == 4) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            ((TextView) view).setCompoundDrawables(null, null, drawable, null);
        } else if (typedArray.getInt(i, 0) == 8) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            ((TextView) view).setCompoundDrawables(null, null, null, drawable);
        }
    }

    @Nullable
    public static View setViewBackground(Context context, AttributeSet attributeSet, View view) {
        return setViewBackground(null, context, attributeSet, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0181 A[Catch: Exception -> 0x0247, all -> 0x0249, TryCatch #1 {Exception -> 0x0247, blocks: (B:35:0x00c8, B:37:0x00ce, B:40:0x00d5, B:41:0x00dc, B:42:0x00dd, B:44:0x00e3, B:47:0x00ea, B:48:0x00f1, B:49:0x00f2, B:51:0x00f9, B:53:0x00fd, B:56:0x017d, B:58:0x0181, B:60:0x0187, B:61:0x01a6, B:63:0x01af, B:65:0x01b7, B:69:0x01c2, B:71:0x01d5, B:72:0x01fe, B:74:0x0206, B:76:0x0210, B:78:0x021e, B:83:0x0192, B:85:0x0196, B:87:0x019c, B:88:0x010c, B:90:0x0112, B:92:0x011e, B:94:0x0124, B:95:0x0135, B:97:0x013b, B:98:0x0143, B:101:0x014b, B:103:0x0151, B:104:0x0159, B:105:0x0162, B:107:0x0168, B:109:0x0178), top: B:34:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01af A[Catch: Exception -> 0x0247, all -> 0x0249, TryCatch #1 {Exception -> 0x0247, blocks: (B:35:0x00c8, B:37:0x00ce, B:40:0x00d5, B:41:0x00dc, B:42:0x00dd, B:44:0x00e3, B:47:0x00ea, B:48:0x00f1, B:49:0x00f2, B:51:0x00f9, B:53:0x00fd, B:56:0x017d, B:58:0x0181, B:60:0x0187, B:61:0x01a6, B:63:0x01af, B:65:0x01b7, B:69:0x01c2, B:71:0x01d5, B:72:0x01fe, B:74:0x0206, B:76:0x0210, B:78:0x021e, B:83:0x0192, B:85:0x0196, B:87:0x019c, B:88:0x010c, B:90:0x0112, B:92:0x011e, B:94:0x0124, B:95:0x0135, B:97:0x013b, B:98:0x0143, B:101:0x014b, B:103:0x0151, B:104:0x0159, B:105:0x0162, B:107:0x0168, B:109:0x0178), top: B:34:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0206 A[Catch: Exception -> 0x0247, all -> 0x0249, TryCatch #1 {Exception -> 0x0247, blocks: (B:35:0x00c8, B:37:0x00ce, B:40:0x00d5, B:41:0x00dc, B:42:0x00dd, B:44:0x00e3, B:47:0x00ea, B:48:0x00f1, B:49:0x00f2, B:51:0x00f9, B:53:0x00fd, B:56:0x017d, B:58:0x0181, B:60:0x0187, B:61:0x01a6, B:63:0x01af, B:65:0x01b7, B:69:0x01c2, B:71:0x01d5, B:72:0x01fe, B:74:0x0206, B:76:0x0210, B:78:0x021e, B:83:0x0192, B:85:0x0196, B:87:0x019c, B:88:0x010c, B:90:0x0112, B:92:0x011e, B:94:0x0124, B:95:0x0135, B:97:0x013b, B:98:0x0143, B:101:0x014b, B:103:0x0151, B:104:0x0159, B:105:0x0162, B:107:0x0168, B:109:0x0178), top: B:34:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0196 A[Catch: Exception -> 0x0247, all -> 0x0249, TryCatch #1 {Exception -> 0x0247, blocks: (B:35:0x00c8, B:37:0x00ce, B:40:0x00d5, B:41:0x00dc, B:42:0x00dd, B:44:0x00e3, B:47:0x00ea, B:48:0x00f1, B:49:0x00f2, B:51:0x00f9, B:53:0x00fd, B:56:0x017d, B:58:0x0181, B:60:0x0187, B:61:0x01a6, B:63:0x01af, B:65:0x01b7, B:69:0x01c2, B:71:0x01d5, B:72:0x01fe, B:74:0x0206, B:76:0x0210, B:78:0x021e, B:83:0x0192, B:85:0x0196, B:87:0x019c, B:88:0x010c, B:90:0x0112, B:92:0x011e, B:94:0x0124, B:95:0x0135, B:97:0x013b, B:98:0x0143, B:101:0x014b, B:103:0x0151, B:104:0x0159, B:105:0x0162, B:107:0x0168, B:109:0x0178), top: B:34:0x00c8 }] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.view.View setViewBackground(java.lang.String r18, android.content.Context r19, android.util.AttributeSet r20, android.view.View r21) {
        /*
            Method dump skipped, instructions count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noober.background.BackgroundFactory.setViewBackground(java.lang.String, android.content.Context, android.util.AttributeSet, android.view.View):android.view.View");
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return onCreateView(str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View view = null;
        if (str.startsWith("com.noober.background.view")) {
            return null;
        }
        LayoutInflater.Factory2 factory2 = this.mViewCreateFactory2;
        if (factory2 != null) {
            View onCreateView = factory2.onCreateView(str, context, attributeSet);
            view = onCreateView == null ? this.mViewCreateFactory2.onCreateView(null, str, context, attributeSet) : onCreateView;
        } else {
            LayoutInflater.Factory factory = this.mViewCreateFactory;
            if (factory != null) {
                view = factory.onCreateView(str, context, attributeSet);
            }
        }
        return setViewBackground(str, context, attributeSet, view);
    }

    public void setInterceptFactory(LayoutInflater.Factory factory) {
        this.mViewCreateFactory = factory;
    }

    public void setInterceptFactory2(LayoutInflater.Factory2 factory2) {
        this.mViewCreateFactory2 = factory2;
    }
}
