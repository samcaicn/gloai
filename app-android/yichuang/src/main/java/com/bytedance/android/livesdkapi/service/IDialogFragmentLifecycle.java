package com.bytedance.android.livesdkapi.service;

import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import kotlin.Metadata;

/* compiled from: IDialogFragmentLifecycle.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdkapi/service/IDialogFragmentLifecycle;", "", "onActivityCreated", "", "fragment", "Landroidx/fragment/app/DialogFragment;", "onCreate", "onDestroy", "onDestroyView", "rootView", "Landroid/widget/FrameLayout;", "onDismiss", LynxVideoManagerLite.EVENT_ON_PAUSE, "onResume", "onStart", "onStop", "onViewCreated", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IDialogFragmentLifecycle {
    void onActivityCreated(DialogFragment fragment);

    void onCreate(DialogFragment fragment);

    void onDestroy(DialogFragment fragment);

    void onDestroyView(DialogFragment fragment, FrameLayout rootView);

    void onDismiss(DialogFragment fragment, FrameLayout rootView);

    void onPause(DialogFragment fragment, FrameLayout rootView);

    void onResume(DialogFragment fragment, FrameLayout rootView);

    void onStart(DialogFragment fragment, FrameLayout rootView);

    void onStop(DialogFragment fragment, FrameLayout rootView);

    void onViewCreated(DialogFragment fragment, FrameLayout rootView);
}
