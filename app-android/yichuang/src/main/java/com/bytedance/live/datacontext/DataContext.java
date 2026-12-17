package com.bytedance.live.datacontext;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Completable;
import io.reactivex.subjects.CompletableSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DataContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\fH\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/bytedance/live/datacontext/DataContext;", "Landroidx/lifecycle/ViewModel;", "()V", "_onCleared", "Lio/reactivex/subjects/CompletableSubject;", "isCleared", "", "()Z", "onCleared", "Lio/reactivex/Completable;", "getOnCleared", "()Lio/reactivex/Completable;", "", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.live.datacontext.DataContext, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DataContext extends ViewModel {
    private final CompletableSubject _onCleared;

    public DataContext() {
        CompletableSubject create = CompletableSubject.create();
        l.b(create, "CompletableSubject.create()");
        this._onCleared = create;
    }

    public final Completable getOnCleared() {
        return (Completable) ZeusTransformUtils.preCheckCast(this._onCleared, Completable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final boolean isCleared() {
        return this._onCleared.hasComplete();
    }

    public final void onCleared() {
        if (this._onCleared.hasComplete()) {
            return;
        }
        this._onCleared.onComplete();
    }
}
