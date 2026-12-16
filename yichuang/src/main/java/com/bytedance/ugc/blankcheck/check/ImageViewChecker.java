package com.bytedance.ugc.blankcheck.check;

import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.blankcheck.UGCBlankViewCheck;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ImageViewChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/ugc/blankcheck/check/ImageViewChecker;", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$SimpleViewChecker;", "Landroid/widget/ImageView;", "()V", "findMatchedView", "view", "Landroid/view/View;", "onCheck", "", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ugc.a.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ImageViewChecker extends UGCBlankViewCheck.e<ImageView> {
    public static final ImageViewChecker a = new ImageViewChecker();

    private ImageViewChecker() {
    }

    @Override // com.bytedance.ugc.blankcheck.UGCBlankViewCheck.e
    public /* synthetic */ int a(ImageView imageView) {
        return a2((ImageView) ZeusTransformUtils.preCheckCast(imageView, ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [android.widget.ImageView, android.view.View] */
    @Override // com.bytedance.ugc.blankcheck.UGCBlankViewCheck.e
    public /* synthetic */ ImageView b(View view) {
        return (View) ZeusTransformUtils.preCheckCast(d(view), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public int a2(ImageView imageView) {
        l.d(imageView, "view");
        return UGCBlankViewCheck.a.b.a(imageView.getDrawable());
    }

    public ImageView d(View view) {
        l.d(view, "view");
        if (!ZeusTransformUtils.instanceOf(view, ImageView.class)) {
            view = null;
        }
        return (ImageView) ZeusTransformUtils.preCheckCast(view, ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
