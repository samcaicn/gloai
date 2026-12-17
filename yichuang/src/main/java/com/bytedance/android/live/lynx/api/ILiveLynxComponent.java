package com.bytedance.android.live.lynx.api;

import android.view.View;
import com.bytedance.android.live.hybrid.IHybridComponent;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;

/* compiled from: ILiveLynxComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tH&J$\u0010\r\u001a\u00020\u00072\u001a\u0010\u000e\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000fj\u0002`\u0010H&J(\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\t2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013H&J(\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\t2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013H'J\u001e\u0010\u0016\u001a\u00020\u00072\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013H&J0\u0010\u0016\u001a\u00020\u00072\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00132\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/lynx/api/ILiveLynxComponent;", "Lcom/bytedance/android/live/hybrid/IHybridComponent;", "lynxView", "Landroid/view/View;", "getLynxView", "()Landroid/view/View;", "loadLocalPath", "", "localPath", "", "baseUrl", "mockLocalUrl", IHostAction.BUNDLE_URL, "redirectImageUrl", "redirect", "Lkotlin/Function1;", "Lcom/bytedance/android/live/lynx/api/RedirectImageUrl;", "render", "m", "", "", "renderTemplate", "updateData", "data", "toTemplate", "", "templateAlias", "livehybrid-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ILiveLynxComponent extends a {
    View a();

    @Deprecated(message = "use render instead")
    void a(String str, Map<String, ? extends Object> map);

    void a(Map<String, ? extends Object> map);

    void a(Map<String, ? extends Object> map, boolean z, String str);
}
