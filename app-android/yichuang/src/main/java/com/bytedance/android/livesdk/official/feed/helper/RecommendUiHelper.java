package com.bytedance.android.livesdk.official.feed.helper;

import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dl;
import com.bytedance.android.livesdk.message.model.dm;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: RecommendUiHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J!\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0002\u0010\u000eJ\u0012\u0010\t\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/official/feed/helper/RecommendUiHelper;", "", "()V", "getRecommendAutoHeight", "", "recommendUserMessage", "Lcom/bytedance/android/livesdk/message/model/RecommendUserMessage;", "absBottomToVideoHeight", "getSingleItemHeight", "isDisableFollow", "", "id", "clickUserPosition", "", "(Ljava/lang/Integer;Ljava/lang/String;)Z", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.official.feed.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RecommendUiHelper {
    public static final RecommendUiHelper a = new RecommendUiHelper();

    private RecommendUiHelper() {
    }

    @JvmStatic
    public static final int a(dm dmVar, int i) {
        l.d(dmVar, "recommendUserMessage");
        int d = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_recommend_user_margin_top, "dimen", "ttlive_recommend_user_margin_top"));
        int d2 = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_recommend_user_height, "dimen", "ttlive_recommend_user_height"));
        int size = dmVar.b.size();
        int i2 = i - d;
        if (i2 > 0) {
            d2 = i2;
        }
        return size == 1 ? a.a(dmVar) : d2;
    }

    private final int a(dm dmVar) {
        if ((dmVar != null ? dmVar.b : null) == null || dmVar.b.size() != 1) {
            return 0;
        }
        dl dlVar = dmVar.b.get(0);
        l.b(dlVar, "recommendUserMessage.users[0]");
        dl dlVar2 = (dl) ZeusTransformUtils.preCheckCast(dlVar, dl.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dlVar2.d, CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dlVar2.e, CharSequence.class, "com.byted.broadcast.lite"))) {
            return an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_recommend_single_all_config_user_height, "dimen", "ttlive_recommend_single_all_config_user_height"));
        }
        return an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_recommend_single_user_height, "dimen", "ttlive_recommend_single_user_height"));
    }

    @JvmStatic
    public static final boolean a(Integer num, String str) {
        if (num == null && str == null) {
            return false;
        }
        return num != null && num.intValue() == ZeusTransformUtils.mapRes(R.id.followed, "id", "followed") && a(str);
    }

    @JvmStatic
    public static final boolean a(String str) {
        if (str != null) {
            return l.a("anchor_recommend", str);
        }
        return false;
    }
}
