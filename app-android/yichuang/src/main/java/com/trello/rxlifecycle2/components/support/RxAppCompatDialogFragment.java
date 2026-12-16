package com.trello.rxlifecycle2.components.support;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.trello.rxlifecycle2.android.FragmentEvent;
import k.a.x.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class RxAppCompatDialogFragment extends AppCompatDialogFragment {
    public final a<FragmentEvent> a = a.M();

    @CallSuper
    public void onAttach(Activity activity) {
        super/*androidx.fragment.app.Fragment*/.onAttach(activity);
        this.a.onNext(FragmentEvent.ATTACH);
    }

    @CallSuper
    public void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        this.a.onNext(FragmentEvent.CREATE);
    }

    @CallSuper
    public void onDestroy() {
        this.a.onNext(FragmentEvent.DESTROY);
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    @CallSuper
    public void onDestroyView() {
        this.a.onNext(FragmentEvent.DESTROY_VIEW);
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @CallSuper
    public void onDetach() {
        this.a.onNext(FragmentEvent.DETACH);
        super/*androidx.fragment.app.DialogFragment*/.onDetach();
    }

    @CallSuper
    public void onPause() {
        this.a.onNext(FragmentEvent.PAUSE);
        super/*androidx.fragment.app.Fragment*/.onPause();
    }

    @CallSuper
    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        this.a.onNext(FragmentEvent.RESUME);
    }

    @CallSuper
    public void onStart() {
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        this.a.onNext(FragmentEvent.START);
    }

    @CallSuper
    public void onStop() {
        this.a.onNext(FragmentEvent.STOP);
        super/*androidx.fragment.app.DialogFragment*/.onStop();
    }

    @CallSuper
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.a.onNext(FragmentEvent.CREATE_VIEW);
    }
}
