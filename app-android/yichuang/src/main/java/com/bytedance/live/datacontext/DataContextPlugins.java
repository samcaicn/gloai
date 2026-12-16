package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DataContextPlugins.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/live/datacontext/DataContextPlugins;", "", "()V", "_onError", "Lio/reactivex/subjects/PublishSubject;", "", "kotlin.jvm.PlatformType", "get_onError$datacontext_release", "()Lio/reactivex/subjects/PublishSubject;", LynxVideoManagerLite.EVENT_ON_ERROR, "Lio/reactivex/Observable;", "getOnError", "()Lio/reactivex/Observable;", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DataContextPlugins {
    public static final DataContextPlugins a = new DataContextPlugins();
    private static final PublishSubject<Throwable> b;
    private static final Observable<Throwable> c;

    static {
        PublishSubject<Throwable> create = PublishSubject.create();
        l.b(create, "PublishSubject.create<Throwable>()");
        b = create;
        c = (Observable) ZeusTransformUtils.preCheckCast(create, Observable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private DataContextPlugins() {
    }

    public final PublishSubject<Throwable> a() {
        return b;
    }
}
