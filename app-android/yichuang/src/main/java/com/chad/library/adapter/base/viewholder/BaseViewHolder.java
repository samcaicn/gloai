package com.chad.library.adapter.base.viewholder;

import android.adservices.common.FrequencyCapFilters;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.Keep;
import androidx.annotation.StringRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import l.m.b.f;

/* compiled from: BaseViewHolder.kt */
@Keep
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class BaseViewHolder extends RecyclerView.ViewHolder {
    private final SparseArray<View> views;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewHolder(View view) {
        super(view);
        glide.f(view, FrequencyCapFilters.VIEW_EVENTS_FIELD_NAME);
        this.views = new SparseArray<>();
    }

    public <T extends View> T findView(int i2) {
        return (T) this.itemView.findViewById(i2);
    }

    public <B extends ViewDataBinding> B getBinding() {
        return (B) DataBindingUtil.getBinding(this.itemView);
    }

    public <T extends View> T getView(@IdRes int i2) {
        T t2 = (T) getViewOrNull(i2);
        if (t2 != null) {
            return t2;
        }
        throw new IllegalStateException(("No view found with id " + i2).toString());
    }

    public <T extends View> T getViewOrNull(@IdRes int i2) {
        T t2;
        T t3 = (T) this.views.get(i2);
        if (t3 == null && (t2 = (T) this.itemView.findViewById(i2)) != null) {
            this.views.put(i2, t2);
            return t2;
        }
        if (t3 instanceof View) {
            return t3;
        }
        return null;
    }

    public BaseViewHolder setBackgroundColor(@IdRes int i2, @ColorInt int i3) {
        getView(i2).setBackgroundColor(i3);
        return this;
    }

    public BaseViewHolder setBackgroundResource(@IdRes int i2, @DrawableRes int i3) {
        getView(i2).setBackgroundResource(i3);
        return this;
    }

    public BaseViewHolder setEnabled(@IdRes int i2, boolean z) {
        getView(i2).setEnabled(z);
        return this;
    }

    public BaseViewHolder setGone(@IdRes int i2, boolean z) {
        getView(i2).setVisibility(z ? 8 : 0);
        return this;
    }

    public BaseViewHolder setImageBitmap(@IdRes int i2, Bitmap bitmap) {
        ((ImageView) getView(i2)).setImageBitmap(bitmap);
        return this;
    }

    public BaseViewHolder setImageDrawable(@IdRes int i2, Drawable drawable) {
        ((ImageView) getView(i2)).setImageDrawable(drawable);
        return this;
    }

    public BaseViewHolder setImageResource(@IdRes int i2, @DrawableRes int i3) {
        ((ImageView) getView(i2)).setImageResource(i3);
        return this;
    }

    public BaseViewHolder setText(@IdRes int i2, @StringRes int i3) {
        ((TextView) getView(i2)).setText(i3);
        return this;
    }

    public BaseViewHolder setText(@IdRes int i2, CharSequence charSequence) {
        ((TextView) getView(i2)).lambda$setTextAsync$0(charSequence);
        return this;
    }

    public BaseViewHolder setTextColor(@IdRes int i2, @ColorInt int i3) {
        ((TextView) getView(i2)).setTextColor(i3);
        return this;
    }

    public BaseViewHolder setTextColorRes(@IdRes int i2, @ColorRes int i3) {
        TextView textView = (TextView) getView(i2);
        View view = this.itemView;
        glide.b(view, "itemView");
        textView.setTextColor(view.getResources().getColor(i3));
        return this;
    }

    public BaseViewHolder setVisible(@IdRes int i2, boolean z) {
        getView(i2).setVisibility(z ? 0 : 4);
        return this;
    }
}
