package com.bytedance.android.livesdk.authorize;

import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: AuthorizeGuideService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/RelationshipAuthorizeItem;", "Lcom/bytedance/android/livesdk/authorize/BaseAuthorizeGuideItem;", "viewModel", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;Landroid/arch/lifecycle/LifecycleOwner;)V", "buttonDoneStringId", "", "getButtonDoneStringId", "()I", "buttonStringId", "getButtonStringId", "contentStringId", "getContentStringId", "titleStringId", "getTitleStringId", "apply", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.authorize.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RelationshipAuthorizeItem extends BaseAuthorizeGuideItem {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RelationshipAuthorizeItem(com.bytedance.android.livesdk.authorize.AuthorizeGuideViewModel r3, androidx.lifecycle.LifecycleOwner r4) {
        /*
            r2 = this;
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            androidx.lifecycle.LifecycleOwner r4 = (androidx.lifecycle.LifecycleOwner) r4
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.l.d(r4, r0)
            r0 = 0
            r2.<init>(r3, r4, r0)
            io.reactivex.Observable r0 = r3.f()
            r2.a(r0)
            io.reactivex.Observable r3 = r3.e()
            com.bytedance.android.live.core.rxutils.autodispose.f r4 = com.bytedance.android.live.core.rxutils.autodispose.d.a(r4)
            java.lang.Class<io.reactivex.ObservableConverter> r0 = io.reactivex.ObservableConverter.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            io.reactivex.ObservableConverter r4 = (io.reactivex.ObservableConverter) r4
            java.lang.Object r3 = r3.as(r4)
            java.lang.Class<com.bytedance.android.live.core.rxutils.autodispose.y> r4 = com.bytedance.android.live.core.rxutils.autodispose.y.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.live.core.rxutils.autodispose.y r3 = (com.bytedance.android.live.core.rxutils.autodispose.y) r3
            com.bytedance.android.livesdk.authorize.n$1 r4 = new com.bytedance.android.livesdk.authorize.n$1
            r4.<init>()
            java.lang.Class<io.reactivex.functions.Consumer> r0 = io.reactivex.functions.Consumer.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            io.reactivex.functions.Consumer r4 = (io.reactivex.functions.Consumer) r4
            r3.a(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.authorize.RelationshipAuthorizeItem.<init>(com.bytedance.android.livesdk.authorize.AuthorizeGuideViewModel, androidx.lifecycle.LifecycleOwner):void");
    }

    @Override // com.bytedance.android.livesdk.authorize.BaseAuthorizeGuideItem
    public int e() {
        return ZeusTransformUtils.mapRes(R.string.ttlive_authorize_relationship_chain_title, "string", "ttlive_authorize_relationship_chain_title");
    }

    @Override // com.bytedance.android.livesdk.authorize.BaseAuthorizeGuideItem
    public int f() {
        return ZeusTransformUtils.mapRes(R.string.ttlive_authorize_relationship_chain_content, "string", "ttlive_authorize_relationship_chain_content");
    }

    @Override // com.bytedance.android.livesdk.authorize.BaseAuthorizeGuideItem
    public int g() {
        return ZeusTransformUtils.mapRes(R.string.ttlive_authorize_account_content_button, "string", "ttlive_authorize_account_content_button");
    }

    @Override // com.bytedance.android.livesdk.authorize.BaseAuthorizeGuideItem
    public int h() {
        return ZeusTransformUtils.mapRes(R.string.ttlive_authorize_account_content_button_done, "string", "ttlive_authorize_account_content_button_done");
    }

    @Override // com.bytedance.android.livesdk.authorize.BaseAuthorizeGuideItem
    public void i() {
        getF().m();
    }
}
