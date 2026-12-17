package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: PkGradeView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0016\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkGradeView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "loadBackground", "", "view", "Landroid/view/View;", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "updateByGrade", "battleRivalTag", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRivalTag;", "showFrom", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PkGradeView extends ConstraintLayout {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4844a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private HashMap f4845b;

    public PkGradeView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public View a(int i) {
        if (this.f4845b == null) {
            this.f4845b = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f4845b.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f4845b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkGradeView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_item_pk_grade_view
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_item_pk_grade_view"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkGradeView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public /* synthetic */ PkGradeView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: PkGradeView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkGradeView$Companion;", "", "()V", "SHOW_FROM_BATTLE_USER_INFO", "", "SHOW_FROM_GUEST_INFO_LAYOUT", "SHOW_FROM_GUEST_INFO_LAYOUT_LEFTMARGIN", "", "SHOW_FROM_GUEST_INFO_LAYOUT_SCALE", "SHOW_FROM_GUEST_INFO_LAYOUT_TEXTSIZE", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void a(BattleRivalTag battleRivalTag, int i) {
        l.d(battleRivalTag, "battleRivalTag");
        ImageModel imageModel = battleRivalTag.iconImage;
        if (imageModel != null) {
            com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_grade_icon, "id", "iv_grade_icon")), HSImageView.class, "com.byted.broadcast.lite"), imageModel);
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_grade, "id", "tv_grade")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tv_grade");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(battleRivalTag.content, CharSequence.class, "com.byted.broadcast.lite"));
        if (i == 2) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_grade_icon, "id", "iv_grade_icon")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "iv_grade_icon");
            hSImageView.getLayoutParams().width = an.a(16.0f);
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_grade_icon, "id", "iv_grade_icon")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "iv_grade_icon");
            hSImageView2.getLayoutParams().height = an.a(16.0f);
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_grade, "id", "tv_grade")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "tv_grade");
            textView2.setTextSize(8.0f);
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ll_grade_level_container, "id", "ll_grade_level_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            l.b(constraintLayout, "ll_grade_level_container");
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
            }
            ((ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite")).leftMargin = an.a(8.0f);
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ll_grade_level_container, "id", "ll_grade_level_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            l.b(constraintLayout2, "ll_grade_level_container");
            constraintLayout2.getLayoutParams().height = an.a(16.0f);
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_grade, "id", "tv_grade")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView3, "tv_grade");
            ViewGroup.LayoutParams layoutParams2 = textView3.getLayoutParams();
            if (layoutParams2 == null) {
                throw new u("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
            }
            ((ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite")).leftMargin = an.a(10.0f);
        }
        ImageModel imageModel2 = battleRivalTag.backgroundImage;
        if (imageModel2 != null) {
            ConstraintLayout constraintLayout3 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ll_grade_level_container, "id", "ll_grade_level_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            l.b(constraintLayout3, "ll_grade_level_container");
            a((View) ZeusTransformUtils.preCheckCast(constraintLayout3, View.class, "com.byted.broadcast.lite"), imageModel2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkGradeView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImageModel f4846a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4847b;

        b(ImageModel imageModel, View view) {
            this.f4846a = imageModel;
            this.f4847b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.chatroom.utils.l.a(this.f4846a).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.f4847b), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Bitmap>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkGradeView.b.1
                public /* synthetic */ void accept(Object obj) {
                    a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
                }

                public final void a(Bitmap bitmap) {
                    b.this.f4847b.setBackground((Drawable) ZeusTransformUtils.preCheckCast(new BitmapDrawable(bitmap), Drawable.class, "com.byted.broadcast.lite"));
                }
            }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkGradeView.b.2
                public /* synthetic */ void accept(Object obj) {
                    a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                }

                public final void a(Throwable th) {
                    l.d(th, "obj");
                    th.printStackTrace();
                }
            }, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(View view, ImageModel imageModel) {
        view.post((Runnable) ZeusTransformUtils.preCheckCast(new b(imageModel, view), Runnable.class, "com.byted.broadcast.lite"));
    }
}
