package com.bytedance.ugc.blankcheck.check;

import android.view.View;
import com.bytedance.ugc.blankcheck.MapInfo;
import com.bytedance.ugc.blankcheck.UGCBlankViewCheck;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FlagViewChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JR\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0016¨\u0006\u0011"}, d2 = {"Lcom/bytedance/ugc/blankcheck/check/FlagViewChecker;", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$BaseViewChecker;", "()V", "onCheck", "", "mapInfo", "Lcom/bytedance/ugc/blankcheck/MapInfo;", "view", "Landroid/view/View;", "startX", "", "startY", "left", "top", "right", "bottom", "extraHandler", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ugc.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class FlagViewChecker extends UGCBlankViewCheck.a {
    public static final FlagViewChecker a = new FlagViewChecker();

    private FlagViewChecker() {
    }

    @Override // com.bytedance.ugc.blankcheck.UGCBlankViewCheck.a
    public boolean a(MapInfo mapInfo, View view, int i, int i2, int i3, int i4, int i5, int i6, UGCBlankViewCheck.a aVar) {
        l.d(mapInfo, "mapInfo");
        l.d(view, "view");
        return ZeusTransformUtils.instanceOf(view, MapInfo.a.class);
    }
}
