package com.bytedance.android.live.liveinteract.chatroom.chatroom.widget;

import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.uikit.layout.WrapLineFlowLayout;
import com.bytedance.android.livesdk.rank.model.SubCategoryInputType;
import com.bytedance.android.livesdk.utils.bq;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: PkFeedbackView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001CB\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001dJ\u0006\u0010/\u001a\u00020\u001dJ\b\u00100\u001a\u0004\u0018\u00010\u001dJ\u0006\u00101\u001a\u00020\tJ\b\u00102\u001a\u0004\u0018\u00010\u001dJ\u0006\u00103\u001a\u00020\u001dJ\b\u00104\u001a\u0004\u0018\u00010\u001dJ\r\u00105\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u00106J\u0006\u00107\u001a\u000208J\b\u00109\u001a\u00020\u000eH\u0002J\u0006\u0010:\u001a\u00020\u000eJ\u0006\u0010;\u001a\u00020\u000eJ\u001e\u0010<\u001a\u0002082\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0012\u0010=\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u00010?H\u0002J\u0010\u0010@\u001a\u0002082\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010A\u001a\u0002082\u0006\u0010B\u001a\u00020\u000eH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u0019j\b\u0012\u0004\u0012\u00020\u001d`\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0010\u0010\"\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u0019j\b\u0012\u0004\u0012\u00020\u001d`\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PkFeedbackView;", "Landroid/widget/ScrollView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "clickListener", "Landroid/view/View$OnClickListener;", "isAnchor", "", "isFinishPk", "issues", "Lcom/bytedance/android/livesdk/rank/model/PkFeedbackIssues;", "lastReportTagView", "Landroid/view/View;", "lastTagView", "listener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PkFeedbackView$Listener;", "randomClickListener", "reportIssuesList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/rank/model/IssueCategoryV2;", "Lkotlin/collections/ArrayList;", "selectRandomTags", "", "getSelectRandomTags", "()Ljava/util/ArrayList;", "setSelectRandomTags", "(Ljava/util/ArrayList;)V", "selectReportOther", "selectReportSerialId", "selectReportTag", "selectSubTags", "selectTag", "selectTagType", "selectedOther", "selectedReport", "subClickListener", "tagList", "createTagView", "Landroid/widget/TextView;", "tag", "getPkSelectTag", "getSelectReportOther", "getSelectReportSerialId", "getSelectReportTag", "getSelectSubTag", "getSelectTag", "getSelectTagType", "()Ljava/lang/Integer;", "init", "", "isRandomPk", "isSelectedOther", "isSelectedReport", "setData", "setEditText", "s", "", "setListener", "setTagSelected", "selected", "Listener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PkFeedbackView extends ScrollView {

    /* renamed from: a, reason: collision with root package name */
    private String f5316a;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList<String> f5317b;

    /* renamed from: c, reason: collision with root package name */
    private ArrayList<String> f5318c;
    private int d;
    private String e;
    private int f;
    private ArrayList<com.bytedance.android.livesdk.rank.model.d> g;
    private ArrayList<com.bytedance.android.livesdk.rank.model.d> h;
    private String i;
    private com.bytedance.android.livesdk.rank.model.PkFeedbackIssues j;
    private View k;
    private View l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private a q;
    private final View.OnClickListener r;
    private final View.OnClickListener s;
    private final View.OnClickListener t;
    private HashMap u;

    /* compiled from: PkFeedbackView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PkFeedbackView$Listener;", "", "onEditTextChanged", "", "s", "", "onTagSelectChanged", "selected", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a(CharSequence charSequence);

        void a(boolean z);
    }

    public View a(int i) {
        if (this.u == null) {
            this.u = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.u.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.u.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public static final /* synthetic */ void a(PkFeedbackView pkFeedbackView, CharSequence charSequence) {
        pkFeedbackView.setEditText((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"));
    }

    public final ArrayList<String> getSelectRandomTags() {
        return this.f5318c;
    }

    public final void setSelectRandomTags(ArrayList<String> arrayList) {
        l.d(arrayList, "<set-?>");
        this.f5318c = arrayList;
    }

    /* compiled from: PkFeedbackView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = PkFeedbackView.this.k;
            if (view2 != null) {
                view2.setTag(false);
                view2.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_unselect, "drawable", "ttlive_bg_tag_pk_feedback_unselect"));
                if (view2 != null) {
                    if (((TextView) ZeusTransformUtils.preCheckCast(view2, TextView.class, "com.byted.broadcast.lite")) != null) {
                        ((TextView) ZeusTransformUtils.preCheckCast(view2, TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_unselected, "color", "ttlive_pk_feedback_tag_unselected")));
                    }
                } else {
                    throw new u("null cannot be cast to non-null type android.widget.TextView");
                }
            }
            if (l.a(PkFeedbackView.this.k, view)) {
                PkFeedbackView.this.e = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
                PkFeedbackView.this.f = 0;
                PkFeedbackView.this.f5317b.clear();
                EditText editText = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
                if (editText != null) {
                    editText.setText((CharSequence) ZeusTransformUtils.preCheckCast((Object) null, CharSequence.class, "com.byted.broadcast.lite"));
                }
                EditText editText2 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.report_et, "id", "report_et")), EditText.class, "com.byted.broadcast.lite");
                if (editText2 != null) {
                    editText2.setText((CharSequence) ZeusTransformUtils.preCheckCast((Object) null, CharSequence.class, "com.byted.broadcast.lite"));
                }
                PkFeedbackView.this.f5316a = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
                PkFeedbackView.this.d = 0;
                PkFeedbackView.this.m = false;
                PkFeedbackView.this.n = false;
                PkFeedbackView.this.setTagSelected(false);
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_subtitle, "id", "tv_subtitle")), TextView.class, "com.byted.broadcast.lite");
                if (textView != null) {
                    textView.setVisibility(8);
                }
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_report_et_title, "id", "tv_report_et_title")), TextView.class, "com.byted.broadcast.lite");
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                WrapLineFlowLayout wrapLineFlowLayout = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.subTags, "id", "subTags")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
                if (wrapLineFlowLayout != null) {
                    wrapLineFlowLayout.removeAllViews();
                }
                WrapLineFlowLayout wrapLineFlowLayout2 = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.subTags, "id", "subTags")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
                if (wrapLineFlowLayout2 != null) {
                    wrapLineFlowLayout2.setVisibility(8);
                }
                EditText editText3 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
                if (editText3 != null) {
                    editText3.setVisibility(8);
                }
                EditText editText4 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.report_et, "id", "report_et")), EditText.class, "com.byted.broadcast.lite");
                if (editText4 != null) {
                    editText4.setVisibility(8);
                }
                PkFeedbackView.this.k = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
                return;
            }
            PkFeedbackView.this.e = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
            PkFeedbackView.this.f = 0;
            PkFeedbackView.this.f5317b.clear();
            EditText editText5 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
            if (editText5 != null) {
                editText5.setText((CharSequence) ZeusTransformUtils.preCheckCast((Object) null, CharSequence.class, "com.byted.broadcast.lite"));
            }
            EditText editText6 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.report_et, "id", "report_et")), EditText.class, "com.byted.broadcast.lite");
            if (editText6 != null) {
                editText6.setText((CharSequence) ZeusTransformUtils.preCheckCast((Object) null, CharSequence.class, "com.byted.broadcast.lite"));
            }
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_subtitle, "id", "tv_subtitle")), TextView.class, "com.byted.broadcast.lite");
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_report_et_title, "id", "tv_report_et_title")), TextView.class, "com.byted.broadcast.lite");
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            EditText editText7 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
            if (editText7 != null) {
                editText7.setVisibility(8);
            }
            EditText editText8 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.report_et, "id", "report_et")), EditText.class, "com.byted.broadcast.lite");
            if (editText8 != null) {
                editText8.setVisibility(8);
            }
            PkFeedbackView.this.k = view;
            l.b(view, "it");
            if (view.getTag() == null || l.a(view.getTag(), false)) {
                view.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_select, "drawable", "ttlive_bg_tag_pk_feedback_select"));
                ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_selected, "color", "ttlive_pk_feedback_tag_selected")));
                ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).setTag(true);
                TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_subtitle, "id", "tv_subtitle")), TextView.class, "com.byted.broadcast.lite");
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                PkFeedbackView pkFeedbackView = PkFeedbackView.this;
                CharSequence text = ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).getText();
                pkFeedbackView.f5316a = text != null ? text.toString() : null;
                ArrayList arrayList = PkFeedbackView.this.h;
                if (arrayList != null) {
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        com.bytedance.android.livesdk.rank.model.d dVar = (com.bytedance.android.livesdk.rank.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.rank.model.d.class, "com.byted.broadcast.lite");
                        if (l.a(dVar.a(), PkFeedbackView.this.f5316a)) {
                            PkFeedbackView.this.d = dVar.e();
                        }
                    }
                }
                com.bytedance.android.livesdk.rank.model.PkFeedbackIssues fVar = PkFeedbackView.this.j;
                List a2 = fVar != null ? fVar.a() : null;
                if (a2 != null) {
                    Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it2.hasNext()) {
                        com.bytedance.android.livesdk.rank.model.d dVar2 = (com.bytedance.android.livesdk.rank.model.d) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.rank.model.d.class, "com.byted.broadcast.lite");
                        if (l.a(dVar2.a(), PkFeedbackView.this.f5316a)) {
                            if (Lists.isEmpty(dVar2.d())) {
                                if (dVar2.c() == k.d.ordinal()) {
                                    EditText editText9 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
                                    if (editText9 != null) {
                                        editText9.setVisibility(0);
                                    }
                                    WrapLineFlowLayout wrapLineFlowLayout3 = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.subTags, "id", "subTags")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
                                    if (wrapLineFlowLayout3 != null) {
                                        wrapLineFlowLayout3.setVisibility(8);
                                    }
                                    TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_subtitle, "id", "tv_subtitle")), TextView.class, "com.byted.broadcast.lite");
                                    if (textView6 != null) {
                                        textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_text_reason_title, "string", "ttlive_pk_feedback_text_reason_title")), CharSequence.class, "com.byted.broadcast.lite"));
                                    }
                                    PkFeedbackView.this.n = true;
                                } else {
                                    TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_subtitle, "id", "tv_subtitle")), TextView.class, "com.byted.broadcast.lite");
                                    if (textView7 != null) {
                                        textView7.setVisibility(8);
                                    }
                                    EditText editText10 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
                                    if (editText10 != null) {
                                        editText10.setVisibility(8);
                                    }
                                    WrapLineFlowLayout wrapLineFlowLayout4 = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.subTags, "id", "subTags")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
                                    if (wrapLineFlowLayout4 != null) {
                                        wrapLineFlowLayout4.setVisibility(8);
                                    }
                                    PkFeedbackView.this.m = false;
                                    PkFeedbackView.this.n = false;
                                }
                            } else {
                                if (dVar2.c() == k.b.ordinal()) {
                                    PkFeedbackView.this.g.clear();
                                    PkFeedbackView.this.g.addAll((Collection) ZeusTransformUtils.preCheckCast(dVar2.d(), Collection.class, "com.byted.broadcast.lite"));
                                    PkFeedbackView.this.m = true;
                                    TextView textView8 = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_subtitle, "id", "tv_subtitle")), TextView.class, "com.byted.broadcast.lite");
                                    if (textView8 != null) {
                                        textView8.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_choose_reason_title, "string", "ttlive_pk_feedback_choose_reason_title")), CharSequence.class, "com.byted.broadcast.lite"));
                                    }
                                } else if (dVar2.c() == k.c.ordinal()) {
                                    PkFeedbackView.this.m = false;
                                    TextView textView9 = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_subtitle, "id", "tv_subtitle")), TextView.class, "com.byted.broadcast.lite");
                                    if (textView9 != null) {
                                        textView9.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_subtitle, "string", "ttlive_pk_feedback_subtitle")), CharSequence.class, "com.byted.broadcast.lite"));
                                    }
                                } else {
                                    TextView textView10 = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_subtitle, "id", "tv_subtitle")), TextView.class, "com.byted.broadcast.lite");
                                    if (textView10 != null) {
                                        textView10.setVisibility(8);
                                    }
                                }
                                WrapLineFlowLayout wrapLineFlowLayout5 = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.subTags, "id", "subTags")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
                                if (wrapLineFlowLayout5 != null) {
                                    wrapLineFlowLayout5.removeAllViews();
                                }
                                Iterator it3 = dVar2.d().iterator();
                                while (it3.hasNext()) {
                                    TextView a3 = PkFeedbackView.this.a(((com.bytedance.android.livesdk.rank.model.d) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.livesdk.rank.model.d.class, "com.byted.broadcast.lite")).a());
                                    WrapLineFlowLayout wrapLineFlowLayout6 = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.subTags, "id", "subTags")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
                                    if (wrapLineFlowLayout6 != null) {
                                        wrapLineFlowLayout6.addView((View) ZeusTransformUtils.preCheckCast(a3, View.class, "com.byted.broadcast.lite"));
                                    }
                                    if (a3 != null) {
                                        a3.setOnClickListener(PkFeedbackView.this.s);
                                    }
                                }
                                WrapLineFlowLayout wrapLineFlowLayout7 = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.subTags, "id", "subTags")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
                                if (wrapLineFlowLayout7 != null) {
                                    wrapLineFlowLayout7.setVisibility(0);
                                }
                                EditText editText11 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
                                if (editText11 != null) {
                                    editText11.setVisibility(8);
                                }
                                PkFeedbackView.this.n = false;
                            }
                        }
                    }
                }
                PkFeedbackView.this.setTagSelected(true);
                return;
            }
            view.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_unselect, "drawable", "ttlive_bg_tag_pk_feedback_unselect"));
            ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_unselected, "color", "ttlive_pk_feedback_tag_unselected")));
            ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).setTag(false);
            TextView textView11 = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_subtitle, "id", "tv_subtitle")), TextView.class, "com.byted.broadcast.lite");
            if (textView11 != null) {
                textView11.setVisibility(8);
            }
            TextView textView12 = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_report_et_title, "id", "tv_report_et_title")), TextView.class, "com.byted.broadcast.lite");
            if (textView12 != null) {
                textView12.setVisibility(8);
            }
            PkFeedbackView.this.f5316a = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
            PkFeedbackView.this.d = 0;
            WrapLineFlowLayout wrapLineFlowLayout8 = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.subTags, "id", "subTags")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
            if (wrapLineFlowLayout8 != null) {
                wrapLineFlowLayout8.removeAllViews();
            }
            WrapLineFlowLayout wrapLineFlowLayout9 = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.subTags, "id", "subTags")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
            if (wrapLineFlowLayout9 != null) {
                wrapLineFlowLayout9.setVisibility(8);
            }
            EditText editText12 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
            if (editText12 != null) {
                editText12.setVisibility(8);
            }
            EditText editText13 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.report_et, "id", "report_et")), EditText.class, "com.byted.broadcast.lite");
            if (editText13 != null) {
                editText13.setVisibility(8);
            }
        }
    }

    /* compiled from: PkFeedbackView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String obj;
            String obj2;
            if (PkFeedbackView.this.m) {
                View view2 = PkFeedbackView.this.l;
                if (view2 != null) {
                    view2.setTag(false);
                    view2.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_unselect, "drawable", "ttlive_bg_tag_pk_feedback_unselect"));
                    if (view2 != null) {
                        if (((TextView) ZeusTransformUtils.preCheckCast(view2, TextView.class, "com.byted.broadcast.lite")) != null) {
                            ((TextView) ZeusTransformUtils.preCheckCast(view2, TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_unselected, "color", "ttlive_pk_feedback_tag_unselected")));
                        }
                    } else {
                        throw new u("null cannot be cast to non-null type android.widget.TextView");
                    }
                }
                if (l.a(PkFeedbackView.this.l, view)) {
                    PkFeedbackView.this.e = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
                    PkFeedbackView.this.f = 0;
                    PkFeedbackView.this.f5317b.clear();
                    EditText editText = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
                    if (editText != null) {
                        editText.setText((CharSequence) ZeusTransformUtils.preCheckCast((Object) null, CharSequence.class, "com.byted.broadcast.lite"));
                    }
                    EditText editText2 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.report_et, "id", "report_et")), EditText.class, "com.byted.broadcast.lite");
                    if (editText2 != null) {
                        editText2.setText((CharSequence) ZeusTransformUtils.preCheckCast((Object) null, CharSequence.class, "com.byted.broadcast.lite"));
                    }
                    EditText editText3 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
                    if (editText3 != null) {
                        editText3.setVisibility(8);
                    }
                    TextView textView = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_report_et_title, "id", "tv_report_et_title")), TextView.class, "com.byted.broadcast.lite");
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    EditText editText4 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.report_et, "id", "report_et")), EditText.class, "com.byted.broadcast.lite");
                    if (editText4 != null) {
                        editText4.setVisibility(8);
                    }
                    PkFeedbackView.this.l = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
                    PkFeedbackView.this.n = false;
                    PkFeedbackView.this.setTagSelected(true);
                    return;
                }
                PkFeedbackView.this.f5317b.clear();
                EditText editText5 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
                if (editText5 != null) {
                    editText5.setText((CharSequence) ZeusTransformUtils.preCheckCast((Object) null, CharSequence.class, "com.byted.broadcast.lite"));
                }
                EditText editText6 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.report_et, "id", "report_et")), EditText.class, "com.byted.broadcast.lite");
                if (editText6 != null) {
                    editText6.setText((CharSequence) ZeusTransformUtils.preCheckCast((Object) null, CharSequence.class, "com.byted.broadcast.lite"));
                }
                PkFeedbackView.this.l = view;
            }
            l.b(view, "it");
            if (view.getTag() == null || l.a(view.getTag(), false)) {
                view.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_select, "drawable", "ttlive_bg_tag_pk_feedback_select"));
                ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_selected, "color", "ttlive_pk_feedback_tag_selected")));
                ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).setTag(true);
                CharSequence text = ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).getText();
                if (text != null && (obj = text.toString()) != null) {
                    if (PkFeedbackView.this.m) {
                        PkFeedbackView.this.e = obj;
                        ArrayList arrayList = PkFeedbackView.this.g;
                        if (arrayList != null) {
                            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                            while (it.hasNext()) {
                                com.bytedance.android.livesdk.rank.model.d dVar = (com.bytedance.android.livesdk.rank.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.rank.model.d.class, "com.byted.broadcast.lite");
                                if (l.a(dVar.a(), PkFeedbackView.this.e)) {
                                    PkFeedbackView.this.f = dVar.b();
                                    if (Lists.isEmpty(dVar.d())) {
                                        if (dVar.c() == k.d.ordinal()) {
                                            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_report_et_title, "id", "tv_report_et_title")), TextView.class, "com.byted.broadcast.lite");
                                            if (textView2 != null) {
                                                textView2.setVisibility(0);
                                            }
                                            EditText editText7 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.report_et, "id", "report_et")), EditText.class, "com.byted.broadcast.lite");
                                            if (editText7 != null) {
                                                editText7.setVisibility(0);
                                            }
                                            PkFeedbackView.this.n = true;
                                        } else {
                                            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.tv_report_et_title, "id", "tv_report_et_title")), TextView.class, "com.byted.broadcast.lite");
                                            if (textView3 != null) {
                                                textView3.setVisibility(8);
                                            }
                                            EditText editText8 = (EditText) ZeusTransformUtils.preCheckCast(PkFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.report_et, "id", "report_et")), EditText.class, "com.byted.broadcast.lite");
                                            if (editText8 != null) {
                                                editText8.setVisibility(8);
                                            }
                                            PkFeedbackView.this.n = false;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        PkFeedbackView.this.f5317b.add(obj);
                    }
                }
                PkFeedbackView.this.setTagSelected(true);
                return;
            }
            view.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_unselect, "drawable", "ttlive_bg_tag_pk_feedback_unselect"));
            ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_unselected, "color", "ttlive_pk_feedback_tag_unselected")));
            ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).setTag(false);
            CharSequence text2 = ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).getText();
            if (text2 == null || (obj2 = text2.toString()) == null) {
                return;
            }
            if (PkFeedbackView.this.m) {
                PkFeedbackView.this.e = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
                PkFeedbackView.this.f = 0;
            } else if (PkFeedbackView.this.f5317b.contains(obj2)) {
                PkFeedbackView.this.f5317b.remove(obj2);
            }
        }
    }

    /* compiled from: PkFeedbackView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String obj;
            String obj2;
            l.b(view, "it");
            if (view.getTag() == null || l.a(view.getTag(), false)) {
                view.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_select, "drawable", "ttlive_bg_tag_pk_feedback_select"));
                ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_selected, "color", "ttlive_pk_feedback_tag_selected")));
                ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).setTag(true);
                CharSequence text = ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).getText();
                if (text != null && (obj = text.toString()) != null) {
                    PkFeedbackView.this.getSelectRandomTags().add(obj);
                }
                PkFeedbackView.this.setTagSelected(true);
                return;
            }
            view.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_unselect, "drawable", "ttlive_bg_tag_pk_feedback_unselect"));
            ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_unselected, "color", "ttlive_pk_feedback_tag_unselected")));
            ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).setTag(false);
            CharSequence text2 = ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite")).getText();
            if (text2 == null || (obj2 = text2.toString()) == null || !PkFeedbackView.this.getSelectRandomTags().contains(obj2)) {
                return;
            }
            PkFeedbackView.this.getSelectRandomTags().remove(obj2);
        }
    }

    public PkFeedbackView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.f5317b = new ArrayList<>();
        this.f5318c = new ArrayList<>();
        this.g = new ArrayList<>();
        this.h = new ArrayList<>();
        this.r = (View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite");
        this.s = (View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite");
        this.t = (View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite");
        a();
    }

    public final void a() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_feedback, "layout", "ttlive_view_pk_feedback"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_random, "id", "tv_random")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            textView.setVisibility(8);
        }
        WrapLineFlowLayout wrapLineFlowLayout = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tags_random, "id", "tags_random")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
        if (wrapLineFlowLayout != null) {
            wrapLineFlowLayout.setVisibility(8);
        }
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_subtitle, "id", "tv_subtitle")), TextView.class, "com.byted.broadcast.lite");
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_report_et_title, "id", "tv_report_et_title")), TextView.class, "com.byted.broadcast.lite");
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        WrapLineFlowLayout wrapLineFlowLayout2 = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.subTags, "id", "subTags")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
        if (wrapLineFlowLayout2 != null) {
            wrapLineFlowLayout2.setVisibility(8);
        }
        EditText editText = (EditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
        if (editText != null) {
            editText.setVisibility(8);
        }
        EditText editText2 = (EditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
        if (editText2 != null) {
            editText2.addTextChangedListener((TextWatcher) ZeusTransformUtils.preCheckCast(new c(), TextWatcher.class, "com.byted.broadcast.lite"));
        }
        EditText editText3 = (EditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.report_et, "id", "report_et")), EditText.class, "com.byted.broadcast.lite");
        if (editText3 != null) {
            editText3.setVisibility(8);
        }
        EditText editText4 = (EditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.report_et, "id", "report_et")), EditText.class, "com.byted.broadcast.lite");
        if (editText4 != null) {
            editText4.addTextChangedListener((TextWatcher) ZeusTransformUtils.preCheckCast(new d(), TextWatcher.class, "com.byted.broadcast.lite"));
        }
        if (d()) {
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView4, "tv_title");
            textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_issue_title, "string", "ttlive_pk_feedback_issue_title")), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView5, "tv_title");
            textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_title, "string", "ttlive_pk_feedback_title")), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: PkFeedbackView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PkFeedbackView$init$1", "Lcom/bytedance/android/livesdk/utils/TextWatcherAdapter;", "onTextChanged", "", "s", "", "start", "", "before", "count", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends bq {
        c() {
        }

        public void onTextChanged(CharSequence s, int start, int before, int count) {
            String obj;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.wrapperContextForParams(s, CharSequence.class, "com.byted.broadcast.lite");
            super.onTextChanged(charSequence, start, before, count);
            PkFeedbackView.a(PkFeedbackView.this, charSequence);
            if (charSequence == null || (obj = charSequence.toString()) == null) {
                return;
            }
            PkFeedbackView.this.f5317b.clear();
            PkFeedbackView.this.f5317b.add(obj);
        }
    }

    /* compiled from: PkFeedbackView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PkFeedbackView$init$2", "Lcom/bytedance/android/livesdk/utils/TextWatcherAdapter;", "onTextChanged", "", "s", "", "start", "", "before", "count", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends bq {
        d() {
        }

        public void onTextChanged(CharSequence s, int start, int before, int count) {
            String obj;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.wrapperContextForParams(s, CharSequence.class, "com.byted.broadcast.lite");
            super.onTextChanged(charSequence, start, before, count);
            PkFeedbackView.a(PkFeedbackView.this, charSequence);
            if (charSequence == null || (obj = charSequence.toString()) == null) {
                return;
            }
            PkFeedbackView.this.i = obj;
        }
    }

    public final void a(com.bytedance.android.livesdk.rank.model.PkFeedbackIssues fVar, boolean z, boolean z2) {
        l.d(fVar, "issues");
        this.j = fVar;
        this.o = z;
        this.p = z2;
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            textView.setVisibility(8);
        }
        WrapLineFlowLayout wrapLineFlowLayout = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tags, "id", "tags")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
        if (wrapLineFlowLayout != null) {
            wrapLineFlowLayout.setVisibility(0);
        }
        this.h.clear();
        this.h.addAll((Collection) ZeusTransformUtils.preCheckCast(fVar.a(), Collection.class, "com.byted.broadcast.lite"));
        Iterator it = fVar.a().iterator();
        while (it.hasNext()) {
            TextView a2 = a(((com.bytedance.android.livesdk.rank.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.rank.model.d.class, "com.byted.broadcast.lite")).a());
            a2.setOnClickListener(this.r);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
            WrapLineFlowLayout wrapLineFlowLayout2 = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tags, "id", "tags")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
            if (wrapLineFlowLayout2 != null) {
                wrapLineFlowLayout2.addView((View) ZeusTransformUtils.preCheckCast(a2, View.class, "com.byted.broadcast.lite"), layoutParams);
            }
        }
    }

    public final TextView a(String str) {
        l.d(str, "tag");
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        textView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_unselect, "drawable", "ttlive_bg_tag_pk_feedback_unselect"));
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        textView.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_unselected, "color", "ttlive_pk_feedback_tag_unselected")));
        textView.setTextSize(1, 12.0f);
        int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 18.0f);
        int dip2Px2 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 6.0f);
        textView.setPadding(dip2Px, dip2Px2, dip2Px, dip2Px2);
        return textView;
    }

    /* renamed from: getSelectTag, reason: from getter */
    public final String getF5316a() {
        return this.f5316a;
    }

    public final Integer getSelectTagType() {
        return Integer.valueOf(this.d);
    }

    /* renamed from: getSelectReportTag, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* renamed from: getSelectReportSerialId, reason: from getter */
    public final int getF() {
        return this.f;
    }

    /* renamed from: getSelectReportOther, reason: from getter */
    public final String getI() {
        return this.i;
    }

    public final String getSelectSubTag() {
        Iterator<String> it = this.f5317b.iterator();
        String str = "";
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            l.b(str2, "subTag");
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                str = str + str2 + ',';
            }
        }
        if (!n.c(str, ",", false, 2, (Object) null)) {
            return str;
        }
        int length = str.length() - 1;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String substring = str.substring(0, length);
        l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public final String getPkSelectTag() {
        Iterator<String> it = this.f5318c.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + ((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")) + ',';
        }
        return ((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0 ? str.subSequence(0, str.length() - 2).toString() : str;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getM() {
        return this.m;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getN() {
        return this.n;
    }

    private final boolean d() {
        return this.o && com.bytedance.android.live.linkpk.c.h().N == 1 && this.p;
    }

    public final void setListener(a aVar) {
        this.q = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTagSelected(boolean selected) {
        a aVar = this.q;
        if (aVar != null) {
            aVar.a(selected);
        }
    }

    private final void setEditText(CharSequence s) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.wrapperContextForParams(s, CharSequence.class, "com.byted.broadcast.lite");
        a aVar = this.q;
        if (aVar != null) {
            aVar.a(charSequence);
        }
    }
}
