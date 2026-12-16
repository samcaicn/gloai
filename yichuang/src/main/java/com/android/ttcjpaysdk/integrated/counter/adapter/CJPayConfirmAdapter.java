package com.android.ttcjpaysdk.integrated.counter.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.android.ttcjpaysdk.base.ui.data.IconTips;
import com.android.ttcjpaysdk.integrated.counter.IntegratedFactory;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.viewholder.BaseViewHolder;
import com.android.ttcjpaysdk.integrated.counter.viewholder.SingleTypeViewHolder;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CJPayConfirmAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004?@ABB\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u0006\u0010&\u001a\u00020'J\u001e\u0010(\u001a\u00020'2\u0016\u0010)\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,J\u001a\u0010-\u001a\u0016\u0012\u0004\u0012\u00020+\u0018\u00010*j\n\u0012\u0004\u0012\u00020+\u0018\u0001`,J\b\u0010.\u001a\u00020\u0006H\u0016J\u0010\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0006H\u0016J\u0006\u00101\u001a\u00020'J\u0006\u00102\u001a\u00020'J\u0006\u00103\u001a\u00020'J\u0006\u00104\u001a\u00020'J\u0018\u00105\u001a\u00020'2\u0006\u00106\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0006H\u0016J\u0018\u00107\u001a\u00020\u00022\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0006H\u0016J\u0006\u0010;\u001a\u00020'J\u0006\u0010<\u001a\u00020'J\u0006\u0010=\u001a\u00020'J\u0006\u0010>\u001a\u00020'R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "type", "", "showNum", "(Landroid/content/Context;II)V", "confirmAdapter", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/ConfirmAdapterProxy;", "getContext", "()Landroid/content/Context;", "inflate", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "onConfirmAdapterListener", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmAdapterListener;", "getOnConfirmAdapterListener", "()Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmAdapterListener;", "setOnConfirmAdapterListener", "(Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmAdapterListener;)V", "onConfirmBannerAdapterListener", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmBannerAdapterListener;", "getOnConfirmBannerAdapterListener", "()Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmBannerAdapterListener;", "setOnConfirmBannerAdapterListener", "(Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmBannerAdapterListener;)V", "onDyPayConfirmAdapterListener", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnDyPayConfirmAdapterListener;", "getOnDyPayConfirmAdapterListener", "()Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnDyPayConfirmAdapterListener;", "setOnDyPayConfirmAdapterListener", "(Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnDyPayConfirmAdapterListener;)V", "getShowNum", "()I", "setShowNum", "(I)V", "clearAdapterShowNum", "", "dataChangedNotify", "list", "Ljava/util/ArrayList;", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "Lkotlin/collections/ArrayList;", "getAdapterData", "getItemCount", "getItemViewType", "position", "hideBannerLoading", "hideDyPayAddNewCardLoading", "hideLoading", "hideWxBankCardLoading", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "showBannerLoading", "showDyPayAddNewCardLoading", "showLoading", "showWxBankCardLoading", "Companion", "OnConfirmAdapterListener", "OnConfirmBannerAdapterListener", "OnDyPayConfirmAdapterListener", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayConfirmAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static boolean isBannerLoading;
    private static boolean isDyPayAddNewCardLoading;
    private static volatile boolean isLoading;
    private static boolean isWxBankCardLoading;
    private ConfirmAdapterProxy confirmAdapter;
    private final Context context;
    private final LayoutInflater inflate;
    private OnConfirmAdapterListener onConfirmAdapterListener;
    private OnConfirmBannerAdapterListener onConfirmBannerAdapterListener;
    private OnDyPayConfirmAdapterListener onDyPayConfirmAdapterListener;
    private int showNum;
    private final int type;

    /* compiled from: CJPayConfirmAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmAdapterListener;", "", "onClickBanner", "", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "onClickMorePayMethod", "onSelectDetail", "onSelectPaymentMethodInfo", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnConfirmAdapterListener {
        void onClickBanner(PaymentMethodInfo info);

        void onClickMorePayMethod();

        void onSelectDetail(PaymentMethodInfo info);

        void onSelectPaymentMethodInfo(PaymentMethodInfo info);
    }

    /* compiled from: CJPayConfirmAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\b"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnConfirmBannerAdapterListener;", "", "onClickBanner", "", "onClickBannerSubPayList", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "onClickBannerWxBankCard", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnConfirmBannerAdapterListener {
        void onClickBanner();

        void onClickBannerSubPayList(PaymentMethodInfo info);

        void onClickBannerWxBankCard(PaymentMethodInfo info);
    }

    /* compiled from: CJPayConfirmAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000b"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$OnDyPayConfirmAdapterListener;", "", "onClickBindCard", "", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "onClickCreditPayVoucherItem", "onClickIconTips", "Lcom/android/ttcjpaysdk/base/ui/data/IconTips;", "onSelectDetail", "onSelectPaymentMethodInfo", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnDyPayConfirmAdapterListener {
        void onClickBindCard(PaymentMethodInfo info);

        void onClickCreditPayVoucherItem(PaymentMethodInfo info);

        void onClickIconTips(IconTips info);

        void onSelectDetail(PaymentMethodInfo info);

        void onSelectPaymentMethodInfo(PaymentMethodInfo info);
    }

    public CJPayConfirmAdapter(Context context, int i, int i2) {
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.context = wrapperContext;
        this.type = i;
        this.showNum = i2;
        ConfirmAdapterProxy confirmAdapter = IntegratedFactory.INSTANCE.getConfirmAdapter(wrapperContext, i);
        this.confirmAdapter = confirmAdapter;
        if (confirmAdapter != null) {
            confirmAdapter.setShowNum(this.showNum);
        }
        isWxBankCardLoading = false;
        isDyPayAddNewCardLoading = false;
        this.inflate = LayoutInflater.from(wrapperContext);
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getShowNum() {
        return this.showNum;
    }

    public final void setShowNum(int i) {
        this.showNum = i;
    }

    /* compiled from: CJPayConfirmAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0005\"\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0005\"\u0004\b\u000b\u0010\u0007R\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0005\"\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter$Companion;", "", "()V", "isBannerLoading", "", "()Z", "setBannerLoading", "(Z)V", "isDyPayAddNewCardLoading", "setDyPayAddNewCardLoading", "isLoading", "setLoading", "isWxBankCardLoading", "setWxBankCardLoading", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final boolean isLoading() {
            return CJPayConfirmAdapter.isLoading;
        }

        public final void setLoading(boolean z) {
            CJPayConfirmAdapter.isLoading = z;
        }

        public final boolean isBannerLoading() {
            return CJPayConfirmAdapter.isBannerLoading;
        }

        public final void setBannerLoading(boolean z) {
            CJPayConfirmAdapter.isBannerLoading = z;
        }

        public final boolean isWxBankCardLoading() {
            return CJPayConfirmAdapter.isWxBankCardLoading;
        }

        public final void setWxBankCardLoading(boolean z) {
            CJPayConfirmAdapter.isWxBankCardLoading = z;
        }

        public final boolean isDyPayAddNewCardLoading() {
            return CJPayConfirmAdapter.isDyPayAddNewCardLoading;
        }

        public final void setDyPayAddNewCardLoading(boolean z) {
            CJPayConfirmAdapter.isDyPayAddNewCardLoading = z;
        }
    }

    public final OnConfirmAdapterListener getOnConfirmAdapterListener() {
        return this.onConfirmAdapterListener;
    }

    public final void setOnConfirmAdapterListener(OnConfirmAdapterListener onConfirmAdapterListener) {
        this.onConfirmAdapterListener = (OnConfirmAdapterListener) ZeusTransformUtils.wrapperContextForParams(onConfirmAdapterListener, OnConfirmAdapterListener.class, "com.byted.broadcast.lite");
    }

    public final OnDyPayConfirmAdapterListener getOnDyPayConfirmAdapterListener() {
        return this.onDyPayConfirmAdapterListener;
    }

    public final void setOnDyPayConfirmAdapterListener(OnDyPayConfirmAdapterListener onDyPayConfirmAdapterListener) {
        this.onDyPayConfirmAdapterListener = (OnDyPayConfirmAdapterListener) ZeusTransformUtils.wrapperContextForParams(onDyPayConfirmAdapterListener, OnDyPayConfirmAdapterListener.class, "com.byted.broadcast.lite");
    }

    public final OnConfirmBannerAdapterListener getOnConfirmBannerAdapterListener() {
        return this.onConfirmBannerAdapterListener;
    }

    public final void setOnConfirmBannerAdapterListener(OnConfirmBannerAdapterListener onConfirmBannerAdapterListener) {
        this.onConfirmBannerAdapterListener = (OnConfirmBannerAdapterListener) ZeusTransformUtils.wrapperContextForParams(onConfirmBannerAdapterListener, OnConfirmBannerAdapterListener.class, "com.byted.broadcast.lite");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ConfirmAdapterProxy confirmAdapterProxy = this.confirmAdapter;
        if (confirmAdapterProxy != null) {
            return confirmAdapterProxy.getItemCount();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        ConfirmAdapterProxy confirmAdapterProxy = this.confirmAdapter;
        if (confirmAdapterProxy != null) {
            return confirmAdapterProxy.getItemViewType(position);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        l.d(parent, "parent");
        ConfirmAdapterProxy confirmAdapterProxy = this.confirmAdapter;
        RecyclerView.ViewHolder onCreateViewHolder = confirmAdapterProxy != null ? confirmAdapterProxy.onCreateViewHolder(parent, viewType) : null;
        if (ZeusTransformUtils.instanceOf(onCreateViewHolder, BaseViewHolder.class)) {
            ((BaseViewHolder) ZeusTransformUtils.preCheckCast(onCreateViewHolder, BaseViewHolder.class, "com.byted.broadcast.lite")).setOnConfirmAdapterListener(this.onConfirmAdapterListener);
            ((BaseViewHolder) ZeusTransformUtils.preCheckCast(onCreateViewHolder, BaseViewHolder.class, "com.byted.broadcast.lite")).setOnDyPayConfirmAdapterListener(this.onDyPayConfirmAdapterListener);
            ((BaseViewHolder) ZeusTransformUtils.preCheckCast(onCreateViewHolder, BaseViewHolder.class, "com.byted.broadcast.lite")).setOnConfirmBannerAdapterListener(this.onConfirmBannerAdapterListener);
        }
        if (onCreateViewHolder != null) {
            return onCreateViewHolder;
        }
        View inflate = ZeusTransformUtils.inflate(this.inflate, ZeusTransformUtils.mapRes(R.layout.cj_pay_item_confirm_single_type_layout, "layout", "cj_pay_item_confirm_single_type_layout"), parent, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflate.inflate(R.layout…pe_layout, parent, false)");
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new SingleTypeViewHolder(inflate), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        l.d(holder, "holder");
        ConfirmAdapterProxy confirmAdapterProxy = this.confirmAdapter;
        if (confirmAdapterProxy != null) {
            confirmAdapterProxy.onBindViewHolder(holder, position);
        }
    }

    public final void dataChangedNotify(ArrayList<PaymentMethodInfo> list) {
        l.d(list, "list");
        ConfirmAdapterProxy confirmAdapterProxy = this.confirmAdapter;
        if (confirmAdapterProxy != null) {
            confirmAdapterProxy.dataChangedNotify(list);
        }
        notifyDataSetChanged();
    }

    public final void showLoading() {
        isLoading = true;
        notifyDataSetChanged();
    }

    public final void hideLoading() {
        isLoading = false;
        notifyDataSetChanged();
    }

    public final void showBannerLoading() {
        isBannerLoading = true;
        notifyDataSetChanged();
    }

    public final void hideBannerLoading() {
        isBannerLoading = false;
        notifyDataSetChanged();
    }

    public final void showWxBankCardLoading() {
        isWxBankCardLoading = true;
        notifyDataSetChanged();
    }

    public final void hideWxBankCardLoading() {
        isWxBankCardLoading = false;
        notifyDataSetChanged();
    }

    public final void showDyPayAddNewCardLoading() {
        isDyPayAddNewCardLoading = true;
        notifyDataSetChanged();
    }

    public final void hideDyPayAddNewCardLoading() {
        isDyPayAddNewCardLoading = false;
        notifyDataSetChanged();
    }

    public final ArrayList<PaymentMethodInfo> getAdapterData() {
        ConfirmAdapterProxy confirmAdapterProxy = this.confirmAdapter;
        if (confirmAdapterProxy != null) {
            return confirmAdapterProxy.getData();
        }
        return null;
    }

    public final void clearAdapterShowNum() {
        ConfirmAdapterProxy confirmAdapterProxy = this.confirmAdapter;
        if (confirmAdapterProxy != null) {
            confirmAdapterProxy.clearAdapterShowNum();
        }
        notifyDataSetChanged();
    }
}
