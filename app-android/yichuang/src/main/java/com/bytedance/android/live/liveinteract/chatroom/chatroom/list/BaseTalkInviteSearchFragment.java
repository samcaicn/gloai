package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteSearchContract;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.utils.ae;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import me.a.a.e;

/* compiled from: BaseTalkInviteSearchFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010D\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010E2\u000e\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010EH\u0002J\b\u0010H\u001a\u00020IH\u0016J\b\u0010J\u001a\u00020KH\u0016J\u0012\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J&\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010U2\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J\b\u0010V\u001a\u00020MH\u0016J\u0012\u0010W\u001a\u00020M2\b\u0010X\u001a\u0004\u0018\u00010YH\u0016J\u0018\u0010Z\u001a\u00020M2\u000e\u0010[\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010EH\u0016J\u001a\u0010\\u001a\u00020M2\u0006\u0010]\u001a\u00020Q2\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J\u0006\u0010^\u001a\u00020MR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R\u001c\u0010/\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\u0019R\u001a\u00102\u001a\u000203X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u00108\u001a\u0004\u0018\u000109X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010>\u001a\u0004\u0018\u00010?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006_"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteSearchFragment;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteSearchContract$View;", "()V", "list", "Ljava/util/LinkedList;", "", "getList", "()Ljava/util/LinkedList;", "mAdapter", "Lme/drakeet/multitype/MultiTypeAdapter;", "getMAdapter", "()Lme/drakeet/multitype/MultiTypeAdapter;", "setMAdapter", "(Lme/drakeet/multitype/MultiTypeAdapter;)V", "mClearIv", "Landroid/widget/ImageView;", "getMClearIv", "()Landroid/widget/ImageView;", "setMClearIv", "(Landroid/widget/ImageView;)V", "mCloseTv", "Landroid/widget/TextView;", "getMCloseTv", "()Landroid/widget/TextView;", "setMCloseTv", "(Landroid/widget/TextView;)V", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mEditText", "Landroid/widget/EditText;", "getMEditText", "()Landroid/widget/EditText;", "setMEditText", "(Landroid/widget/EditText;)V", "mEmpty", "Landroid/widget/LinearLayout;", "getMEmpty", "()Landroid/widget/LinearLayout;", "setMEmpty", "(Landroid/widget/LinearLayout;)V", "mError", "getMError", "setMError", "mHintTv", "getMHintTv", "setMHintTv", "mIsAnchor", "", "getMIsAnchor", "()Z", "setMIsAnchor", "(Z)V", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getMRecyclerView", "()Landroid/support/v7/widget/RecyclerView;", "setMRecyclerView", "(Landroid/support/v7/widget/RecyclerView;)V", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "filterSelfOnInvitePage", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "data", "getHeight", "", "getTitle", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onSearchFailed", "throwable", "", "onSearchSuccess", "linkPlayerInfos", "onViewCreated", "view", "setSelectLast", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteSearchFragment, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class BaseTalkInviteSearchFragment extends BaseTalkInviteSearchContract.b {
    private HashMap _$_findViewCache;
    private final LinkedList<Object> list = new LinkedList<>();
    private e mAdapter;
    private ImageView mClearIv;
    private TextView mCloseTv;
    private com.bytedance.ies.sdk.widgets.a mDataCenter;
    private EditText mEditText;
    private LinearLayout mEmpty;
    private LinearLayout mError;
    private TextView mHintTv;
    private boolean mIsAnchor;
    private RecyclerView mRecyclerView;
    private Room room;

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteSearchContract.b
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteSearchContract.b
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 432.0f;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return "";
    }

    public static final /* synthetic */ BaseTalkInviteSearchContract.a access$getMPresenter$p(BaseTalkInviteSearchFragment baseTalkInviteSearchFragment) {
        return (BaseTalkInviteSearchContract.a) ZeusTransformUtils.preCheckCast(baseTalkInviteSearchFragment.mPresenter, BaseTalkInviteSearchContract.a.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.ies.sdk.widgets.a getMDataCenter() {
        return this.mDataCenter;
    }

    public final void setMDataCenter(com.bytedance.ies.sdk.widgets.a aVar) {
        this.mDataCenter = aVar;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final void setRoom(Room room) {
        this.room = room;
    }

    public final RecyclerView getMRecyclerView() {
        return this.mRecyclerView;
    }

    public final void setMRecyclerView(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
    }

    public final EditText getMEditText() {
        return this.mEditText;
    }

    public final void setMEditText(EditText editText) {
        this.mEditText = editText;
    }

    public final TextView getMCloseTv() {
        return this.mCloseTv;
    }

    public final void setMCloseTv(TextView textView) {
        this.mCloseTv = textView;
    }

    public final ImageView getMClearIv() {
        return this.mClearIv;
    }

    public final void setMClearIv(ImageView imageView) {
        this.mClearIv = imageView;
    }

    public final TextView getMHintTv() {
        return this.mHintTv;
    }

    public final void setMHintTv(TextView textView) {
        this.mHintTv = textView;
    }

    public final boolean getMIsAnchor() {
        return this.mIsAnchor;
    }

    public final void setMIsAnchor(boolean z) {
        this.mIsAnchor = z;
    }

    public final e getMAdapter() {
        return this.mAdapter;
    }

    public final void setMAdapter(e eVar) {
        this.mAdapter = eVar;
    }

    public final LinearLayout getMEmpty() {
        return this.mEmpty;
    }

    public final void setMEmpty(LinearLayout linearLayout) {
        this.mEmpty = linearLayout;
    }

    public final LinearLayout getMError() {
        return this.mError;
    }

    public final void setMError(LinearLayout linearLayout) {
        this.mError = linearLayout;
    }

    public final LinkedList<Object> getList() {
        return this.list;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        this.room = currentRoom;
        this.mIsAnchor = l.a(currentRoom != null ? currentRoom.getOwnerUserId() : null, ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_base_talk_invite_search, "layout", "ttlive_dialog_interact_base_talk_invite_search"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.mError = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.error, "id", "error")), LinearLayout.class, "com.byted.broadcast.lite");
        this.mRecyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.recycler_view, "id", "recycler_view")), RecyclerView.class, "com.byted.broadcast.lite");
        this.mEditText = (EditText) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.invite_search_edt, "id", "invite_search_edt")), EditText.class, "com.byted.broadcast.lite");
        this.mCloseTv = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.close_btn, "id", "close_btn")), TextView.class, "com.byted.broadcast.lite");
        this.mClearIv = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.clear_iv, "id", "clear_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.mEmpty = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.empty, "id", "empty")), LinearLayout.class, "com.byted.broadcast.lite");
        this.mHintTv = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.hint_tv, "id", "hint_tv")), TextView.class, "com.byted.broadcast.lite");
        e eVar = new e();
        this.mAdapter = eVar;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(eVar, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        }
        e eVar2 = this.mAdapter;
        if (eVar2 != null) {
            eVar2.a((List) ZeusTransformUtils.preCheckCast(this.list, List.class, "com.byted.broadcast.lite"));
        }
        EditText editText = this.mEditText;
        if (editText != null) {
            editText.addTextChangedListener((TextWatcher) ZeusTransformUtils.preCheckCast(new a(), TextWatcher.class, "com.byted.broadcast.lite"));
        }
        EditText editText2 = this.mEditText;
        if (editText2 != null) {
            editText2.setOnKeyListener((View.OnKeyListener) ZeusTransformUtils.preCheckCast(new b(), View.OnKeyListener.class, "com.byted.broadcast.lite"));
        }
        ImageView imageView = this.mClearIv;
        if (imageView != null) {
            imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: BaseTalkInviteSearchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteSearchFragment$onViewCreated$1", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", "start", "", "count", "after", "onTextChanged", "before", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.wrapperContextForParams(s, CharSequence.class, "com.byted.broadcast.lite"))) {
                TextView mHintTv = BaseTalkInviteSearchFragment.this.getMHintTv();
                if (mHintTv != null) {
                    mHintTv.setVisibility(0);
                    return;
                }
                return;
            }
            TextView mHintTv2 = BaseTalkInviteSearchFragment.this.getMHintTv();
            if (mHintTv2 != null) {
                mHintTv2.setVisibility(8);
            }
        }
    }

    /* compiled from: BaseTalkInviteSearchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkInviteSearchFragment$onViewCreated$2", "Landroid/view/View$OnKeyListener;", "onKey", "", "v", "Landroid/view/View;", "keyCode", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnKeyListener {
        b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View v, int keyCode, KeyEvent event) {
            EditText mEditText;
            if (keyCode != 66) {
                return false;
            }
            if ((event != null && event.getAction() == 1) || (mEditText = BaseTalkInviteSearchFragment.this.getMEditText()) == null) {
                return false;
            }
            BaseTalkInviteSearchFragment.access$getMPresenter$p(BaseTalkInviteSearchFragment.this).search(mEditText.getText().toString());
            return false;
        }
    }

    /* compiled from: BaseTalkInviteSearchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.l$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseTalkInviteSearchFragment.this.getList().clear();
            e mAdapter = BaseTalkInviteSearchFragment.this.getMAdapter();
            if (mAdapter != null) {
                mAdapter.notifyDataSetChanged();
            }
            EditText mEditText = BaseTalkInviteSearchFragment.this.getMEditText();
            if (mEditText != null) {
                mEditText.setText((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final void setSelectLast() {
        EditText editText;
        EditText editText2 = this.mEditText;
        if (editText2 != null) {
            editText2.setCursorVisible(true);
        }
        EditText editText3 = this.mEditText;
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(editText3 != null ? editText3.getText() : null), CharSequence.class, "com.byted.broadcast.lite")) && (editText = this.mEditText) != null) {
            editText.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new d(), Runnable.class, "com.byted.broadcast.lite"), 50L);
        }
        EditText editText4 = this.mEditText;
        if (editText4 != null) {
            editText4.requestFocus();
        }
    }

    /* compiled from: BaseTalkInviteSearchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.l$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Editable text;
            EditText mEditText = BaseTalkInviteSearchFragment.this.getMEditText();
            if (mEditText != null) {
                EditText mEditText2 = BaseTalkInviteSearchFragment.this.getMEditText();
                mEditText.setSelection((mEditText2 == null || (text = mEditText2.getText()) == null) ? 0 : text.length());
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteSearchContract.b, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ae.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.mEditText);
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteSearchContract.b
    public void onSearchSuccess(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> linkPlayerInfos) {
        List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> list = (List) ZeusTransformUtils.wrapperContextForParams(linkPlayerInfos, List.class, "com.byted.broadcast.lite");
        if (getView() != null) {
            List<com.bytedance.android.live.liveinteract.plantform.model.d> filterSelfOnInvitePage = filterSelfOnInvitePage(list);
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(filterSelfOnInvitePage, Collection.class, "com.byted.broadcast.lite");
            if (collection == null || collection.isEmpty()) {
                LinearLayout linearLayout = this.mEmpty;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                LinearLayout linearLayout2 = this.mError;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
                RecyclerView recyclerView = this.mRecyclerView;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                    return;
                }
                return;
            }
            this.list.clear();
            this.list.addAll((Collection) ZeusTransformUtils.preCheckCast(filterSelfOnInvitePage, Collection.class, "com.byted.broadcast.lite"));
            e eVar = this.mAdapter;
            if (eVar != null) {
                eVar.notifyDataSetChanged();
            }
            RecyclerView recyclerView2 = this.mRecyclerView;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
            LinearLayout linearLayout3 = this.mEmpty;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            LinearLayout linearLayout4 = this.mError;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkInviteSearchContract.b
    public void onSearchFailed(Throwable throwable) {
        if (throwable != null) {
            throwable.printStackTrace();
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_network_timeout_error, "string", "ttlive_network_timeout_error"));
        LinearLayout linearLayout = this.mError;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.mEmpty;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
    }

    private final List<com.bytedance.android.live.liveinteract.plantform.model.d> filterSelfOnInvitePage(List<? extends com.bytedance.android.live.liveinteract.plantform.model.d> data) {
        List<com.bytedance.android.live.liveinteract.plantform.model.d> list = (List) ZeusTransformUtils.wrapperContextForParams(data, List.class, "com.byted.broadcast.lite");
        if (list == null) {
            return list;
        }
        String b2 = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            l.b(((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).a(), "it.user");
            if (!l.a(r4.getId(), b2)) {
                collection.add(obj);
            }
        }
        return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
    }
}
