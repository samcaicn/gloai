package com.bytedance.android.livesdk.chatroom.textmessage.a_.v2;

import android.animation.Animator;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.textmessage.foldstrategy.DefaultFoldStrategy;
import com.bytedance.android.live.textmessage.foldstrategy.a.a;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FoldStrategyV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0012\u001a\u00020\u0006H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0019\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u001a\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0016J\b\u0010\u001e\u001a\u00020\u0006H\u0002R\u000e\u0010\n\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/textmessage/foldstrategy/v2/FoldStrategyV2;", "Lcom/bytedance/android/live/textmessage/foldstrategy/DefaultFoldStrategy;", "Landroid/animation/Animator$AnimatorListener;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "isAnchor", "", "uiState", "Lcom/bytedance/android/live/textmessage/foldstrategy/v2/IFoldUIState;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;ZLcom/bytedance/android/live/textmessage/foldstrategy/v2/IFoldUIState;)V", "enableAnim", "foldEdge", "", "kotlin.jvm.PlatformType", "Ljava/lang/Integer;", "lastTime", "", "pendingFoldAnimMsg", "isValidToResetFold", "isValidToUpdateFoldPos", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "onFoldUpdated", "needAnim", "byFoldMsg", "validTimeGap", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.l.a.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FoldStrategyV2 extends DefaultFoldStrategy implements Animator.AnimatorListener {
    private final Integer a;
    private long b;
    private int c;
    private a d;
    private final boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldStrategyV2(Room room, boolean z, a aVar) {
        super(room, z);
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(room, "room");
        l.d(aVar2, "uiState");
        SettingKey<Integer> settingKey = LiveConfigSettingKeys.LIVE_COMMENT_FOLD_EDGE_MS;
        l.b(settingKey, "LiveConfigSettingKeys.LIVE_COMMENT_FOLD_EDGE_MS");
        this.a = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        this.b = -1L;
        this.d = aVar2;
        aVar2.a((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(this, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.textmessage.foldstrategy.DefaultFoldStrategy, com.bytedance.android.live.textmessage.foldstrategy.b
    public boolean b() {
        return c() && !(this.e && this.d.a());
    }

    @Override // com.bytedance.android.live.textmessage.foldstrategy.DefaultFoldStrategy, com.bytedance.android.live.textmessage.foldstrategy.b
    public boolean a() {
        boolean z = false;
        if (this.b != -1 && !c()) {
            return false;
        }
        if (!this.e) {
            this.b = System.currentTimeMillis();
            return true;
        }
        if ((!this.d.a()) && this.c == 0) {
            z = true;
        }
        if (z) {
            this.b = System.currentTimeMillis();
        }
        return z;
    }

    private final boolean c() {
        long currentTimeMillis = System.currentTimeMillis() - this.b;
        Integer num = this.a;
        l.b(num, "foldEdge");
        return currentTimeMillis >= ((long) num.intValue());
    }

    @Override // com.bytedance.android.live.textmessage.foldstrategy.DefaultFoldStrategy, com.bytedance.android.live.textmessage.foldstrategy.b
    public void a(boolean z, boolean z2) {
        if (!z2) {
            this.b = -1L;
        }
        if (this.e) {
            if (this.d.b() == 0) {
                this.c++;
            }
            this.d.a(z);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        if (!this.e) {
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        int i;
        if (this.e && (i = this.c) > 0) {
            this.c = i - 1;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        int i;
        if (this.e && (i = this.c) > 0) {
            this.c = i - 1;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        if (!this.e) {
        }
    }
}
