package com.volcengine.zeus.fragment;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import com.volcengine.zeus.util.MethodUtils;
import f.a0.a.o.a;
import f.a0.a.o.b;
import java.lang.reflect.InvocationTargetException;

@Keep
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class ZeusDialogFragmentV4 extends DialogFragment {
    public Application.ActivityLifecycleCallbacks callbacks = new b(this);

    public ZeusDialogFragmentV4() {
        a.c(getClass());
    }

    @Nullable
    public Context getContext() {
        try {
            return ZeusTransformUtils.wrapperContext(super/*androidx.fragment.app.Fragment*/.getContext(), (String) MethodUtils.invokeStaticMethod(getClass(), "_GET_PLUGIN_PKG", new Object[0]));
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return super/*androidx.fragment.app.Fragment*/.getContext();
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
            return super/*androidx.fragment.app.Fragment*/.getContext();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
            return super/*androidx.fragment.app.Fragment*/.getContext();
        }
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        Zeus.getAppApplication().registerActivityLifecycleCallbacks(this.callbacks);
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        try {
            return new Dialog(ZeusTransformUtils.wrapperContext(getContext(), (String) MethodUtils.invokeStaticMethod(getClass(), "_GET_PLUGIN_PKG", new Object[0])), getTheme());
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
            return null;
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public void onDetach() {
        Zeus.getAppApplication().unregisterActivityLifecycleCallbacks(this.callbacks);
        super.onDetach();
    }
}
