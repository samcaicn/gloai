package com.bytedance.ies.xelement.audiott.transform;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.audiott.bean.PlayerModel;
import com.bytedance.ies.xelement.audiott.bean.XAudioSrc;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LynxContextTransformer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J9\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2%\u0010\r\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\n\u0018\u00010\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/bytedance/ies/xelement/audiott/transform/LynxContextTransformer;", "Lcom/bytedance/ies/xelement/audiott/transform/DefaultDataSourceToPlayableTransformer;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "tag", "", "getTag", "()Ljava/lang/String;", "transform", "", "origin", "Lcom/bytedance/ies/xelement/audiott/bean/XAudioSrc;", "callback", "Lkotlin/Function1;", "Lcom/bytedance/ies/xelement/audiott/bean/Playable;", "Lkotlin/ParameterName;", "name", "target", "Companion", "x-element-audio-tt_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.audiott.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxContextTransformer extends DefaultDataSourceToPlayableTransformer {
    public static final a a = new a(null);
    private final String b;
    private final Context c;

    public LynxContextTransformer(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        this.c = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String simpleName = getClass().getSimpleName();
        l.b(simpleName, "this::class.java.simpleName");
        this.b = simpleName;
    }

    @Override // com.bytedance.ies.xelement.audiott.transform.DefaultDataSourceToPlayableTransformer, com.bytedance.ies.xelement.audiott.transform.ITransformer
    public /* synthetic */ void a(XAudioSrc xAudioSrc, Function1<? super PlayerModel, ab> function1) {
        a((XAudioSrc) ZeusTransformUtils.preCheckCast(xAudioSrc, XAudioSrc.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1<? super PlayerModel, ab>) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x006b, code lost:
    
        if (r2.equals(com.bytedance.frameworks.baselib.network.http.util.HttpHost.DEFAULT_SCHEME_NAME) != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e5, code lost:
    
        if (r2.equals("assets") != false) goto L41;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x004d. Please report as an issue. */
    @Override // com.bytedance.ies.xelement.audiott.transform.DefaultDataSourceToPlayableTransformer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.bytedance.ies.xelement.audiott.bean.XAudioSrc r14, kotlin.jvm.functions.Function1<? super com.bytedance.ies.xelement.audiott.bean.PlayerModel, kotlin.ab> r15) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.audiott.transform.LynxContextTransformer.a(com.bytedance.ies.xelement.audiott.bean.XAudioSrc, kotlin.jvm.functions.Function1):void");
    }

    /* compiled from: LynxContextTransformer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/ies/xelement/audiott/transform/LynxContextTransformer$Companion;", "", "()V", "URI_SCHEME_ASSET", "", "URI_SCHEME_ASSETS", "URI_SCHEME_FILE", "URI_SCHEME_HTTP", "URI_SCHEME_HTTPS", "x-element-audio-tt_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.audiott.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
