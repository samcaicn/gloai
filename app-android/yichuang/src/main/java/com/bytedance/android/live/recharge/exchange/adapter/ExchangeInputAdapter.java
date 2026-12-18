package com.bytedance.android.live.recharge.exchange.adapter;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.as;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.android.live.recharge.exchange.ExchangeViewModel;
import com.bytedance.android.live.recharge.exchange.util.ExchangeUtils;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.view.keyboard.IKeyboardInputListener;
import com.bytedance.android.live.recharge.view.keyboard.LiveRechargeKeyBoardView;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: ExchangeInputAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006J\b\u0010\f\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/adapter/ExchangeInputAdapter;", "Lcom/bytedance/android/live/recharge/view/keyboard/IKeyboardInputListener;", "mViewModel", "Lcom/bytedance/android/live/recharge/exchange/ExchangeViewModel;", "(Lcom/bytedance/android/live/recharge/exchange/ExchangeViewModel;)V", "mEditText", "Landroid/widget/EditText;", "bindInputView", "", "keyboardView", "Lcom/bytedance/android/live/recharge/view/keyboard/LiveRechargeKeyBoardView;", "editText", "hideInputMethod", "onDelete", "onDone", "onInput", "text", "", "onPress", "setTextWatcherAdapter", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.exchange.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ExchangeInputAdapter implements IKeyboardInputListener {
    private EditText a;
    private final ExchangeViewModel b;

    @Override // com.bytedance.android.live.recharge.view.keyboard.IKeyboardInputListener
    public void a() {
    }

    public ExchangeInputAdapter(ExchangeViewModel exchangeViewModel) {
        l.d(exchangeViewModel, "mViewModel");
        this.b = exchangeViewModel;
    }

    public final void a(LiveRechargeKeyBoardView liveRechargeKeyBoardView, EditText editText) {
        if (liveRechargeKeyBoardView != null) {
            liveRechargeKeyBoardView.setKeyboardListener((IKeyboardInputListener) ZeusTransformUtils.preCheckCast(this, IKeyboardInputListener.class, "com.byted.broadcast.lite"));
        }
        this.a = editText;
        if (editText != null) {
            editText.setLongClickable(false);
        }
        ExchangeUtils exchangeUtils = ExchangeUtils.a;
        EditText editText2 = this.a;
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a(editText2 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(editText2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null) {
            throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
        }
        exchangeUtils.a(editText2, (Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(activity, FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
        e();
        d();
    }

    @Override // com.bytedance.android.live.recharge.view.keyboard.IKeyboardInputListener
    public void a(String str) {
        l.d(str, "text");
        EditText editText = this.a;
        if (editText != null) {
            int selectionEnd = editText.getSelectionEnd();
            Editable text = editText.getText();
            l.b(text, "it.text");
            text.insert(selectionEnd, (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: ExchangeInputAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/recharge/exchange/adapter/ExchangeInputAdapter$setTextWatcherAdapter$1$1", "Lcom/bytedance/android/live/core/utils/TextWatcherAdapter;", "onTextChanged", "", "s", "", "start", "", "before", "count", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends as {
        final /* synthetic */ EditText a;
        final /* synthetic */ ExchangeInputAdapter b;

        a(EditText editText, ExchangeInputAdapter exchangeInputAdapter) {
            this.a = editText;
            this.b = exchangeInputAdapter;
        }

        public void onTextChanged(CharSequence s, int start, int before, int count) {
            String obj;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.wrapperContextForParams(s, CharSequence.class, "com.byted.broadcast.lite");
            this.a.requestFocus();
            if (charSequence == null || !n.a(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(IHostAction.IBeautyValueChangeService.GENDER_MALE, CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                ExchangeInfo exchangeInfo = (ExchangeInfo) ZeusTransformUtils.preCheckCast(this.b.b.c().getValue(), ExchangeInfo.class, "com.byted.broadcast.lite");
                int exchangeDiamond = exchangeInfo != null ? exchangeInfo.getExchangeDiamond() : 0;
                if (TextUtils.isEmpty(charSequence)) {
                    this.b.b.e().postValue(0L);
                } else {
                    long parseLong = (charSequence == null || (obj = charSequence.toString()) == null) ? 0L : Long.parseLong(obj);
                    if (parseLong == 0) {
                        this.a.setText((CharSequence) ZeusTransformUtils.preCheckCast(Editable.Factory.getInstance().newEditable((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite")), CharSequence.class, "com.byted.broadcast.lite"));
                    } else {
                        long j = exchangeDiamond;
                        if (parseLong > j) {
                            this.a.setText((CharSequence) ZeusTransformUtils.preCheckCast(Editable.Factory.getInstance().newEditable((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(j), CharSequence.class, "com.byted.broadcast.lite")), CharSequence.class, "com.byted.broadcast.lite"));
                        }
                    }
                    this.b.b.e().postValue(Long.valueOf(parseLong));
                }
                EditText editText = this.a;
                Editable text = editText.getText();
                editText.setSelection(text != null ? text.length() : 0);
                return;
            }
            this.a.setText((CharSequence) ZeusTransformUtils.preCheckCast(Editable.Factory.getInstance().newEditable((CharSequence) ZeusTransformUtils.preCheckCast(charSequence.subSequence(1, charSequence.length()).toString(), CharSequence.class, "com.byted.broadcast.lite")), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    private final void d() {
        EditText editText = this.a;
        if (editText != null) {
            editText.addTextChangedListener((TextWatcher) ZeusTransformUtils.preCheckCast(new a(editText, this), TextWatcher.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.recharge.view.keyboard.IKeyboardInputListener
    public void b() {
        int selectionEnd;
        EditText editText = this.a;
        if (editText == null || (selectionEnd = editText.getSelectionEnd()) <= 0) {
            return;
        }
        Editable text = editText.getText();
        l.b(text, "it.text");
        text.delete(selectionEnd - 1, selectionEnd);
    }

    @Override // com.bytedance.android.live.recharge.view.keyboard.IKeyboardInputListener
    public void c() {
        String obj;
        EditText editText = this.a;
        if (editText != null) {
            long j = 0;
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(editText.getText(), CharSequence.class, "com.byted.broadcast.lite"))) {
                this.b.f().postValue(0L);
                return;
            }
            MutableLiveData<Long> f = this.b.f();
            Editable text = editText.getText();
            if (text != null && (obj = text.toString()) != null) {
                j = Long.parseLong(obj);
            }
            glide.postValue(Long.valueOf(j));
        }
    }

    private final void e() {
        EditText editText = this.a;
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a(editText != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(editText.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        Object systemService = activity != null ? activity.getSystemService("input_method") : null;
        if (ZeusTransformUtils.instanceOf(systemService, InputMethodManager.class)) {
            InputMethodManager inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(systemService, InputMethodManager.class, "com.byted.broadcast.lite");
            EditText editText2 = this.a;
            inputMethodManager.hideSoftInputFromWindow(editText2 != null ? editText2.getWindowToken() : null, 0);
        }
    }
}
