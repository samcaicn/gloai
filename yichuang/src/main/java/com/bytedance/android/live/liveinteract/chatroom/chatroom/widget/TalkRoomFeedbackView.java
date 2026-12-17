package com.bytedance.android.live.liveinteract.chatroom.chatroom.widget;

import android.content.Context;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.uikit.layout.WrapLineFlowLayout;
import com.bytedance.android.livesdk.rank.model.TalkRoomFeedbackIssues;
import com.bytedance.android.livesdk.utils.bq;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.u;

/* compiled from: TalkRoomFeedbackView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001&B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0012H\u0002J\u0006\u0010\u001b\u001a\u00020\u0012J\b\u0010\u001c\u001a\u0004\u0018\u00010\u0012J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u001e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u000e\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0012J\u000e\u0010\"\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/TalkRoomFeedbackView;", "Landroid/widget/ScrollView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "issues", "Lcom/bytedance/android/livesdk/rank/model/TalkRoomFeedbackIssues;", "lastTagView", "Landroid/widget/TextView;", "listener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/TalkRoomFeedbackView$Listener;", "selectedOtherSubTag", "", "selectedSubTags", "", "selectedTag", "subTagClickListener", "Landroid/view/View$OnClickListener;", "tagClickListener", "createTagView", "tag", "getSelectedSubTag", "getSelectedTag", "init", "", "setListener", "setTagTitleText", "content", "updateIssues", "updateSubTag", "issueCategory", "Lcom/bytedance/android/livesdk/rank/model/IssueCategory;", "Listener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class TalkRoomFeedbackView extends ScrollView {

    /* renamed from: a, reason: collision with root package name */
    private l f5327a;

    /* renamed from: b, reason: collision with root package name */
    private String f5328b;

    /* renamed from: c, reason: collision with root package name */
    private List<String> f5329c;
    private String d;
    private a e;
    private TextView f;
    private final View.OnClickListener g;
    private final View.OnClickListener h;
    private HashMap i;

    /* compiled from: TalkRoomFeedbackView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/TalkRoomFeedbackView$Listener;", "", "onTagSelectChanged", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a();
    }

    public View a(int i) {
        if (this.i == null) {
            this.i = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.i.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.i.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: TalkRoomFeedbackView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (view != null) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite");
                TextView textView2 = TalkRoomFeedbackView.this.f;
                if (textView2 != null) {
                    textView2.setTag(false);
                    textView2.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_unselect, "drawable", "ttlive_bg_tag_pk_feedback_unselect"));
                    textView2.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_unselected, "color", "ttlive_pk_feedback_tag_unselected")));
                }
                TalkRoomFeedbackView.this.f5329c.clear();
                TalkRoomFeedbackView.this.d = "";
                a aVar = TalkRoomFeedbackView.this.e;
                if (aVar != null) {
                    aVar.a();
                }
                if (kotlin.jvm.internal.l.a(TalkRoomFeedbackView.this.f, textView)) {
                    TalkRoomFeedbackView.this.f5328b = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
                    LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(TalkRoomFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.sub_tag_container, "id", "sub_tag_container")), LinearLayout.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(linearLayout, "sub_tag_container");
                    linearLayout.setVisibility(8);
                    ((WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(TalkRoomFeedbackView.this.a(ZeusTransformUtils.mapRes(R.id.sub_tags_random, "id", "sub_tags_random")), WrapLineFlowLayout.class, "com.byted.broadcast.lite")).removeAllViews();
                    TalkRoomFeedbackView.this.f = (TextView) ZeusTransformUtils.preCheckCast((Object) null, TextView.class, "com.byted.broadcast.lite");
                    return;
                }
                TalkRoomFeedbackView.this.f = textView;
                if (textView.getTag() == null || kotlin.jvm.internal.l.a(textView.getTag(), false)) {
                    textView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_select, "drawable", "ttlive_bg_tag_pk_feedback_select"));
                    textView.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_selected, "color", "ttlive_pk_feedback_tag_selected")));
                    textView.setTag(true);
                    TalkRoomFeedbackView talkRoomFeedbackView = TalkRoomFeedbackView.this;
                    CharSequence text = textView.getText();
                    talkRoomFeedbackView.f5328b = text != null ? text.toString() : null;
                    l lVar = TalkRoomFeedbackView.this.f5327a;
                    List a2 = lVar != null ? lVar.a() : null;
                    if (a2 != null) {
                        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (it.hasNext()) {
                            com.bytedance.android.livesdk.rank.model.c cVar = (com.bytedance.android.livesdk.rank.model.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.rank.model.c.class, "com.byted.broadcast.lite");
                            if (kotlin.jvm.internal.l.a(cVar.a(), TalkRoomFeedbackView.this.f5328b)) {
                                TalkRoomFeedbackView.this.a(cVar);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            throw new u("null cannot be cast to non-null type android.widget.TextView");
        }
    }

    /* compiled from: TalkRoomFeedbackView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String obj;
            String obj2;
            if (view != null) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite");
                if (textView.getTag() == null || kotlin.jvm.internal.l.a(textView.getTag(), false)) {
                    textView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_select, "drawable", "ttlive_bg_tag_pk_feedback_select"));
                    textView.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_selected, "color", "ttlive_pk_feedback_tag_selected")));
                    textView.setTag(true);
                    CharSequence text = textView.getText();
                    if (text == null || (obj = text.toString()) == null) {
                        return;
                    }
                    TalkRoomFeedbackView.this.f5329c.add(obj);
                    return;
                }
                textView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_unselect, "drawable", "ttlive_bg_tag_pk_feedback_unselect"));
                textView.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_unselected, "color", "ttlive_pk_feedback_tag_unselected")));
                textView.setTag(false);
                CharSequence text2 = textView.getText();
                if (text2 == null || (obj2 = text2.toString()) == null || !TalkRoomFeedbackView.this.f5329c.contains(obj2)) {
                    return;
                }
                TalkRoomFeedbackView.this.f5329c.remove(obj2);
                return;
            }
            throw new u("null cannot be cast to non-null type android.widget.TextView");
        }
    }

    public TalkRoomFeedbackView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.f5329c = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.d = "";
        this.g = (View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite");
        this.h = (View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite");
        a();
    }

    private final void a() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_talk_room_feedback_issue, "layout", "ttlive_view_talk_room_feedback_issue"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
        ((EditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.other_et, "id", "other_et")), EditText.class, "com.byted.broadcast.lite")).addTextChangedListener((TextWatcher) ZeusTransformUtils.preCheckCast(new b(), TextWatcher.class, "com.byted.broadcast.lite"));
        ((EditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.other_et, "id", "other_et")), EditText.class, "com.byted.broadcast.lite")).setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(c.f5331a, View.OnTouchListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: TalkRoomFeedbackView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/widget/TalkRoomFeedbackView$init$1", "Lcom/bytedance/android/livesdk/utils/TextWatcherAdapter;", "onTextChanged", "", "s", "", "start", "", "before", "count", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends bq {
        b() {
        }

        public void onTextChanged(CharSequence s, int start, int before, int count) {
            String obj;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.wrapperContextForParams(s, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || (obj = charSequence.toString()) == null) {
                return;
            }
            TalkRoomFeedbackView.this.d = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TalkRoomFeedbackView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        public static final c f5331a = new c();

        c() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r6 != 3) goto L12;
         */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean onTouch(android.view.View r5, android.view.MotionEvent r6) {
            /*
                r4 = this;
                java.lang.String r0 = "event"
                kotlin.jvm.internal.l.b(r6, r0)
                int r6 = r6.getAction()
                java.lang.String r0 = "v"
                r1 = 0
                r2 = 1
                if (r6 == 0) goto L24
                if (r6 == r2) goto L19
                r3 = 2
                if (r6 == r3) goto L24
                r2 = 3
                if (r6 == r2) goto L19
                goto L2e
            L19:
                kotlin.jvm.internal.l.b(r5, r0)
                android.view.ViewParent r5 = r5.getParent()
                r5.requestDisallowInterceptTouchEvent(r1)
                goto L2e
            L24:
                kotlin.jvm.internal.l.b(r5, r0)
                android.view.ViewParent r5 = r5.getParent()
                r5.requestDisallowInterceptTouchEvent(r2)
            L2e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.TalkRoomFeedbackView.c.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    public final void setTagTitleText(String content) {
        kotlin.jvm.internal.l.d(content, "content");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tag_title_tv, "id", "tag_title_tv")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "tag_title_tv");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(content, CharSequence.class, "com.byted.broadcast.lite"));
    }

    public final void a(l lVar) {
        kotlin.jvm.internal.l.d(lVar, "issues");
        this.f5327a = lVar;
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tag_container, "id", "tag_container")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout, "tag_container");
        linearLayout.setVisibility(0);
        Iterator it = lVar.a().iterator();
        while (it.hasNext()) {
            TextView a2 = a(((com.bytedance.android.livesdk.rank.model.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.rank.model.c.class, "com.byted.broadcast.lite")).a());
            a2.setOnClickListener(this.g);
            ((WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tags_random, "id", "tags_random")), WrapLineFlowLayout.class, "com.byted.broadcast.lite")).addView((View) ZeusTransformUtils.preCheckCast(a2, View.class, "com.byted.broadcast.lite"), new ViewGroup.LayoutParams(-2, -2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.rank.model.c cVar) {
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.sub_tag_container, "id", "sub_tag_container")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(linearLayout, "sub_tag_container");
        linearLayout.setVisibility(0);
        if (Lists.isEmpty(cVar.b())) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.sub_tag_title_tv, "id", "sub_tag_title_tv")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "sub_tag_title_tv");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_room_feedback_sub_tag_title_2, "string", "ttlive_talk_room_feedback_sub_tag_title_2")), CharSequence.class, "com.byted.broadcast.lite"));
            EditText editText = (EditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.other_et, "id", "other_et")), EditText.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(editText, "other_et");
            editText.setVisibility(0);
            WrapLineFlowLayout wrapLineFlowLayout = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.sub_tags_random, "id", "sub_tags_random")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(wrapLineFlowLayout, "sub_tags_random");
            wrapLineFlowLayout.setVisibility(8);
            return;
        }
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.sub_tag_title_tv, "id", "sub_tag_title_tv")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView2, "sub_tag_title_tv");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_room_feedback_sub_tag_title, "string", "ttlive_talk_room_feedback_sub_tag_title")), CharSequence.class, "com.byted.broadcast.lite"));
        ((WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.sub_tags_random, "id", "sub_tags_random")), WrapLineFlowLayout.class, "com.byted.broadcast.lite")).removeAllViews();
        Iterator it = cVar.b().iterator();
        while (it.hasNext()) {
            TextView a2 = a((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
            ((WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.sub_tags_random, "id", "sub_tags_random")), WrapLineFlowLayout.class, "com.byted.broadcast.lite")).addView((View) ZeusTransformUtils.preCheckCast(a2, View.class, "com.byted.broadcast.lite"));
            a2.setOnClickListener(this.h);
        }
        WrapLineFlowLayout wrapLineFlowLayout2 = (WrapLineFlowLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.sub_tags_random, "id", "sub_tags_random")), WrapLineFlowLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(wrapLineFlowLayout2, "sub_tags_random");
        wrapLineFlowLayout2.setVisibility(0);
        EditText editText2 = (EditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.other_et, "id", "other_et")), EditText.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(editText2, "other_et");
        editText2.setVisibility(8);
    }

    private final TextView a(String str) {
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

    /* renamed from: getSelectedTag, reason: from getter */
    public final String getF5328b() {
        return this.f5328b;
    }

    public final String getSelectedSubTag() {
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.d, CharSequence.class, "com.byted.broadcast.lite"))) {
            return this.d;
        }
        Iterator<String> it = this.f5329c.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + ((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")) + ',';
        }
        if (!n.c(str, ",", false, 2, (Object) null)) {
            return str;
        }
        int length = str.length() - 1;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String substring = str.substring(0, length);
        kotlin.jvm.internal.l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public final void setListener(a aVar) {
        this.e = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }
}
