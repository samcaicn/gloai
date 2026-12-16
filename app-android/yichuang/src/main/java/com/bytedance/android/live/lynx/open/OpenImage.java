package com.bytedance.android.live.lynx.open;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.UIImage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: OpenImage.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0012\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/lynx/open/OpenImage;", "Lcom/lynx/tasm/ui/image/UIImage;", "Lcom/lynx/tasm/ui/image/FrescoImageView;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "createView", "Landroid/content/Context;", "isAWebImageUrl", "", "uri", "Landroid/net/Uri;", "setFadeDuration", "", "durationMs", "", "setSource", "sources", "", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenImage extends UIImage<FrescoImageView> {
    public static final a a = new a(null);

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OpenImage(com.lynx.tasm.behavior.j r3) {
        /*
            r2 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.lynx.tasm.behavior.j r3 = (com.lynx.tasm.behavior.j) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.open.OpenImage.<init>(com.lynx.tasm.behavior.j):void");
    }

    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), View.class, "com.byted.broadcast.lite");
    }

    /* compiled from: OpenImage.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/lynx/open/OpenImage$Companion;", "", "()V", "DEFAULT_FADE_DURATION", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public void setSource(String sources) {
        Object f;
        try {
            o.a aVar = o.a;
            f = o.f(Uri.parse(sources));
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        if (o.b(f)) {
            f = null;
        }
        if (a((Uri) ZeusTransformUtils.preCheckCast(f, Uri.class, "com.byted.broadcast.lite"))) {
            com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(getSign(), "error");
            cVar.a("errMsg", "WebImage is not allowed.");
            cVar.a("errCode", 40001);
            j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), "com.byted.broadcast.lite"), j.class, "com.byted.broadcast.lite");
            l.b(jVar, "lynxContext");
            jVar.j().a((com.lynx.tasm.b.b) ZeusTransformUtils.preCheckCast(cVar, com.lynx.tasm.b.b.class, "com.byted.broadcast.lite"));
            super.setSource((String) null);
            return;
        }
        super.setSource(sources);
    }

    private final boolean a(Uri uri) {
        if (!l.a(uri != null ? uri.getScheme() : null, "http")) {
            if (!l.a(uri != null ? uri.getScheme() : null, "https")) {
                return false;
            }
        }
        return true;
    }

    public FrescoImageView a(Context context) {
        FrescoImageView a2 = super.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        a2.setFadeDuration(300);
        return a2;
    }

    @LynxProp(name = "fade-duration")
    public final void setFadeDuration(int durationMs) {
        if (getView() != null) {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(getView(), FrescoImageView.class, "com.byted.broadcast.lite")).setFadeDuration(durationMs);
        }
    }
}
