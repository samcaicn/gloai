package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.core.app.NotificationCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: ObserveShakeMobileMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0094\u0002J\u001a\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0014J\u0012\u0010\u0016\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\fH\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/ObserveShakeMobileMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lorg/json/JSONObject;", "Landroid/hardware/SensorEventListener;", "()V", "disposable", "Lio/reactivex/disposables/Disposable;", "isShake", "", "sensorManager", "Landroid/hardware/SensorManager;", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onAccuracyChanged", "sensor", "Landroid/hardware/Sensor;", "accuracy", "", "onDestroy", "onSensorChanged", NotificationCompat.CATEGORY_EVENT, "Landroid/hardware/SensorEvent;", "onTerminate", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.ap, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ObserveShakeMobileMethod extends com.bytedance.ies.web.jsbridge2.e<JSONObject, JSONObject> implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    private SensorManager f2883a;

    /* renamed from: b, reason: collision with root package name */
    private Disposable f2884b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2885c;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ObserveShakeMobileMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.ap$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements Consumer<Long> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            SensorManager sensorManager = ObserveShakeMobileMethod.this.f2883a;
            if (sensorManager != null) {
                sensorManager.unregisterListener((SensorEventListener) ZeusTransformUtils.preCheckCast(ObserveShakeMobileMethod.this, SensorEventListener.class, "com.byted.broadcast.lite"));
            }
            if (ObserveShakeMobileMethod.this.f2885c) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 0);
            ObserveShakeMobileMethod.this.finishWithResult(jSONObject);
        }
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        SensorManager sensorManager;
        kotlin.jvm.internal.l.d(jSONObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        long optLong = jSONObject.optLong("time", 0L);
        if (optLong <= 0) {
            finishWithFailure();
            return;
        }
        if (this.f2883a == null) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            this.f2883a = (SensorManager) ZeusTransformUtils.preCheckCast(context != null ? context.getSystemService("sensor") : null, SensorManager.class, "com.byted.broadcast.lite");
        }
        this.f2885c = false;
        SensorManager sensorManager2 = this.f2883a;
        if (sensorManager2 != null) {
            sensorManager2.unregisterListener((SensorEventListener) ZeusTransformUtils.preCheckCast(this, SensorEventListener.class, "com.byted.broadcast.lite"));
        }
        SensorManager sensorManager3 = this.f2883a;
        Sensor defaultSensor = sensorManager3 != null ? sensorManager3.getDefaultSensor(1) : null;
        if (defaultSensor != null && (sensorManager = this.f2883a) != null) {
            sensorManager.registerListener((SensorEventListener) ZeusTransformUtils.preCheckCast(this, SensorEventListener.class, "com.byted.broadcast.lite"), defaultSensor, 2);
        }
        this.f2884b = Observable.timer(optLong, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"));
    }

    public void onTerminate() {
        Disposable disposable;
        SensorManager sensorManager = this.f2883a;
        if (sensorManager != null) {
            sensorManager.unregisterListener((SensorEventListener) ZeusTransformUtils.preCheckCast(this, SensorEventListener.class, "com.byted.broadcast.lite"));
        }
        Disposable disposable2 = this.f2884b;
        if (disposable2 == null || disposable2.isDisposed() || (disposable = this.f2884b) == null) {
            return;
        }
        disposable.dispose();
    }

    public void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        SensorManager sensorManager = this.f2883a;
        if (sensorManager != null) {
            sensorManager.unregisterListener((SensorEventListener) ZeusTransformUtils.preCheckCast(this, SensorEventListener.class, "com.byted.broadcast.lite"));
        }
        Disposable disposable2 = this.f2884b;
        if (disposable2 == null || disposable2.isDisposed() || (disposable = this.f2884b) == null) {
            return;
        }
        disposable.dispose();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        Sensor sensor;
        float[] fArr;
        if (event == null || (sensor = event.sensor) == null || sensor.getType() != 1 || (fArr = event.values) == null) {
            return;
        }
        for (float f : fArr) {
            if (Math.abs(f) > 25 && !this.f2885c) {
                this.f2885c = true;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                finishWithResult(jSONObject);
                SensorManager sensorManager = this.f2883a;
                if (sensorManager != null) {
                    sensorManager.unregisterListener((SensorEventListener) ZeusTransformUtils.preCheckCast(this, SensorEventListener.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }
}
