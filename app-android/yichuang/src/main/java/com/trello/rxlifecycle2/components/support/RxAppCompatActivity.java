package com.trello.rxlifecycle2.components.support;

import android.os.Bundle;
import androidx.annotation.CallSuper;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.trello.rxlifecycle2.android.ActivityEvent;
import glide.z_.a.b;
import k.a.x.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class RxAppCompatActivity extends AppCompatActivity {
    public final a<ActivityEvent> a = a.M();

    @NonNull
    @CheckResult
    public final <T> b<T> j() {
        return glide.z_.a.d.a_.a(this.a);
    }

    @CallSuper
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.a.onNext(ActivityEvent.CREATE);
    }

    @CallSuper
    public void onDestroy() {
        this.a.onNext(ActivityEvent.DESTROY);
        super.onDestroy();
    }

    @CallSuper
    public void onPause() {
        this.a.onNext(ActivityEvent.PAUSE);
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
    }

    @CallSuper
    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        this.a.onNext(ActivityEvent.RESUME);
    }

    @CallSuper
    public void onStart() {
        super.onStart();
        this.a.onNext(ActivityEvent.START);
    }

    @CallSuper
    public void onStop() {
        this.a.onNext(ActivityEvent.STOP);
        super.onStop();
    }
}
