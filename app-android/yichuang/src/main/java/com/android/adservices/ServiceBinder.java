package com.android.adservices;

import android.content.Context;
import android.os.IBinder;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public abstract class ServiceBinder<T> {
    public abstract T getService();

    public abstract void unbindFromService();

    public static <T2> ServiceBinder<T2> getServiceBinder(Context context, String serviceIntentAction, Function<IBinder, T2> converter) {
        return new AndroidServiceBinder(context, serviceIntentAction, converter);
    }
}
