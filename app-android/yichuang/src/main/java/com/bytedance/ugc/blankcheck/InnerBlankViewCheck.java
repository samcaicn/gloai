package com.bytedance.ugc.blankcheck;

import android.os.Handler;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.blankcheck.UGCBlankViewCheck;
import com.bytedance.ugc.blankcheck.check.FlagViewChecker;
import com.bytedance.ugc.blankcheck.check.ImageViewChecker;
import com.bytedance.ugc.blankcheck.check.ProgressBarChecker;
import com.bytedance.ugc.blankcheck.check.TextViewChecker;
import com.bytedance.ugc.blankcheck.check.ViewChecker;
import com.bytedance.ugc.blankcheck.check.ViewGroupChecker;
import com.bytedance.ugc.blankcheck.check.ViewStubChecker;
import com.bytedance.ugc.glue.UGCTools;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: InnerBlankViewCheck.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002-.B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005JF\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u00020\u0007H\u0002JP\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u000e\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u0007J\u000e\u0010*\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\tJ\u000e\u0010+\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\rJ>\u0010,\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\rR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/bytedance/ugc/blankcheck/InnerBlankViewCheck;", "", "()V", "advancedHandlers", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$BaseViewChecker;", "defaultHandler", "Landroid/os/Handler;", "defaultOnCheckListener", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnCheckListener;", "defaultViewHandlers", "", "onInfoLoggedListener", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnInfoLoggedListener;", "addAdvancedChecker", "", "checker", "asyncCheck", "view", "Landroid/view/View;", "type", "", "extraHandler", "extras", "Lorg/json/JSONObject;", "listener", "infoLoggedListener", "delayMillis", "", "getHandler", "handle", "mapInfo", "Lcom/bytedance/ugc/blankcheck/MapInfo;", "startX", "", "startY", "left", "top", "right", "bottom", "setDefaultHandler", "handler", "setDefaultOnCheckListener", "setOnInfoLoggedListener", "syncCheck", "DataCalculateRunnable", "DataCollectRunnable", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ugc.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class InnerBlankViewCheck {
    public static final InnerBlankViewCheck a = new InnerBlankViewCheck();
    private static final List<UGCBlankViewCheck.a> b = s.c(new UGCBlankViewCheck.a[]{(UGCBlankViewCheck.a) ZeusTransformUtils.preCheckCast(ViewGroupChecker.a, UGCBlankViewCheck.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (UGCBlankViewCheck.a) ZeusTransformUtils.preCheckCast(TextViewChecker.a, UGCBlankViewCheck.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (UGCBlankViewCheck.a) ZeusTransformUtils.preCheckCast(ImageViewChecker.a, UGCBlankViewCheck.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (UGCBlankViewCheck.a) ZeusTransformUtils.preCheckCast(ProgressBarChecker.a, UGCBlankViewCheck.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (UGCBlankViewCheck.a) ZeusTransformUtils.preCheckCast(ViewStubChecker.a, UGCBlankViewCheck.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (UGCBlankViewCheck.a) ZeusTransformUtils.preCheckCast(ViewChecker.a, UGCBlankViewCheck.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (UGCBlankViewCheck.a) ZeusTransformUtils.preCheckCast(FlagViewChecker.a, UGCBlankViewCheck.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)});
    private static final CopyOnWriteArrayList<UGCBlankViewCheck.a> c = new CopyOnWriteArrayList<>();
    private static Handler d;
    private static UGCBlankViewCheck.d e;
    private static UGCBlankViewCheck.c f;

    private InnerBlankViewCheck() {
    }

    public static final /* synthetic */ UGCBlankViewCheck.c a(InnerBlankViewCheck innerBlankViewCheck) {
        return f;
    }

    public static final /* synthetic */ UGCBlankViewCheck.d b(InnerBlankViewCheck innerBlankViewCheck) {
        return e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler a() {
        Handler handler = d;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = UGCTools.mainHandler;
        l.b(handler2, "UGCTools.mainHandler");
        return handler2;
    }

    public final void a(View view, String str, UGCBlankViewCheck.a aVar, JSONObject jSONObject, UGCBlankViewCheck.c cVar, UGCBlankViewCheck.d dVar) {
        l.d(view, "view");
        l.d(str, "type");
        new b(view, str, aVar, jSONObject, cVar, dVar).run();
    }

    public final void a(MapInfo mapInfo, View view, int i, int i2, int i3, int i4, int i5, int i6, UGCBlankViewCheck.a aVar) {
        l.d(mapInfo, "mapInfo");
        l.d(view, "view");
        if (aVar == null || !aVar.a(mapInfo, view, i, i2, i3, i4, i5, i6, aVar)) {
            if (ZeusTransformUtils.instanceOf(view, UGCBlankViewCheck.b.class)) {
                mapInfo.a(i3, i4, i5, i6, ((UGCBlankViewCheck.b) ZeusTransformUtils.preCheckCast(view, UGCBlankViewCheck.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
                return;
            }
            Iterator<UGCBlankViewCheck.a> it = c.iterator();
            while (it.hasNext()) {
                if (((UGCBlankViewCheck.a) ZeusTransformUtils.preCheckCast(it.next(), UGCBlankViewCheck.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(mapInfo, view, i, i2, i3, i4, i5, i6, aVar)) {
                    return;
                }
            }
            Iterator<UGCBlankViewCheck.a> it2 = b.iterator();
            while (it2.hasNext()) {
                if (((UGCBlankViewCheck.a) ZeusTransformUtils.preCheckCast(it2.next(), UGCBlankViewCheck.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(mapInfo, view, i, i2, i3, i4, i5, i6, aVar)) {
                    return;
                }
            }
            UGCBlankViewCheck.d dVar = e;
            if (dVar != null) {
                dVar.a(view);
            }
        }
    }

    /* compiled from: InnerBlankViewCheck.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/ugc/blankcheck/InnerBlankViewCheck$DataCollectRunnable;", "Ljava/lang/Runnable;", "view", "Landroid/view/View;", "type", "", "extraHandler", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$BaseViewChecker;", "extras", "Lorg/json/JSONObject;", "listener", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnCheckListener;", "infoLoggedListener", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnInfoLoggedListener;", "(Landroid/view/View;Ljava/lang/String;Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$BaseViewChecker;Lorg/json/JSONObject;Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnCheckListener;Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnInfoLoggedListener;)V", "run", "", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ugc.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements Runnable {
        private final View a;
        private final String b;
        private final UGCBlankViewCheck.a c;
        private final JSONObject d;
        private final UGCBlankViewCheck.c e;
        private final UGCBlankViewCheck.d f;

        public b(View view, String str, UGCBlankViewCheck.a aVar, JSONObject jSONObject, UGCBlankViewCheck.c cVar, UGCBlankViewCheck.d dVar) {
            l.d(view, "view");
            l.d(str, "type");
            this.a = view;
            this.b = str;
            this.c = aVar;
            this.d = jSONObject;
            this.e = cVar;
            this.f = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            long currentTimeMillis = System.currentTimeMillis();
            UGCBlankViewCheck.c cVar = this.e;
            if (cVar == null) {
                cVar = InnerBlankViewCheck.a(InnerBlankViewCheck.a);
            }
            UGCBlankViewCheck.c cVar2 = cVar;
            if (cVar2 != null) {
                UGCBlankViewCheck.d dVar = this.f;
                if (dVar == null) {
                    dVar = InnerBlankViewCheck.b(InnerBlankViewCheck.a);
                }
                MapInfo mapInfo = new MapInfo(this.a.getWidth(), this.a.getHeight());
                InnerBlankViewCheck innerBlankViewCheck = InnerBlankViewCheck.a;
                View view = this.a;
                innerBlankViewCheck.a(mapInfo, view, 0, 0, 0, 0, view.getWidth(), this.a.getHeight(), this.c);
                InnerBlankViewCheck.a.a().post((Runnable) ZeusTransformUtils.preCheckCast(new a(mapInfo, this.a, this.b, this.d, cVar2, dVar), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                if (dVar != null) {
                    dVar.b(this.b, System.currentTimeMillis() - currentTimeMillis);
                }
            }
        }
    }

    /* compiled from: InnerBlankViewCheck.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/ugc/blankcheck/InnerBlankViewCheck$DataCalculateRunnable;", "Ljava/lang/Runnable;", "mapInfo", "Lcom/bytedance/ugc/blankcheck/MapInfo;", "view", "Landroid/view/View;", "type", "", "extras", "Lorg/json/JSONObject;", "listener", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnCheckListener;", "infoLoggedListener", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnInfoLoggedListener;", "(Lcom/bytedance/ugc/blankcheck/MapInfo;Landroid/view/View;Ljava/lang/String;Lorg/json/JSONObject;Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnCheckListener;Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnInfoLoggedListener;)V", "run", "", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ugc.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements Runnable {
        private final MapInfo a;
        private final View b;
        private final String c;
        private final JSONObject d;
        private final UGCBlankViewCheck.c e;
        private final UGCBlankViewCheck.d f;

        public a(MapInfo mapInfo, View view, String str, JSONObject jSONObject, UGCBlankViewCheck.c cVar, UGCBlankViewCheck.d dVar) {
            l.d(mapInfo, "mapInfo");
            l.d(view, "view");
            l.d(str, "type");
            l.d(cVar, "listener");
            this.a = mapInfo;
            this.b = view;
            this.c = str;
            this.d = jSONObject;
            this.e = cVar;
            this.f = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            long currentTimeMillis = System.currentTimeMillis();
            this.a.a(this.b, this.c, this.d, this.e);
            UGCBlankViewCheck.d dVar = this.f;
            if (dVar != null) {
                dVar.a(this.c, System.currentTimeMillis() - currentTimeMillis);
            }
            if (UGCBlankViewCheck.a.a()) {
                this.a.a(this.b);
            }
        }
    }
}
