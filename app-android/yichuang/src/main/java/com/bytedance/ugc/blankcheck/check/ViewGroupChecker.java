package com.bytedance.ugc.blankcheck.check;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.blankcheck.InnerBlankViewCheck;
import com.bytedance.ugc.blankcheck.MapInfo;
import com.bytedance.ugc.blankcheck.UGCBlankViewCheck;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ViewGroupChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JR\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0016¨\u0006\u0011"}, d2 = {"Lcom/bytedance/ugc/blankcheck/check/ViewGroupChecker;", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$BaseViewChecker;", "()V", "onCheck", "", "mapInfo", "Lcom/bytedance/ugc/blankcheck/MapInfo;", "view", "Landroid/view/View;", "startX", "", "startY", "left", "top", "right", "bottom", "extraHandler", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ugc.a.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ViewGroupChecker extends UGCBlankViewCheck.a {
    public static final ViewGroupChecker a = new ViewGroupChecker();

    private ViewGroupChecker() {
    }

    @Override // com.bytedance.ugc.blankcheck.UGCBlankViewCheck.a
    public boolean a(MapInfo mapInfo, View view, int i, int i2, int i3, int i4, int i5, int i6, UGCBlankViewCheck.a aVar) {
        String str;
        l.d(mapInfo, "mapInfo");
        l.d(view, "view");
        if (!ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            return false;
        }
        if (UGCBlankViewCheck.a.b.a(view)) {
            return true;
        }
        UGCBlankViewCheck.a.C0110a c0110a = UGCBlankViewCheck.a.b;
        String str2 = BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME;
        mapInfo.a(i3, i4, i5, i6, c0110a.a(((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBackground()));
        int childCount = ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, str2)).getChildAt(i7);
            if (childAt != null) {
                int left = ((i + childAt.getLeft()) - ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, str2)).getScrollX()) + ((int) childAt.getTranslationX());
                int top = ((i2 + childAt.getTop()) - ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, str2)).getScrollY()) + ((int) childAt.getTranslationY());
                int right = ((i + childAt.getRight()) - ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, str2)).getScrollX()) + ((int) childAt.getTranslationX());
                int bottom = ((i2 + childAt.getBottom()) - ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, str2)).getScrollY()) + ((int) childAt.getTranslationY());
                if (left < i5 && top < i6 && right > i3 && bottom > i4 && left < right && top < bottom) {
                    str = str2;
                    InnerBlankViewCheck.a.a(mapInfo, childAt, left, top, Math.max(i3, left), Math.max(i4, top), Math.min(i5, right), Math.min(i6, bottom), aVar);
                    i7++;
                    str2 = str;
                }
            }
            str = str2;
            i7++;
            str2 = str;
        }
        return true;
    }
}
