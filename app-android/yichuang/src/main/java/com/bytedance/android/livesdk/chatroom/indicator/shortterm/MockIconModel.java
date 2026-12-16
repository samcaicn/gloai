package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconModel;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.TiltedIconTemplate;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.android.livesdkapi.sti.framework.IIconService;
import com.bytedance.android.livesdkapi.sti.framework.IconTemplate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: STIDebugHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0002\u0010\bJ)\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0013J!\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u0002H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0016R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/MockIconModel;", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/IconModel;", "", "typeId", "", "seconds", "", "priority", "(IJI)V", "getPriority", "()I", "getSeconds", "()J", "applyState", "", "prevState", "curState", "icon", "Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "(Ljava/lang/Boolean;ZLcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;)V", "getEntryViewForState", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryView;", "state", "(ZLjava/lang/Boolean;)Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryView;", "getViewForState", "onClick", "onCreate", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
final class MockIconModel extends IconModel<Boolean> {
    private final long a;
    private final int b;

    public void onCreate() {
    }

    public MockIconModel(int i, long j, int i2) {
        super(true, i);
        this.a = j;
        this.b = i2;
    }

    public /* synthetic */ void applyState(Object obj, Object obj2, IconTemplate iconTemplate) {
        a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"), ((Boolean) ZeusTransformUtils.preCheckCast(obj2, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), (IconTemplate) ZeusTransformUtils.wrapperContextForParams(iconTemplate, IconTemplate.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ IIconModel.EntryView getEntryViewForState(Object obj, Object obj2) {
        return a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), (Boolean) ZeusTransformUtils.preCheckCast(obj2, Boolean.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ IconTemplate getViewForState(Object obj) {
        return a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
    }

    public IconTemplate a(boolean z) {
        if (!z) {
            return null;
        }
        TiltedIconTemplate tiltedIconTemplate = new TiltedIconTemplate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), null, 0, 6, null);
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        textView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(ay.b(26), ay.b(36)), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        StringBuilder sb = new StringBuilder();
        sb.append('P');
        sb.append(this.b);
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, "com.byted.broadcast.lite"));
        textView.setBackground((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(-16776961), Drawable.class, "com.byted.broadcast.lite"));
        textView.setTextColor(-1);
        tiltedIconTemplate.setContentView((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
        tiltedIconTemplate.setContentRightMargin(ay.b(8));
        tiltedIconTemplate.setContentTopMargin(ay.b(5));
        return (IconTemplate) ZeusTransformUtils.preCheckCast(tiltedIconTemplate, IconTemplate.class, "com.byted.broadcast.lite");
    }

    public IIconModel.EntryView a(boolean z, Boolean bool) {
        if (!z) {
            return null;
        }
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        textView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(ay.b(80), ay.b(96)), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        StringBuilder sb = new StringBuilder();
        sb.append('P');
        sb.append(this.b);
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, "com.byted.broadcast.lite"));
        textView.setTextSize(ay.a(16));
        textView.setBackground((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(-16776961), Drawable.class, "com.byted.broadcast.lite"));
        textView.setTextColor(-1);
        return new IIconModel.EntryView((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), 0L, false, 6, (kotlin.jvm.internal.g) null);
    }

    public void a(Boolean bool, boolean z, IconTemplate iconTemplate) {
        if (z) {
            IIconService.DefaultImpls.startCountDown$default(this, this.a * 1000, false, (Long) null, (Function1) null, 12, (Object) null);
        } else {
            requestDispose();
        }
    }

    public void onClick() {
        au.a("Mock!");
    }
}
